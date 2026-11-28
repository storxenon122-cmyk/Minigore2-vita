package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

public class zzab {
    private static final zzb zzaGw = new 1();

    final class 1 implements zzb {
        1() {
        }

        @Override
        public com.google.android.gms.common.api.zza zzH(Status status) {
            return com.google.android.gms.common.internal.zzb.zzG(status);
        }
    }

    final class 2 implements PendingResult.zza {
        final zzb zzaGA;
        final PendingResult zzaGx;
        final TaskCompletionSource zzaGy;
        final zza zzaGz;

        2(PendingResult pendingResult, TaskCompletionSource taskCompletionSource, zza zzaVar, zzb zzbVar) {
            this.zzaGx = pendingResult;
            this.zzaGy = taskCompletionSource;
            this.zzaGz = zzaVar;
            this.zzaGA = zzbVar;
        }

        @Override
        public void zzy(Status status) {
            if (!status.isSuccess()) {
                this.zzaGy.setException(this.zzaGA.zzH(status));
            } else {
                this.zzaGy.setResult(this.zzaGz.zzf(this.zzaGx.await(0L, TimeUnit.MILLISECONDS)));
            }
        }
    }

    final class 3<R, T> implements zza<R, T> {
        final com.google.android.gms.common.api.zze zzaGB;

        3(com.google.android.gms.common.api.zze zzeVar) {
            this.zzaGB = zzeVar;
        }

        @Override
        public com.google.android.gms.common.api.zze zzf(Result result) {
            this.zzaGB.zzb(result);
            return this.zzaGB;
        }
    }

    public interface zza<R extends Result, T> {
        Object zzf(Result result);
    }

    public interface zzb {
        com.google.android.gms.common.api.zza zzH(Status status);
    }

    public static <R extends Result, T extends com.google.android.gms.common.api.zze<R>> Task zza(PendingResult pendingResult, com.google.android.gms.common.api.zze zzeVar) {
        return zza(pendingResult, new 3(zzeVar));
    }

    public static <R extends Result, T> Task zza(PendingResult pendingResult, zza zzaVar) {
        return zza(pendingResult, zzaVar, zzaGw);
    }

    public static <R extends Result, T> Task zza(PendingResult pendingResult, zza zzaVar, zzb zzbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pendingResult.zza(new 2(pendingResult, taskCompletionSource, zzaVar, zzbVar));
        return taskCompletionSource.getTask();
    }
}
