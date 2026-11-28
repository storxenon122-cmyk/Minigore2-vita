package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.PlayStorePurchaseListener;
import com.google.android.gms.internal.zzli;

@zzme
public final class zzln extends zzli.zza {
    private final PlayStorePurchaseListener zzAr;

    public zzln(PlayStorePurchaseListener playStorePurchaseListener) {
        this.zzAr = playStorePurchaseListener;
    }

    @Override
    public boolean isValidPurchase(String str) {
        return this.zzAr.isValidPurchase(str);
    }

    @Override
    public void zza(zzlh zzlhVar) {
        this.zzAr.onInAppPurchaseFinished(new zzll(zzlhVar));
    }
}
