package com.chartboost.sdk.Model;

import android.content.SharedPreferences;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.f;
import com.chartboost.sdk.g;
import com.chartboost.sdk.impl.aj;
import com.chartboost.sdk.impl.al;
import com.chartboost.sdk.impl.bk;
import com.chartboost.sdk.impl.bo;
import com.chartboost.sdk.impl.k;
import com.chartboost.sdk.impl.l;
import com.chartboost.sdk.impl.z;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private f E;
    private d F;
    private Runnable G;
    public final com.chartboost.sdk.d a;
    public b b;
    public final a e;
    public String f;
    public String j;
    public String k;
    public final SharedPreferences m;
    public boolean o;
    public bk q;
    public boolean r;
    public aj w;
    public boolean z;
    private Boolean D = null;
    public int h = 0;
    public String i = "";
    public long l = 0;
    public boolean n = false;
    public boolean s = false;
    public boolean t = false;
    public boolean u = false;
    public boolean v = false;
    public boolean y = false;
    public boolean A = false;
    public e d = e.LOADING;
    public final Date c = new Date();
    public boolean p = false;
    public boolean x = false;
    private JSONObject B = (JSONObject) g.a().a(new JSONObject());
    public c g = c.NONE;
    private boolean C = true;

    public enum a {
        INTERSTITIAL,
        MORE_APPS,
        REWARDED_VIDEO,
        NONE
    }

    public enum b {
        NATIVE,
        WEB
    }

    public enum c {
        INTERSTITIAL,
        INTERSTITIAL_VIDEO,
        INTERSTITIAL_REWARD_VIDEO,
        NONE
    }

    public interface d {
        void a(a aVar);

        void a(a aVar, CBError.CBImpressionError cBImpressionError);

        void a(a aVar, String str, JSONObject jSONObject);

        void b(a aVar);

        void c(a aVar);

        void d(a aVar);
    }

    public enum e {
        LOADING,
        LOADED,
        DISPLAYED,
        CACHED,
        DISMISSING,
        NONE
    }

    public a(com.chartboost.sdk.d dVar, a aVar, SharedPreferences sharedPreferences, boolean z, String str, boolean z2, b bVar) {
        this.b = b.NATIVE;
        this.z = false;
        this.a = dVar;
        this.o = z;
        this.z = true;
        this.e = aVar;
        this.r = z2;
        this.f = str;
        this.b = bVar;
        if (this.f == null) {
            this.f = "Default";
        }
        this.m = sharedPreferences;
    }

    public void a(JSONObject jSONObject, d dVar) {
        JSONArray jSONArrayOptJSONArray;
        this.B = jSONObject;
        this.d = e.LOADING;
        this.F = dVar;
        if (jSONObject.optString("type").equals("native")) {
            this.b = b.NATIVE;
        } else {
            this.b = b.WEB;
        }
        if (this.b == b.NATIVE) {
            switch (this.e) {
                case INTERSTITIAL:
                    if (jSONObject.optString("media-type").equals("video")) {
                        this.g = c.INTERSTITIAL_VIDEO;
                        this.E = new l(this);
                        this.C = false;
                    } else {
                        this.g = c.INTERSTITIAL;
                        this.E = new k(this);
                    }
                    break;
                case REWARDED_VIDEO:
                    this.g = c.INTERSTITIAL_REWARD_VIDEO;
                    this.E = new l(this);
                    this.C = false;
                    this.h = jSONObject.optInt("reward");
                    this.i = jSONObject.optString("currency-name");
                    break;
                case MORE_APPS:
                    this.E = new z(this);
                    this.C = false;
                    break;
            }
        } else {
            switch (this.e) {
                case INTERSTITIAL:
                    String strOptString = jSONObject.optString("media-type");
                    if (strOptString.equals("video")) {
                        this.g = c.INTERSTITIAL_VIDEO;
                        this.C = false;
                    } else if (strOptString.equals("image")) {
                        this.g = c.INTERSTITIAL;
                    } else {
                        CBLogging.b("CBImpression", "Unknown media type in the response, so have issues determining which ad type to create the view for.");
                        a(CBError.CBImpressionError.ERROR_CREATING_VIEW);
                    }
                    break;
                case REWARDED_VIDEO:
                    this.g = c.INTERSTITIAL_REWARD_VIDEO;
                    this.C = false;
                    this.h = jSONObject.optInt("reward");
                    if (this.h <= 0) {
                        try {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("webview");
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("elements")) != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString2 = jSONObjectOptJSONObject2.optString("param");
                                        if (strOptString2.contains("reward_amount")) {
                                            this.h = jSONObjectOptJSONObject2.optInt("value");
                                        }
                                        if (strOptString2.contains("reward_currency")) {
                                            this.i = jSONObjectOptJSONObject2.optString("value");
                                        }
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            com.chartboost.sdk.Tracking.a.a(getClass(), "prepare webview rewarded video", e2);
                        }
                    }
                    break;
                case MORE_APPS:
                    this.C = false;
                    break;
            }
            this.E = new bo(this, this.a.a, this.a.d, this.m, this.a.i, this.a.j);
        }
        this.E.a(jSONObject);
    }

    public boolean a() {
        return this.C;
    }

    public void b() {
        if (this.F != null) {
            this.z = true;
            this.F.b(this);
        }
    }

    public void c() {
        if (this.F != null) {
            this.F.a(this);
        }
    }

    public boolean a(String str, JSONObject jSONObject) {
        if (this.d != e.DISPLAYED || this.t) {
            return false;
        }
        if (str == null) {
            str = this.B.optString("link");
        }
        String strOptString = this.B.optString("deep-link");
        if (!strOptString.isEmpty()) {
            try {
                if (al.a(strOptString)) {
                    try {
                        this.D = Boolean.TRUE;
                        str = strOptString;
                    } catch (Exception e2) {
                        str = strOptString;
                        e = e2;
                        com.chartboost.sdk.Tracking.a.a(getClass(), "onClick", e);
                    }
                } else {
                    this.D = Boolean.FALSE;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        if (this.x) {
            return false;
        }
        this.x = true;
        this.z = false;
        this.F.a(this, str, jSONObject);
        return true;
    }

    public boolean d() {
        return this.D != null;
    }

    public boolean e() {
        return this.D.booleanValue();
    }

    public void a(CBError.CBImpressionError cBImpressionError) {
        if (this.F != null) {
            this.F.a(this, cBImpressionError);
        }
    }

    public void f() {
        if (this.F != null) {
            this.F.c(this);
        }
    }

    public void g() {
        if (this.F != null) {
            this.F.d(this);
        }
    }

    public boolean h() {
        if (this.E != null) {
            this.E.b();
            if (this.E.e() != null) {
                return true;
            }
        } else {
            CBLogging.b("CBImpression", "reinitializing -- no view protocol exists!!");
        }
        CBLogging.e("CBImpression", "reinitializing -- view not yet created");
        return false;
    }

    public void i() {
        j();
        if (this.p) {
            if (this.E != null) {
                this.E.d();
            }
            this.E = null;
            CBLogging.e("CBImpression", "Destroying the view and view data");
        }
    }

    public void j() {
        if (this.q != null) {
            this.q.d();
            try {
                if (this.E != null && this.E.e() != null && this.E.e().getParent() != null) {
                    this.q.removeView(this.E.e());
                }
            } catch (Exception e2) {
                CBLogging.b("CBImpression", "Exception raised while cleaning up views", e2);
                com.chartboost.sdk.Tracking.a.a(getClass(), "cleanUpViews", e2);
            }
            this.q = null;
        }
        if (this.E != null) {
            this.E.f();
        }
        CBLogging.e("CBImpression", "Destroying the view");
    }

    public CBError.CBImpressionError k() {
        try {
            if (this.E != null) {
                return this.E.c();
            }
        } catch (Exception e2) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "tryCreatingView", e2);
        }
        return CBError.CBImpressionError.ERROR_CREATING_VIEW;
    }

    public f.a l() {
        if (this.E != null) {
            return this.E.e();
        }
        return null;
    }

    public void m() {
        if (this.E != null && this.E.e() != null) {
            this.E.e().setVisibility(8);
        }
    }

    public void a(Runnable runnable) {
        this.G = runnable;
    }

    public void n() {
        this.t = true;
    }

    public void o() {
        if (this.G != null) {
            this.G.run();
            this.G = null;
        }
        this.t = false;
        this.s = false;
    }

    public String p() {
        return this.B.optString("ad_id");
    }

    public com.chartboost.sdk.d q() {
        return this.a;
    }

    public void r() {
        q().j(this);
    }

    public boolean s() {
        if (this.E != null) {
            return this.E.l();
        }
        return false;
    }

    public void t() {
        this.x = false;
        if (this.E != null && this.y) {
            this.y = false;
            this.E.m();
        }
    }

    public void u() {
        this.x = false;
    }

    public void v() {
        if (this.E != null && !this.y) {
            this.y = true;
            this.E.n();
        }
    }

    public JSONObject w() {
        return this.B;
    }

    public void a(JSONObject jSONObject) {
        this.B = jSONObject == null ? (JSONObject) g.a().a(new JSONObject()) : jSONObject;
    }

    public f x() {
        return this.E;
    }

    public boolean y() {
        return this.z;
    }
}
