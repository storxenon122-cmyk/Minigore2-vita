package com.chartboost.sdk.impl;

import android.content.SharedPreferences;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.Model.a;
import com.chartboost.sdk.d;
import com.chartboost.sdk.impl.ac;
import com.chartboost.sdk.impl.an;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class h extends com.chartboost.sdk.d {
    final e o;

    public h(b bVar, d dVar, com.chartboost.sdk.c cVar, af afVar, e eVar, ai aiVar, ak akVar, com.chartboost.sdk.h hVar, AtomicReference atomicReference, SharedPreferences sharedPreferences, com.chartboost.sdk.Tracking.a aVar, com.chartboost.sdk.e eVar2, am amVar) {
        super(bVar, dVar, cVar, afVar, aiVar, akVar, hVar, atomicReference, sharedPreferences, aVar, eVar2, amVar);
        this.o = eVar;
    }

    protected boolean b(com.chartboost.sdk.Model.a aVar, JSONObject jSONObject) {
        return jSONObject != null && jSONObject.optString("media-type").equals("video");
    }

    @Override
    protected void g(com.chartboost.sdk.Model.a aVar) {
        super.g(aVar);
    }

    @Override
    protected void a(com.chartboost.sdk.Model.a aVar, JSONObject jSONObject) {
        if (aVar.b == a.b.NATIVE) {
            if (b(aVar, jSONObject) && !this.a.b(jSONObject)) {
                CBLogging.b("CBInterstitial", "Video Media unavailable for the cached impression");
                a(aVar, CBError.CBImpressionError.VIDEO_UNAVAILABLE);
                return;
            } else {
                super.a(aVar, jSONObject);
                return;
            }
        }
        aVar.a(jSONObject);
        JSONObject jSONObjectA = com.chartboost.sdk.Libraries.d.a(jSONObject, "webview");
        if (jSONObjectA != null) {
            String strOptString = jSONObjectA.optString("template");
            if (!strOptString.isEmpty()) {
                aVar.j = strOptString;
            }
            this.b.a(aVar, jSONObjectA, aVar.o ? 1 : 2);
            return;
        }
        this.i.a(d(), aVar.f, "Empty", "Response is empty", true);
        CBLogging.b("CBInterstitial", "Response got from the server is empty");
        a(aVar, CBError.CBImpressionError.INVALID_RESPONSE);
    }

    @Override
    public void a(com.chartboost.sdk.Model.a aVar, String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectW = aVar.w();
        if (jSONObjectW != null && (jSONObjectOptJSONObject = jSONObjectW.optJSONObject("webview")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("template");
            if (jSONObjectW.optBoolean("prefetch_required")) {
                this.o.a();
            }
            aVar.j = strOptString;
            aVar.k = str;
            this.m.put(aVar.f, aVar);
            if (aVar.o) {
                a().d(aVar);
                aVar.d = a.e.CACHED;
                n(aVar);
                if (aVar.n) {
                    a(aVar.f);
                    return;
                }
                return;
            }
            super.a(aVar, aVar.w());
        }
    }

    @Override
    protected com.chartboost.sdk.Model.a a(String str, boolean z) {
        return new com.chartboost.sdk.Model.a(this, a.a.INTERSTITIAL, this.h, z, str, false, e());
    }

    @Override
    protected aj e(com.chartboost.sdk.Model.a aVar) {
        com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) this.g.get();
        if (!cVar.u) {
            aVar.b = a.b.NATIVE;
            aj ajVar = new aj("/interstitial/get", this.e);
            ajVar.a("local-videos", this.a.c());
            ajVar.a(ac.b.HIGH);
            ajVar.a(com.chartboost.sdk.Model.b.h);
            ajVar.a("location", aVar.f);
            if (aVar.o) {
                ajVar.a("cache", "1");
                return ajVar;
            }
            return ajVar;
        }
        aVar.b = a.b.WEB;
        JSONObject jSONObjectB = this.a.b();
        an anVar = new an(cVar.D, this.e);
        anVar.a("cache_assets", jSONObjectB, an.a.AD);
        anVar.a(ac.b.HIGH);
        anVar.a("location", aVar.f, an.a.AD);
        if (aVar.o) {
            anVar.a("cache", true, an.a.AD);
        } else {
            anVar.a("cache", false, an.a.AD);
        }
        anVar.a(com.chartboost.sdk.Model.b.h);
        return anVar;
    }

    @Override
    protected void i(com.chartboost.sdk.Model.a aVar) {
        if (aVar.g != a.c.INTERSTITIAL_VIDEO && aVar.b != a.b.WEB) {
            super.i(aVar);
        }
    }

    class 1 implements d.a {
        1() {
        }

        @Override
        public void a(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didClickInterstitial(aVar.f);
            }
        }

        @Override
        public void b(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didCloseInterstitial(aVar.f);
            }
        }

        @Override
        public void c(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didDismissInterstitial(aVar.f);
            }
        }

        @Override
        public void d(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didCacheInterstitial(aVar.f);
            }
        }

        @Override
        public void a(com.chartboost.sdk.Model.a aVar, CBError.CBImpressionError cBImpressionError) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didFailToLoadInterstitial(aVar.f, cBImpressionError);
            }
        }

        @Override
        public void e(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didDisplayInterstitial(aVar.f);
            }
        }

        @Override
        public boolean f(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                return com.chartboost.sdk.i.c.shouldDisplayInterstitial(aVar.f);
            }
            return true;
        }

        @Override
        public boolean g(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                return com.chartboost.sdk.i.c.shouldRequestInterstitial(aVar.f);
            }
            return true;
        }

        @Override
        public boolean h(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                return com.chartboost.sdk.i.t;
            }
            return true;
        }
    }

    @Override
    protected d.a b() {
        return new 1();
    }

    @Override
    protected aj l(com.chartboost.sdk.Model.a aVar) {
        return new aj("/interstitial/show", this.e);
    }

    @Override
    public String d() {
        return String.format("%s-%s", "interstitial", com.chartboost.sdk.b.a((com.chartboost.sdk.Model.c) this.g.get()));
    }
}
