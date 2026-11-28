package com.google.android.gms.internal;

import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.internal.zznw;

@zzme
public class zznz extends zznw.zza {
    private final RewardedVideoAdListener zzcJ;

    public zznz(RewardedVideoAdListener rewardedVideoAdListener) {
        this.zzcJ = rewardedVideoAdListener;
    }

    @Override
    public void onRewardedVideoAdClosed() {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoAdClosed();
        }
    }

    @Override
    public void onRewardedVideoAdFailedToLoad(int i) {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoAdFailedToLoad(i);
        }
    }

    @Override
    public void onRewardedVideoAdLeftApplication() {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoAdLeftApplication();
        }
    }

    @Override
    public void onRewardedVideoAdLoaded() {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoAdLoaded();
        }
    }

    @Override
    public void onRewardedVideoAdOpened() {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoAdOpened();
        }
    }

    @Override
    public void onRewardedVideoStarted() {
        if (this.zzcJ != null) {
            this.zzcJ.onRewardedVideoStarted();
        }
    }

    @Override
    public void zza(zznt zzntVar) {
        if (this.zzcJ != null) {
            this.zzcJ.onRewarded(new zznx(zzntVar));
        }
    }
}
