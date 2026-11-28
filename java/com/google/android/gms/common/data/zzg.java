package com.google.android.gms.common.data;

import java.util.NoSuchElementException;

public class zzg<T> extends zzb<T> {
    private Object zzaEe;

    public zzg(DataBuffer dataBuffer) {
        super(dataBuffer);
    }

    @Override
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException(new StringBuilder(46).append("Cannot advance the iterator beyond ").append(this.zzaDJ).toString());
        }
        this.zzaDJ++;
        if (this.zzaDJ == 0) {
            this.zzaEe = this.zzaDI.get(0);
            if (!(this.zzaEe instanceof zzc)) {
                String strValueOf = String.valueOf(this.zzaEe.getClass());
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 44).append("DataBuffer reference of type ").append(strValueOf).append(" is not movable").toString());
            }
        } else {
            ((zzc) this.zzaEe).zzcG(this.zzaDJ);
        }
        return this.zzaEe;
    }
}
