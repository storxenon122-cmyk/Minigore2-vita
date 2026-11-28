package com.google.ads.mediation.chartboost;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Keep;
import android.util.Log;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.Model.CBError;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdListener;

@Keep
public class ChartboostAdapter implements MediationRewardedVideoAdAdapter, MediationInterstitialAdapter {
    public static final String ADAPTER_VERSION_NAME = "6.6.3.0";
    private static final String KEY_AD_LOCATION = "adLocation";
    private static final String KEY_APP_ID = "appId";
    private static final String KEY_APP_SIGNATURE = "appSignature";
    protected static final String TAG = ChartboostAdapter.class.getSimpleName();
    private boolean mIsInitialized;
    private boolean mIsLoading;
    private MediationInterstitialListener mMediationInterstitialListener;
    private MediationRewardedVideoAdListener mMediationRewardedVideoAdListener;
    private ChartboostParams mChartboostParams = new ChartboostParams();
    private AbstractChartboostAdapterDelegate mChartboostInterstitialDelegate = new 1();
    private AbstractChartboostAdapterDelegate mChartboostRewardedVideoDelegate = new 2();

    static ChartboostParams access$000(ChartboostAdapter x0) {
        return x0.mChartboostParams;
    }

    static MediationInterstitialListener access$100(ChartboostAdapter x0) {
        return x0.mMediationInterstitialListener;
    }

    static boolean access$200(ChartboostAdapter x0) {
        return x0.mIsLoading;
    }

    static boolean access$202(ChartboostAdapter x0, boolean x1) {
        x0.mIsLoading = x1;
        return x1;
    }

    static int access$300(CBError.CBImpressionError x0) {
        return getAdRequestErrorType(x0);
    }

    static MediationRewardedVideoAdListener access$400(ChartboostAdapter x0) {
        return x0.mMediationRewardedVideoAdListener;
    }

    static boolean access$500(ChartboostAdapter x0) {
        return x0.mIsInitialized;
    }

    static boolean access$502(ChartboostAdapter x0, boolean x1) {
        x0.mIsInitialized = x1;
        return x1;
    }

    class 1 extends AbstractChartboostAdapterDelegate {
        1() {
        }

        @Override
        public ChartboostParams getChartboostParams() {
            return ChartboostAdapter.access$000(ChartboostAdapter.this);
        }

        @Override
        public void didCacheInterstitial(String location) {
            super.didCacheInterstitial(location);
            if (ChartboostAdapter.access$100(ChartboostAdapter.this) != null && ChartboostAdapter.access$200(ChartboostAdapter.this) && location.equals(ChartboostAdapter.access$000(ChartboostAdapter.this).getLocation())) {
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdLoaded(ChartboostAdapter.this);
                ChartboostAdapter.access$202(ChartboostAdapter.this, false);
            }
        }

        @Override
        public void didFailToLoadInterstitial(String location, CBError.CBImpressionError error) {
            super.didFailToLoadInterstitial(location, error);
            if (ChartboostAdapter.access$100(ChartboostAdapter.this) != null && ChartboostAdapter.access$200(ChartboostAdapter.this) && location.equals(ChartboostAdapter.access$000(ChartboostAdapter.this).getLocation())) {
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdFailedToLoad(ChartboostAdapter.this, ChartboostAdapter.access$300(error));
                ChartboostAdapter.access$202(ChartboostAdapter.this, false);
            }
        }

        @Override
        public void didDismissInterstitial(String location) {
            super.didDismissInterstitial(location);
            if (ChartboostAdapter.access$100(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdClosed(ChartboostAdapter.this);
            }
        }

        @Override
        public void didClickInterstitial(String location) {
            super.didClickInterstitial(location);
            if (ChartboostAdapter.access$100(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdClicked(ChartboostAdapter.this);
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdLeftApplication(ChartboostAdapter.this);
            }
        }

        @Override
        public void didDisplayInterstitial(String location) {
            super.didDisplayInterstitial(location);
            if (ChartboostAdapter.access$100(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$100(ChartboostAdapter.this).onAdOpened(ChartboostAdapter.this);
            }
        }
    }

    class 2 extends AbstractChartboostAdapterDelegate {
        2() {
        }

        @Override
        public ChartboostParams getChartboostParams() {
            return ChartboostAdapter.access$000(ChartboostAdapter.this);
        }

        @Override
        public void didInitialize() {
            super.didInitialize();
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null && !ChartboostAdapter.access$500(ChartboostAdapter.this)) {
                ChartboostAdapter.access$502(ChartboostAdapter.this, true);
                ChartboostAdapter.access$400(ChartboostAdapter.this).onInitializationSucceeded(ChartboostAdapter.this);
            }
        }

        @Override
        public void didCacheRewardedVideo(String location) {
            super.didCacheRewardedVideo(location);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null && ChartboostAdapter.access$200(ChartboostAdapter.this) && location.equals(ChartboostAdapter.access$000(ChartboostAdapter.this).getLocation())) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdLoaded(ChartboostAdapter.this);
                ChartboostAdapter.access$202(ChartboostAdapter.this, false);
            }
        }

