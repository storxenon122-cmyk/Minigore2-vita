package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.cg;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.d;
import com.tapjoy.internal.ee;
import com.tapjoy.internal.el;
import com.tapjoy.internal.ev;
import com.tapjoy.internal.ez;
import com.tapjoy.internal.ff;
import com.tapjoy.internal.fi;
import com.tapjoy.internal.fs;
import com.tapjoy.internal.fw;
import com.tapjoy.internal.fz;
import com.tapjoy.internal.gg;
import com.tapjoy.internal.gh;
import com.tapjoy.internal.gi;
import com.tapjoy.internal.hj;
import com.tapjoy.internal.y;
import com.tapjoy.mediation.TJCustomPlacement;
import com.tapjoy.mediation.TJCustomPlacementListener;
import com.tapjoy.mediation.TJMediatedPlacementData;
import com.tapjoy.mediation.TJMediationSettings;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TJCorePlacement implements TJCustomPlacementListener {
    static final String a = TJCorePlacement.class.getSimpleName();
    TJPlacementData c;
    String d;
    long e;
    TJAdUnit g;
    public boolean initiatedBySdk;
    TJCustomPlacement m;
    String n;
    String o;
    String p;
    String q;
    private Map s;
    private TJMediatedPlacementData w;
    private Handler x;
    private Runnable y;
    private Map r = new HashMap();
    final ev f = new ev();
    boolean h = false;
    private boolean t = false;
    private hj u = null;
    gg i = null;
    private volatile boolean v = false;
    volatile boolean j = false;
    volatile boolean k = false;
    volatile boolean l = false;
    private TJAdUnit.TJAdUnitWebViewListener z = new 1();
    private TJAdUnit.TJAdUnitVideoListener A = new 4();
    Context b = d.c();

    static long a(TJCorePlacement tJCorePlacement, long j) {
        tJCorePlacement.e = j;
        return j;
    }

    static hj a(TJCorePlacement tJCorePlacement, hj hjVar) {
        tJCorePlacement.u = hjVar;
        return hjVar;
    }

    static TJMediatedPlacementData a(TJCorePlacement tJCorePlacement, TJMediatedPlacementData tJMediatedPlacementData) {
        tJCorePlacement.w = tJMediatedPlacementData;
        return tJMediatedPlacementData;
    }

    static void a(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.d();
    }

    static void a(TJCorePlacement tJCorePlacement, TJPlacement tJPlacement) {
        tJCorePlacement.a(tJPlacement);
    }

    static void a(TJCorePlacement tJCorePlacement, TapjoyErrorMessage.ErrorType errorType, TJError tJError) {
        tJCorePlacement.a(errorType, tJError);
    }

    static boolean a(TJCorePlacement tJCorePlacement, boolean z) {
        tJCorePlacement.t = z;
        return z;
    }

    static boolean b(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.h;
    }

    static boolean b(TJCorePlacement tJCorePlacement, String str) {
        return tJCorePlacement.b(str);
    }

    static boolean c(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.h = false;
        return false;
    }

    static boolean d(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.t;
    }

    static void e(TJCorePlacement tJCorePlacement) throws TapjoyException {
        tJCorePlacement.i();
    }

    static String g() {
        return a;
    }

    static Map g(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.s;
    }

    static Context h(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.b;
    }

    static TJPlacementData i(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.c;
    }

    static void k(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.j();
    }

    static boolean l(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.v = false;
        return false;
    }

    static gg m(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.i;
    }

    final class 1 implements TJAdUnit.TJAdUnitWebViewListener {
        1() {
        }

        @Override
        public final void onContentReady() {
            TJCorePlacement.a(TJCorePlacement.this);
        }

        @Override
        public final void onClosed() {
            if (TJCorePlacement.b(TJCorePlacement.this)) {
                TJPlacementManager.decrementPlacementCacheCount();
                TJCorePlacement.c(TJCorePlacement.this);
            }
            if (TJCorePlacement.d(TJCorePlacement.this)) {
                TJPlacementManager.decrementPlacementPreRenderCount();
                TJCorePlacement.a(TJCorePlacement.this, false);
            }
        }
    }

    final class 4 implements TJAdUnit.TJAdUnitVideoListener {
        4() {
        }

        @Override
        public final void onVideoStart() {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoStart(tJPlacementA);
            }
        }

        @Override
        public final void onVideoCompleted() {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoComplete(tJPlacementA);
            }
        }

        @Override
        public final void onVideoError(String errorMessage) {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoError(tJPlacementA, errorMessage);
            }
        }
    }

    TJCorePlacement(String placementName, String placementKey) {
        if (this.b == null) {
            TapjoyLog.d(a, "getVisibleActivity() is NULL. Activity can be explicitly set via `Tapjoy.setActivity(Activity)`");
        }
        this.c = new TJPlacementData(placementKey, getPlacementContentUrl());
        this.c.setPlacementName(placementName);
        this.d = UUID.randomUUID().toString();
        this.g = new TJAdUnit();
        this.g.setWebViewListener(this.z);
        this.g.setVideoListener(this.A);
        this.y = new 5();
    }

    final class 5 implements Runnable {
        5() {
        }

        @Override
        public final void run() {
            try {
                TapjoyLog.i(TJCorePlacement.g(), "Custom placement adapter request timed out");
                TJCorePlacement.e(TJCorePlacement.this);
            } catch (TapjoyException e) {
                TJCorePlacement.a(TJCorePlacement.this, TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(500, e.getMessage() + " for placement " + TJCorePlacement.f(TJCorePlacement.this)));
            }
        }
    }

    final synchronized void a() {
        String url = this.c.getUrl();
        if (ct.c(url)) {
            url = getPlacementContentUrl();
            if (ct.c(url)) {
                ff.b("TJPlacement.requestContent").a("TJPlacement is missing APP_ID").c();
                a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "TJPlacement is missing APP_ID"));
            } else {
                this.c.updateUrl(url);
                TapjoyLog.d(a, "sendContentRequest -- URL: " + url + " name: " + this.c.getPlacementName());
                a(url, (Map) null, true);
            }
        } else {
            TapjoyLog.d(a, "sendContentRequest -- URL: " + url + " name: " + this.c.getPlacementName());
            a(url, (Map) null, true);
        }
    }

    final synchronized void a(String str, Map map, boolean z) {
        el elVar;
        fi fiVarD;
        String strA = null;
        synchronized (this) {
            if (this.v) {
                TapjoyLog.i(a, "Placement " + this.c.getPlacementName() + " is already requesting content");
                ff.b("TJPlacement.requestContent").b("already doing").c();
            } else {
                this.c.resetPlacementRequestData();
                ev evVar = this.f;
                evVar.a = null;
                evVar.c = null;
                this.g.resetContentLoadState();
                this.v = false;
                this.j = false;
                this.k = false;
                this.l = false;
                this.v = true;
                TJPlacement tJPlacementA = a("REQUEST");
                this.s = TapjoyConnectCore.getGenericURLParams();
                this.s.putAll(TapjoyConnectCore.getTimeStampAndVerifierParams());
                TapjoyUtil.safePut(this.s, "event_name", this.c.getPlacementName(), true);
                TapjoyUtil.safePut(this.s, "event_preload", "true", true);
                TapjoyUtil.safePut(this.s, "debug", Boolean.toString(fw.a), true);
                fz fzVarA = fz.a();
                Map map2 = this.s;
                if (fzVarA.b != null) {
                    gi giVar = fzVarA.b;
                    giVar.b();
                    strA = giVar.b.a();
                }
                TapjoyUtil.safePut(map2, "action_id_exclusion", strA, true);
                TapjoyUtil.safePut(this.s, "system_placement", String.valueOf(this.initiatedBySdk), true);
                TapjoyUtil.safePut(this.s, "push_id", tJPlacementA.pushId, true);
                TapjoyUtil.safePut(this.s, "mediation_source", this.n, true);
                TapjoyUtil.safePut(this.s, "adapter_version", this.o, true);
                if (map != null) {
                    this.s.putAll(map);
                }
                if (z) {
                    elVar = new el(ez.b().c("placement_request_content_retry_timeout"));
                    fiVarD = ez.b().d("placement_request_content_retry_backoff");
                } else {
                    elVar = el.a;
                    fiVarD = fi.a;
                }
                new 6(ff.d("TJPlacement.requestContent"), elVar, str, tJPlacementA, fiVarD).start();
            }
        }
    }

    final class 6 extends Thread {
        final ff.a a;
        final el b;
        final String c;
        final TJPlacement d;
        final fi e;

        6(ff.a aVar, el elVar, String str, TJPlacement tJPlacement, fi fiVar) {
            this.a = aVar;
            this.b = elVar;
            this.c = str;
            this.d = tJPlacement;
            this.e = fiVar;
        }

        @Override
        public final void run() {
            ff.a("TJPlacement.requestContent", this.a);
            int i = 0;
            while (!a()) {
                i++;
                TJCorePlacement.g(TJCorePlacement.this).put("retry", Integer.toString(i));
                if (i == 1) {
                    this.a.a("retry_timeout", Long.valueOf(this.b.b));
                }
                this.a.a("retry_count", i);
            }
        }

        private boolean a() {
            TapjoyLog.i(TJCorePlacement.g(), "Sending content request for placement " + TJCorePlacement.f(TJCorePlacement.this));
            TJCorePlacement tJCorePlacement = TJCorePlacement.this;
            fz fzVarA = fz.a();
            String strF = TJCorePlacement.f(TJCorePlacement.this);
            Context contextH = TJCorePlacement.h(TJCorePlacement.this);
            gh ghVar = fzVarA.a;
            ee eeVarA = ghVar.a.a(false);
            TJCorePlacement.a(tJCorePlacement, new hj(ghVar.a, eeVarA.d, eeVarA.e, eeVarA.f, strF, contextH));
            TapjoyHttpURLResponse responseFromURL = new TapjoyURLConnection().getResponseFromURL(this.c, (Map) null, (Map) null, TJCorePlacement.g(TJCorePlacement.this));
            TJCorePlacement.i(TJCorePlacement.this).setHttpStatusCode(responseFromURL.statusCode);
            TJCorePlacement.i(TJCorePlacement.this).setHttpResponse(responseFromURL.response);
            if (!responseFromURL.getHeaderFieldAsString("x-tapjoy-prerender").equals("0")) {
                TJCorePlacement.i(TJCorePlacement.this).setPrerenderingRequested(true);
            }
            String headerFieldAsString = responseFromURL.getHeaderFieldAsString("X-Tapjoy-Debug");
            if (headerFieldAsString != null) {
                TapjoyLog.v(TJCorePlacement.g(), "Tapjoy-Server-Debug: " + headerFieldAsString);
            }
            if (responseFromURL.expires > 0) {
                long jB = responseFromURL.expires - (responseFromURL.date > 0 ? responseFromURL.date : y.b());
                if (jB > 0) {
                    TJCorePlacement.a(TJCorePlacement.this, jB + SystemClock.elapsedRealtime());
                }
            } else {
                TJCorePlacement.a(TJCorePlacement.this, 0L);
            }
            if (!ct.c(responseFromURL.getHeaderFieldAsString("X-Tapjoy-Mediation-Content"))) {
                try {
                    TJCorePlacement.a(TJCorePlacement.this, new TJMediatedPlacementData(TJCorePlacement.i(TJCorePlacement.this).getHttpResponse()));
                    TJCorePlacement.j(TJCorePlacement.this);
                } catch (TapjoyException e) {
                    String str = e.getMessage() + " for placement " + TJCorePlacement.f(TJCorePlacement.this);
                    ff.b("TJPlacement.requestContent").a("mediation error").c();
                    TJCorePlacement.this.a(this.d, TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(TJCorePlacement.i(TJCorePlacement.this).getHttpStatusCode(), str));
                }
            } else if (responseFromURL != null && this.d.getListener() != null) {
                switch (responseFromURL.statusCode) {
                    case 0:
                        if (this.b.a(this.e.e)) {
                            ff.b("TJPlacement.requestContent").a("network error").a("retry_timeout", Long.valueOf(this.b.b)).c();
                            TJCorePlacement.this.a(this.d, TapjoyErrorMessage.ErrorType.NETWORK_ERROR, new TJError(responseFromURL.statusCode, responseFromURL.response));
                        } else {
                            fi fiVar = this.e;
                            long j = fiVar.e;
                            long j2 = (long) (fiVar.e * fiVar.d);
                            if (j2 < fiVar.b) {
                                j2 = fiVar.b;
                            } else if (j2 > fiVar.c) {
                                j2 = fiVar.c;
                            }
                            fiVar.e = j2;
                            if (j > 0) {
                                synchronized (fiVar) {
                                    try {
                                        fiVar.wait(j);
                                        break;
                                    } catch (InterruptedException e2) {
                                    }
                                    break;
                                }
                            }
                            return false;
                        }
                        break;
                    case 200:
                        String headerFieldAsString2 = responseFromURL.getHeaderFieldAsString("Content-Type");
                        if (!ct.c(headerFieldAsString2) && headerFieldAsString2.contains("json")) {
                            if (responseFromURL.getHeaderFieldAsString("X-Tapjoy-Disable-Preload").equals("1")) {
                                try {
                                    TJCorePlacement.a(TJCorePlacement.this, responseFromURL.response);
                                    ff.b("TJPlacement.requestContent").a("content_type", "ad").c();
                                    TJCorePlacement.k(TJCorePlacement.this);
                                    TJCorePlacement.a(TJCorePlacement.this);
                                } catch (TapjoyException e3) {
                                    String str2 = e3.getMessage() + " for placement " + TJCorePlacement.f(TJCorePlacement.this);
                                    ff.b("TJPlacement.requestContent").a("server error").c();
                                    TJCorePlacement.this.a(this.d, TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(responseFromURL.statusCode, str2));
                                }
                            } else if (TJCorePlacement.b(TJCorePlacement.this, responseFromURL.response)) {
                                ff.b("TJPlacement.requestContent").a("content_type", "mm").c();
                                TJCorePlacement.k(TJCorePlacement.this);
                                TJCorePlacement.a(TJCorePlacement.this);
                            } else {
                                ff.b("TJPlacement.requestContent").a("asset error").c();
                                TJCorePlacement.this.a(this.d, TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(responseFromURL.statusCode, responseFromURL.response));
                            }
                        } else {
                            ff.b("TJPlacement.requestContent").a("content_type", "ad").c();
                            TJCorePlacement.k(TJCorePlacement.this);
                            TJCorePlacement tJCorePlacement2 = TJCorePlacement.this;
                            1 r1 = new 1();
                            TapjoyLog.i(TJCorePlacement.a, "Checking if there is content to cache for placement " + tJCorePlacement2.c.getPlacementName());
                            String headerFieldAsString3 = responseFromURL.getHeaderFieldAsString("x-tapjoy-cacheable-assets");
                            try {
                                if (!TJPlacementManager.canCachePlacement()) {
                                    TapjoyLog.i(TJCorePlacement.a, "Placement caching limit reached. No content will be cached for placement " + tJCorePlacement2.c.getPlacementName());
                                    r1.onCachingComplete(2);
                                } else {
                                    JSONArray jSONArray = new JSONArray(headerFieldAsString3);
                                    if (jSONArray.length() > 0) {
                                        TapjoyLog.i(TJCorePlacement.a, "Begin caching content for placement " + tJCorePlacement2.c.getPlacementName());
                                        TJPlacementManager.incrementPlacementCacheCount();
                                        tJCorePlacement2.h = true;
                                        TapjoyCache.getInstance().cacheAssetGroup(jSONArray, tJCorePlacement2.new 9(r1));
                                    } else {
                                        r1.onCachingComplete(1);
                                    }
                                }
                            } catch (JSONException e4) {
                                r1.onCachingComplete(2);
                            }
                        }
                        break;
                    default:
                        ff.b("TJPlacement.requestContent").a("content_type", "none").a("code", Integer.valueOf(responseFromURL.statusCode)).c();
                        TJCorePlacement.a(TJCorePlacement.this, this.d);
                        break;
                }
            }
            TJCorePlacement.l(TJCorePlacement.this);
            return true;
        }

        final class 1 implements TJCacheListener {
            1() {
            }

            @Override
            public final void onCachingComplete(int status) {
                TJCorePlacement.a(TJCorePlacement.this, TJCorePlacement.this.getAdUnit().preload(TJCorePlacement.i(TJCorePlacement.this), TJCorePlacement.h(TJCorePlacement.this)));
            }
        }
    }

    final class 7 implements fs {
        final String a;

        7(String str) {
            this.a = str;
        }

        @Override
        public final void a(Context context, String str, String str2) {
            if (str2 == null) {
                TJCorePlacement.i(TJCorePlacement.this).setRedirectURL(str);
            } else {
                TJCorePlacement.i(TJCorePlacement.this).setBaseURL(str);
                TJCorePlacement.i(TJCorePlacement.this).setHttpResponse(str2);
            }
            TJCorePlacement.i(TJCorePlacement.this).setHasProgressSpinner(true);
            TJCorePlacement.i(TJCorePlacement.this).setContentViewId(this.a);
            Intent intent = new Intent(TJCorePlacement.h(TJCorePlacement.this), (Class<?>) TJAdUnitActivity.class);
            intent.putExtra("placement_data", TJCorePlacement.i(TJCorePlacement.this));
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    final class 8 implements Runnable {
        8() {
        }

        @Override
        public final void run() {
            TJCorePlacement.m(TJCorePlacement.this).a(fz.a().p, TJCorePlacement.this.f);
        }
    }

    final class 9 implements TJCacheListener {
        final TJCacheListener a;

        9(TJCacheListener tJCacheListener) {
            this.a = tJCacheListener;
        }

        @Override
        public final void onCachingComplete(int status) {
            this.a.onCachingComplete(status);
        }
    }

    final String b() {
        String str = this.p;
        return str != null ? str : this.initiatedBySdk ? "sdk" : "app";
    }

    final class 10 implements TJCustomPlacementListener {
        final ff.a a;

        10(ff.a aVar) {
            this.a = aVar;
        }

        @Override
        public final void onCustomPlacementLoad() {
            ff.a("TJPlacement.requestContent", this.a);
            TJCorePlacement.this.onCustomPlacementLoad();
        }

        @Override
        public final void onCustomPlacementFailure(Error error) {
            ff.a("TJPlacement.requestContent", this.a);
            TJCorePlacement.this.onCustomPlacementFailure(error);
        }

        @Override
        public final void onCustomPlacementContentShown() {
            TJCorePlacement.this.onCustomPlacementContentShown();
        }

        @Override
        public final void onCustomPlacementContentDismiss() {
            TJCorePlacement.this.onCustomPlacementContentDismiss();
        }

        @Override
        public final void onCustomPlacementReward(String type, int amount) {
            TJCorePlacement.this.onCustomPlacementReward(type, amount);
        }
    }

    private void h() {
        this.x.removeCallbacks(this.y);
    }

    private void i() throws TapjoyException {
        TapjoyLog.i(a, "Custom placement call failed, retrying Tapjoy request");
        if (this.w == null) {
            throw new TapjoyException("Mediation data is null");
        }
        JSONObject nextCall = this.w.getNextCall();
        this.m = null;
        this.w = null;
        try {
            a(this.c.getUrl(), TapjoyUtil.jsonToStringMap(nextCall), false);
        } catch (JSONException e) {
            TapjoyLog.i(a, "Failed to load next call parameters for mediated placement " + this.c.getPlacementName());
            throw new TapjoyException("TJPlacement request failed due to custom placement fallback failure");
        }
    }

    private boolean b(String str) {
        try {
            hj.a aVar = (hj.a) this.u.a(URI.create(this.c.getUrl()), new ByteArrayInputStream(str.getBytes()));
            this.i = aVar.a;
            aVar.a.a();
            if (!aVar.a.b()) {
                TapjoyLog.e(a, "Failed to load fiverocks placement");
                return false;
            }
            return true;
        } catch (cg e) {
            TapjoyLog.e(a, e.toString());
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            TapjoyLog.e(a, e2.toString());
            e2.printStackTrace();
            return false;
        }
    }

    public Context getContext() {
        return this.b;
    }

    public void setContext(Context activityContext) {
        this.b = activityContext;
    }

    public TJAdUnit getAdUnit() {
        return this.g;
    }

    public TJPlacementData getPlacementData() {
        return this.c;
    }

    public boolean isContentReady() {
        return this.l;
    }

    public boolean isContentAvailable() {
        return this.k;
    }

    public String getPlacementContentUrl() {
        String appID = TapjoyConnectCore.getAppID();
        return !ct.c(appID) ? TapjoyConnectCore.getPlacementURL() + "v1/apps/" + appID + "/content?" : "";
    }

    final String c() {
        TJMediatedPlacementData tJMediatedPlacementData = this.w;
        if (this.m != null && tJMediatedPlacementData != null) {
            return tJMediatedPlacementData.getName();
        }
        if (this.i != null) {
            return "mm";
        }
        if (this.k) {
            return "ad";
        }
        return "none";
    }

    final void a(String str, TJPlacement tJPlacement) {
        synchronized (this.r) {
            this.r.put(str, tJPlacement);
            if (tJPlacement != null) {
                TapjoyLog.d(a, "Setting " + str + " placement: " + tJPlacement.getGUID());
            }
        }
    }

    final TJPlacement a(String str) {
        TJPlacement tJPlacement;
        synchronized (this.r) {
            tJPlacement = (TJPlacement) this.r.get(str);
            if (tJPlacement != null) {
                TapjoyLog.d(a, "Returning " + str + " placement: " + tJPlacement.getGUID());
            }
        }
        return tJPlacement;
    }

    private void j() {
        this.k = true;
        a(a("REQUEST"));
    }

    final void a(TJPlacement tJPlacement) {
        ev evVar = this.f;
        String placementName = this.c.getPlacementName();
        String strB = b();
        String strC = c();
        evVar.b = 0;
        evVar.a = ff.e("PlacementContent.funnel").a().a("placement", placementName).a("placement_type", strB).a("content_type", strC).a("state", Integer.valueOf(evVar.b));
        evVar.a.c();
        if (!"none".equals(strC)) {
            evVar.d = ff.e("PlacementContent.ready").a().a("placement", placementName).a("placement_type", strB).a("content_type", strC);
        }
        if (tJPlacement != null && tJPlacement.getListener() != null) {
            TapjoyLog.i(a, "Content request delivered successfully for placement " + this.c.getPlacementName() + ", contentAvailable: " + isContentAvailable() + ", mediationAgent: " + this.p);
            tJPlacement.getListener().onRequestSuccess(tJPlacement);
        }
    }

    final void a(TapjoyErrorMessage.ErrorType errorType, TJError tJError) {
        a(a("REQUEST"), errorType, tJError);
    }

    final void a(TJPlacement tJPlacement, TapjoyErrorMessage.ErrorType errorType, TJError tJError) {
        TapjoyLog.e(a, new TapjoyErrorMessage(errorType, "Content request failed for placement " + this.c.getPlacementName() + "; Reason= " + tJError.message));
        if (tJPlacement != null && tJPlacement.getListener() != null) {
            tJPlacement.getListener().onRequestFailure(tJPlacement, tJError);
        }
    }

    final void d() {
        if (!this.j) {
            this.l = true;
            TapjoyLog.i(a, "Content is ready for placement " + this.c.getPlacementName());
            if (this.g.isPrerendered()) {
                ev evVar = this.f;
                ff.a aVar = evVar.a;
                if (aVar != null) {
                    aVar.a("prerendered", (Object) true);
                }
                ff.a aVar2 = evVar.d;
                if (aVar2 != null) {
                    aVar2.a("prerendered", (Object) true);
                }
            }
            ev evVar2 = this.f;
            ff.a aVar3 = evVar2.d;
            if (aVar3 != null) {
                evVar2.d = null;
                aVar3.b().c();
            }
            TJPlacement tJPlacementA = a("REQUEST");
            if (tJPlacementA != null && tJPlacementA.getListener() != null) {
                tJPlacementA.getListener().onContentReady(tJPlacementA);
                this.j = true;
            }
        }
    }

    final void e() {
        TJPlacement tJPlacementA = a("SHOW");
        if (tJPlacementA == null || tJPlacementA.getListener() == null) {
            return;
        }
        TapjoyLog.i(a, "Content dismissed for placement " + this.c.getPlacementName());
        if (tJPlacementA == null || tJPlacementA.a == null) {
            return;
        }
        tJPlacementA.a.onContentDismiss(tJPlacementA);
    }

    final void f() {
        TapjoyLog.i(a, "Content shown for placement " + this.c.getPlacementName());
        this.f.a();
        TJPlacement tJPlacementA = a("SHOW");
        if (tJPlacementA != null && tJPlacementA.getListener() != null) {
            tJPlacementA.getListener().onContentShow(tJPlacementA);
        }
    }

    final class 11 implements TJActionRequest {
        final String a;

        11(String str) {
            this.a = str;
        }

        @Override
        public final String getRequestId() {
            return this.a;
        }

        @Override
        public final String getToken() {
            return null;
        }

        @Override
        public final void completed() {
        }

        @Override
        public final void cancelled() {
        }
    }

    @Override
    public void onCustomPlacementLoad() {
        if (this.m != null) {
            h();
            this.k = true;
            if (this.w != null && this.w.getFillURL() != null) {
                new 2(this.w.getFillURL()).start();
            }
            ff.b("TJPlacement.requestContent").a("content_type", c()).c();
            j();
            d();
        }
    }

    final class 2 extends Thread {
        final String a;

        2(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            TapjoyLog.d(TJCorePlacement.g(), "onCustomPlacementLoad -- fillUrl=" + this.a);
            new TapjoyURLConnection().getResponseFromURL(this.a);
        }
    }

    @Override
    public void onCustomPlacementFailure(Error error) {
        if (this.m != null) {
            h();
            try {
                if (this.w != null && this.w.getNoFillURL() != null) {
                    new 3(this.w.getNoFillURL()).start();
                }
                i();
            } catch (TapjoyException e) {
                a(TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(500, e.getMessage() + " for placement " + this.c.getPlacementName()));
            }
        }
    }

    final class 3 extends Thread {
        final String a;

        3(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            TapjoyLog.d(TJCorePlacement.g(), "onCustomPlacementFailure -- noFillUrl=" + this.a);
            new TapjoyURLConnection().getResponseFromURL(this.a);
        }
    }

    @Override
    public void onCustomPlacementContentShown() {
        f();
    }

    @Override
    public void onCustomPlacementContentDismiss() {
        this.m = null;
        this.w = null;
        e();
    }

    @Override
    public void onCustomPlacementReward(String type, int amount) {
        TJPlacement tJPlacementA = a("SHOW");
        if (tJPlacementA == null || tJPlacementA.getListener() == null) {
            return;
        }
        tJPlacementA.getListener().onRewardRequest(tJPlacementA, new 11(type), type, amount);
    }

    static String f(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.c.getPlacementName();
    }

    static void j(TJCorePlacement tJCorePlacement) throws TapjoyException {
        try {
            Class<?> cls = Class.forName(tJCorePlacement.w.getClassname());
            if (TJCustomPlacement.class.isAssignableFrom(cls)) {
                tJCorePlacement.m = (TJCustomPlacement) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                if (tJCorePlacement.x == null) {
                    tJCorePlacement.x = new Handler(Looper.getMainLooper());
                }
                tJCorePlacement.x.postDelayed(tJCorePlacement.y, TJMediationSettings.getInstance().getTimeout());
                tJCorePlacement.m.requestContentWithCustomPlacementParams(tJCorePlacement.b, tJCorePlacement.new 10(ff.d("TJPlacement.requestContent")), tJCorePlacement.w.getExtras());
                return;
            }
            TapjoyLog.e(a, tJCorePlacement.w.getClassname() + " does not implement TJCustomPlacement.");
            tJCorePlacement.i();
        } catch (Exception e) {
            TapjoyLog.e(a, new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to load custom class " + tJCorePlacement.w.getClassname() + " for placement " + tJCorePlacement.c.getPlacementName()));
            tJCorePlacement.i();
        }
    }

    static void a(TJCorePlacement tJCorePlacement, String str) throws TapjoyException {
        if (str != null) {
            try {
                TapjoyLog.d(a, "Disable preload flag is set for placement " + tJCorePlacement.c.getPlacementName());
                tJCorePlacement.c.setRedirectURL(new JSONObject(str).getString("redirect_url"));
                tJCorePlacement.c.setPreloadDisabled(true);
                tJCorePlacement.c.setHasProgressSpinner(true);
                TapjoyLog.d(a, "redirect_url:" + tJCorePlacement.c.getRedirectURL());
                return;
            } catch (JSONException e) {
                throw new TapjoyException("TJPlacement request failed, malformed server response");
            }
        }
        throw new TapjoyException("TJPlacement request failed due to null response");
    }
}
