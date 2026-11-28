package com.fyber.ads.videos;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.Window;
import com.fyber.ads.videos.u;
import com.fyber.mediation.MediationUserActivityListener;
import com.fyber.utils.FyberLogger;

public class RewardedVideoActivity extends Activity implements u {
    public static final String ENGAGEMENT_STATUS = "ENGAGEMENT_STATUS";
    public static final String REQUEST_STATUS_PARAMETER_ABORTED_VALUE = "CLOSE_ABORTED";
    public static final String REQUEST_STATUS_PARAMETER_ERROR = "ERROR";
    public static final String REQUEST_STATUS_PARAMETER_FINISHED_VALUE = "CLOSE_FINISHED";
    private MediationUserActivityListener d;
    private boolean a = false;
    private boolean b = false;
    private boolean c = false;
    private boolean e = false;
    private IntentFilter f = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    private BroadcastReceiver g = new a(this);

    static void a(RewardedVideoActivity rewardedVideoActivity) {
        rewardedVideoActivity.a();
    }

    static boolean a(RewardedVideoActivity rewardedVideoActivity, boolean z) {
        rewardedVideoActivity.c = z;
        return z;
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.requestFeature(1);
        window.setFlags(1024, 1024);
        window.addFlags(128);
        registerReceiver(this.g, this.f);
        if (d.a.c()) {
            if (bundle != null) {
                this.a = bundle.getBoolean("PENDING_CLOSE");
                this.b = bundle.getBoolean("ENGAGEMENT_ALREADY_CLOSE");
                this.c = bundle.getBoolean("PLAY_THROUGH_MEDIATION");
                a();
                return;
            }
            d.a.a(new b(this));
            return;
        }
        FyberLogger.d("RewardedVideoActivity", "Currently it is not possible to show offers. Make sure you have requested offers.");
        setResultAndClose(REQUEST_STATUS_PARAMETER_ERROR);
    }

    private void a() {
        if (!this.c) {
            setRequestedOrientation(6);
        }
        d.a.a(this);
        d.a.a(this, this.c);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (this.a) {
            d.a.a();
        } else if (!this.c) {
            d.a.a(this);
            d.a.f();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (!this.a && !this.c && !this.b) {
            d.a.d();
            d.a.a();
            d.a.a((u) null);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("PENDING_CLOSE", this.a);
        bundle.putBoolean("ENGAGEMENT_ALREADY_CLOSE", this.b);
        bundle.putBoolean("PLAY_THROUGH_MEDIATION", this.c);
    }

    @Override
    protected void onDestroy() {
        unregisterReceiver(this.g);
        this.d = null;
        super.onDestroy();
    }

    protected void closeActivity() {
        this.b = true;
        d.a.a((u) null);
        finish();
    }

    @Override
    public void didReceiveOffers(boolean z) {
    }

    @Override
    public void didChangeStatus(u.a aVar) {
        switch (c.a[aVar.ordinal()]) {
            case 1:
                setResultAndClose(REQUEST_STATUS_PARAMETER_FINISHED_VALUE);
                break;
            case 2:
                setResultAndClose(REQUEST_STATUS_PARAMETER_ABORTED_VALUE);
                break;
            case 3:
                setResultAndClose(REQUEST_STATUS_PARAMETER_ERROR);
                break;
            case 4:
                this.a = true;
                break;
            case 5:
                this.e = true;
                break;
        }
    }

    protected void setResultAndClose(String str) {
        Intent intent = new Intent();
        intent.putExtra(ENGAGEMENT_STATUS, str);
        setResult(-1, intent);
        closeActivity();
    }

    public void setRewardedVideoListener(MediationUserActivityListener mediationUserActivityListener) {
        if (this.d == null) {
            this.d = mediationUserActivityListener;
        }
    }

    @Override
    protected void onUserLeaveHint() {
        if (this.d != null) {
            this.d.notifyOnHomePressed();
        }
        this.e = true;
        super.onUserLeaveHint();
    }

    @Override
    public void onBackPressed() {
        if (this.e) {
            if (this.d == null || !this.d.notifyOnBackPressed()) {
                if (!this.c) {
                    d.a.a();
                } else {
                    super.onBackPressed();
                }
            }
        }
    }
}
