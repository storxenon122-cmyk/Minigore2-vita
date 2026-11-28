package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

public class zzato extends com.google.android.gms.common.internal.safeparcel.zza implements Iterable<String> {
    public static final Parcelable.Creator CREATOR = new zzatp();
    private final Bundle zzbrD;

    class 1 implements Iterator<String> {
        Iterator zzbrE;

        1() {
            this.zzbrE = zzato.zza(zzato.this).keySet().iterator();
        }

        @Override
        public boolean hasNext() {
            return this.zzbrE.hasNext();
        }

        @Override
        public String next() {
            return (String) this.zzbrE.next();
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove not supported");
        }
    }

    zzato(Bundle bundle) {
        this.zzbrD = bundle;
    }

    static Bundle zza(zzato zzatoVar) {
        return zzatoVar.zzbrD;
    }

    Object get(String str) {
        return this.zzbrD.get(str);
    }

    @Override
    public Iterator<String> iterator() {
        return new 1();
    }

    public int size() {
        return this.zzbrD.size();
    }

    public String toString() {
        return this.zzbrD.toString();
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzatp.zza(this, parcel, i);
    }

    public Bundle zzLW() {
        return new Bundle(this.zzbrD);
    }
}
