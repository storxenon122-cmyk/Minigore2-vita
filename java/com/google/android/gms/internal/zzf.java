package com.google.android.gms.internal;

import android.os.Handler;
import java.util.concurrent.Executor;

public class zzf implements zzo {
    private final Executor zzr;

    class 1 implements Executor {
        final Handler zzs;

        1(Handler handler) {
            this.zzs = handler;
        }

        @Override
        public void execute(Runnable runnable) {
            this.zzs.post(runnable);
        }
    }

    private class zza implements Runnable {
        private final zzl zzu;
        private final zzn zzv;
        private final Runnable zzw;

        public zza(zzl zzlVar, zzn zznVar, Runnable runnable) {
            this.zzu = zzlVar;
            this.zzv = zznVar;
            this.zzw = runnable;
        }

        @Override
        public void run() {
            if (this.zzv.isSuccess()) {
                this.zzu.zza(this.zzv.result);
            } else {
                this.zzu.zzc(this.zzv.zzag);
            }
            if (this.zzv.zzah) {
                this.zzu.zzc("intermediate-response");
            } else {
                this.zzu.zzd("done");
            }
            if (this.zzw != null) {
                this.zzw.run();
            }
        }
    }

    public zzf(Handler handler) {
        this.zzr = new 1(handler);
    }

    @Override
    public void zza(zzl zzlVar, zzn zznVar) {
        zza(zzlVar, zznVar, null);
    }

    @Override
    public void zza(zzl zzlVar, zzn zznVar, Runnable runnable) {
        zzlVar.zzr();
        zzlVar.zzc("post-response");
        this.zzr.execute(new zza(zzlVar, zznVar, runnable));
    }

    @Override
    public void zza(zzl zzlVar, zzs zzsVar) {
        zzlVar.zzc("post-error");
        this.zzr.execute(new zza(zzlVar, zzn.zzd(zzsVar), null));
    }
}
