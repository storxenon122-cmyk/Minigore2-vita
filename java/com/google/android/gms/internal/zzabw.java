package com.google.android.gms.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public class zzabw {
    public static void zza(Status status, TaskCompletionSource taskCompletionSource) {
        zza(status, null, taskCompletionSource);
    }

    public static <TResult> void zza(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.isSuccess()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(new com.google.android.gms.common.api.zza(status));
        }
    }
}
