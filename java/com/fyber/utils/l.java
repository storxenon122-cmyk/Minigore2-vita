package com.fyber.utils;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.util.List;

public final class l extends com.fyber.utils.a<l, a> {
    private final File i;
    private boolean j;

    static File a(l lVar) {
        return lVar.i;
    }

    static boolean b(l lVar) {
        return lVar.j;
    }

    private l(String str, File file) throws MalformedURLException, IllegalArgumentException {
        super(str);
        this.j = false;
        if (file == null) {
            throw new IllegalArgumentException("The localFile parameter is required");
        }
        this.i = file;
        this.f = false;
        this.g = false;
        this.h = false;
    }

    public static l a(String str, File file) throws MalformedURLException, IllegalArgumentException {
        return new l(str, file);
    }

    public final l a(boolean z) {
        this.j = z;
        return this;
    }

    @Override
    public final l a() throws IOException {
        if (this.j) {
            a("Range", "bytes=" + this.i.length() + "-");
        }
        return (l) super.a();
    }

    @Override
    protected final InputStream c(HttpURLConnection httpURLConnection) throws IOException {
        if (this.c < 400) {
            return httpURLConnection.getInputStream();
        }
        return null;
    }

    public class a {
        private boolean b;
        private InputStream c;
        private final HttpURLConnection d;
        private boolean e = true;

        public a(HttpURLConnection httpURLConnection) {
            this.b = false;
            this.c = null;
            this.d = httpURLConnection;
            try {
                this.c = l.this.c(httpURLConnection);
                if (this.c != null) {
                    this.b = true;
                } else {
                    FyberLogger.i("HttpConnectionFiles", "There was an error, the file will not be saved locally");
                    l.b(httpURLConnection);
                }
            } catch (IOException e) {
                FyberLogger.d("HttpConnectionFiles", "An error occurred. Aborting file save operation");
            }
        }

        public final boolean a() throws b, a {
            boolean z;
            if (this.b) {
                try {
                    if (l.a(l.this) == null) {
                        return false;
                    }
                    try {
                        List listA = l.this.a("Content-Length");
                        if (listA != null && !listA.isEmpty()) {
                            if (l.a(l.this).getParentFile().getUsableSpace() < Long.parseLong((String) listA.get(0))) {
                                throw new a();
                            }
                        }
                        FyberLogger.i("HttpConnectionFiles", "Download: " + l.this.a.toExternalForm() + " to local file: " + l.a(l.this).getAbsolutePath());
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.c, 1024);
                        if (l.b(l.this)) {
                            z = l.this.c == 206 || l.this.d.containsKey("Content-Range");
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(l.a(l.this), z);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i <= 0 || !this.e) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        bufferedInputStream.close();
                        boolean z2 = this.e;
                        l.b(this.d);
                        return z2;
                    } catch (IOException e) {
                        FyberLogger.i("HttpConnectionFiles", "File downloading from URL: " + l.this.a + " has been interrupted.");
                        FyberLogger.e("HttpConnectionFiles", "An error occurred while downloading: " + e.getMessage());
                        l.b(this.d);
                        return false;
                    }
                } catch (Throwable th) {
                    l.b(this.d);
                    throw th;
                }
            }
            throw new b();
        }

        public final void b() {
            this.e = false;
        }

        public class a extends Throwable {
            public a() {
            }
        }

        public class b extends Throwable {
            public b() {
            }
        }
    }

    @Override
    protected final Object a(HttpURLConnection httpURLConnection) throws IOException {
        return new a(httpURLConnection);
    }
}
