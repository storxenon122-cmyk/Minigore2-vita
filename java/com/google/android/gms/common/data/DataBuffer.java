package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.api.Releasable;
import java.util.Iterator;

public interface DataBuffer<T> extends Releasable, Iterable<T> {
    @Deprecated
    void close();

    Object get(int i);

    int getCount();

    @Deprecated
    boolean isClosed();

    Iterator iterator();

    @Override
    void release();

    Iterator singleRefIterator();

    Bundle zzxf();
}
