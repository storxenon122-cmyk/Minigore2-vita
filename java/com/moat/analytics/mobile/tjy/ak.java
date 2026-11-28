package com.moat.analytics.mobile.tjy;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

public class ak extends MoatFactory {
    @Override
    public Object createCustomTracker(ac acVar) {
        return null;
    }

    @Override
    public NativeDisplayTracker createNativeDisplayTracker(View view, String str) {
        return new al();
    }

    @Override
    public NativeVideoTracker createNativeVideoTracker(String str) {
        return new am();
    }

    @Override
    public WebAdTracker createWebAdTracker(ViewGroup viewGroup) {
        return new ao();
    }

    @Override
    public WebAdTracker createWebAdTracker(WebView webView) {
        return new ao();
    }

    @Override
    public WebAdTracker createWebDisplayTracker(ViewGroup viewGroup) {
        return new ao();
    }

    @Override
    public WebAdTracker createWebDisplayTracker(WebView webView) {
        return new ao();
    }
}
