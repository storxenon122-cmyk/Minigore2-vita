package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.reward.RewardedVideoAd;

@zzme
public class zzfh {
    private static zzfh zzAy;
    private static final Object zztX = new Object();
    private RewardedVideoAd zzAA;
    private zzey zzAz;

    class 1 implements Runnable {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public void run() {
            zzfh.this.getRewardedVideoAdInstance(this.zztf);
        }
    }

    private zzfh() {
    }

    public static zzfh zzfk() {
        zzfh zzfhVar;
        synchronized (zztX) {
            if (zzAy == null) {
                zzAy = new zzfh();
            }
            zzfhVar = zzAy;
        }
        return zzfhVar;
    }

    public RewardedVideoAd getRewardedVideoAdInstance(Context context) {
        RewardedVideoAd rewardedVideoAd;
        synchronized (zztX) {
            if (this.zzAA != null) {
                rewardedVideoAd = this.zzAA;
            } else {
                this.zzAA = new zzoc(context, zzel.zzeU().zza(context, new zzjz()));
                rewardedVideoAd = this.zzAA;
            }
        }
        return rewardedVideoAd;
    }

    public void openDebugMenu(Context context, String str) {
        com.google.android.gms.common.internal.zzac.zza(this.zzAz != null, "MobileAds.initialize() must be called prior to opening debug menu.");
        try {
            this.zzAz.zzb(com.google.android.gms.dynamic.zzd.zzA(context), str);
        } catch (RemoteException e) {
            zzqf.zzb("Unable to open debug menu.", e);
        }
    }

    public void setAppMuted(boolean z) {
        com.google.android.gms.common.internal.zzac.zza(this.zzAz != null, "MobileAds.initialize() must be called prior to setting the app volume.");
        try {
            this.zzAz.setAppMuted(z);
        } catch (RemoteException e) {
            zzqf.zzb("Unable to set app mute state.", e);
        }
    }

    public void setAppVolume(float f) {
        com.google.android.gms.common.internal.zzac.zzb(0.0f <= f && f <= 1.0f, "The app volume must be a value between 0 and 1 inclusive.");
        com.google.android.gms.common.internal.zzac.zza(this.zzAz != null, "MobileAds.initialize() must be called prior to setting the app volume.");
        try {
            this.zzAz.setAppVolume(f);
        } catch (RemoteException e) {
            zzqf.zzb("Unable to set app volume.", e);
        }
    }

    public void zza(Context context, String str, zzfi zzfiVar) {
        synchronized (zztX) {
            if (this.zzAz != null) {
                return;
            }
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null.");
            }
            try {
                this.zzAz = zzel.zzeU().zzl(context);
                this.zzAz.initialize();
                if (str != null) {
                    this.zzAz.zzc(str, com.google.android.gms.dynamic.zzd.zzA(new 1(context)));
                }
            } catch (RemoteException e) {
                zzqf.zzc("MobileAdsSettingManager initialization failed", e);
            }
        }
    }
}
