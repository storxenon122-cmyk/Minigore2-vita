package com.fyber.ads.interstitials.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.fyber.Fyber;
import com.fyber.ads.AdFormat;
import com.fyber.ads.interstitials.InterstitialActivity;
import com.fyber.ads.interstitials.mediation.InterstitialMediationAdapter;
import com.fyber.mediation.MediationUserActivityListener;
import com.fyber.requesters.OfferWallRequester;
import com.fyber.requesters.RequestCallback;
import com.fyber.requesters.RequestError;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;

public final class a extends InterstitialMediationAdapter<com.fyber.mediation.a.a> implements View.OnClickListener, MediationUserActivityListener, RequestCallback {
    private Handler a;
    private WebView b;
    private WebViewClient c;
    private FrameLayout d;
    private Activity e;
    private String f;
    private String g;
    private String h;
    private com.fyber.c.a.a i;

    static WebView a(a aVar) {
        return aVar.b;
    }

    static WebView a(a aVar, WebView webView) {
        aVar.b = webView;
        return webView;
    }

    static void a(a aVar, String str) {
        aVar.interstitialError(str);
    }

    static String c(a aVar) {
        return aVar.h;
    }

    static void d(a aVar) {
        aVar.interstitialClicked();
    }

    static Activity e(a aVar) {
        return aVar.e;
    }

    public a(com.fyber.mediation.a.a aVar) {
        super(aVar);
        this.a = new Handler(Looper.getMainLooper(), new b(this));
    }

    @Override
    protected final void checkForAds(Context context) {
        a();
        this.h = (String) getContextData().get("html");
        boolean zNotNullNorEmpty = StringUtils.notNullNorEmpty(this.h);
        this.f = (String) getContextData().get("orientation");
        this.g = (String) getContextData().get("rotation");
        if (zNotNullNorEmpty) {
            if (this.b == null) {
                Message messageObtain = Message.obtain(this.a);
                messageObtain.what = 0;
                messageObtain.obj = context;
                messageObtain.sendToTarget();
            }
            setAdAvailable();
            return;
        }
        setAdNotAvailable();
    }

    private void a() {
        ViewGroup viewGroup;
        if (this.d != null && (viewGroup = (ViewGroup) this.d.getParent()) != null) {
            viewGroup.removeAllViews();
        }
        this.h = null;
    }

    @Override
    public final boolean notifyOnBackPressed() {
        b();
        return false;
    }

    @Override
    public final void notifyOnHomePressed() {
        b();
    }

    @Override
    public final void onClick(View view) {
        b();
    }

    private void b() {
        interstitialClosed();
        a();
    }

    private void a(int i) {
        this.e.setRequestedOrientation(i);
    }

    @Override
    public final void onAdAvailable(Intent intent) {
        this.e.startActivity(intent);
    }

    @Override
    public final void onAdNotAvailable(AdFormat adFormat) {
    }

    @Override
    public final void onRequestError(RequestError requestError) {
    }

    @Override
    protected final void show(Activity activity) {
        Message messageObtain = Message.obtain(this.a);
        messageObtain.what = 1;
        messageObtain.sendToTarget();
        this.e = activity;
        int i = Integer.parseInt(this.g);
        boolean zD = Fyber.getConfigs().a().d();
        if (this.f.equalsIgnoreCase("portrait")) {
            if (zD) {
                if (i == 1) {
                    a(9);
                } else {
                    a(1);
                }
            } else if (i == 2) {
                a(9);
            } else {
                a(1);
            }
        } else if (this.f.equalsIgnoreCase("landscape")) {
            if (zD) {
                if (i == 2) {
                    a(8);
                } else {
                    a(0);
                }
            } else if (i == 3) {
                a(8);
            } else {
                a(0);
            }
        }
        if (this.e instanceof InterstitialActivity) {
            ((InterstitialActivity) this.e).setMarketPlaceInterstitialListener(this);
        }
        activity.setContentView(this.d, new FrameLayout.LayoutParams(-1, -1));
        interstitialShown();
    }

    static void a(a aVar, Context context) {
        aVar.d = new FrameLayout(context);
        aVar.i = new com.fyber.c.a.a(context);
        int iA = aVar.i.a();
        aVar.i.setLayoutParams(new FrameLayout.LayoutParams(iA, iA, 53));
        aVar.b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        aVar.d.addView(aVar.b);
        aVar.d.addView(aVar.i);
        aVar.i.setOnClickListener(aVar);
    }

    static WebViewClient b(a aVar) {
        if (aVar.c == null) {
            aVar.c = new c(aVar);
        }
        return aVar.c;
    }

    static void a(a aVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("placementId");
        FyberLogger.d("ExchangeInterstitial", "Placement ID - " + queryParameter);
        ((OfferWallRequester) OfferWallRequester.create(aVar).closeOnRedirect(true).withPlacementId(queryParameter)).request(aVar.e);
    }
}
