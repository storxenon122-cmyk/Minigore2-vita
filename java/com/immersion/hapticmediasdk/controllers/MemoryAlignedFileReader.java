package com.immersion.hapticmediasdk.controllers;

import com.immersion.content.HapticHeaderUtils;
import com.immersion.content.HeaderUtils;
import com.immersion.hapticmediasdk.models.HapticFileInformation;
import com.immersion.hapticmediasdk.models.NotEnoughHapticBytesAvailableException;
import com.immersion.hapticmediasdk.utils.FileManager;
import com.immersion.hapticmediasdk.utils.Log;
import com.immersion.hapticmediasdk.utils.Profiler;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import rrrrrr.rcrcrr;

public class MemoryAlignedFileReader implements IHapticFileReader {
    private static final String a = "MemoryAlignedFileReader";
    private static int h = 80;
    private static int i = 0;
    private static final int k = 1024;
    private static final int l = 3072;
    private static final int t = 16;
    private File b;
    private FileChannel c;
    private rcrcrr d;
    private rcrcrr e;
    private int f;
    private int g;
    private HapticFileInformation j;
    private String m;
    private FileManager n;
    private HeaderUtils o;
    private byte[] p;
    private final Profiler q;
    private int r;
    private int s;

    public MemoryAlignedFileReader(String str, HeaderUtils headerUtils) {
        this.f = 0;
        this.m = null;
        this.n = null;
        this.p = null;
        this.q = new Profiler();
        this.m = str;
        this.o = headerUtils;
    }

    public MemoryAlignedFileReader(String str, FileManager fileManager, int i2) {
        this.f = 0;
        this.m = null;
        this.n = null;
        this.p = null;
        this.q = new Profiler();
        this.m = str;
        this.n = fileManager;
        this.o = new HapticHeaderUtils();
        this.f = i2;
    }

    private int a(rcrcrr rcrcrrVar, int i2) {
        return (i2 - rcrcrrVar.mHapticDataOffset) % rcrcrrVar.mMappedByteBuffer.capacity();
    }

