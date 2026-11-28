package com.fyber.ads.videos;

import android.app.AlertDialog;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;

final class q extends WebChromeClient {
    final d a;

    q(d dVar) {
        this.a = dVar;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        FyberLogger.d("RewardedVideoClient", "js alert - " + str2);
        FyberLogger.d("RewardedVideoClient", "js alert - " + str2);
        if (!d.t(this.a)) {
            d.a(this.a, true);
            AlertDialog.Builder builder = new AlertDialog.Builder(d.q(this.a) == null ? d.j(this.a) : d.q(this.a));
            builder.setTitle(com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_FORFEIT_DIALOG_TITLE)).setMessage(str2).setPositiveButton("OK", new t(this)).setNegativeButton("Cancel", new s(this)).setOnCancelListener(new r(this));
            builder.show();
        }
        jsResult.cancel();
        return true;
    }
}
