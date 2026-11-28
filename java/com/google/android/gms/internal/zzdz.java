package com.google.android.gms.internal;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.internal.zzep;

@zzme
public final class zzdz extends zzep.zza {
    private final AdListener zzyS;

    public zzdz(AdListener adListener) {
        this.zzyS = adListener;
    }

    @Override
    public void onAdClosed() {
        this.zzyS.onAdClosed();
    }

    @Override
    public void onAdFailedToLoad(int i) {
        this.zzyS.onAdFailedToLoad(i);
    }

    @Override
    public void onAdLeftApplication() {
        this.zzyS.onAdLeftApplication();
    }

    @Override
    public void onAdLoaded() {
        this.zzyS.onAdLoaded();
    }

    @Override
    public void onAdOpened() {
        this.zzyS.onAdOpened();
    }
}
