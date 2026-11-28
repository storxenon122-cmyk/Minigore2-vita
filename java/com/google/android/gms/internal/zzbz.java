package com.google.android.gms.internal;

import com.google.android.gms.internal.zzay;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class zzbz {
    protected static final String TAG = zzbz.class.getSimpleName();
    private final String className;
    private final zzbd zzpz;
    private final String zzrc;
    private List zzrf;
    private final int zzrd = 2;
    private volatile Method zzre = null;
    private CountDownLatch zzrg = new CountDownLatch(1);

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzbz.zza(zzbz.this);
        }
    }

    public zzbz(zzbd zzbdVar, String str, String str2, List list) {
        this.zzpz = zzbdVar;
        this.className = str;
        this.zzrc = str2;
        this.zzrf = new ArrayList(list);
        this.zzpz.zzaI().submit(new 1());
    }

    static void zza(zzbz zzbzVar) {
        zzbzVar.zzbl();
    }

    private void zzbl() {
        try {
            Class clsLoadClass = this.zzpz.zzaJ().loadClass(zzd(this.zzpz.zzaL(), this.className));
            if (clsLoadClass == null) {
                this.zzrg.countDown();
                return;
            }
            this.zzre = clsLoadClass.getMethod(zzd(this.zzpz.zzaL(), this.zzrc), (Class[]) this.zzrf.toArray(new Class[this.zzrf.size()]));
            if (this.zzre == null) {
                this.zzrg.countDown();
            } else {
                this.zzrg.countDown();
            }
        } catch (zzay.zza e) {
            this.zzrg.countDown();
        } catch (UnsupportedEncodingException e2) {
            this.zzrg.countDown();
        } catch (ClassNotFoundException e3) {
            this.zzrg.countDown();
        } catch (NoSuchMethodException e4) {
            this.zzrg.countDown();
        } catch (NullPointerException e5) {
            this.zzrg.countDown();
        } catch (Throwable th) {
            this.zzrg.countDown();
            throw th;
        }
    }

    private String zzd(byte[] bArr, String str) throws zzay.zza, UnsupportedEncodingException {
        return new String(this.zzpz.zzaK().zzc(bArr, str), "UTF-8");
    }

    public Method zzbm() {
        if (this.zzre != null) {
            return this.zzre;
        }
        try {
            if (this.zzrg.await(2L, TimeUnit.SECONDS)) {
                return this.zzre;
            }
            return null;
        } catch (InterruptedException e) {
            return null;
        }
    }
}
