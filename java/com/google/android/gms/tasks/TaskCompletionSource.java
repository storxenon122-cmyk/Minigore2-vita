package com.google.android.gms.tasks;

import android.support.annotation.NonNull;

public class TaskCompletionSource<TResult> {
    private final zzh zzbNC = new zzh();

    @NonNull
    public Task getTask() {
        return this.zzbNC;
    }

    public void setException(@NonNull Exception exc) {
        this.zzbNC.setException(exc);
    }

    public void setResult(Object obj) {
        this.zzbNC.setResult(obj);
    }

    public boolean trySetException(@NonNull Exception exc) {
        return this.zzbNC.trySetException(exc);
    }

    public boolean trySetResult(Object obj) {
        return this.zzbNC.trySetResult(obj);
    }
}
