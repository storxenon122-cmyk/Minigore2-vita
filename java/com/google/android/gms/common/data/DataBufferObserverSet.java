package com.google.android.gms.common.data;

import com.google.android.gms.common.data.DataBufferObserver;
import java.util.HashSet;
import java.util.Iterator;

public final class DataBufferObserverSet implements DataBufferObserver, DataBufferObserver.Observable {
    private HashSet zzaDK = new HashSet();

    @Override
    public void addObserver(DataBufferObserver dataBufferObserver) {
        this.zzaDK.add(dataBufferObserver);
    }

    public void clear() {
        this.zzaDK.clear();
    }

    public boolean hasObservers() {
        return !this.zzaDK.isEmpty();
    }

    @Override
    public void onDataChanged() {
        Iterator it = this.zzaDK.iterator();
        while (it.hasNext()) {
            ((DataBufferObserver) it.next()).onDataChanged();
        }
    }

    @Override
    public void onDataRangeChanged(int i, int i2) {
        Iterator it = this.zzaDK.iterator();
        while (it.hasNext()) {
            ((DataBufferObserver) it.next()).onDataRangeChanged(i, i2);
        }
    }

    @Override
    public void onDataRangeInserted(int i, int i2) {
        Iterator it = this.zzaDK.iterator();
        while (it.hasNext()) {
            ((DataBufferObserver) it.next()).onDataRangeInserted(i, i2);
        }
    }

    @Override
    public void onDataRangeMoved(int i, int i2, int i3) {
        Iterator it = this.zzaDK.iterator();
        while (it.hasNext()) {
            ((DataBufferObserver) it.next()).onDataRangeMoved(i, i2, i3);
        }
    }

    @Override
    public void onDataRangeRemoved(int i, int i2) {
        Iterator it = this.zzaDK.iterator();
        while (it.hasNext()) {
            ((DataBufferObserver) it.next()).onDataRangeRemoved(i, i2);
        }
    }

    @Override
    public void removeObserver(DataBufferObserver dataBufferObserver) {
        this.zzaDK.remove(dataBufferObserver);
    }
}
