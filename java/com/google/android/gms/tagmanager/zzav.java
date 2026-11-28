package com.google.android.gms.tagmanager;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

class zzav extends Thread implements zzau {
    private static zzav zzbGq;
    private volatile boolean mClosed;
    private final Context mContext;
    private volatile boolean zzNA;
    private final LinkedBlockingQueue zzbGp;
    private volatile zzaw zzbGr;

    class 1 implements Runnable {
        final zzau zzbGs;
        final long zzbGt;
        final String zzsg;

        1(zzau zzauVar, long j, String str) {
            this.zzbGs = zzauVar;
            this.zzbGt = j;
            this.zzsg = str;
        }

        @Override
        public void run() {
            if (zzav.zza(zzav.this) == null) {
                zzdc zzdcVarZzRy = zzdc.zzRy();
                zzdcVarZzRy.zza(zzav.zzb(zzav.this), this.zzbGs);
                zzav.zza(zzav.this, zzdcVarZzRy.zzRB());
            }
            zzav.zza(zzav.this).zzg(this.zzbGt, this.zzsg);
        }
    }

    private zzav(Context context) {
        super("GAThread");
        this.zzbGp = new LinkedBlockingQueue();
        this.zzNA = false;
        this.mClosed = false;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        } else {
            this.mContext = context;
        }
        start();
    }

    static zzaw zza(zzav zzavVar) {
        return zzavVar.zzbGr;
    }

    static zzaw zza(zzav zzavVar, zzaw zzawVar) {
        zzavVar.zzbGr = zzawVar;
        return zzawVar;
    }

    static Context zzb(zzav zzavVar) {
        return zzavVar.mContext;
    }

    static zzav zzca(Context context) {
        if (zzbGq == null) {
            zzbGq = new zzav(context);
        }
        return zzbGq;
    }

    private String zzg(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        th.printStackTrace(printStream);
        printStream.flush();
        return new String(byteArrayOutputStream.toByteArray());
    }

    @Override
    public void run() {
        while (true) {
            boolean z = this.mClosed;
            try {
                try {
                    Runnable runnable = (Runnable) this.zzbGp.take();
                    if (!this.zzNA) {
                        runnable.run();
                    }
                } catch (InterruptedException e) {
                    zzbo.zzbg(e.toString());
                }
            } catch (Throwable th) {
                String strValueOf = String.valueOf(zzg(th));
                zzbo.e(strValueOf.length() != 0 ? "Error on Google TagManager Thread: ".concat(strValueOf) : new String("Error on Google TagManager Thread: "));
                zzbo.e("Google TagManager is shutting down.");
                this.zzNA = true;
            }
        }
    }

    @Override
    public void zzhj(String str) {
        zzp(str, System.currentTimeMillis());
    }

    @Override
    public void zzp(Runnable runnable) {
        this.zzbGp.add(runnable);
    }

    void zzp(String str, long j) {
        zzp(new 1(this, j, str));
    }
}
