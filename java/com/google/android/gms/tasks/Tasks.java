package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import com.google.android.gms.common.internal.zzac;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Tasks {

    final class 1 implements Runnable {
        final Callable zzXy;
        final zzh zzbNI;

        1(zzh zzhVar, Callable callable) {
            this.zzbNI = zzhVar;
            this.zzXy = callable;
        }

        @Override
        public void run() {
            try {
                this.zzbNI.setResult(this.zzXy.call());
            } catch (Exception e) {
                this.zzbNI.setException(e);
            }
        }
    }

    private static final class zza implements zzb {
        private final CountDownLatch zztj;

        private zza() {
            this.zztj = new CountDownLatch(1);
        }

        zza(1 r1) {
            this();
        }

        public void await() throws InterruptedException {
            this.zztj.await();
        }

        public boolean await(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.zztj.await(j, timeUnit);
        }

        @Override
        public void onFailure(@NonNull Exception exc) {
            this.zztj.countDown();
        }

        @Override
        public void onSuccess(Object obj) {
            this.zztj.countDown();
        }
    }

    interface zzb extends OnFailureListener, OnSuccessListener<Object> {
    }

    private static final class zzc implements zzb {
        private final zzh zzbNC;
        private Exception zzbNH;
        private final int zzbNJ;
        private int zzbNK;
        private int zzbNL;
        private final Object zzrJ = new Object();

        public zzc(int i, zzh zzhVar) {
            this.zzbNJ = i;
            this.zzbNC = zzhVar;
        }

        private void zzTJ() {
            if (this.zzbNK + this.zzbNL == this.zzbNJ) {
                if (this.zzbNH == null) {
                    this.zzbNC.setResult(null);
                    return;
                }
                zzh zzhVar = this.zzbNC;
                int i = this.zzbNL;
                zzhVar.setException(new ExecutionException(new StringBuilder(54).append(i).append(" out of ").append(this.zzbNJ).append(" underlying tasks failed").toString(), this.zzbNH));
            }
        }

        @Override
        public void onFailure(@NonNull Exception exc) {
            synchronized (this.zzrJ) {
                this.zzbNL++;
                this.zzbNH = exc;
                zzTJ();
            }
        }

        @Override
        public void onSuccess(Object obj) {
            synchronized (this.zzrJ) {
                this.zzbNK++;
                zzTJ();
            }
        }
    }

    private Tasks() {
    }

    public static <TResult> Object await(@NonNull Task task) throws ExecutionException, InterruptedException {
        zzac.zzye();
        zzac.zzb(task, "Task must not be null");
        if (task.isComplete()) {
            return zzb(task);
        }
        zza zzaVar = new zza(null);
        zza(task, zzaVar);
        zzaVar.await();
        return zzb(task);
    }

    public static <TResult> Object await(@NonNull Task task, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        zzac.zzye();
        zzac.zzb(task, "Task must not be null");
        zzac.zzb(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return zzb(task);
        }
        zza zzaVar = new zza(null);
        zza(task, zzaVar);
        if (zzaVar.await(j, timeUnit)) {
            return zzb(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static <TResult> Task call(@NonNull Callable callable) {
        return call(TaskExecutors.MAIN_THREAD, callable);
    }

    public static <TResult> Task call(@NonNull Executor executor, @NonNull Callable callable) {
        zzac.zzb(executor, "Executor must not be null");
        zzac.zzb(callable, "Callback must not be null");
        zzh zzhVar = new zzh();
        executor.execute(new 1(zzhVar, callable));
        return zzhVar;
    }

    public static <TResult> Task forException(@NonNull Exception exc) {
        zzh zzhVar = new zzh();
        zzhVar.setException(exc);
        return zzhVar;
    }

    public static <TResult> Task forResult(Object obj) {
        zzh zzhVar = new zzh();
        zzhVar.setResult(obj);
        return zzhVar;
    }

    public static Task whenAll(Collection collection) {
        if (collection.isEmpty()) {
            return forResult(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        zzh zzhVar = new zzh();
        zzc zzcVar = new zzc(collection.size(), zzhVar);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            zza((Task) it2.next(), zzcVar);
        }
        return zzhVar;
    }

    public static Task whenAll(Task... taskArr) {
        return taskArr.length == 0 ? forResult(null) : whenAll(Arrays.asList(taskArr));
    }

    private static void zza(Task task, zzb zzbVar) {
        task.addOnSuccessListener(TaskExecutors.zzbND, zzbVar);
        task.addOnFailureListener(TaskExecutors.zzbND, zzbVar);
    }

    private static <TResult> Object zzb(Task task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }
}
