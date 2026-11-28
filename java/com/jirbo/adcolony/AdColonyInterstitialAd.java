package com.jirbo.adcolony;

import android.graphics.Bitmap;

public class AdColonyInterstitialAd extends AdColonyAd {
    AdColonyNativeAdListener D;
    boolean E;

    public AdColonyInterstitialAd() {
        a.D = false;
        a.e();
        this.k = "interstitial";
        this.l = "fullscreen";
        this.E = false;
        this.m = aa.b();
    }

    public AdColonyInterstitialAd(String zone_id) {
        this.k = "interstitial";
        this.l = "fullscreen";
        a.e();
        this.h = zone_id;
        this.E = false;
        this.m = aa.b();
    }

    @Override
    boolean b() {
        return false;
    }

    public AdColonyInterstitialAd withListener(AdColonyAdListener listener) {
        this.z = listener;
        return this;
    }

    @Override
    boolean a(boolean z) {
        if (this.h == null) {
            this.h = a.l.e();
            if (this.h == null) {
                return false;
            }
        }
        return a.l.a(this.h, z, z ? false : true);
    }

    @Override
    public boolean isReady() {
        if (this.h == null) {
            this.h = a.l.e();
            if (this.h == null) {
                return false;
            }
        }
        if (AdColony.isZoneNative(this.h)) {
            a.as = 12;
            return false;
        }
        return a.l.e(this.h);
    }

    public void show() {
        if (this.E) {
            l.d.b((Object) "Show attempt on out of date ad object. Please instantiate a new ad object for each ad attempt.");
            return;
        }
        a.as = 0;
        this.k = "interstitial";
        this.l = "fullscreen";
        if (!isReady()) {
            this.g = a.as;
            new 1(a.l);
            this.f = 2;
            if (this.z != null) {
                this.z.onAdColonyAdAttemptFinished(this);
            }
            this.z = null;
            this.E = true;
            return;
        }
        this.g = a.as;
        this.E = true;
        if (a.F) {
            new 2(a.l);
            a.F = false;
            c();
            a.Y = this;
            if (!a.l.b(this)) {
                if (this.z != null) {
                    this.z.onAdColonyAdAttemptFinished(this);
                }
                a.F = true;
                this.z = null;
                return;
            }
            if (this.z != null) {
                this.z.onAdColonyAdStarted(this);
            }
        }
        this.f = 4;
    }

    class 1 extends j {
        1(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            if (AdColonyInterstitialAd.this.h != null) {
                this.q.d.a(AdColonyInterstitialAd.this.h, AdColonyInterstitialAd.this);
            }
        }
    }

    class 2 extends j {
        2(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            this.q.d.a(AdColonyInterstitialAd.this.h, AdColonyInterstitialAd.this);
        }
    }

    @Override
    void a() {
        int i = 0;
        this.k = "interstitial";
        this.l = "fullscreen";
        if (this.z != null && !this.w) {
            this.z.onAdColonyAdAttemptFinished(this);
            this.z = null;
        } else if (this.D != null) {
            if (canceled()) {
                this.y.I = true;
            } else {
                this.y.I = false;
            }
            this.D.onAdColonyNativeAdFinished(true, this.y);
        }
        System.gc();
        if (!a.D && !AdColonyBrowser.B) {
            while (true) {
                int i2 = i;
                if (i2 >= a.at.size()) {
                    break;
                }
                ((Bitmap) a.at.get(i2)).recycle();
                i = i2 + 1;
            }
            a.at.clear();
        }
        this.w = true;
        a.Z = null;
        a.F = true;
    }
}
