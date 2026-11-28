package com.jirbo.adcolony;

public class AdColonyVideoAd extends AdColonyInterstitialAd {
    public AdColonyVideoAd() {
    }

    public AdColonyVideoAd(String zone_id) {
        super(zone_id);
    }

    @Override
    public AdColonyVideoAd withListener(AdColonyAdListener listener) {
        this.z = listener;
        return this;
    }
}
