package com.moat.analytics.mobile.tjy;

import android.media.MediaPlayer;
import android.view.View;
import java.util.Map;

class am implements NativeVideoTracker {
    am() {
    }

    @Override
    public void changeTargetView(View view) {
    }

    @Override
    public void dispatchEvent(MoatAdEvent moatAdEvent) {
    }

    @Override
    public void dispatchEvent(Map map) {
    }

    @Override
    public void setDebug(boolean z) {
    }

    @Override
    public boolean trackVideoAd(Map map, MediaPlayer mediaPlayer, View view) {
        return false;
    }
}
