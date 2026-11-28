package com.google.android.gms.tasks;

import android.support.annotation.NonNull;

public interface Continuation<TResult, TContinuationResult> {
    Object then(@NonNull Task task) throws Exception;
}
