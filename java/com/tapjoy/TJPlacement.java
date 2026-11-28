package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tapjoy.TJCorePlacement;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.ep;
import com.tapjoy.internal.ev;
import com.tapjoy.internal.ff;
import com.tapjoy.internal.fv;
import com.tapjoy.internal.fz;
import com.tapjoy.internal.ge;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TJPlacement {
    TJPlacementListener a;
    private TJCorePlacement b;
    private TJPlacementListener c;
    private TJPlacementVideoListener d;
    private String e;
    public String pushId;

    @Deprecated
    public TJPlacement(Context activityContext, String placementName, TJPlacementListener listener) {
        TJCorePlacement tJCorePlacementA = TJPlacementManager.a(placementName);
        tJCorePlacementA = tJCorePlacementA == null ? TJPlacementManager.a(placementName, "", "", false) : tJCorePlacementA;
        tJCorePlacementA.setContext(activityContext);
        a(tJCorePlacementA, listener);
    }

    TJPlacement(TJCorePlacement corePlacement, TJPlacementListener listener) {
        a(corePlacement, listener);
    }

    private void a(TJCorePlacement tJCorePlacement, TJPlacementListener tJPlacementListener) {
        this.b = tJCorePlacement;
        this.e = UUID.randomUUID().toString();
        this.c = tJPlacementListener;
        this.a = tJPlacementListener != null ? (TJPlacementListener) ep.a(tJPlacementListener, TJPlacementListener.class) : null;
        FiveRocksIntegration.addPlacementCallback(getName(), this);
    }

    public TJPlacementListener getListener() {
        return this.c;
    }

    public void setVideoListener(TJPlacementVideoListener videoListener) {
        this.d = videoListener;
    }

    public TJPlacementVideoListener getVideoListener() {
        return this.d;
    }

    public String getName() {
        return this.b.getPlacementData() != null ? this.b.getPlacementData().getPlacementName() : "";
    }

    public boolean isContentReady() {
        boolean zIsContentReady = this.b.isContentReady();
        ev evVar = this.b.f;
        if (zIsContentReady) {
            evVar.a(4);
        } else {
            evVar.a(2);
        }
        return zIsContentReady;
    }

    public boolean isContentAvailable() {
        this.b.f.a(1);
        return this.b.isContentAvailable();
    }

    public void setMediationId(String mediationId) {
        this.b.q = mediationId;
    }

    public void requestContent() {
        String name = getName();
        TapjoyLog.i("TJPlacement", "requestContent() called for placement " + name);
        ff.a("TJPlacement.requestContent").a("placement", name).a("placement_type", this.b.b());
        if (!TapjoyConnectCore.isConnected()) {
            ff.b("TJPlacement.requestContent").b("not connected").c();
            a(new TJError(0, "SDK not connected -- connect must be called first with a successful callback"));
            return;
        }
        if (this.b.getContext() == null) {
            ff.b("TJPlacement.requestContent").b("no context").c();
            a(new TJError(0, "Context is null -- TJPlacement requires a valid Context."));
            return;
        }
        if (ct.c(name)) {
            ff.b("TJPlacement.requestContent").b("invalid name").c();
            a(new TJError(0, "Invalid placement name -- TJPlacement requires a valid placement name."));
            return;
        }
        try {
            TJCorePlacement tJCorePlacement = this.b;
            if (this == null) {
                tJCorePlacement.a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "Cannot request content from a NULL placement"));
            } else {
                tJCorePlacement.a("REQUEST", this);
                if (tJCorePlacement.e - SystemClock.elapsedRealtime() > 0) {
                    TapjoyLog.d(TJCorePlacement.a, "Content has not expired yet for " + tJCorePlacement.c.getPlacementName());
                    if (tJCorePlacement.k) {
                        ff.b("TJPlacement.requestContent").a("content_type", tJCorePlacement.c()).a("from", "cache").c();
                        tJCorePlacement.j = false;
                        tJCorePlacement.a(this);
                        tJCorePlacement.d();
                    } else {
                        ff.b("TJPlacement.requestContent").a("content_type", "none").a("from", "cache").c();
                        tJCorePlacement.a(this);
                    }
                } else {
                    if (tJCorePlacement.k) {
                        ff.c("TJPlacement.requestContent").a("was_available", (Object) true);
                    }
                    if (tJCorePlacement.l) {
                        ff.c("TJPlacement.requestContent").a("was_ready", (Object) true);
                    }
                    if (ct.c(tJCorePlacement.p)) {
                        tJCorePlacement.a();
                    } else {
                        HashMap map = new HashMap();
                        map.put("mediation_agent", tJCorePlacement.p);
                        map.put("mediation_id", tJCorePlacement.q);
                        tJCorePlacement.a(tJCorePlacement.c.getMediationURL(), (Map) map, true);
                    }
                }
            }
        } finally {
            ff.d("TJPlacement.requestContent");
        }
    }

    public void showContent() {
        int i = 1;
        String name = getName();
        TapjoyLog.i("TJPlacement", "showContent() called for placement " + name);
        this.b.f.a(8);
        ff.a("TJPlacement.showContent").a("placement", name).a("placement_type", this.b.b()).a("content_type", this.b.c());
        if (!this.b.isContentAvailable()) {
            TapjoyLog.e("TJPlacement", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "No placement content available. Can not show content for non-200 placement."));
            ff.b("TJPlacement.showContent").b("no content").c();
            return;
        }
        try {
            TJCorePlacement tJCorePlacement = this.b;
            if (this == null) {
                tJCorePlacement.a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "Cannot show content from a NULL placement"));
            } else if (TapjoyConnectCore.isFullScreenViewOpen()) {
                TapjoyLog.w(TJCorePlacement.a, "Only one view can be presented at a time.");
                ff.b("TJPlacement.showContent").b("another content showing").c();
            } else {
                if (TapjoyConnectCore.isViewOpen()) {
                    TapjoyLog.w(TJCorePlacement.a, "Will close N2E content.");
                    TJPlacementManager.dismissContentShowing(false);
                }
                tJCorePlacement.a("SHOW", this);
                ff.a aVarD = ff.d("TJPlacement.showContent");
                if (tJCorePlacement.g.isPrerendered()) {
                    aVarD.a("prerendered", (Object) true);
                }
                if (tJCorePlacement.isContentReady()) {
                    aVarD.a("content_ready", (Object) true);
                }
                tJCorePlacement.f.c = aVarD;
                String string = UUID.randomUUID().toString();
                if (tJCorePlacement.m != null) {
                    tJCorePlacement.m.showContent();
                } else if (tJCorePlacement.i == null) {
                    tJCorePlacement.c.setContentViewId(string);
                    Intent intent = new Intent(tJCorePlacement.b, (Class<?>) TJAdUnitActivity.class);
                    intent.putExtra("placement_data", tJCorePlacement.c);
                    intent.setFlags(268435456);
                    tJCorePlacement.b.startActivity(intent);
                } else {
                    tJCorePlacement.i.k = string;
                    if (tJCorePlacement.i != null) {
                        if (tJCorePlacement.i instanceof fv) {
                            i = 3;
                        } else {
                            i = tJCorePlacement.i instanceof ge ? 2 : 0;
                        }
                    }
                    TapjoyConnectCore.viewWillOpen(string, i);
                    tJCorePlacement.i.j = new TJCorePlacement.7(tJCorePlacement, string);
                    fz.a(new TJCorePlacement.8(tJCorePlacement));
                }
                tJCorePlacement.e = 0L;
                tJCorePlacement.k = false;
                tJCorePlacement.l = false;
            }
        } finally {
            ff.d("TJPlacement.showContent");
        }
    }

    public void setMediationName(String mediationName) {
        TapjoyLog.d("TJPlacement", "setMediationName=" + mediationName);
        if (!ct.c(mediationName)) {
            Context context = this.b != null ? this.b.getContext() : null;
            this.b = TJPlacementManager.a(getName(), mediationName, "", false);
            TJCorePlacement tJCorePlacement = this.b;
            tJCorePlacement.p = mediationName;
            tJCorePlacement.n = mediationName;
            tJCorePlacement.c.setMediationURL(TapjoyConnectCore.getPlacementURL() + "v1/apps/" + TapjoyConnectCore.getAppID() + "/mediation_content?");
            if (context != null) {
                this.b.setContext(context);
            }
        }
    }

    public void setAdapterVersion(String adapterVersion) {
        this.b.o = adapterVersion;
    }

    public static void dismissContent() {
        boolean z = false;
        if ("true".equals(TapjoyConnectCore.getConnectFlagValue("TJC_OPTION_DISMISS_CONTENT_ALL"))) {
            z = true;
        }
        TJPlacementManager.dismissContentShowing(z);
    }

    public String getGUID() {
        return this.e;
    }

    private void a(TJError tJError) {
        this.b.a(this, TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, tJError);
    }
}