    private boolean a() {
        boolean zB = false;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                if (this.j != null) {
                    return true;
                }
                if (this.b == null) {
                    if (this.n != null) {
                        this.b = this.n.getHapticStorageFile(this.m);
                    } else {
                        if (this.m == null) {
                            return false;
                        }
                        this.b = new File(this.m);
                    }
                }
                if (this.c == null) {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.b, "r");
                    try {
                        this.c = randomAccessFile2.getChannel();
                        randomAccessFile = randomAccessFile2;
                    } catch (FileNotFoundException e) {
                        randomAccessFile = randomAccessFile2;
                    }
                }
                if (this.c == null) {
                    return false;
                }
                zB = b();
                return zB;
            } catch (FileNotFoundException e2) {
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return zB;
        }
        Log.e(a, "FileNotFoundException");
        this.n.closeCloseable(randomAccessFile);
        this.n.closeCloseable(this.c);
        return zB;
    }

    private boolean a(int i2) {
        return this.g >= i2;
    }

    private int b(int i2) {
        if (this.o != null) {
            return this.o.calculateByteOffsetIntoHapticData(i2);
        }
        return 0;
    }

    private boolean b() {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.position(0);
            if (this.c.read(byteBufferAllocate, 16L) != 4) {
                return false;
            }
            byteBufferAllocate.flip();
            int i2 = byteBufferAllocate.getInt();
            int i3 = i2 + 28;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            if (this.c.read(byteBufferAllocate2, 0L) != i3) {
                return false;
            }
            byteBufferAllocate2.position(4);
            this.r = (byteBufferAllocate2.getInt() + 8) - i3;
            this.s = i3;
            byteBufferAllocate2.position(20);
            this.p = new byte[i2];
            byteBufferAllocate2.duplicate().get(this.p, 0, i2);
            this.o.setEncryptedHSI(byteBufferAllocate2, i2);
            int iCalculateBlockSize = this.o.calculateBlockSize();
            if (iCalculateBlockSize <= 0) {
                return false;
            }
            i = iCalculateBlockSize * 2;
            int iCalculateBlockRate = this.o.calculateBlockRate();
            if (iCalculateBlockRate <= 0) {
                return false;
            }
            h = iCalculateBlockRate;
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static boolean b(rcrcrr rcrcrrVar, int i2) {
        return i2 < rcrcrrVar.mHapticDataOffset;
    }

    private int c(int i2) {
        return this.s + b(i2);
    }

    private void c() throws NotEnoughHapticBytesAvailableException, IOException {
        if (this.e == null) {
            return;
        }
        int i2 = this.e.mHapticDataOffset + k;
        this.d = this.e;
        this.e = d(i2 - (i / 2));
    }

    private static boolean c(rcrcrr rcrcrrVar, int i2) {
        return i2 >= rcrcrrVar.mHapticDataOffset + rcrcrrVar.mMappedByteBuffer.capacity();
    }

    private int d() {
        if (this.o != null) {
            return this.o.getNumChannels();
        }
        return 0;
    }

    private rcrcrr d(int i2) throws NotEnoughHapticBytesAvailableException, IOException {
        this.q.startTiming();
        if (i2 < this.r) {
            int i3 = this.s + i2;
            int iF = f();
            int i4 = (i2 + k) + iF <= this.r ? iF + k : this.r - i2;
            if (i2 + i4 > this.g) {
                throw new NotEnoughHapticBytesAvailableException("Not enough bytes available yet.");
            }
            MappedByteBuffer map = this.c.map(FileChannel.MapMode.READ_ONLY, i3, i4);
            if (map != null) {
                map.order(ByteOrder.BIG_ENDIAN);
                rcrcrr rcrcrrVar = new rcrcrr(null);
                rcrcrrVar.mMappedByteBuffer = map;
                rcrcrrVar.mHapticDataOffset = i2;
                return rcrcrrVar;
            }
        }
        return null;
    }

    private static boolean d(rcrcrr rcrcrrVar, int i2) {
        return b(rcrcrrVar, i2) || c(rcrcrrVar, i2);
    }

    private void e() {
        Log.d(a, "%%%%%%%%%%% logBufferState %%%%%%%%%%%");
        if (this.d != null) {
            Log.d(a, "mCurrentMMW capacity = " + this.d.mMappedByteBuffer.capacity());
            Log.d(a, "mCurrentMMW position = " + this.d.mMappedByteBuffer.position());
            Log.d(a, "mCurrentMMW remaining = " + this.d.mMappedByteBuffer.remaining());
            Log.d(a, "mCurrentMMW mHapticDataOffset = " + this.d.mHapticDataOffset);
            Log.d(a, "mCurrentMMW mHapticDataOffset + position = " + (this.d.mHapticDataOffset + this.d.mMappedByteBuffer.position()));
        } else {
            Log.d(a, "mCurrentMMW is null");
        }
        Log.d(a, "--------------------------------------");
        if (this.e != null) {
            Log.d(a, "mNextMMW capacity = " + this.e.mMappedByteBuffer.capacity());
            Log.d(a, "mNextMMW position = " + this.e.mMappedByteBuffer.position());
            Log.d(a, "mNextMMW remaining = " + this.e.mMappedByteBuffer.remaining());
            Log.d(a, "mNextMMW mHapticDataOffset = " + this.e.mHapticDataOffset);
            Log.d(a, "mNextMMW mHapticDataOffset + position = " + (this.e.mHapticDataOffset + this.e.mMappedByteBuffer.position()));
        } else {
            Log.d(a, "mNextMMW is null");
        }
        Log.d(a, "%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
    }

    private static boolean e(rcrcrr rcrcrrVar, int i2) {
        return c(rcrcrrVar, i + i2);
    }

    private int f() {
        int i2 = 0;
        while ((i2 + k) % (i / 2) != 0) {
            i2 += 16;
        }
        return i2;
    }

    @Override
    public boolean bufferAtPlaybackPosition(int i2) {
        int iB;
        if (!a() || (iB = b(i2)) >= this.r) {
            return false;
        }
        if (this.d == null || d(this.d, iB)) {
            try {
                if (this.e == null || d(this.e, iB) || e(this.e, iB)) {
                    if (this.d == null || this.d.mHapticDataOffset != iB) {
                        this.d = d(iB);
                    }
                    if (this.e == null || this.e.mHapticDataOffset != (iB + k) - (i / 2)) {
                        this.e = d((iB + k) - (i / 2));
                    }
                    return true;
                }
                c();
            } catch (NotEnoughHapticBytesAvailableException e) {
                return false;
            } catch (IOException e2) {
                return false;
            }
        }
        if (this.d != null) {
            this.d.mMappedByteBuffer.position(a(this.d, iB));
        }
        return true;
    }

    @Override
    public void close() {
        this.n.closeCloseable(this.c);
        this.o.dispose();
    }

    @Override
    public long getBlockOffset(long j) {
        return ((j % ((long) h)) * 16) / ((long) h);
    }

    @Override
    public int getBlockSizeMS() {
        return h;
    }

    @Override
    public byte[] getBufferForPlaybackPosition(int i2) throws NotEnoughHapticBytesAvailableException {
        int iB;
        byte[] bArr = null;
        if (this.d == null || (iB = b(i2)) >= this.r - i) {
            return null;
        }
        try {
            byte[] bArr2 = new byte[i];
            if (this.d.mMappedByteBuffer.remaining() < i) {
                c();
            }
            int iPosition = this.d.mMappedByteBuffer.position() + this.d.mHapticDataOffset;
            if (iPosition < iB || iPosition > iB) {
                int iPosition2 = (iB - iPosition) + this.d.mMappedByteBuffer.position();
                this.d.mMappedByteBuffer.position(iPosition2 >= 0 ? this.d.mMappedByteBuffer.limit() < iPosition2 ? this.d.mMappedByteBuffer.limit() - 1 : iPosition2 : 0);
            }
            int iRemaining = this.d.mMappedByteBuffer.remaining();
            MappedByteBuffer mappedByteBuffer = this.d.mMappedByteBuffer;
            if (iRemaining >= i) {
                iRemaining = i;
            }
            mappedByteBuffer.get(bArr2, 0, iRemaining);
            this.d.mMappedByteBuffer.position(this.d.mMappedByteBuffer.position() - (i / 2));
            bArr = bArr2;
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            return bArr;
        }
    }

    @Override
    public byte[] getEncryptedHapticHeader() {
        return this.p;
    }

    @Override
    public int getHapticBlockIndex(long j) {
        int iB = b((int) j);
        if (this.f == 2) {
            return iB / 16;
        }
        if (this.f >= 3) {
            return iB / (d() * 16);
        }
        return 0;
    }

    @Override
    public HapticFileInformation getHapticFileInformation() {
        return this.j;
    }

    @Override
    public void setBlockSizeMS(int i2) {
        h = i2;
    }

    @Override
    public void setBytesAvailable(int i2) {
        this.g = i2;
        if (this.g <= 0) {
            this.g = i2;
            a();
        }
    }
}
