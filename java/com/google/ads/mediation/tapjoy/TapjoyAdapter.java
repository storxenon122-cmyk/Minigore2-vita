package com.google.ads.mediation.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdListener;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.Tapjoy;
import java.util.Hashtable;

public class TapjoyAdapter implements MediationInterstitialAdapter, MediationRewardedVideoAdAdapter, TJPlacementVideoListener {
    private static final String MEDIATION_AGENT = "admob";
    private static final String PLACEMENT_NAME_SERVER_PARAMETER_KEY = "placementName";
    private static final String SDK_KEY_SERVER_PARAMETER_KEY = "sdkKey";
    private static final String TAG = TapjoyAdapter.class.getSimpleName();
    private static final String TAPJOY_INTERNAL_ADAPTER_VERSION = "1.0.0";
    private TJPlacement interstitialPlacement;
    private boolean isInitialized;
    private MediationInterstitialListener mediationInterstitialListener;
    private MediationRewardedVideoAdListener mediationRewardedVideoAdListener;
    private TJPlacement videoPlacement;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private String sdkKey = null;
    private String videoPlacementName = null;
    private String interstitialPlacementName = null;
    private boolean videoPlacementIsRequesting = false;
    private boolean interstitialPlacementIsRequesting = false;

    public enum RequestType {
        INTERSTITIAL,
        VIDEO
    }

    static MediationRewardedVideoAdListener access$000(TapjoyAdapter x0) {
        return x0.mediationRewardedVideoAdListener;
    }

    static String access$100() {
        return TAG;
    }

    static void access$200(TapjoyAdapter x0) {
        x0.createInterstitialPlacementAndRequestContent();
    }

    static MediationInterstitialListener access$300(TapjoyAdapter x0) {
        return x0.mediationInterstitialListener;
    }

    static TJPlacement access$400(TapjoyAdapter x0) {
        return x0.videoPlacement;
    }

    static boolean access$502(TapjoyAdapter x0, boolean x1) {
        x0.videoPlacementIsRequesting = x1;
        return x1;
    }

    static Handler access$600(TapjoyAdapter x0) {
        return x0.mainHandler;
    }

    static void access$700(TapjoyAdapter x0) {
        x0.requestVideoPlacementContent();
    }

    static TJPlacement access$800(TapjoyAdapter x0) {
        return x0.interstitialPlacement;
    }

    static boolean access$902(TapjoyAdapter x0, boolean x1) {
        x0.interstitialPlacementIsRequesting = x1;
        return x1;
    }

    @Override
    public void initialize(Context context, MediationAdRequest mediationAdRequest, String unused, MediationRewardedVideoAdListener mediationRewardedVideoAdListener, Bundle serverParameters, Bundle networkExtras) {
        this.mediationRewardedVideoAdListener = mediationRewardedVideoAdListener;
        if (mediationRewardedVideoAdListener == null) {
            Log.i(TAG, "Did not receive MediationRewardedVideoAdListener from AdMob");
            return;
        }
        if (!checkParams(context, serverParameters, RequestType.VIDEO)) {
            this.mediationRewardedVideoAdListener.onInitializationFailed(this, 1);
            return;
        }
        if (!Tapjoy.isConnected()) {
            Hashtable<String, Object> connectFlags = new Hashtable<>();
            if (networkExtras != null && networkExtras.containsKey("enable_debug")) {
                connectFlags.put("TJC_OPTION_ENABLE_LOGGING", Boolean.valueOf(networkExtras.getBoolean("enable_debug", false)));
            }
            Log.i(TAG, "Connecting to Tapjoy for Tapjoy-AdMob adapter");
            Tapjoy.connect(context, this.sdkKey, connectFlags, new 1());
            return;
        }
        mediationRewardedVideoAdListener.onInitializationSucceeded(this);
    }

    class 1 implements TJConnectListener {
        1() {
        }

        @Override
        public void onConnectSuccess() {
            TapjoyAdapter.access$000(TapjoyAdapter.this).onInitializationSucceeded(TapjoyAdapter.this);
        }

        @Override
        public void onConnectFailure() {
            Log.d(TapjoyAdapter.access$100(), "Tapjoy failed to connect");
            TapjoyAdapter.access$000(TapjoyAdapter.this).onInitializationFailed(TapjoyAdapter.this, 1);
        }
    }

