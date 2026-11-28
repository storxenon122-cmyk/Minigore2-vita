package com.google.android.gms.internal;

import android.location.Location;
import android.support.annotation.Nullable;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import java.util.Date;
import java.util.Set;

@zzme
public final class zzkg implements MediationAdRequest {
    private final int zzLB;
    private final Date zzcR;
    private final Set zzcT;
    private final boolean zzcU;
    private final Location zzcV;
    private final int zzzk;
    private final boolean zzzw;

    public zzkg(@Nullable Date date, int i, @Nullable Set set, @Nullable Location location, boolean z, int i2, boolean z2) {
        this.zzcR = date;
        this.zzzk = i;
        this.zzcT = set;
        this.zzcV = location;
        this.zzcU = z;
        this.zzLB = i2;
        this.zzzw = z2;
    }

    @Override
    public Date getBirthday() {
        return this.zzcR;
    }

    @Override
    public int getGender() {
        return this.zzzk;
    }

    @Override
    public Set getKeywords() {
        return this.zzcT;
    }

    @Override
    public Location getLocation() {
        return this.zzcV;
    }

    @Override
    public boolean isDesignedForFamilies() {
        return this.zzzw;
    }

    @Override
    public boolean isTesting() {
        return this.zzcU;
    }

    @Override
    public int taggedForChildDirectedTreatment() {
        return this.zzLB;
    }
}