        @Override
        public void didFailToLoadRewardedVideo(String location, CBError.CBImpressionError error) {
            super.didFailToLoadRewardedVideo(location, error);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null && ChartboostAdapter.access$200(ChartboostAdapter.this) && location.equals(ChartboostAdapter.access$000(ChartboostAdapter.this).getLocation())) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdFailedToLoad(ChartboostAdapter.this, ChartboostAdapter.access$300(error));
                ChartboostAdapter.access$202(ChartboostAdapter.this, false);
            }
        }

        @Override
        public void didDismissRewardedVideo(String location) {
            super.didDismissRewardedVideo(location);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdClosed(ChartboostAdapter.this);
            }
        }

        @Override
        public void didClickRewardedVideo(String location) {
            super.didClickRewardedVideo(location);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdClicked(ChartboostAdapter.this);
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdLeftApplication(ChartboostAdapter.this);
            }
        }

        @Override
        public void didCompleteRewardedVideo(String location, int reward) {
            super.didCompleteRewardedVideo(location, reward);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onRewarded(ChartboostAdapter.this, new ChartboostReward(reward));
            }
        }

        @Override
        public void didDisplayRewardedVideo(String location) {
            super.didDisplayRewardedVideo(location);
            if (ChartboostAdapter.access$400(ChartboostAdapter.this) != null) {
                ChartboostAdapter.access$400(ChartboostAdapter.this).onAdOpened(ChartboostAdapter.this);
                ChartboostAdapter.access$400(ChartboostAdapter.this).onVideoStarted(ChartboostAdapter.this);
            }
        }
    }

    private static int getAdRequestErrorType(CBError.CBImpressionError error) {
        switch (error) {
            case INTERNAL:
            case INVALID_RESPONSE:
            case NO_HOST_ACTIVITY:
            case USER_CANCELLATION:
            case WRONG_ORIENTATION:
            case ERROR_PLAYING_VIDEO:
            case ERROR_CREATING_VIEW:
            case SESSION_NOT_STARTED:
            case ERROR_DISPLAYING_VIEW:
            case ERROR_LOADING_WEB_VIEW:
            case INCOMPATIBLE_API_VERSION:
            case ASSET_PREFETCH_IN_PROGRESS:
            case IMPRESSION_ALREADY_VISIBLE:
            case ACTIVITY_MISSING_IN_MANIFEST:
                return 0;
            case NETWORK_FAILURE:
            case END_POINT_DISABLED:
            case INTERNET_UNAVAILABLE:
            case TOO_MANY_CONNECTIONS:
            case ASSETS_DOWNLOAD_FAILURE:
                return 2;
            case INVALID_LOCATION:
            case VIDEO_ID_MISSING:
            case FIRST_SESSION_INTERSTITIALS_DISABLED:
                return 1;
            default:
                return 3;
        }
    }

    private ChartboostParams createChartboostParams(Bundle serverParameters, Bundle networkExtras) {
        ChartboostParams params = new ChartboostParams();
        String appId = serverParameters.getString(KEY_APP_ID);
        String appSignature = serverParameters.getString(KEY_APP_SIGNATURE);
        if (appId != null && appSignature != null) {
            params.setAppId(appId.trim());
            params.setAppSignature(appSignature.trim());
        }
        String adLocation = serverParameters.getString(KEY_AD_LOCATION);
        if (!isValidParam(adLocation)) {
            Log.w(TAG, String.format("Chartboost ad location is empty, defaulting to %s. Please set the Ad Location parameter in your AdMob console.", "Default"));
            adLocation = "Default";
        }
        params.setLocation(adLocation.trim());
        if (networkExtras != null && networkExtras.containsKey("framework") && networkExtras.containsKey("framework_version")) {
            this.mChartboostParams.setFramework((Chartboost.CBFramework) networkExtras.getSerializable("framework"));
            this.mChartboostParams.setFrameworkVersion(networkExtras.getString("framework_version"));
        }
        return params;
    }

    private boolean isValidChartboostParams(ChartboostParams params) {
        String log;
        String appId = params.getAppId();
        String appSignature = params.getAppSignature();
        if (!isValidParam(appId) || !isValidParam(appSignature)) {
            if (isValidParam(appId)) {
                log = "App Signature";
            } else {
                log = !isValidParam(appSignature) ? "App ID and App Signature" : "App ID";
            }
            Log.w(TAG, log + " cannot be empty.");
            return false;
        }
        return true;
    }

    private static boolean isValidParam(String string) {
        return (string == null || string.trim().length() == 0) ? false : true;
    }

    @Override
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle serverParameters, MediationAdRequest mediationAdRequest, Bundle networkExtras) {
        this.mMediationInterstitialListener = mediationInterstitialListener;
        this.mChartboostParams = createChartboostParams(serverParameters, networkExtras);
        if (!isValidChartboostParams(this.mChartboostParams)) {
            if (this.mMediationInterstitialListener != null) {
                this.mMediationInterstitialListener.onAdFailedToLoad(this, 1);
            }
        } else if (!ChartboostSingleton.startChartboostInterstitial(context, this.mChartboostInterstitialDelegate)) {
            if (this.mMediationInterstitialListener != null) {
                this.mMediationInterstitialListener.onAdFailedToLoad(this, 1);
            }
        } else {
            this.mIsLoading = true;
            ChartboostSingleton.loadInterstitialAd(this.mChartboostInterstitialDelegate);
        }
    }

    @Override
    public void showInterstitial() {
        ChartboostSingleton.showInterstitialAd(this.mChartboostInterstitialDelegate);
    }

    @Override
    public void initialize(Context context, MediationAdRequest mediationAdRequest, String userId, MediationRewardedVideoAdListener mediationRewardedVideoAdListener, Bundle serverParameters, Bundle networkExtras) {
        this.mMediationRewardedVideoAdListener = mediationRewardedVideoAdListener;
        this.mChartboostParams = createChartboostParams(serverParameters, networkExtras);
        if (!isValidChartboostParams(this.mChartboostParams)) {
            if (this.mMediationRewardedVideoAdListener != null) {
                this.mMediationRewardedVideoAdListener.onInitializationFailed(this, 1);
            }
        } else if (!ChartboostSingleton.startChartboostRewardedVideo(context, this.mChartboostRewardedVideoDelegate) && this.mMediationRewardedVideoAdListener != null) {
            this.mMediationRewardedVideoAdListener.onInitializationFailed(this, 1);
        }
    }

    @Override
    public void loadAd(MediationAdRequest mediationAdRequest, Bundle serverParameters, Bundle networkExtras) {
        this.mChartboostParams = createChartboostParams(serverParameters, networkExtras);
        this.mIsLoading = true;
        ChartboostSingleton.loadRewardedVideoAd(this.mChartboostRewardedVideoDelegate);
    }

    @Override
    public void showVideo() {
        ChartboostSingleton.showRewardedVideoAd(this.mChartboostRewardedVideoDelegate);
    }

    @Override
    public boolean isInitialized() {
        return this.mIsInitialized;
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

    public static final class ChartboostExtrasBundleBuilder {
        private static final String KEY_FRAMEWORK = "framework";
        private static final String KEY_FRAMEWORK_VERSION = "framework_version";
        private Chartboost.CBFramework cbFramework;
        private String cbFrameworkVersion;

        public ChartboostExtrasBundleBuilder setFramework(Chartboost.CBFramework framework, String version) {
            this.cbFramework = framework;
            this.cbFrameworkVersion = version;
            return this;
        }

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_FRAMEWORK, this.cbFramework);
            bundle.putString(KEY_FRAMEWORK_VERSION, this.cbFrameworkVersion);
            return bundle;
        }
    }
}