    @Override
    public void requestInterstitialAd(Context context, MediationInterstitialListener listener, Bundle serverParameters, MediationAdRequest mediationAdRequest, Bundle networkExtras) {
        this.mediationInterstitialListener = listener;
        if (!checkParams(context, serverParameters, RequestType.INTERSTITIAL)) {
            this.mediationInterstitialListener.onAdFailedToLoad(this, 1);
            return;
        }
        if (!Tapjoy.isConnected()) {
            Hashtable<String, Object> connectFlags = new Hashtable<>();
            if (networkExtras != null && networkExtras.containsKey("enable_debug")) {
                connectFlags.put("TJC_OPTION_ENABLE_LOGGING", Boolean.valueOf(networkExtras.getBoolean("enable_debug", false)));
            }
            Log.i(TAG, "Connecting to Tapjoy for Tapjoy-AdMob adapter");
            Tapjoy.connect(context, this.sdkKey, connectFlags, new 2());
            return;
        }
        if (this.interstitialPlacement != null && this.interstitialPlacement.isContentAvailable()) {
            this.mediationInterstitialListener.onAdLoaded(this);
        } else {
            createInterstitialPlacementAndRequestContent();
        }
    }

    class 2 implements TJConnectListener {
        2() {
        }

        @Override
        public void onConnectSuccess() {
            TapjoyAdapter.access$200(TapjoyAdapter.this);
        }

        @Override
        public void onConnectFailure() {
            Log.d(TapjoyAdapter.access$100(), "Tapjoy failed to connect");
            TapjoyAdapter.access$300(TapjoyAdapter.this).onAdFailedToLoad(TapjoyAdapter.this, 0);
        }
    }

    private boolean checkParams(Context context, Bundle serverParameters, RequestType type) {
        String placementName = null;
        if (serverParameters != null) {
            this.sdkKey = serverParameters.getString(SDK_KEY_SERVER_PARAMETER_KEY);
            placementName = serverParameters.getString(PLACEMENT_NAME_SERVER_PARAMETER_KEY);
        }
        if (this.sdkKey == null || placementName == null) {
            Log.i(TAG, "Did not receive valid server parameters from AdMob");
            return false;
        }
        if (type.equals(RequestType.VIDEO)) {
            this.videoPlacementName = placementName;
        } else {
            this.interstitialPlacementName = placementName;
        }
        if (context != null && (context instanceof Activity)) {
            Tapjoy.setActivity((Activity) context);
            return true;
        }
        Log.d(TAG, "Tapjoy requires an Activity context to initialize");
        return false;
    }

    @Override
    public void loadAd(MediationAdRequest mediationAdRequest, Bundle serverParameters, Bundle networkExtras) {
        Log.i(TAG, "Loading ad for Tapjoy-AdMob adapter");
        String loadAdPlacementName = "";
        if (this.videoPlacementName == null || this.videoPlacementName.equals("")) {
            Log.i(TAG, "No placement name given for Tapjoy-AdMob adapter");
            this.mediationRewardedVideoAdListener.onAdFailedToLoad(this, 0);
            return;
        }
        if (serverParameters != null && serverParameters.containsKey(PLACEMENT_NAME_SERVER_PARAMETER_KEY)) {
            loadAdPlacementName = serverParameters.getString(PLACEMENT_NAME_SERVER_PARAMETER_KEY);
        }
        if (!loadAdPlacementName.equals("") && !this.videoPlacementName.equals(loadAdPlacementName)) {
            this.videoPlacementName = loadAdPlacementName;
            createVideoPlacementAndRequestContent();
        } else if (this.videoPlacement != null && this.videoPlacement.isContentReady()) {
            this.mediationRewardedVideoAdListener.onAdLoaded(this);
        } else if (!this.videoPlacementIsRequesting) {
            createVideoPlacementAndRequestContent();
        }
    }

    @Override
    public boolean isInitialized() {
        return this.isInitialized;
    }

    private void createVideoPlacementAndRequestContent() {
        this.isInitialized = true;
        Log.i(TAG, "Creating video placement for AdMob adapter");
        this.videoPlacement = Tapjoy.getPlacement(this.videoPlacementName, new 3());
        this.videoPlacement.setMediationName(MEDIATION_AGENT);
        this.videoPlacement.setAdapterVersion(TAPJOY_INTERNAL_ADAPTER_VERSION);
        this.videoPlacement.setVideoListener(this);
        requestVideoPlacementContent();
    }

