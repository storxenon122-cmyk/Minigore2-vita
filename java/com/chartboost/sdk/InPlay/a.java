package com.chartboost.sdk.InPlay;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.c;
import com.chartboost.sdk.i;
import com.chartboost.sdk.impl.ab;
import com.chartboost.sdk.impl.ac;
import com.chartboost.sdk.impl.ad;
import com.chartboost.sdk.impl.af;
import com.chartboost.sdk.impl.ag;
import com.chartboost.sdk.impl.aj;
import com.chartboost.sdk.impl.ak;
import com.chartboost.sdk.impl.al;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class a {
    final c a;
    final af b;
    final AtomicReference c;
    private final ak f;
    volatile boolean e = false;
    private final ArrayList g = new ArrayList();
    final LinkedHashMap d = new LinkedHashMap(4);

    public a(c cVar, af afVar, ak akVar, AtomicReference atomicReference) {
        this.a = cVar;
        this.b = afVar;
        this.f = akVar;
        this.c = atomicReference;
    }

    public synchronized void a(String str) {
        if (!a() && !this.e) {
            a(str, true);
        }
    }

    private synchronized boolean a() {
        return this.g.size() == 4;
    }

    public synchronized boolean b(String str) {
        return this.g.size() > 0;
    }

    public synchronized CBInPlay c(String str) {
        CBInPlay cBInPlay;
        cBInPlay = null;
        if (this.g.size() > 0) {
            cBInPlay = (CBInPlay) this.g.get(0);
            this.g.remove(0);
        }
        if (!a() && !this.e) {
            a(str, true);
        }
        if (cBInPlay == null && i.c != null) {
            i.c.didFailToLoadInPlay(str, CBError.CBImpressionError.NO_AD_FOUND);
        }
        return cBInPlay;
    }

    private void a(String str, boolean z) {
        this.e = true;
        aj ajVar = new aj("/inplay/get", this.f);
        ajVar.a("raw", (Object) true);
        ajVar.a("cache", (Object) true);
        ajVar.a(ac.b.c);
        ajVar.a("location", str);
        ajVar.a(com.chartboost.sdk.Model.b.e);
        ajVar.a(new 1(str, z));
    }

    class 1 implements aj.a {
        final String a;
        final boolean b;

        1(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar) {
            a.this.e = false;
            if (jSONObject != null) {
                CBInPlay cBInPlay = new CBInPlay(a.this);
                cBInPlay.a(jSONObject);
                cBInPlay.b(jSONObject.optString("name"));
                if (!TextUtils.isEmpty(this.a)) {
                    cBInPlay.a(this.a);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icons");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("lg");
                    if (!strOptString.isEmpty()) {
                        if (a.this.d.get(strOptString) == null) {
                            b bVar = new b(a.this, null);
                            a aVar = new a(a.this, null);
                            bVar.c = cBInPlay;
                            bVar.b = strOptString;
                            bVar.a = this.b;
                            aVar.a = this.a;
                            a.this.b.a(strOptString, bVar, aVar);
                            return;
                        }
                        a.this.a(cBInPlay, strOptString, true);
                    }
                }
            }
        }

        @Override
        public void a(JSONObject jSONObject, aj ajVar, CBError cBError) {
            CBLogging.b("CBInPlayManager", "InPlay cache call failed" + cBError);
            a.this.e = false;
            if (i.c != null) {
                i.c.didFailToLoadInPlay(this.a, cBError != null ? cBError.c() : null);
            }
        }
    }

    private class b implements ag<Bitmap> {
        protected boolean a;
        protected String b;
        protected CBInPlay c;

        private b() {
        }

        b(a aVar, 1 r2) {
            this();
        }

        @Override
        public void a(Bitmap bitmap) {
            synchronized (a.this) {
                a.this.d.put(this.b, bitmap);
                a.this.a(this.c, this.b, this.a);
            }
        }
    }

    private class a implements ab {
        protected String a;

        private a() {
        }

        a(a aVar, 1 r2) {
            this();
        }

        @Override
        public void a(ad adVar) {
            CBLogging.b("CBInPlayManager", "Bitmap download failed " + adVar.a());
            if (i.c != null) {
                i.c.didFailToLoadInPlay(this.a, CBError.CBImpressionError.NETWORK_FAILURE);
            }
        }
    }

    synchronized void a(CBInPlay cBInPlay, String str, boolean z) {
        cBInPlay.a((Bitmap) this.d.get(str));
        this.g.add(cBInPlay);
        com.chartboost.sdk.a aVar = i.c;
        if (aVar != null && z) {
            aVar.didCacheInPlay(cBInPlay.getLocation());
        }
        if (!a() && !this.e) {
            a(cBInPlay.getLocation(), false);
        }
    }

    protected void a(CBInPlay cBInPlay) {
        JSONObject jSONObjectA = cBInPlay.a();
        aj ajVar = new aj("/inplay/show", this.f);
        ajVar.a("inplay-dictionary", (Object) jSONObjectA);
        ajVar.a("location", cBInPlay.getLocation());
        ajVar.j();
    }

    protected void b(CBInPlay cBInPlay) {
        String str;
        JSONObject jSONObjectA = cBInPlay.a();
        if (jSONObjectA != null) {
            String strOptString = jSONObjectA.optString("link");
            String strOptString2 = jSONObjectA.optString("deep-link");
            if (strOptString2.isEmpty()) {
                str = strOptString;
            } else {
                try {
                    if (!al.a(strOptString2)) {
                        strOptString2 = strOptString;
                    }
                    str = strOptString2;
                } catch (Exception e) {
                    CBLogging.b("CBInPlayManager", "Cannot open a url");
                    str = strOptString;
                }
            }
        } else {
            str = null;
        }
        c cVar = this.a;
        2 r5 = new 2(cVar, cBInPlay, jSONObjectA);
        if (!TextUtils.isEmpty(str)) {
            cVar.a((com.chartboost.sdk.Model.a) null, str, r5);
        } else {
            cVar.a().a(null, false, str, CBError.CBClickError.URI_INVALID, r5);
        }
    }

    class 2 implements c.a {
        final c a;
        final CBInPlay b;
        final JSONObject c;

        2(c cVar, CBInPlay cBInPlay, JSONObject jSONObject) {
            this.a = cVar;
            this.b = cBInPlay;
            this.c = jSONObject;
        }

        @Override
        public void a() {
            aj ajVarD = this.a.d();
            ajVarD.a("location", this.b.getLocation());
            ajVarD.a("to", this.c);
            ajVarD.a("cgn", this.c);
            ajVarD.a("creative", this.c);
            ajVarD.a("ad_id", this.c);
            ajVarD.a("type", this.c);
            ajVarD.a("more_type", this.c);
            ajVarD.j();
        }
    }
}
