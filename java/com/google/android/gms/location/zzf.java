package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class zzf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzg();
    public static final Comparator zzbjv = new 1();

    @Nullable
    private final String mTag;
    private final List zzbjw;
    private final List zzbjx;

    final class 1 implements Comparator<zzd> {
        1() {
        }

        @Override
        public int compare(zzd zzdVar, zzd zzdVar2) {
            int iZzBW = zzdVar.zzBW();
            int iZzBW2 = zzdVar2.zzBW();
            if (iZzBW != iZzBW2) {
                return iZzBW < iZzBW2 ? -1 : 1;
            }
            int iZzIc = zzdVar.zzIc();
            int iZzIc2 = zzdVar2.zzIc();
            if (iZzIc == iZzIc2) {
                return 0;
            }
            return iZzIc >= iZzIc2 ? 1 : -1;
        }
    }

    public zzf(List list, @Nullable String str, @Nullable List list2) {
        zzac.zzb(list, "transitions can't be null");
        zzac.zzb(list.size() > 0, "transitions can't be empty.");
        zzD(list);
        this.zzbjw = Collections.unmodifiableList(list);
        this.mTag = str;
        this.zzbjx = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
    }

    private static void zzD(List list) {
        TreeSet treeSet = new TreeSet(zzbjv);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzd zzdVar = (zzd) it.next();
            zzac.zzb(treeSet.add(zzdVar), String.format("Found duplicated transition: %s.", zzdVar));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return zzaa.equal(this.zzbjw, zzfVar.zzbjw) && zzaa.equal(this.mTag, zzfVar.mTag) && zzaa.equal(this.zzbjx, zzfVar.zzbjx);
    }

    @Nullable
    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return (((this.mTag != null ? this.mTag.hashCode() : 0) + (this.zzbjw.hashCode() * 31)) * 31) + (this.zzbjx != null ? this.zzbjx.hashCode() : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbjw);
        String str = this.mTag;
        String strValueOf2 = String.valueOf(this.zzbjx);
        return new StringBuilder(String.valueOf(strValueOf).length() + 61 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append("ActivityTransitionRequest [mTransitions=").append(strValueOf).append(", mTag='").append(str).append("'").append(", mClients=").append(strValueOf2).append("]").toString();
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public List zzId() {
        return this.zzbjw;
    }

    public List zzIe() {
        return this.zzbjx;
    }
}
