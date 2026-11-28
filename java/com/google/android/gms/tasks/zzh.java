package com.google.android.gms.tasks;

import android.app.Activity;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzabe;
import com.google.android.gms.internal.zzabf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

final class zzh<TResult> extends Task<TResult> {
    private boolean zzbNF;
    private Object zzbNG;
    private Exception zzbNH;
    private final Object zzrJ = new Object();
    private final zzg zzbNE = new zzg();

    private static class zza extends zzabe {
        private final List mListeners;

        private zza(zzabf zzabfVar) {
            super(zzabfVar);
            this.mListeners = new ArrayList();
            this.zzaCR.zza("TaskOnStopCallback", this);
        }

        public static zza zzw(Activity activity) {
            zzabf zzabfVarZzs = zzs(activity);
            zza zzaVar = (zza) zzabfVarZzs.zza("TaskOnStopCallback", zza.class);
            return zzaVar == null ? new zza(zzabfVarZzs) : zzaVar;
        }

        @Override
        @MainThread
        public void onStop() {
            synchronized (this.mListeners) {
                Iterator it = this.mListeners.iterator();
                while (it.hasNext()) {
                    zzf zzfVar = (zzf) ((WeakReference) it.next()).get();
                    if (zzfVar != null) {
                        zzfVar.cancel();
                    }
                }
                this.mListeners.clear();
            }
        }

        public <T> void zzb(zzf zzfVar) {
            synchronized (this.mListeners) {
                this.mListeners.add(new WeakReference(zzfVar));
            }
        }
    }

    zzh() {
    }

    private void zzTG() {
        zzac.zza(this.zzbNF, "Task is not yet complete");
    }

    private void zzTH() {
        zzac.zza(!this.zzbNF, "Task is already complete");
    }

    private void zzTI() {
        synchronized (this.zzrJ) {
            if (this.zzbNF) {
                this.zzbNE.zza(this);
            }
        }
    }

    @Override
    @NonNull
    public Task addOnCompleteListener(@NonNull Activity activity, @NonNull OnCompleteListener onCompleteListener) {
        zzc zzcVar = new zzc(TaskExecutors.MAIN_THREAD, onCompleteListener);
        this.zzbNE.zza(zzcVar);
        zza.zzw(activity).zzb(zzcVar);
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public Task addOnCompleteListener(@NonNull OnCompleteListener onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.MAIN_THREAD, onCompleteListener);
    }

    @Override
    @NonNull
    public Task addOnCompleteListener(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        this.zzbNE.zza(new zzc(executor, onCompleteListener));
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public Task addOnFailureListener(@NonNull Activity activity, @NonNull OnFailureListener onFailureListener) {
        zzd zzdVar = new zzd(TaskExecutors.MAIN_THREAD, onFailureListener);
        this.zzbNE.zza(zzdVar);
        zza.zzw(activity).zzb(zzdVar);
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public Task addOnFailureListener(@NonNull OnFailureListener onFailureListener) {
        return addOnFailureListener(TaskExecutors.MAIN_THREAD, onFailureListener);
    }

    @Override
    @NonNull
    public Task addOnFailureListener(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.zzbNE.zza(new zzd(executor, onFailureListener));
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public Task addOnSuccessListener(@NonNull Activity activity, @NonNull OnSuccessListener onSuccessListener) {
        zze zzeVar = new zze(TaskExecutors.MAIN_THREAD, onSuccessListener);
        this.zzbNE.zza(zzeVar);
        zza.zzw(activity).zzb(zzeVar);
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public Task addOnSuccessListener(@NonNull OnSuccessListener onSuccessListener) {
        return addOnSuccessListener(TaskExecutors.MAIN_THREAD, onSuccessListener);
    }

    @Override
    @NonNull
    public Task addOnSuccessListener(@NonNull Executor executor, @NonNull OnSuccessListener onSuccessListener) {
        this.zzbNE.zza(new zze(executor, onSuccessListener));
        zzTI();
        return this;
    }

    @Override
    @NonNull
    public <TContinuationResult> Task continueWith(@NonNull Continuation continuation) {
        return continueWith(TaskExecutors.MAIN_THREAD, continuation);
    }

    @Override
    @NonNull
    public <TContinuationResult> Task continueWith(@NonNull Executor executor, @NonNull Continuation continuation) {
        zzh zzhVar = new zzh();
        this.zzbNE.zza(new com.google.android.gms.tasks.zza(executor, continuation, zzhVar));
        zzTI();
        return zzhVar;
    }

    @Override
    @NonNull
    public <TContinuationResult> Task continueWithTask(@NonNull Continuation continuation) {
        return continueWithTask(TaskExecutors.MAIN_THREAD, continuation);
    }

    @Override
    @NonNull
    public <TContinuationResult> Task continueWithTask(@NonNull Executor executor, @NonNull Continuation continuation) {
        zzh zzhVar = new zzh();
        this.zzbNE.zza(new zzb(executor, continuation, zzhVar));
        zzTI();
        return zzhVar;
    }

    @Override
    @Nullable
    public Exception getException() {
        Exception exc;
        synchronized (this.zzrJ) {
            exc = this.zzbNH;
        }
        return exc;
    }

    @Override
    public Object getResult() {
        Object obj;
        synchronized (this.zzrJ) {
            zzTG();
            if (this.zzbNH != null) {
                throw new RuntimeExecutionException(this.zzbNH);
            }
            obj = this.zzbNG;
        }
        return obj;
    }

    @Override
    public <X extends Throwable> Object getResult(@NonNull Class cls) throws Throwable {
        Object obj;
        synchronized (this.zzrJ) {
            zzTG();
            if (cls.isInstance(this.zzbNH)) {
                throw ((Throwable) cls.cast(this.zzbNH));
            }
            if (this.zzbNH != null) {
                throw new RuntimeExecutionException(this.zzbNH);
            }
            obj = this.zzbNG;
        }
        return obj;
    }

    @Override
    public boolean isComplete() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzbNF;
        }
        return z;
    }

    @Override
    public boolean isSuccessful() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzbNF && this.zzbNH == null;
        }
        return z;
    }

    public void setException(@NonNull Exception exc) {
        zzac.zzb(exc, "Exception must not be null");
        synchronized (this.zzrJ) {
            zzTH();
            this.zzbNF = true;
            this.zzbNH = exc;
        }
        this.zzbNE.zza(this);
    }

    public void setResult(Object obj) {
        synchronized (this.zzrJ) {
            zzTH();
            this.zzbNF = true;
            this.zzbNG = obj;
        }
        this.zzbNE.zza(this);
    }

    public boolean trySetException(@NonNull Exception exc) {
        boolean z = true;
        zzac.zzb(exc, "Exception must not be null");
        synchronized (this.zzrJ) {
            if (this.zzbNF) {
                z = false;
            } else {
                this.zzbNF = true;
                this.zzbNH = exc;
                this.zzbNE.zza(this);
            }
        }
        return z;
    }

    public boolean trySetResult(Object obj) {
        boolean z = true;
        synchronized (this.zzrJ) {
            if (this.zzbNF) {
                z = false;
            } else {
                this.zzbNF = true;
                this.zzbNG = obj;
                this.zzbNE.zza(this);
            }
        }
        return z;
    }
}
