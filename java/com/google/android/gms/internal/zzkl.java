package com.google.android.gms.internal;

import android.location.Location;
import android.support.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import java.util.Date;
import java.util.List;
import java.util.Set;

@zzme
public final class zzkl implements NativeMediationAdRequest {
    private final int zzLB;
    private final Date zzcR;
    private final Set zzcT;
    private final boolean zzcU;
    private final Location zzcV;
    private final zzhc zztp;
    private final List zztq;
    private final int zzzk;
    private final boolean zzzw;

    public zzkl(@Nullable Date date, int i, @Nullable Set set, @Nullable Location location, boolean z, int i2, zzhc zzhcVar, List list, boolean z2) {
        this.zzcR = date;
        this.zzzk = i;
        this.zzcT = set;
        this.zzcV = location;
        this.zzcU = z;
        this.zzLB = i2;
        this.zztp = zzhcVar;
        this.zztq = list;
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
    public NativeAdOptions getNativeAdOptions() {
        if (this.zztp == null) {
            return null;
        }
        NativeAdOptions.Builder requestMultipleImages = new NativeAdOptions.Builder().setReturnUrlsForImageAssets(this.zztp.zzHa).setImageOrientation(this.zztp.zzHb).setRequestMultipleImages(this.zztp.zzHc);
        if (this.zztp.versionCode >= 2) {
            requestMultipleImages.setAdChoicesPlacement(this.zztp.zzHd);
        }
        if (this.zztp.versionCode >= 3 && this.zztp.zzHe != null) {
            requestMultipleImages.setVideoOptions(new VideoOptions.Builder().setStartMuted(this.zztp.zzHe.zzAU).build());
        }
        return requestMultipleImages.build();
    }

    @Override
    public boolean isAppInstallAdRequested() {
        return this.zztq != null && this.zztq.contains("2");
    }

    @Override
    public boolean isContentAdRequested() {
        return this.zztq != null && this.zztq.contains("1");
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
