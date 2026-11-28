package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

class zzd<TResult> implements zzf<TResult> {
    private final Executor zzbFM;
    private OnFailureListener zzbNw;
    private final Object zzrJ = new Object();

    class 1 implements Runnable {
        final Task zzbNr;

        1(Task task) {
            this.zzbNr = task;
        }

        @Override
        public void run() {
            synchronized (zzd.zza(zzd.this)) {
                if (zzd.zzb(zzd.this) != null) {
                    zzd.zzb(zzd.this).onFailure(this.zzbNr.getException());
                }
            }
        }
    }

    public zzd(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.zzbFM = executor;
        this.zzbNw = onFailureListener;
    }

    static Object zza(zzd zzdVar) {
        return zzdVar.zzrJ;
    }

    static OnFailureListener zzb(zzd zzdVar) {
        return zzdVar.zzbNw;
    }

    @Override
    public void cancel() {
        synchronized (this.zzrJ) {
            this.zzbNw = null;
        }
    }

    @Override
    public void onComplete(@NonNull Task task) {
        if (task.isSuccessful()) {
            return;
        }
        synchronized (this.zzrJ) {
            if (this.zzbNw != null) {
                this.zzbFM.execute(new 1(task));
            }
        }
    }
}
