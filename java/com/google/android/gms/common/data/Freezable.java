package com.google.android.gms.common.data;

public interface Freezable<T> {
    Object freeze();

    boolean isDataValid();
}
