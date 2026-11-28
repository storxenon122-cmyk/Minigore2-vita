package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class LocationResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    private final List zzbka;
    static final List zzbjZ = Collections.emptyList();
    public static final Parcelable.Creator CREATOR = new zzn();

    LocationResult(List list) {
        this.zzbka = list;
    }

    public static LocationResult create(List list) {
        if (list == null) {
            list = zzbjZ;
        }
        return new LocationResult(list);
    }

    public static LocationResult extractResult(Intent intent) {
        if (hasResult(intent)) {
            return (LocationResult) intent.getExtras().getParcelable("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
        }
        return null;
    }

    public static boolean hasResult(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.zzbka.size() != this.zzbka.size()) {
            return false;
        }
        Iterator it = locationResult.zzbka.iterator();
        Iterator it2 = this.zzbka.iterator();
        while (it.hasNext()) {
            if (((Location) it2.next()).getTime() != ((Location) it.next()).getTime()) {
                return false;
            }
        }
        return true;
    }

    public Location getLastLocation() {
        int size = this.zzbka.size();
        if (size == 0) {
            return null;
        }
        return (Location) this.zzbka.get(size - 1);
    }

    @NonNull
    public List getLocations() {
        return this.zzbka;
    }

    public int hashCode() {
        int i = 17;
        Iterator it = this.zzbka.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2;
            }
            long time = ((Location) it.next()).getTime();
            i = ((int) (time ^ (time >>> 32))) + (i2 * 31);
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbka);
        return new StringBuilder(String.valueOf(strValueOf).length() + 27).append("LocationResult[locations: ").append(strValueOf).append("]").toString();
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzn.zza(this, parcel, i);
    }
}
