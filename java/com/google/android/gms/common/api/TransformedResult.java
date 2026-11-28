package com.google.android.gms.common.api;

import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Result;

public abstract class TransformedResult<R extends Result> {
    public abstract void andFinally(@NonNull ResultCallbacks resultCallbacks);

    @NonNull
    public abstract <S extends Result> TransformedResult then(@NonNull ResultTransform resultTransform);
}
