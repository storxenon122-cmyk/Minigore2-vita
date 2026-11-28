package com.chartboost.sdk;

import com.chartboost.sdk.Model.CBError;

public abstract class ChartboostDelegate implements a {
    @Override
    public boolean shouldRequestInterstitial(String location) {
        return true;
    }

    @Override
    public boolean shouldDisplayInterstitial(String location) {
        return true;
    }

    @Override
    public void didCacheInterstitial(String location) {
    }

    @Override
    public void didFailToLoadInterstitial(String location, CBError.CBImpressionError error) {
    }

    @Override
    public void didDismissInterstitial(String location) {
    }

    @Override
    public void didCloseInterstitial(String location) {
    }

    @Override
    public void didClickInterstitial(String location) {
    }

    @Override
    public void didDisplayInterstitial(String location) {
    }

    @Override
    public boolean shouldRequestMoreApps(String location) {
        return true;
    }

    @Override
    public void didCacheMoreApps(String location) {
    }

    @Override
    public boolean shouldDisplayMoreApps(String location) {
        return true;
    }

    @Override
    public void didFailToLoadMoreApps(String location, CBError.CBImpressionError error) {
    }

    @Override
    public void didDismissMoreApps(String location) {
    }

    @Override
    public void didCloseMoreApps(String location) {
    }

    @Override
    public void didClickMoreApps(String location) {
    }

    @Override
    public void didDisplayMoreApps(String location) {
    }

    @Override
    public void didFailToRecordClick(String uri, CBError.CBClickError error) {
    }

    @Override
    public boolean shouldDisplayRewardedVideo(String location) {
        return true;
    }

    @Override
    public void didCacheRewardedVideo(String location) {
    }

    @Override
    public void didFailToLoadRewardedVideo(String location, CBError.CBImpressionError error) {
    }

    @Override
    public void didDismissRewardedVideo(String location) {
    }

    @Override
    public void didCloseRewardedVideo(String location) {
    }

    @Override
    public void didClickRewardedVideo(String location) {
    }

    @Override
    public void didCompleteRewardedVideo(String location, int reward) {
    }

    @Override
    public void didDisplayRewardedVideo(String location) {
    }

    @Override
    public void willDisplayVideo(String location) {
    }

    @Override
    public void didCacheInPlay(String location) {
    }

    @Override
    public void didFailToLoadInPlay(String location, CBError.CBImpressionError error) {
    }

    @Override
    public void didInitialize() {
    }
}
