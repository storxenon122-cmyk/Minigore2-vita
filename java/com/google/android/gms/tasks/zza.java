package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

class zza<TResult, TContinuationResult> implements zzf<TResult> {
    private final Executor zzbFM;
    private final Continuation zzbNp;
    private final zzh zzbNq;

    class 1 implements Runnable {
        final Task zzbNr;

        1(Task task) {
            this.zzbNr = task;
        }

        @Override
        public void run() {
            try {
                zza.zzb(zza.this).setResult(zza.zza(zza.this).then(this.zzbNr));
            } catch (RuntimeExecutionException e) {
                if (e.getCause() instanceof Exception) {
                    zza.zzb(zza.this).setException((Exception) e.getCause());
                } else {
                    zza.zzb(zza.this).setException(e);
                }
            } catch (Exception e2) {
                zza.zzb(zza.this).setException(e2);
            }
        }
    }

    public zza(@NonNull Executor executor, @NonNull Continuation continuation, @NonNull zzh zzhVar) {
        this.zzbFM = executor;
        this.zzbNp = continuation;
        this.zzbNq = zzhVar;
    }

    static Continuation zza(zza zzaVar) {
        return zzaVar.zzbNp;
    }

    static zzh zzb(zza zzaVar) {
        return zzaVar.zzbNq;
    }

    @Override
    public void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void onComplete(@NonNull Task task) {
        this.zzbFM.execute(new 1(task));
    }
}
