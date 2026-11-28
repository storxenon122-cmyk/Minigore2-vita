package com.google.android.gms.ads;

import android.content.Context;
import android.support.annotation.RequiresPermission;
import android.util.AttributeSet;
import com.google.android.gms.ads.purchase.InAppPurchaseListener;
import com.google.android.gms.ads.purchase.PlayStorePurchaseListener;
import com.google.android.gms.internal.zzme;

@zzme
public final class NativeExpressAdView extends BaseAdView {
    public NativeExpressAdView(Context context) {
        super(context, 1);
    }

    public NativeExpressAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1);
    }

    public NativeExpressAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 1);
    }

    @Override
    public void destroy() {
        super.destroy();
    }

    @Override
    public AdListener getAdListener() {
        return super.getAdListener();
    }

    @Override
    public AdSize getAdSize() {
        return super.getAdSize();
    }

    @Override
    public String getAdUnitId() {
        return super.getAdUnitId();
    }

    @Override
    public InAppPurchaseListener getInAppPurchaseListener() {
        return super.getInAppPurchaseListener();
    }

    @Override
    public String getMediationAdapterClassName() {
        return super.getMediationAdapterClassName();
    }

    public VideoController getVideoController() {
        return this.zzrF.getVideoController();
    }

    public VideoOptions getVideoOptions() {
        return this.zzrF.getVideoOptions();
    }

    @Override
    public boolean isLoading() {
        return super.isLoading();
    }

    @Override
    @RequiresPermission("android.permission.INTERNET")
    public void loadAd(AdRequest adRequest) {
        super.loadAd(adRequest);
    }

    @Override
    public void pause() {
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
    }

    @Override
    public void setAdListener(AdListener adListener) {
        super.setAdListener(adListener);
    }

    @Override
    public void setAdSize(AdSize adSize) {
        super.setAdSize(adSize);
    }

    @Override
    public void setAdUnitId(String str) {
        super.setAdUnitId(str);
    }

    @Override
    public void setInAppPurchaseListener(InAppPurchaseListener inAppPurchaseListener) {
        super.setInAppPurchaseListener(inAppPurchaseListener);
    }

    @Override
    public void setPlayStorePurchaseParams(PlayStorePurchaseListener playStorePurchaseListener, String str) {
        super.setPlayStorePurchaseParams(playStorePurchaseListener, str);
    }

    public void setVideoOptions(VideoOptions videoOptions) {
        this.zzrF.setVideoOptions(videoOptions);
    }
}
