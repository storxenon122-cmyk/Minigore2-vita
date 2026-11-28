package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import org.json.JSONObject;

@SuppressLint({"ViewConstructor"})
public class w extends s {
    View.OnClickListener a;
    private final WebView b;

    public w(z zVar, Context context) {
        super(context);
        this.a = null;
        this.b = new WebView(context);
        addView(this.b, new LinearLayout.LayoutParams(-1, -1));
        this.b.setBackgroundColor(0);
        this.b.setWebViewClient(new 1());
    }

    class 1 extends WebViewClient {
        1() {
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url == null) {
                return false;
            }
            if (url.contains("chartboost") && url.contains("click") && w.this.a != null) {
                w.this.a.onClick(w.this);
            }
            return true;
        }
    }

    @Override
    public void setOnClickListener(View.OnClickListener clickListener) {
        super.setOnClickListener(clickListener);
        this.a = clickListener;
    }

    @Override
    public void a(JSONObject jSONObject, int i) {
        String strOptString = jSONObject.optString("html");
        if (!strOptString.isEmpty()) {
            try {
                this.b.loadDataWithBaseURL("file:///android_res/", strOptString, "text/html", "UTF-8", null);
            } catch (Exception e) {
                CBLogging.b("AppCellWebView", "Exception raised loading data into webview", e);
                com.chartboost.sdk.Tracking.a.a(getClass(), "prepareWithCellMeta", e);
            }
        }
    }

    @Override
    public int a() {
        return CBUtility.a(100, getContext());
    }
}
