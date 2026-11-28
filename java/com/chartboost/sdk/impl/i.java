package com.chartboost.sdk.impl;

import android.content.SharedPreferences;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.Model.a;
import com.chartboost.sdk.d;
import com.chartboost.sdk.impl.ac;
import com.chartboost.sdk.impl.an;
import com.chartboost.sdk.impl.bg;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

public class i extends h {
    public i(b bVar, d dVar, com.chartboost.sdk.c cVar, af afVar, e eVar, ai aiVar, ak akVar, com.chartboost.sdk.h hVar, AtomicReference atomicReference, SharedPreferences sharedPreferences, com.chartboost.sdk.Tracking.a aVar, com.chartboost.sdk.e eVar2, am amVar) {
        super(bVar, dVar, cVar, afVar, eVar, aiVar, akVar, hVar, atomicReference, sharedPreferences, aVar, eVar2, amVar);
    }

    @Override
    protected boolean b(com.chartboost.sdk.Model.a aVar, JSONObject jSONObject) {
        return true;
    }

    @Override
    protected com.chartboost.sdk.Model.a a(String str, boolean z) {
        return new com.chartboost.sdk.Model.a(this, a.a.REWARDED_VIDEO, this.h, z, str, false, e());
    }

    @Override
    protected aj e(com.chartboost.sdk.Model.a aVar) {
        com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) this.g.get();
        if (!cVar.u) {
            aVar.b = a.b.NATIVE;
            JSONArray jSONArrayC = this.a.c();
            aj ajVar = new aj("/reward/get", this.e);
            ajVar.a("local-videos", jSONArrayC);
            ajVar.a(ac.b.HIGH);
            ajVar.a("location", aVar.f);
            if (aVar.o) {
                ajVar.a("cache", "1");
            }
            ajVar.a(com.chartboost.sdk.Model.b.b);
            return ajVar;
        }
        aVar.b = a.b.WEB;
        JSONObject jSONObjectB = this.a.b();
        an anVar = new an(cVar.F, this.e);
        anVar.a("cache_assets", jSONObjectB, an.a.AD);
        anVar.a(ac.b.HIGH);
        anVar.a(com.chartboost.sdk.Model.b.h);
        anVar.a("location", aVar.f, an.a.AD);
        if (aVar.o) {
            anVar.a("cache", true, an.a.AD);
        } else {
            anVar.a("cache", false, an.a.AD);
        }
        return anVar;
    }

    @Override
    public aj l(com.chartboost.sdk.Model.a aVar) {
        aj ajVarL = super.l(aVar);
        ajVarL.a("/reward/show");
        return ajVarL;
    }

    @Override
    protected void i(com.chartboost.sdk.Model.a aVar) {
    }

    @Override
    public void h(com.chartboost.sdk.Model.a aVar) {
        JSONObject jSONObjectA = com.chartboost.sdk.Libraries.d.a(aVar.w(), "ux", "pre-popup");
        if (jSONObjectA != null && !jSONObjectA.optString("title").isEmpty() && !jSONObjectA.optString("text").isEmpty() && !jSONObjectA.optString("confirm").isEmpty() && !jSONObjectA.optString("cancel").isEmpty() && c() != null) {
            this.l.post(new 1(jSONObjectA, aVar));
        } else {
            q(aVar);
        }
    }

    class 1 implements Runnable {
        final JSONObject a;
        final com.chartboost.sdk.Model.a b;

        1(JSONObject jSONObject, com.chartboost.sdk.Model.a aVar) {
            this.a = jSONObject;
            this.b = aVar;
        }

        @Override
        public void run() {
            try {
                bg.a aVar = (bg.a) com.chartboost.sdk.g.a().a(new bg.a());
                aVar.a(this.a.optString("title")).b(this.a.optString("text")).d(this.a.optString("confirm")).c(this.a.optString("cancel"));
                aVar.a(i.this.c(), new 1());
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(i.class, "preShow Runnable.run", e);
            }
        }

        class 1 extends bg.b {
            1() {
            }

            @Override
            public void a(bg bgVar) {
                i.this.a(1.this.b, CBError.CBImpressionError.USER_CANCELLATION);
            }

            @Override
            public void a(bg bgVar, int i) {
                if (i == 1) {
                    i.this.q(1.this.b);
                } else {
                    i.this.a(1.this.b, CBError.CBImpressionError.USER_CANCELLATION);
                }
            }
        }
    }

    void q(com.chartboost.sdk.Model.a aVar) {
        super.h(aVar);
    }

    protected void r(com.chartboost.sdk.Model.a aVar) {
        JSONObject jSONObjectA = com.chartboost.sdk.Libraries.d.a(aVar.w(), "ux", "post-popup");
        if (jSONObjectA != null && !jSONObjectA.optString("title").isEmpty() && !jSONObjectA.optString("text").isEmpty() && !jSONObjectA.optString("confirm").isEmpty() && c() != null && aVar.u) {
            this.l.post(new 2(jSONObjectA));
        }
    }

    class 2 implements Runnable {
        final JSONObject a;

        2(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override
        public void run() {
            bg.a aVar = (bg.a) com.chartboost.sdk.g.a().a(new bg.a());
            aVar.a(this.a.optString("title")).b(this.a.optString("text")).c(this.a.optString("confirm"));
            aVar.a(i.this.c(), new 1());
        }

        class 1 extends bg.b {
            1() {
            }

            @Override
            public void a(bg bgVar, int i) {
                CBLogging.c("CBRewardedVideo", "post-popup dismissed");
            }
        }
    }

    class 3 implements d.a {
        3() {
        }

        @Override
        public void a(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didClickRewardedVideo(aVar.f);
            }
        }

        @Override
        public void b(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didCloseRewardedVideo(aVar.f);
            }
        }

        @Override
        public void c(com.chartboost.sdk.Model.a aVar) {
            i.this.r(aVar);
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didDismissRewardedVideo(aVar.f);
            }
        }

        @Override
        public void d(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didCacheRewardedVideo(aVar.f);
            }
        }

        @Override
        public void a(com.chartboost.sdk.Model.a aVar, CBError.CBImpressionError cBImpressionError) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didFailToLoadRewardedVideo(aVar.f, cBImpressionError);
            }
        }

        @Override
        public void e(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                com.chartboost.sdk.i.c.didDisplayRewardedVideo(aVar.f);
            }
        }

        @Override
        public boolean f(com.chartboost.sdk.Model.a aVar) {
            if (com.chartboost.sdk.i.c != null) {
                return com.chartboost.sdk.i.c.shouldDisplayRewardedVideo(aVar.f);
            }
            return true;
        }

        @Override
        public boolean g(com.chartboost.sdk.Model.a aVar) {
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
    public d.a b() {
        return new 3();
    }

    @Override
    public String d() {
        return String.format("%s-%s", "rewarded-video", com.chartboost.sdk.b.a((com.chartboost.sdk.Model.c) this.g.get()));
    }
}
