package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.zzac;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class zzb<T> implements Iterator<T> {
    protected final DataBuffer zzaDI;
    protected int zzaDJ = -1;

    public zzb(DataBuffer dataBuffer) {
        this.zzaDI = (DataBuffer) zzac.zzw(dataBuffer);
    }

    @Override
    public boolean hasNext() {
        return this.zzaDJ < this.zzaDI.getCount() + (-1);
    }

    @Override
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException(new StringBuilder(46).append("Cannot advance the iterator beyond ").append(this.zzaDJ).toString());
        }
        DataBuffer dataBuffer = this.zzaDI;
        int i = this.zzaDJ + 1;
        this.zzaDJ = i;
        return dataBuffer.get(i);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
