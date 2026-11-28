package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

class zze<TResult> implements zzf<TResult> {
    private final Executor zzbFM;
    private OnSuccessListener zzbNy;
    private final Object zzrJ = new Object();

    class 1 implements Runnable {
        final Task zzbNr;

        1(Task task) {
            this.zzbNr = task;
        }

        @Override
        public void run() {
            synchronized (zze.zza(zze.this)) {
                if (zze.zzb(zze.this) != null) {
                    zze.zzb(zze.this).onSuccess(this.zzbNr.getResult());
                }
            }
        }
    }

    public zze(@NonNull Executor executor, @NonNull OnSuccessListener onSuccessListener) {
        this.zzbFM = executor;
        this.zzbNy = onSuccessListener;
    }

    static Object zza(zze zzeVar) {
        return zzeVar.zzrJ;
    }

    static OnSuccessListener zzb(zze zzeVar) {
        return zzeVar.zzbNy;
    }

    @Override
    public void cancel() {
        synchronized (this.zzrJ) {
            this.zzbNy = null;
        }
    }

    @Override
    public void onComplete(@NonNull Task task) {
        if (task.isSuccessful()) {
            synchronized (this.zzrJ) {
                if (this.zzbNy != null) {
                    this.zzbFM.execute(new 1(task));
                }
            }
        }
    }
}
