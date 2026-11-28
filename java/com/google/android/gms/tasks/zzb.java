package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.concurrent.Executor;

class zzb<TResult, TContinuationResult> implements OnFailureListener, OnSuccessListener<TContinuationResult>, zzf<TResult> {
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
                Task task = (Task) zzb.zza(zzb.this).then(this.zzbNr);
                if (task == null) {
                    zzb.this.onFailure(new NullPointerException("Continuation returned null"));
                } else {
                    task.addOnSuccessListener(TaskExecutors.zzbND, zzb.this);
                    task.addOnFailureListener(TaskExecutors.zzbND, zzb.this);
                }
            } catch (RuntimeExecutionException e) {
                if (e.getCause() instanceof Exception) {
                    zzb.zzb(zzb.this).setException((Exception) e.getCause());
                } else {
                    zzb.zzb(zzb.this).setException(e);
                }
            } catch (Exception e2) {
                zzb.zzb(zzb.this).setException(e2);
            }
        }
    }

    public zzb(@NonNull Executor executor, @NonNull Continuation continuation, @NonNull zzh zzhVar) {
        this.zzbFM = executor;
        this.zzbNp = continuation;
        this.zzbNq = zzhVar;
    }

    static Continuation zza(zzb zzbVar) {
        return zzbVar.zzbNp;
    }

    static zzh zzb(zzb zzbVar) {
        return zzbVar.zzbNq;
    }

    @Override
    public void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void onComplete(@NonNull Task task) {
        this.zzbFM.execute(new 1(task));
    }

    @Override
    public void onFailure(@NonNull Exception exc) {
        this.zzbNq.setException(exc);
    }

    @Override
    public void onSuccess(Object obj) {
        this.zzbNq.setResult(obj);
    }
}