    class 3 implements TJPlacementListener {
        3() {
        }

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (!TapjoyAdapter.access$400(TapjoyAdapter.this).isContentAvailable()) {
                    TapjoyAdapter.access$502(TapjoyAdapter.this, false);
                    TapjoyAdapter.access$000(TapjoyAdapter.this).onAdFailedToLoad(TapjoyAdapter.this, 3);
                }
            }
        }

        @Override
        public void onRequestSuccess(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 1());
        }

        class 2 implements Runnable {
            2() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$502(TapjoyAdapter.this, false);
                TapjoyAdapter.access$000(TapjoyAdapter.this).onAdFailedToLoad(TapjoyAdapter.this, 0);
            }
        }

        @Override
        public void onRequestFailure(TJPlacement tjPlacement, TJError tjError) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 2());
        }

        class 3 implements Runnable {
            3() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$502(TapjoyAdapter.this, false);
                TapjoyAdapter.access$000(TapjoyAdapter.this).onAdLoaded(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentReady(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 3());
        }

        class 4 implements Runnable {
            4() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$000(TapjoyAdapter.this).onAdOpened(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentShow(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 4());
        }

        class 5 implements Runnable {
            5() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$000(TapjoyAdapter.this).onAdClosed(TapjoyAdapter.this);
                TapjoyAdapter.access$700(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentDismiss(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 5());
        }

        @Override
        public void onPurchaseRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s) {
        }

        @Override
        public void onRewardRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s, int i) {
        }
    }

    private void createInterstitialPlacementAndRequestContent() {
        Log.i(TAG, "Creating interstitial placement for AdMob adapter");
        this.interstitialPlacement = Tapjoy.getPlacement(this.interstitialPlacementName, new 4());
        this.interstitialPlacement.setMediationName(MEDIATION_AGENT);
        this.interstitialPlacement.setAdapterVersion(TAPJOY_INTERNAL_ADAPTER_VERSION);
        requestInterstitialPlacementContent();
    }

    class 4 implements TJPlacementListener {
        4() {
        }

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (!TapjoyAdapter.access$800(TapjoyAdapter.this).isContentAvailable()) {
                    TapjoyAdapter.access$902(TapjoyAdapter.this, false);
                    TapjoyAdapter.access$300(TapjoyAdapter.this).onAdFailedToLoad(TapjoyAdapter.this, 3);
                }
            }
        }

        @Override
        public void onRequestSuccess(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 1());
        }

        class 2 implements Runnable {
            2() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$902(TapjoyAdapter.this, false);
                TapjoyAdapter.access$300(TapjoyAdapter.this).onAdFailedToLoad(TapjoyAdapter.this, 0);
            }
        }

        @Override
        public void onRequestFailure(TJPlacement tjPlacement, TJError tjError) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 2());
        }

        class 3 implements Runnable {
            3() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$902(TapjoyAdapter.this, false);
                TapjoyAdapter.access$300(TapjoyAdapter.this).onAdLoaded(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentReady(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 3());
        }

        class 4 implements Runnable {
            4() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$300(TapjoyAdapter.this).onAdOpened(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentShow(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 4());
        }

        class 5 implements Runnable {
            5() {
            }

            @Override
            public void run() {
                TapjoyAdapter.access$300(TapjoyAdapter.this).onAdClosed(TapjoyAdapter.this);
            }
        }

        @Override
        public void onContentDismiss(TJPlacement tjPlacement) {
            TapjoyAdapter.access$600(TapjoyAdapter.this).post(new 5());
        }

        @Override
        public void onPurchaseRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s) {
        }

        @Override
        public void onRewardRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s, int i) {
        }
    }

    private void requestVideoPlacementContent() {
        if (!this.videoPlacementIsRequesting) {
            this.videoPlacementIsRequesting = true;
            this.videoPlacement.requestContent();
        }
    }

    private void requestInterstitialPlacementContent() {
        if (!this.interstitialPlacementIsRequesting) {
            this.interstitialPlacementIsRequesting = true;
            this.interstitialPlacement.requestContent();
        }
    }

    @Override
    public void showVideo() {
        Log.i(TAG, "Show video content for Tapjoy-AdMob adapter");
        if (this.videoPlacement != null && this.videoPlacement.isContentAvailable()) {
            this.videoPlacement.showContent();
        }
    }

    @Override
    public void showInterstitial() {
        Log.i(TAG, "Show interstitial content for Tapjoy-AdMob adapter");
        if (this.interstitialPlacement != null && this.interstitialPlacement.isContentAvailable()) {
            this.interstitialPlacement.showContent();
        }
    }

    @Override
    public void onVideoStart(TJPlacement tjPlacement) {
        this.mediationRewardedVideoAdListener.onVideoStarted(this);
    }

    @Override
    public void onVideoError(TJPlacement tjPlacement, String s) {
        this.mediationRewardedVideoAdListener.onAdFailedToLoad(this, 0);
    }

    @Override
    public void onVideoComplete(TJPlacement tjPlacement) {
        this.mediationRewardedVideoAdListener.onRewarded(this, new TapjoyReward());
    }

    @Override
    public void onDestroy() {
    }

    @Override
    public void onPause() {
    }

    @Override
    public void onResume() {
    }

    public static final class TapjoyExtrasBundleBuilder {
        private static final String DEBUG = "enable_debug";
        private boolean debugEnabled = false;

        public TapjoyExtrasBundleBuilder setDebug(boolean debug) {
            this.debugEnabled = debug;
            return this;
        }

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putBoolean(DEBUG, this.debugEnabled);
            return bundle;
        }
    }

    public class TapjoyReward implements RewardItem {
        public TapjoyReward() {
        }

        @Override
        public String getType() {
            return "";
        }

        @Override
        public int getAmount() {
            return 0;
        }
    }
}
