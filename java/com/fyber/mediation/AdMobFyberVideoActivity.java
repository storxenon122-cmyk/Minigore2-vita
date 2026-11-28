package com.fyber.mediation;

import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.fyber.ads.videos.RewardedVideoActivity;
import com.fyber.mediation.model.FyberAdapterModel;

public class AdMobFyberVideoActivity extends RewardedVideoActivity {
    private static final String TAG = AdMobFyberVideoActivity.class.getSimpleName();

    static String access$000() {
        return TAG;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(new FrameLayout(this));
        FyberAdapter fyberAdapter = FyberAdapterModel.getInstance().getFyberAdapter();
        if (fyberAdapter != null) {
            fyberAdapter.mMediationAdListener.onAdOpened(fyberAdapter);
            fyberAdapter.mMediationAdListener.onVideoStarted(fyberAdapter);
        } else {
            Log.w(TAG, "FyberAdapter instance is null!");
        }
    }

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            FyberAdapter fyberAdapter = FyberAdapterModel.getInstance().getFyberAdapter();
            if (fyberAdapter != null) {
                fyberAdapter.mMediationAdListener.onAdClosed(fyberAdapter);
            } else {
                Log.w(AdMobFyberVideoActivity.access$000(), "FyberAdapter instance is null!");
            }
        }
    }

    @Override
    protected void setResultAndClose(String status) {
        super.setResultAndClose(status);
        runOnUiThread(new 1());
    }
}
