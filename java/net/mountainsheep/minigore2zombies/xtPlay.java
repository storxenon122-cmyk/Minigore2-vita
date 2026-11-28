package net.mountainsheep.minigore2zombies;

import android.app.NativeActivity;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.fyber.mediation.FyberAdapter;
import com.fyber.mediation.FyberNetworkExtras;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.ads.reward.RewardedVideoAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.common.GoogleApiAvailability;
import com.jirbo.adcolony.AdColonyAdapter;
import com.jirbo.adcolony.AdColonyBundleBuilder;

public final class xtPlay extends NativeActivity implements RewardedVideoAdListener {
    private static final String LOGTAG = "GMS";
    private static final int PLAY_SERVICES_RESOLUTION_REQUEST = 9000;
    private static final String TAG = "xtPlay";
    private static NativeActivity activity = null;
    private static RewardedVideoAd ad = null;
    private static final String adMessage = "AD_MESSAGE";
    private static GoogleAnalytics analytics;
    private static final boolean enableAdDebugMessages = false;
    private static final boolean enableAdMobTestMode = false;
    private static boolean isAdAvailable = false;
    private static boolean isAdRewardPending = false;
    private static final String[] testDeviceIds;
    private static Tracker tracker;
    private static Handler uiThreadHandler;

    private static native void saveGame();

    static RewardedVideoAd access$000() {
        return ad;
    }

    static {
        System.loadLibrary("minigore2");
        testDeviceIds = new String[]{"98A7525F59F80C3850E2CF5C17818BEC", "8CBD4679CEE8DE91F8F3D177B88DB8BB", "C0AF2509897E268703C4876F547EAB65", "74568CFD7017BA84D4BD5A393D494952", "41C599334F36AA0FC88BF7D72F2CF409", "FED829E685486BDAF32E8EEBC18E47DC", "18C5FED6CD4F6F8738CD4C73928EF6E6", "C8F9348025290B18D910A36D66DFC2C3", "9AB165D212004A36880FEEF359FC8E59", "94B176208810AAC4888EC1FED30113BE", "D718D8E8CDA423D95B975B73E3ECFCC6", "753B353FDDE332CF53163457EDF8EEA7", "4F0BAEBDEDD70ABC6D798C9515315EF6", "45410FC623FA7A865F0FE58ED29C19EA", "17F815AB3056EEF1F8F853EA3D7E6834", "9E459E661A773B9D1C36FDE4ED875922"};
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tracker = GoogleAnalytics.getInstance(this).newTracker("UA-9799155-3");
        tracker.enableAutoActivityTracking(true);
        tracker.enableAdvertisingIdCollection(true);
        MobileAds.initialize(this, "ca-app-pub-3517696009646298~2138625965");
        ad = MobileAds.getRewardedVideoAdInstance(this);
        ad.setRewardedVideoAdListener(this);
        loadAd();
    }

    private boolean checkGooglePlayServices() {
        GoogleApiAvailability apiAvailability = GoogleApiAvailability.getInstance();
        int resultCode = apiAvailability.isGooglePlayServicesAvailable(this);
        if (resultCode != 0) {
            if (apiAvailability.isUserResolvableError(resultCode)) {
                apiAvailability.getErrorDialog(this, resultCode, PLAY_SERVICES_RESOLUTION_REQUEST).show();
            } else {
                Log.i(TAG, "This device is not supported.");
                finish();
            }
            return false;
        }
        return true;
    }

    private void loadAd() {
        if (!ad.isLoaded()) {
            isAdAvailable = false;
            AdColonyBundleBuilder.setZoneId("vzb1ad4ac561444fe7b8");
            Bundle fyberParams = new Bundle();
            fyberParams.putBoolean(FyberNetworkExtras.DEBUG_LOGGING.getKey(), false);
            fyberParams.putBoolean(FyberNetworkExtras.SHOW_TOAST_AFTER_REQUEST.getKey(), false);
            fyberParams.putBoolean(FyberNetworkExtras.SHOW_TOAST_AFTER_REWARD.getKey(), false);
            Bundle extras = new Bundle();
            extras.putBoolean("_noRefresh", true);
            AdRequest adRequest = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, extras).addNetworkExtrasBundle(AdColonyAdapter.class, AdColonyBundleBuilder.build()).addNetworkExtrasBundle(FyberAdapter.class, fyberParams).build();
            ad.loadAd("ca-app-pub-3517696009646298/9331515962", adRequest);
        }
    }

    @Override
    public void onRewardedVideoAdLeftApplication() {
    }

    @Override
    public void onRewardedVideoAdClosed() {
        loadAd();
    }

    @Override
    public void onRewardedVideoAdFailedToLoad(int errorCode) {
        String msg;
        if (errorCode == 0) {
            msg = "Ad loading failed: internal error (e.g. invalid response from the server)";
        } else {
            msg = errorCode == 1 ? "Ad loading failed: invalid request (e.g. the ad unit ID is invalid)" : errorCode == 2 ? "Ad loading failed: no network connection" : errorCode == 3 ? "Ad loading failed: no ads available in inventory" : "Ad loading failed: unknown error";
        }
        Log.v(TAG, msg);
        loadAd();
    }

    @Override
    public void onRewardedVideoAdLoaded() {
        Log.v(TAG, "Ad loading succeeeded.");
        isAdAvailable = true;
    }

    @Override
    public void onRewardedVideoAdOpened() {
    }

    @Override
    public void onRewarded(RewardItem reward) {
        isAdRewardPending = true;
        saveGame();
    }

    @Override
    public void onRewardedVideoStarted() {
    }

    private static void init(NativeActivity nativeActivity) {
        Log.v(TAG, "Init...");
        activity = nativeActivity;
        uiThreadHandler = activity.getWindow().getDecorView().getHandler();
    }

    private static void deinit() {
        Log.v(TAG, "Deinit...");
        tracker = null;
    }

    private static boolean isRewardedVideoAdAvailable() {
        return isAdAvailable;
    }

    static class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (xtPlay.access$000().isLoaded()) {
                xtPlay.access$000().show();
            }
        }
    }

    private static void displayRewardedVideoAd() {
        uiThreadHandler.post(new 1());
    }

    private static boolean fetchVideoAdRewardPending() {
        boolean isPending = isAdRewardPending;
        isAdRewardPending = false;
        return isPending;
    }
}
