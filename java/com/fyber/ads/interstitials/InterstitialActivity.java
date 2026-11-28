package com.fyber.ads.interstitials;

import android.app.Activity;
import android.os.Bundle;
import com.fyber.mediation.MediationUserActivityListener;

public class InterstitialActivity extends Activity {
    public static final String AD_STATUS = "AD_STATUS";
    public static final String ERROR_MESSAGE = "ERROR_MESSAGE";
    private MediationUserActivityListener a;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        b.a.b().start(this);
    }

    public void setMarketPlaceInterstitialListener(MediationUserActivityListener mediationUserActivityListener) {
        if (this.a == null) {
            this.a = mediationUserActivityListener;
        }
    }

    @Override
    protected void onUserLeaveHint() {
        if (this.a != null) {
            this.a.notifyOnHomePressed();
        }
        super.onUserLeaveHint();
    }

    @Override
    public void onBackPressed() {
        if (this.a != null) {
            this.a.notifyOnBackPressed();
        }
        super.onBackPressed();
    }
}
