#!/usr/bin/env python3
"""Offline unit tests for VitaFTP path, upload, and verification behavior."""
import ftplib
import importlib.util
from pathlib import Path
import tempfile

ROOT = Path(__file__).resolve().parent
spec = importlib.util.spec_from_file_location('ftp_upload', ROOT / 'ftp_upload.py')
upload = importlib.util.module_from_spec(spec)
spec.loader.exec_module(upload)


class FakeFTP:
    def __init__(self):
        self.dirs = {'', 'data'}
        self.files = {}
        self.cwd = ''
        self.remote_size_delta = 0
        self.list_cwd = []
        self.closed = False

    def sendcmd(self, command):
        op, _, arg = command.partition(' ')
        if op == 'CWD':
            path = upload.rel_path(arg)
            if path not in self.dirs:
                raise ftplib.error_perm('550 missing directory')
            self.cwd = path
            return '250 directory changed'
        if op == 'MKD':
            path = upload.rel_path(arg)
            parent = upload.parent_of(path)
            if parent not in self.dirs:
                raise ftplib.error_perm('550 missing parent')
            self.dirs.add(path)
            return '257 created'
        if op == 'SIZE':
            path = upload.rel_path(arg)
            if path not in self.files:
                raise ftplib.error_perm('550 missing file')
            return '213 %d' % (len(self.files[path]) + self.remote_size_delta)
        if op == 'TYPE':
            return '200 binary'
        raise AssertionError('unexpected command: ' + command)

    def pwd(self):
        return '/ux0:/' + self.cwd

    def storbinary(self, command, source, blocksize, callback):
        op, _, arg = command.partition(' ')
        assert op == 'STOR'
        path = upload.rel_path(arg)
        if upload.parent_of(path) not in self.dirs:
            raise ftplib.error_perm('550 missing parent')
        chunks = []
        while True:
            data = source.read(blocksize)
            if not data:
                break
            chunks.append(data)
            callback(data)
        self.files[path] = b''.join(chunks)
        return '226 transfer complete'

    def ntransfercmd(self, command, rest=None):
        raise AssertionError('offline fake uses storbinary override')

    def retrlines(self, command, callback):
        assert command == 'LIST'
        self.list_cwd.append(self.cwd)
        for directory in sorted(self.dirs):
            if upload.parent_of(directory) == self.cwd and directory:
                callback('drwxr-xr-x 1 owner group 0 Jan 1 00:00 ' + directory.rsplit('/', 1)[-1])
        for path, data in sorted(self.files.items()):
            if upload.parent_of(path) == self.cwd:
                callback('-rw-r--r-- 1 owner group %d Jan 1 00:00 %s' % (len(data), path.rsplit('/', 1)[-1]))
        return '226 listing complete'

    def quit(self):
        self.closed = True
        return '221 bye'

    def close(self):
        self.closed = True


def client_for(fake):
    client = upload.VitaFTP.__new__(upload.VitaFTP)
    client.ftp = fake
    client.retries = 1
    client.data_timeout = 3
    client.retries_used = 0
    return client


def main():
    fake = FakeFTP()
    client = client_for(fake)
    assert client.mkd_p('ux0:data/minigore2/assets/with_spaces') == 'data/minigore2/assets/with_spaces'
    assert 'data/minigore2/assets/with_spaces' in fake.dirs
    dirs, files = client.listdir('ux0:data/minigore2/assets')
    assert 'with_spaces' in dirs and files == []
    assert fake.list_cwd[-1] == 'data/minigore2/assets'

    with tempfile.TemporaryDirectory(prefix='ftp-offline-', dir=ROOT / 'artifacts') as temp:
        source = Path(temp) / 'game build.vpk'
        source.write_bytes(b'new-vpk-contents')
        remote = 'ux0:ajans/minigore2.vpk'
        client.mkd_p('ux0:ajans')
        fake.files['ajans/minigore2.vpk'] = b'old-vpk-contents'
        assert len(fake.files['ajans/minigore2.vpk']) == source.stat().st_size
        assert client.put(str(source), remote, force=True) == 'uploaded'
        assert fake.files['ajans/minigore2.vpk'] == source.read_bytes()

        fake.remote_size_delta = 1
        try:
            client._verify_one(str(source), 'ux0:ajans/minigore2.vpk')
        except SystemExit as error:
            assert 'size mismatch' in str(error)
        else:
            raise AssertionError('incorrect remote SIZE was accepted')

    client.close()
    assert fake.closed
    assert upload.rel_path('ux0:data/data/minigore2') == 'data/data/minigore2'
    print('PASS: offline mkdir hierarchy, CWD+LIST, forced same-size VPK replacement, size mismatch rejection and cleanup')


if __name__ == '__main__':
    main()
