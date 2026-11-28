package com.chartboost.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.Model.a;
import com.chartboost.sdk.impl.af;
import com.chartboost.sdk.impl.ai;
import com.chartboost.sdk.impl.aj;
import com.chartboost.sdk.impl.ak;
import com.chartboost.sdk.impl.am;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public abstract class d {
    public final com.chartboost.sdk.impl.b a;
    public final com.chartboost.sdk.impl.d b;
    final c c;
    public final af d;
    public final ak e;
    public final h f;
    public final AtomicReference g;
    public final SharedPreferences h;
    public final com.chartboost.sdk.Tracking.a i;
    public final e j;
    public final am k;
    private final ai o;
    protected final Handler l = CBUtility.c();
    public a.b n = a.b.NATIVE;
    private a s = null;
    private final ConcurrentHashMap q = new ConcurrentHashMap();
    public ConcurrentHashMap m = new ConcurrentHashMap();
    private final Map p = new HashMap();
    private final ConcurrentHashMap r = new ConcurrentHashMap();

    protected interface a {
        void a(com.chartboost.sdk.Model.a aVar);

        void a(com.chartboost.sdk.Model.a aVar, CBError.CBImpressionError cBImpressionError);

        void b(com.chartboost.sdk.Model.a aVar);

        void c(com.chartboost.sdk.Model.a aVar);

        void d(com.chartboost.sdk.Model.a aVar);

        void e(com.chartboost.sdk.Model.a aVar);

        boolean f(com.chartboost.sdk.Model.a aVar);

        boolean g(com.chartboost.sdk.Model.a aVar);

        boolean h(com.chartboost.sdk.Model.a aVar);
    }

    protected abstract com.chartboost.sdk.Model.a a(String str, boolean z);

    protected abstract a b();

    public abstract String d();

    protected abstract aj e(com.chartboost.sdk.Model.a aVar);

    protected abstract aj l(com.chartboost.sdk.Model.a aVar);

    public d(com.chartboost.sdk.impl.b bVar, com.chartboost.sdk.impl.d dVar, c cVar, af afVar, ai aiVar, ak akVar, h hVar, AtomicReference atomicReference, SharedPreferences sharedPreferences, com.chartboost.sdk.Tracking.a aVar, e eVar, am amVar) {
        this.a = bVar;
        this.b = dVar;
        this.c = cVar;
        this.d = afVar;
        this.o = aiVar;
        this.e = akVar;
        this.f = hVar;
        this.g = atomicReference;
        this.h = sharedPreferences;
        this.i = aVar;
        this.j = eVar;
        this.k = amVar;
    }

    public void a(String str) {
        com.chartboost.sdk.Model.a aVarA;
        com.chartboost.sdk.Model.a aVar = (com.chartboost.sdk.Model.a) this.q.get(str);
        com.chartboost.sdk.Model.a aVar2 = (com.chartboost.sdk.Model.a) this.m.get(str);
        if (aVar2 != null) {
            aVarA = aVar2;
        } else if (aVar != null) {
            aVarA = aVar;
        } else {
            com.chartboost.sdk.Model.a aVarC = c(str);
            if (aVarC != null) {
                aVarC.n = true;
                CBLogging.b(getClass().getSimpleName(), String.format("%s %s", "Request already in process for impression with location", str));
                return;
            }
            aVarA = a(str, false);
        }
        e eVarM = this.f.m();
        if (eVarM != null && eVarM.c()) {
            if (a() != null) {
                a().a(aVarA, CBError.CBImpressionError.IMPRESSION_ALREADY_VISIBLE);
            }
        } else if (!b(aVarA)) {
            this.l.post(new 1(aVar, aVar2, this.c.d, aVarA));
        }
    }

    class 1 implements Runnable {
        final com.chartboost.sdk.Model.a a;
        final com.chartboost.sdk.Model.a b;
        final a.d c;
        final com.chartboost.sdk.Model.a d;

        1(com.chartboost.sdk.Model.a aVar, com.chartboost.sdk.Model.a aVar2, a.d dVar, com.chartboost.sdk.Model.a aVar3) {
            this.a = aVar;
            this.b = aVar2;
            this.c = dVar;
            this.d = aVar3;
        }

        @Override
        public void run() {
            try {
                if (this.a != null) {
                    if (this.a.d == a.e.NONE) {
                        this.a.d = a.e.CACHED;
                    }
                    d.this.g(this.a);
                    return;
                }
                if (this.b != null && this.b.w().length() != 0) {
                    this.b.a(this.b.w(), this.c);
                } else {
                    d.this.c(this.d);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(d.class, "show Runnable.run", e);
            }
        }
    }

    public void b(String str) {
        com.chartboost.sdk.Model.a aVar = (com.chartboost.sdk.Model.a) this.q.get(str);
        com.chartboost.sdk.Model.a aVar2 = (com.chartboost.sdk.Model.a) this.m.get(str);
        if (aVar2 != null) {
            a().d(aVar2);
            return;
        }
        if (aVar != null) {
            a().d(aVar);
            return;
        }
        if (c(str) != null) {
            CBLogging.b(getClass().getSimpleName(), String.format("%s %s", "Request already in process for impression with location", str));
            return;
        }
        com.chartboost.sdk.Model.a aVarA = a(str, true);
        if (!b(aVarA)) {
            c(aVarA);
        }
    }

    protected void a(com.chartboost.sdk.Model.a aVar) {
        p(aVar);
        a().d(aVar);
        aVar.d = a.e.CACHED;
    }

    protected final boolean b(com.chartboost.sdk.Model.a aVar) {
        if (a().h(aVar) || this.h.getInt("cbPrefSessionCount", 0) != 1) {
            return false;
        }
        a(aVar, CBError.CBImpressionError.FIRST_SESSION_INTERSTITIALS_DISABLED);
        return true;
    }

    protected void c(com.chartboost.sdk.Model.a aVar) {
        aj ajVarE;
        if (f(aVar) && a().g(aVar)) {
            if (!aVar.o && aVar.e == a.a.MORE_APPS && i.u) {
                aVar.r = true;
                this.f.a(aVar);
            }
            if (d(aVar) && (ajVarE = e(aVar)) != null) {
                a(ajVarE, aVar);
                o(aVar);
                this.i.a(d(), aVar.f, aVar.p(), aVar.o);
            }
        }
    }

    protected boolean d(com.chartboost.sdk.Model.a aVar) {
        return true;
    }

    class 2 implements Runnable {
        final com.chartboost.sdk.Model.a a;
        final CBError.CBImpressionError b;

        2(com.chartboost.sdk.Model.a aVar, CBError.CBImpressionError cBImpressionError) {
            this.a = aVar;
            this.b = cBImpressionError;
        }

        @Override
        public void run() {
            try {
                d.this.n(this.a);
                e eVarM = d.this.f.m();
                if (eVarM != null && eVarM.b()) {
                    eVarM.a(this.a, true);
                } else if (this.a.d == a.e.DISPLAYED && eVarM != null) {
                    eVarM.b(this.a);
                }
                d.this.a().a(this.a, this.b);
                String strP = this.a.p();
                com.chartboost.sdk.Tracking.a aVar = d.this.i;
                String strD = this.a.q().d();
                String str = this.a.f;
                if (TextUtils.isEmpty(strP)) {
                    strP = "";
                }
                aVar.a(strD, str, strP, this.b);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(d.class, "handleError Runnable.run", e);
            }
        }
    }

    public void a(com.chartboost.sdk.Model.a aVar, CBError.CBImpressionError cBImpressionError) {
        h.a(new 2(aVar, cBImpressionError));
    }

    protected final boolean f(com.chartboost.sdk.Model.a aVar) {
        if (this.f == null) {
            a(aVar, CBError.CBImpressionError.SESSION_NOT_STARTED);
            return false;
        }
        e eVarM = this.f.m();
        if (!aVar.o && eVarM != null && eVarM.c()) {
            if (a() == null) {
                return false;
            }
            a().a(aVar, CBError.CBImpressionError.IMPRESSION_ALREADY_VISIBLE);
            return false;
        }
        if (!this.o.b()) {
            a(aVar, CBError.CBImpressionError.INTERNET_UNAVAILABLE);
            return false;
        }
        return true;
    }

    protected void g(com.chartboost.sdk.Model.a aVar) {
        boolean z = aVar.d != a.e.DISPLAYED;
        if (z) {
            if (i.d != null && i.d.doesWrapperUseCustomShouldDisplayBehavior()) {
                this.r.put(aVar.f == null ? "" : aVar.f, aVar);
            }
            if (!a().f(aVar)) {
                return;
            }
        }
        a(aVar, z);
    }

    protected void b(String str, boolean z) {
        if (str == null) {
            str = "";
        }
        com.chartboost.sdk.Model.a aVar = (com.chartboost.sdk.Model.a) this.r.get(str);
        if (aVar != null) {
            this.r.remove(str);
            if (z) {
                a(aVar, true);
            }
        }
    }

    private void a(com.chartboost.sdk.Model.a aVar, boolean z) {
        boolean z2 = aVar.d == a.e.CACHED;
        i(aVar);
        e eVarM = this.f.m();
        if (eVarM != null) {
            if (eVarM.b()) {
                eVarM.a(aVar, false);
            } else if (aVar.r && !z2 && aVar.d != a.e.DISPLAYED) {
                return;
            }
        }
        if (z) {
            h(aVar);
        } else {
            this.f.a(aVar);
        }
    }

    public void h(com.chartboost.sdk.Model.a aVar) {
        this.f.a(aVar);
    }

    protected void i(com.chartboost.sdk.Model.a aVar) {
        j(aVar);
    }

    public void j(com.chartboost.sdk.Model.a aVar) {
        if (!aVar.p) {
            if (aVar.q().a() != null) {
                aVar.q().a().e(aVar);
            }
            aVar.p = true;
            aVar.o = false;
            k(aVar);
            this.m.remove(aVar.f);
            if (e(aVar.f) == aVar) {
                f(aVar.f);
            }
        }
    }

    protected void k(com.chartboost.sdk.Model.a aVar) {
        aj ajVarL = l(aVar);
        if (aVar.o) {
            ajVarL.a("cached", "1");
        } else {
            ajVarL.a("cached", "0");
        }
        String strOptString = aVar.w().optString("ad_id");
        if (!strOptString.isEmpty()) {
            ajVarL.a("ad_id", strOptString);
        }
        ajVarL.a("location", aVar.f);
        ajVarL.a(new 3(aVar));
        this.i.a(d(), aVar.f, aVar.p());
    }

    class 3 implements aj.a {
        final com.chartboost.sdk.Model.a a;

        3(com.chartboost.sdk.Model.a aVar) {
            this.a = aVar;
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar) {
            if (i.s && !d.this.d(this.a.f)) {
                d.this.b(this.a.f);
            }
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar, CBError cBError) {
        }
    }

    protected final boolean m(com.chartboost.sdk.Model.a aVar) {
        return TimeUnit.MILLISECONDS.toSeconds(new Date().getTime() - aVar.c.getTime()) >= 86400;
    }

    protected void a(com.chartboost.sdk.Model.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            CBLogging.b(aVar.e, "Response is null");
            a(aVar, CBError.CBImpressionError.INVALID_RESPONSE);
        } else if (jSONObject.optInt("status") == 404) {
            CBLogging.b(aVar.e, "Invalid status code" + jSONObject.optInt("status"));
            a(aVar, CBError.CBImpressionError.NO_AD_FOUND);
        } else if (jSONObject.optInt("status") != 200) {
            CBLogging.b(aVar.e, "Invalid status code" + jSONObject.optInt("status"));
            a(aVar, CBError.CBImpressionError.INVALID_RESPONSE);
        } else {
            aVar.a(jSONObject, this.c.d);
        }
    }

    class 4 implements aj.a {
        final com.chartboost.sdk.Model.a a;

        4(com.chartboost.sdk.Model.a aVar) {
            this.a = aVar;
        }

        class 1 implements Runnable {
            final JSONObject a;

            1(JSONObject jSONObject) {
                this.a = jSONObject;
            }

            @Override
            public void run() {
                try {
                    if (this.a != null && this.a.optInt("status") != 200) {
                        CBLogging.b(4.this.a.e, "Invalid status code" + this.a.optInt("status"));
                        d.this.a(4.this.a, CBError.CBImpressionError.NO_AD_FOUND);
                        d.this.i.a(d.this.d(), 4.this.a.f, "Status Code: " + this.a.optInt("status"), CBError.CBImpressionError.NO_AD_FOUND);
                    } else {
                        if (this.a != null) {
                            4.this.a.A = false;
                            if (this.a.optString("type").equals("native")) {
                                d.this.a(4.this.a, a.b.NATIVE);
                            } else {
                                d.this.a(4.this.a, a.b.WEB);
                            }
                            d.this.a(4.this.a, this.a);
                            return;
                        }
                        d.this.i.a(d.this.d(), 4.this.a.f, "No response body", CBError.CBImpressionError.INVALID_RESPONSE);
                        d.this.a(4.this.a, CBError.CBImpressionError.INVALID_RESPONSE);
                    }
                } catch (Exception e) {
                    com.chartboost.sdk.Tracking.a.a(d.class, "sendRequest onSuccess", e);
                    d.this.a(4.this.a, CBError.CBImpressionError.INVALID_RESPONSE);
                }
            }
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar) {
            h.a(new 1(jSONObject));
        }

        class 2 implements Runnable {
            final aj a;
            final CBError b;

            2(aj ajVar, CBError cBError) {
                this.a = ajVar;
                this.b = cBError;
            }

            @Override
            public void run() {
                try {
                    4.this.a.A = false;
                    Object[] objArr = new Object[3];
                    objArr[0] = this.a.d();
                    objArr[1] = this.b.a().name();
                    objArr[2] = this.b.b() != null ? this.b.b() : "";
                    CBLogging.d("network failure", String.format("request %s failed with error %s: %s", objArr));
                    d.this.a(4.this.a, this.b.c());
                } catch (Exception e) {
                    com.chartboost.sdk.Tracking.a.a(d.class, "sendRequest callback onFailure Runnable.run", e);
                }
            }
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar, CBError cBError) {
            h.a(new 2(ajVar, cBError));
        }
    }

    protected final void a(aj ajVar, com.chartboost.sdk.Model.a aVar) {
        aVar.A = true;
        ajVar.a(new 4(aVar));
    }

    protected com.chartboost.sdk.Model.a c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.chartboost.sdk.Model.a) this.p.get(str);
    }

    protected void n(com.chartboost.sdk.Model.a aVar) {
        if (aVar != null) {
            this.p.remove(aVar.f);
        }
    }

    protected void o(com.chartboost.sdk.Model.a aVar) {
        if (aVar != null) {
            aVar.l = System.currentTimeMillis();
            this.p.put(aVar.f, aVar);
        }
    }

    public boolean d(String str) {
        return e(str) != null;
    }

    protected com.chartboost.sdk.Model.a e(String str) {
        com.chartboost.sdk.Model.a aVar;
        com.chartboost.sdk.Model.a aVar2 = (com.chartboost.sdk.Model.a) this.q.get(str);
        if (aVar2 == null || m(aVar2)) {
            if (this.m.isEmpty() || !this.m.containsKey(str) || (aVar = (com.chartboost.sdk.Model.a) this.m.get(str)) == null || m(aVar)) {
                return null;
            }
            return aVar;
        }
        return aVar2;
    }

    protected void f(String str) {
        CBLogging.a(getClass().getSimpleName(), "##### Removing impression-> " + d() + " at location" + str);
        this.q.remove(str);
    }

    protected void p(com.chartboost.sdk.Model.a aVar) {
        CBLogging.a(getClass().getSimpleName(), "##### Adding aimpression-> " + d() + " at location" + aVar.f);
        CBLogging.a(getClass().getSimpleName(), "##### Impression should cache:" + aVar.o);
        this.q.put(aVar.f, aVar);
    }

    protected final a a() {
        if (this.s == null) {
            this.s = b();
        }
        return this.s;
    }

    public Context c() {
        return this.f.k();
    }

    public void a(com.chartboost.sdk.Model.a aVar, String str) {
    }

    public a.b e() {
        return this.n;
    }

    public void a(com.chartboost.sdk.Model.a aVar, a.b bVar) {
        if (aVar != null) {
            aVar.b = bVar;
        }
        this.n = bVar;
    }
}
