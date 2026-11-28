package com.tapjoy.internal;

import android.graphics.Bitmap;
import com.tapjoy.internal.au;
import com.tapjoy.internal.gt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public final class gx {
    public static final bn e;
    private static final as f;
    public URL a;
    public Bitmap b;
    public byte[] c;
    public he d;

    static {
        as awVar = new aw();
        if (!(awVar instanceof ax)) {
            awVar = new au.a((av) awVar);
        }
        f = awVar;
        e = new 1();
    }

    public gx(URL url) {
        this.a = url;
    }

    public final boolean a() {
        return (this.b == null && this.c == null) ? false : true;
    }

    public final void b() {
        File fileA;
        FileInputStream fileInputStream;
        boolean zA = ez.b().a("mm_external_cache_enabled", true);
        boolean z = !zA;
        if (z) {
            this.b = (Bitmap) f.a(this.a);
            if (this.b != null) {
                return;
            }
        }
        if (zA && (fileA = gt.a.a(this.a)) != null) {
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(fileA);
                try {
                    a(fileInputStream);
                    dc.a(fileInputStream);
                } catch (IOException e2) {
                    dc.a(fileInputStream);
                } catch (Throwable th) {
                    fileInputStream2 = fileInputStream;
                    th = th;
                    dc.a(fileInputStream2);
                    throw th;
                }
            } catch (IOException e3) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (this.b != null || this.c != null) {
                if (z && this.b != null) {
                    f.a(this.a, this.b);
                    return;
                }
                return;
            }
            fileA.delete();
        }
        URLConnection uRLConnectionA = em.a(this.a);
        long j = 0;
        String headerField = uRLConnectionA.getHeaderField("Cache-Control");
        if (!ct.c(headerField)) {
            String[] strArrSplit = headerField.split(",");
            for (String str : strArrSplit) {
                String strTrim = str.trim();
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(strTrim.substring(8));
                        break;
                    } catch (NumberFormatException e4) {
                        break;
                    }
                }
            }
        }
        InputStream inputStream = uRLConnectionA.getInputStream();
        ByteArrayInputStream byteArrayInputStreamA = a(inputStream);
        dc.a(inputStream);
        gt gtVar = gt.a;
        if (gt.a(j) && zA && (this.b != null || this.c != null)) {
            gt gtVar2 = gt.a;
            URL url = this.a;
            if (gtVar2.b != null) {
                gtVar2.e.submit(new gt.2(gtVar2, url, byteArrayInputStreamA, j));
            }
        }
        if (z && this.b != null) {
            f.a(this.a, this.b);
        }
    }

    private ByteArrayInputStream a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        da.a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
        hf hfVar = new hf();
        hfVar.a(byteArray);
        he heVarA = hfVar.a();
        if (heVarA.b == 0) {
            this.c = byteArray;
            this.d = heVarA;
        } else {
            u uVar = u.a;
            this.b = u.a(byteArrayInputStream);
            byteArrayInputStream.reset();
        }
        return byteArrayInputStream;
    }

    gx(bs bsVar) {
        if (bsVar.k() == bx.STRING) {
            this.a = bsVar.e();
            return;
        }
        bsVar.h();
        String strL = bsVar.l();
        while (bsVar.j()) {
            if ("url".equals(strL)) {
                this.a = bsVar.e();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            return new gx(bsVar);
        }
    }
}
