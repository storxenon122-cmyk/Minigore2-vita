package com.google.android.gms.common.data;

import android.os.Bundle;
import java.util.Iterator;

public abstract class AbstractDataBuffer<T> implements DataBuffer<T> {
    protected final DataHolder zzaBi;

    protected AbstractDataBuffer(DataHolder dataHolder) {
        this.zzaBi = dataHolder;
    }

    @Override
    @Deprecated
    public final void close() {
        release();
    }

    @Override
    public abstract Object get(int i);

    @Override
    public int getCount() {
        if (this.zzaBi == null) {
            return 0;
        }
        return this.zzaBi.getCount();
    }

    @Override
    @Deprecated
    public boolean isClosed() {
        return this.zzaBi == null || this.zzaBi.isClosed();
    }

    @Override
    public Iterator iterator() {
        return new zzb(this);
    }

    @Override
    public void release() {
        if (this.zzaBi != null) {
            this.zzaBi.close();
        }
    }

    @Override
    public Iterator singleRefIterator() {
        return new zzg(this);
    }

    @Override
    public Bundle zzxf() {
        return this.zzaBi.zzxf();
    }
}
