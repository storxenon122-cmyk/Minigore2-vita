package com.google.ads.mediation.chartboost;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class ChartboostSingleton {
    private static ChartboostSingletonDelegate chartboostSingletonDelegate;
    private static WeakReference mAdShowingAdapterDelegate;
    private static boolean mIsChartboostInitialized;
    private static Set mInterstitialDelegatesSet = Collections.synchronizedSet(new HashSet());
    private static Set mRewardedVideoDelegatesSet = Collections.synchronizedSet(new HashSet());

    static Set access$100() {
        return mInterstitialDelegatesSet;
    }

    static WeakReference access$200() {
        return mAdShowingAdapterDelegate;
    }

    static boolean access$302(boolean x0) {
        mIsChartboostInitialized = x0;
        return x0;
    }

    static Set access$400() {
        return mRewardedVideoDelegatesSet;
    }

    private static ChartboostSingletonDelegate getInstance() {
        if (chartboostSingletonDelegate == null) {
            chartboostSingletonDelegate = new ChartboostSingletonDelegate(null);
        }
        return chartboostSingletonDelegate;
    }

    private static void addInterstitialDelegate(AbstractChartboostAdapterDelegate delegate) {
        removeNullAndDuplicateReferences(mInterstitialDelegatesSet, delegate);
        mInterstitialDelegatesSet.add(new WeakReference(delegate));
    }

    private static void addRewardedVideoDelegate(AbstractChartboostAdapterDelegate delegate) {
        removeNullAndDuplicateReferences(mRewardedVideoDelegatesSet, delegate);
        mRewardedVideoDelegatesSet.add(new WeakReference(delegate));
    }

    private static void removeNullAndDuplicateReferences(Set set, AbstractChartboostAdapterDelegate currentDelegate) {
        Iterator<WeakReference<AbstractChartboostAdapterDelegate>> iterator = set.iterator();
        while (iterator.hasNext()) {
            AbstractChartboostAdapterDelegate delegate = iterator.next().get();
            if (delegate == null) {
                iterator.remove();
            } else if (currentDelegate.equals(delegate)) {
                iterator.remove();
            }
        }
    }

    public static boolean startChartboostInterstitial(Context context, AbstractChartboostAdapterDelegate adapterDelegate) {
        addInterstitialDelegate(adapterDelegate);
        if (!isValidContext(context)) {
            return false;
        }
        startChartboost((Activity) context, adapterDelegate.getChartboostParams());
        return true;
    }

    public static boolean startChartboostRewardedVideo(Context context, AbstractChartboostAdapterDelegate adapterDelegate) {
        addRewardedVideoDelegate(adapterDelegate);
        if (!isValidContext(context)) {
            return false;
        }
        ChartboostParams params = adapterDelegate.getChartboostParams();
        startChartboost((Activity) context, params);
        Chartboost.cacheRewardedVideo(params.getLocation());
        return true;
    }

    private static boolean isValidContext(Context context) {
        if (context == null) {
            Log.w(ChartboostAdapter.TAG, "Context cannot be null");
            return false;
        }
        if (!(context instanceof Activity)) {
            Log.w(ChartboostAdapter.TAG, "Context is not an Activity. Chartboost requires an Activity context to load ads.");
            return false;
        }
        return true;
    }

    private static void startChartboost(Activity activity, ChartboostParams params) {
        if (params.getFramework() != null && !TextUtils.isEmpty(params.getFrameworkVersion())) {
            Chartboost.setFramework(params.getFramework(), params.getFrameworkVersion());
        }
        if (!mIsChartboostInitialized) {
            Chartboost.startWithAppId(activity, params.getAppId(), params.getAppSignature());
            Chartboost.setMediation(Chartboost.CBMediation.CBMediationAdMob, "6.6.3.0");
            Chartboost.setLoggingLevel(CBLogging.Level.INTEGRATION);
            Chartboost.setDelegate(getInstance());
            Chartboost.setAutoCacheAds(true);
            Chartboost.onCreate(activity);
            Chartboost.onStart(activity);
            Chartboost.onResume(activity);
            return;
        }
        getInstance().didInitialize();
    }

    protected static void loadInterstitialAd(AbstractChartboostAdapterDelegate delegate) {
        String location = delegate.getChartboostParams().getLocation();
        if (Chartboost.hasInterstitial(location)) {
            delegate.didCacheInterstitial(location);
        } else {
            Chartboost.cacheInterstitial(location);
        }
    }

    protected static void showInterstitialAd(AbstractChartboostAdapterDelegate delegate) {
        mAdShowingAdapterDelegate = new WeakReference(delegate);
        Chartboost.showInterstitial(delegate.getChartboostParams().getLocation());
    }

    protected static void loadRewardedVideoAd(AbstractChartboostAdapterDelegate delegate) {
        String location = delegate.getChartboostParams().getLocation();
        if (Chartboost.hasRewardedVideo(location)) {
            delegate.didCacheRewardedVideo(location);
        } else {
            Chartboost.cacheRewardedVideo(location);
        }
    }

    protected static void showRewardedVideoAd(AbstractChartboostAdapterDelegate delegate) {
        mAdShowingAdapterDelegate = new WeakReference(delegate);
        Chartboost.showRewardedVideo(delegate.getChartboostParams().getLocation());
    }

    private static final class ChartboostSingletonDelegate extends ChartboostDelegate {
        private ChartboostSingletonDelegate() {
        }

        ChartboostSingletonDelegate(1 x0) {
            this();
        }

        @Override
        public void didCacheInterstitial(String location) {
            super.didCacheInterstitial(location);
            Iterator<WeakReference<AbstractChartboostAdapterDelegate>> iterator = ChartboostSingleton.access$100().iterator();
            while (iterator.hasNext()) {
                AbstractChartboostAdapterDelegate delegate = iterator.next().get();
                if (delegate != null && location.equals(delegate.getChartboostParams().getLocation())) {
                    delegate.didCacheInterstitial(location);
                    iterator.remove();
                }
            }
        }

        @Override
        public void didFailToLoadInterstitial(String location, CBError.CBImpressionError error) {
            super.didFailToLoadInterstitial(location, error);
            Iterator<WeakReference<AbstractChartboostAdapterDelegate>> iterator = ChartboostSingleton.access$100().iterator();
            while (iterator.hasNext()) {
                AbstractChartboostAdapterDelegate delegate = iterator.next().get();
                if (delegate != null && location.equals(delegate.getChartboostParams().getLocation())) {
                    delegate.didFailToLoadInterstitial(location, error);
                    iterator.remove();
                }
            }
        }

        @Override
        public void didDisplayInterstitial(String location) {
            AbstractChartboostAdapterDelegate adapter;
            super.didDisplayInterstitial(location);
            if (ChartboostSingleton.access$200() != null && (adapter = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                adapter.didDisplayInterstitial(location);
            }
        }

        @Override
        public void didDismissInterstitial(String location) {
            AbstractChartboostAdapterDelegate delegate;
            super.didDismissInterstitial(location);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didDismissInterstitial(location);
            }
        }

        @Override
        public void didClickInterstitial(String location) {
            AbstractChartboostAdapterDelegate delegate;
            super.didClickInterstitial(location);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didClickInterstitial(location);
            }
        }

        @Override
        public void didInitialize() {
            super.didInitialize();
            ChartboostSingleton.access$302(true);
            for (WeakReference<AbstractChartboostAdapterDelegate> weakReference : ChartboostSingleton.access$400()) {
                AbstractChartboostAdapterDelegate delegate = weakReference.get();
                if (delegate != null) {
                    delegate.didInitialize();
                }
            }
        }

        @Override
        public void didCacheRewardedVideo(String location) {
            super.didCacheRewardedVideo(location);
            for (WeakReference<AbstractChartboostAdapterDelegate> weakReference : ChartboostSingleton.access$400()) {
                AbstractChartboostAdapterDelegate delegate = weakReference.get();
                if (delegate != null && location.equals(delegate.getChartboostParams().getLocation())) {
                    delegate.didCacheRewardedVideo(location);
                }
            }
        }

        @Override
        public void didFailToLoadRewardedVideo(String location, CBError.CBImpressionError error) {
            super.didFailToLoadRewardedVideo(location, error);
            for (WeakReference<AbstractChartboostAdapterDelegate> weakReference : ChartboostSingleton.access$400()) {
                AbstractChartboostAdapterDelegate delegate = weakReference.get();
                if (delegate != null && location.equals(delegate.getChartboostParams().getLocation())) {
                    delegate.didFailToLoadRewardedVideo(location, error);
                }
            }
        }

        @Override
        public void didClickRewardedVideo(String location) {
            AbstractChartboostAdapterDelegate delegate;
            super.didClickRewardedVideo(location);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didClickRewardedVideo(location);
            }
        }

        @Override
        public void didDisplayRewardedVideo(String location) {
            AbstractChartboostAdapterDelegate delegate;
            super.didDisplayRewardedVideo(location);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didDisplayRewardedVideo(location);
            }
        }

        @Override
        public void didCompleteRewardedVideo(String location, int reward) {
            AbstractChartboostAdapterDelegate delegate;
            super.didCompleteRewardedVideo(location, reward);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didCompleteRewardedVideo(location, reward);
            }
        }

        @Override
        public void didDismissRewardedVideo(String location) {
            AbstractChartboostAdapterDelegate delegate;
            super.didDismissRewardedVideo(location);
            if (ChartboostSingleton.access$200() != null && (delegate = (AbstractChartboostAdapterDelegate) ChartboostSingleton.access$200().get()) != null) {
                delegate.didDismissRewardedVideo(location);
            }
        }
    }
}
