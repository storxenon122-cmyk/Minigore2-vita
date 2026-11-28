package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

public abstract class OptionalPendingResult<R extends Result> extends PendingResult<R> {
    public abstract Result get();

    public abstract boolean isDone();
}
