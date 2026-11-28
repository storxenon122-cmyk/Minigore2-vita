package com.fyber.ads.videos;

import android.app.Activity;
import android.net.Uri;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.fyber.Fyber;
import com.fyber.ads.videos.u;
import com.fyber.user.User;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import com.fyber.utils.x;
import java.util.HashMap;

final class m extends x {
    final d a;

    m(d dVar, Activity activity) {
        super(activity);
        this.a = dVar;
    }

    @Override
    protected final void a(String str, Uri uri) {
        if (str.equals("requestOffers")) {
            d.a(this.a, Integer.parseInt(uri.getQueryParameter("n")));
            return;
        }
        if (str.equals("start")) {
            d.c(this.a, uri.getQueryParameter("status"));
            return;
        }
        if (str.equals("validate")) {
            String queryParameter = uri.getQueryParameter("tpn");
            FyberLogger.d("RewardedVideoClient", "RewardedVideo client asks to validate a third party network: " + queryParameter);
            HashMap map = new HashMap(1);
            map.put("id", uri.getQueryParameter("id"));
            com.fyber.mediation.d.a.a(d.j(this.a), queryParameter, map, new n(this));
            return;
        }
        if (str.equals("play")) {
            String queryParameter2 = uri.getQueryParameter("tpn");
            if (queryParameter2.equals("local")) {
                o oVar = new o(this);
                if (d.q(this.a) != null) {
                    d.a(this.a, new com.fyber.ads.videos.a.p().a(d.q(this.a)).a(oVar).a(uri.getQueryParameter("id")).b(uri.getQueryParameter("clickThroughUrl")).c(uri.getQueryParameter("alertMessage")).d(uri.getQueryParameter("showAlert")).a(this.a).a());
                    d.r(this.a).a();
                    d.r(this.a).b();
                    d.q(this.a).addContentView(d.r(this.a), new FrameLayout.LayoutParams(-1, -1));
                    return;
                }
                return;
            }
            HashMap map2 = new HashMap(1);
            map2.put("id", uri.getQueryParameter("id"));
            FyberLogger.d("RewardedVideoClient", "RewardedVideo client asks to play an offer from a third party network:" + queryParameter2);
            com.fyber.mediation.d.a.a(d.q(this.a), queryParameter2, map2, new p(this));
            return;
        }
        if (str.equals("jud")) {
            String strMapToString = User.mapToString();
            if (StringUtils.nullOrEmpty(strMapToString)) {
                strMapToString = "";
            }
            String str2 = String.format("javascript:Sponsorpay.MBE.SDKInterface.trigger('jud', '%s')", strMapToString);
            FyberLogger.i("RewardedVideoClient", "JUD tracking event will be called:" + str2);
            d.b(this.a, str2);
        }
    }

    @Override
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        FyberLogger.d("RewardedVideoClient", "onReceivedError url - " + str2 + " - " + str);
        if (str2.startsWith("market://")) {
            FyberLogger.d("RewardedVideoClient", "discarding error - market:// url");
            return;
        }
        if (d.s(this.a) == v.b) {
            d.a(this.a, u.a.e);
            d.n(this.a);
        } else if (d.r(this.a) != null) {
            d.r(this.a).onError(null, -1, -1);
        } else {
            d.a(this.a, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_DEFAULT));
        }
        super.onReceivedError(webView, i, str, str2);
    }

    @Override
    protected final void b() {
        d.c(this.a, "USER_ENGAGED");
        d.a(this.a, u.a.d);
    }

    @Override
    protected final void c() {
        d.a(this.a, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.ERROR_PLAY_STORE_UNAVAILABLE));
    }

    @Override
    protected final Activity a() {
        return d.q(this.a);
    }

    @Override
    protected final void a(int i, String str) {
        RewardedVideoActivity rewardedVideoActivityQ = d.q(this.a);
        if (rewardedVideoActivityQ != null) {
            rewardedVideoActivityQ.setResult(i);
            a(str);
        }
    }
}
