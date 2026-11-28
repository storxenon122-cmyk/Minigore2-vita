package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

class zzc<TResult> implements zzf<TResult> {
    private final Executor zzbFM;
    private OnCompleteListener zzbNu;
    private final Object zzrJ = new Object();

    class 1 implements Runnable {
        final Task zzbNr;

        1(Task task) {
            this.zzbNr = task;
        }

        @Override
        public void run() {
            synchronized (zzc.zza(zzc.this)) {
                if (zzc.zzb(zzc.this) != null) {
                    zzc.zzb(zzc.this).onComplete(this.zzbNr);
                }
            }
        }
    }

    public zzc(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        this.zzbFM = executor;
        this.zzbNu = onCompleteListener;
    }

    static Object zza(zzc zzcVar) {
        return zzcVar.zzrJ;
    }

    static OnCompleteListener zzb(zzc zzcVar) {
        return zzcVar.zzbNu;
    }

    @Override
    public void cancel() {
        synchronized (this.zzrJ) {
            this.zzbNu = null;
        }
    }

    @Override
    public void onComplete(@NonNull Task task) {
        synchronized (this.zzrJ) {
            if (this.zzbNu == null) {
                return;
            }
            this.zzbFM.execute(new 1(task));
        }
    }
}
