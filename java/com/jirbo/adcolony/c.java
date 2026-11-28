package com.jirbo.adcolony;

import android.os.Build;
import com.jirbo.adcolony.ADCData;
import com.jirbo.adcolony.n;

class c {
    static String d = "https://androidads23.adcolony.com/configure";
    String A;
    String B;
    String C;
    String D;
    String E;
    String F;
    String G;
    String H;
    String I;
    String J;
    String K;
    String L;
    String M;
    String N;
    String O;
    boolean P;
    boolean Q;
    d a;
    String i;
    ADCData.g k;
    String l;
    String[] m;
    n.ad n;
    n.a o;
    String v;
    String w;
    ADCData.c x;
    String y;
    String b = "2.3.7";
    String c = "1.1.1";
    int e = 300;
    int f = 0;
    boolean g = false;
    boolean h = false;
    ADCData.g j = new ADCData.g();
    double p = 0.0d;
    String q = "android";
    String r = "android_native";
    String s = "1.0";
    String t = "google";
    boolean u = false;
    String z = "";

    c(d dVar) {
        this.a = dVar;
    }

    void a(String str) {
        if (str == null) {
            str = "";
        }
        for (String str2 : str.split(",")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                if (str3.equals("version")) {
                    this.s = str4;
                } else if (str3.equals("store")) {
                    if (str4.toLowerCase().equals("google") || str4.toLowerCase().equals("amazon")) {
                        this.t = str4;
                    } else {
                        throw new AdColonyException("Origin store in client options must be set to either 'google' or 'amazon'");
                    }
                } else if (str3.equals("skippable")) {
                    this.u = false;
                }
            } else if (strArrSplit[0].equals("skippable")) {
                this.u = false;
            }
        }
    }

    void a() {
        while (!AdColony.c && this.f < 60) {
            try {
                this.f++;
                Thread.sleep(50L);
            } catch (Exception e) {
            }
        }
        this.f = 0;
        this.a.g.a();
        this.M = a(g.a, "");
        this.P = g.b;
        this.v = a(g.a(), "");
        this.w = !this.M.equals("") ? "" : a(aa.b(this.v), "");
        this.y = a(g.b(), "");
        if (this.A == null) {
            this.A = a(g.e(), "");
        }
        this.B = a(g.l(), "");
        this.C = a(g.m(), "");
        this.G = a(g.j(), "en");
        this.H = a(g.n(), "");
        this.I = a(g.o(), "");
        this.L = a("" + Build.VERSION.SDK_INT, "");
        this.E = a(g.h(), "");
        this.F = "";
        this.J = a("" + g.c(), "");
        this.K = a("" + g.d(), "");
        this.Q = aa.d() && aa.e();
        a.ak = this.I;
        a.al = this.b;
        if (a.m) {
            this.D = "tablet";
        } else {
            this.D = "phone";
        }
        this.x = new ADCData.c();
        if (aa.a("com.android.vending") || aa.a("com.android.market")) {
            this.x.a("google");
        }
        if (aa.a("com.amazon.venezia")) {
            this.x.a("amazon");
        }
        if (l.b.f) {
            l.b.a("sdk_version:").b((Object) this.b);
            l.b.a("ad_manifest_url:").b((Object) d);
            l.b.a("app_id:").b((Object) this.l);
            l.b.a("zone_ids:").b(this.m);
            l.b.a("os_name:").b((Object) this.q);
            l.b.a("sdk_type:").b((Object) this.r);
            l.b.a("app_version:").b((Object) this.s);
            l.b.a("origin_store:").b((Object) this.t);
            l.b.a("skippable:").b(this.u);
            l.b.a("android_id:").b((Object) this.v);
            l.b.a("android_id_sha1:").b((Object) this.w);
            l.b.a("available_stores:").b(this.x);
            l.b.a("carrier_name:").b((Object) this.y);
            l.b.a("custom_id:").b((Object) this.z);
            l.b.a("device_id:").b((Object) this.A);
            l.b.a("device_manufacturer:").b((Object) this.B);
            l.b.a("device_model:").b((Object) this.C);
            l.b.a("device_type:").b((Object) this.D);
            l.b.a("imei:").b((Object) this.E);
            l.b.a("imei_sha1:").b((Object) this.F);
            l.b.a("language:").b((Object) this.G);
            l.b.a("open_udid:").b((Object) this.H);
            l.b.a("os_version:").b((Object) this.I);
        }
        ADCData.g gVar = new ADCData.g();
        gVar.b("os_name", this.q);
        gVar.b("os_version", this.I);
        gVar.b("device_api", this.L);
        gVar.b("app_version", this.s);
        gVar.b("android_id_sha1", this.w);
        gVar.b("device_id", this.A);
        gVar.b("open_udid", this.H);
        gVar.b("device_type", this.D);
        gVar.b("ln", this.G);
        gVar.b("device_brand", this.B);
        gVar.b("device_model", this.C);
        gVar.b("screen_width", g.f());
        gVar.b("screen_height", g.g());
        gVar.b("sdk_type", this.r);
        gVar.b("sdk_version", this.b);
        gVar.b("origin_store", this.t);
        gVar.a("available_stores", (ADCData.i) this.x);
        gVar.b("imei_sha1", this.F);
        gVar.b("memory_class", this.J);
        gVar.b("memory_used_mb", this.K);
        gVar.b("advertiser_id", this.M);
        gVar.b("limit_tracking", this.P);
        gVar.b("immersion", this.Q);
        this.k = gVar;
        this.a.f.a();
        this.a.c.a();
        this.a.d.a();
        this.a.b.a();
        this.a.e.a();
        this.h = true;
        a.l.b.i.o = new n.ag();
        this.a.b.h();
        if (this.a.b.i.i == null || this.a.b.i.i.equals("")) {
            this.a.b.i.i = "all";
        }
        if (this.a.b.i.j == null || this.a.b.i.j.equals("")) {
            this.a.b.i.j = "all";
        }
    }

    String a(String str, String str2) {
        return str != null ? str : str2;
    }

    void b(String str) {
        a(str, (n.a) null);
    }

    void a(String str, n.a aVar) {
        this.n = this.a.b.i.o.a(str);
        if (this.n != null) {
            if (aVar == null) {
                this.o = this.n.k();
            } else {
                this.o = aVar;
            }
            if (this.o != null) {
                o oVar = this.a.c;
                n.ac acVar = this.o.z;
                this.j.b("video_enabled", acVar.a);
                this.j.b("video_filepath", acVar.b());
                this.j.b("video_width", acVar.b);
                this.j.b("video_height", acVar.c);
                this.j.b("video_duration", acVar.k);
                this.j.b("engagement_delay", acVar.m.e);
                this.j.b("skip_delay", acVar.l.e);
                this.j.b("browser_close_image_normal", oVar.b(this.o.v.k.f));
                this.j.b("browser_close_image_down", oVar.b(this.o.v.k.h));
                this.j.b("browser_reload_image_normal", oVar.b(this.o.v.m.f));
                this.j.b("browser_reload_image_down", oVar.b(this.o.v.m.h));
                this.j.b("browser_back_image_normal", oVar.b(this.o.v.j.f));
                this.j.b("browser_back_image_down", oVar.b(this.o.v.j.h));
                this.j.b("browser_forward_image_normal", oVar.b(this.o.v.l.f));
                this.j.b("browser_forward_image_down", oVar.b(this.o.v.l.h));
                this.j.b("browser_stop_image_normal", oVar.b(this.o.v.i.f));
                this.j.b("browser_stop_image_down", oVar.b(this.o.v.i.h));
                this.j.b("browser_glow_button", oVar.b(this.o.v.a));
                this.j.b("browser_icon", oVar.b(this.o.v.h.d));
                this.j.b("mute", oVar.b(this.o.A.j.d));
                this.j.b("unmute", oVar.b(this.o.A.k.d));
                this.j.b("poster_image", oVar.b(this.o.A.g.a));
                this.j.b("thumb_image", oVar.b(this.o.A.f.a));
                this.j.b("advertiser_name", this.o.A.c);
                this.j.b("description", this.o.A.d);
                this.j.b("title", this.o.A.e);
                this.j.b("click_to_install", this.o.A.g.c.equals("install"));
                this.j.b("store_url", this.o.A.g.d);
                this.j.b("native_engagement_enabled", this.o.A.h.a);
                this.j.b("native_engagement_type", this.o.A.h.c);
                this.j.b("native_engagement_command", this.o.A.h.e);
                this.j.b("native_engagement_label", this.o.A.h.d);
                this.j.b("skip_video_image_normal", oVar.b(acVar.l.f));
                this.j.b("skip_video_image_down", oVar.b(acVar.l.h));
                this.j.b("engagement_image_normal", oVar.b(acVar.m.f));
                this.j.b("engagement_image_down", oVar.b(acVar.m.h));
                this.j.b("engagement_height", acVar.m.c);
                this.j.b("image_overlay_enabled", acVar.n.a);
                this.j.b("image_overlay_filepath", oVar.b(acVar.n.f));
                this.j.b("haptics_enabled", acVar.o.a);
                this.j.b("haptics_filepath", oVar.b(acVar.o.c));
                this.j.b("v4iap_enabled", this.o.B.c);
                this.j.b("product_id", this.o.B.a);
                this.j.b("in_progress", this.o.B.b);
                b();
            }
        }
    }

    void c(String str) {
        this.n = this.a.b.i.o.a(str);
        this.o = this.n.k();
        o oVar = this.a.c;
        n.ac acVar = this.o.z;
        this.j.b("video_enabled", acVar.a);
        this.j.b("video_filepath", acVar.b());
        this.j.b("video_width", acVar.b);
        this.j.b("video_height", acVar.c);
        this.j.b("video_duration", acVar.k);
        a.q = acVar.k;
        this.j.b("engagement_delay", acVar.m.e);
        this.j.b("skip_delay", acVar.l.e);
        b();
        n.c cVar = this.o.w;
        this.j.b("pre_popup_bg", oVar.b(cVar.b.d.e));
        this.j.b("v4vc_logo", oVar.b(cVar.b.d.l.d));
        this.j.b("no_button_normal", oVar.b(cVar.b.d.n.f));
        this.j.b("no_button_down", oVar.b(cVar.b.d.n.h));
        this.j.b("yes_button_normal", oVar.b(cVar.b.d.m.f));
        this.j.b("yes_button_down", oVar.b(cVar.b.d.m.h));
        this.j.b("done_button_normal", oVar.b(cVar.c.d.m.f));
        this.j.b("done_button_down", oVar.b(cVar.c.d.m.h));
        this.j.b("browser_close_image_normal", oVar.b(this.o.v.k.f));
        this.j.b("browser_close_image_down", oVar.b(this.o.v.k.h));
        this.j.b("browser_reload_image_normal", oVar.b(this.o.v.m.f));
        this.j.b("browser_reload_image_down", oVar.b(this.o.v.m.h));
        this.j.b("browser_back_image_normal", oVar.b(this.o.v.j.f));
        this.j.b("browser_back_image_down", oVar.b(this.o.v.j.h));
        this.j.b("browser_forward_image_normal", oVar.b(this.o.v.l.f));
        this.j.b("browser_forward_image_down", oVar.b(this.o.v.l.h));
        this.j.b("browser_stop_image_normal", oVar.b(this.o.v.i.f));
        this.j.b("browser_stop_image_down", oVar.b(this.o.v.i.h));
        this.j.b("browser_glow_button", oVar.b(this.o.v.a));
        this.j.b("browser_icon", oVar.b(this.o.v.h.d));
        this.j.b("skip_video_image_normal", oVar.b(acVar.l.f));
        this.j.b("skip_video_image_down", oVar.b(acVar.l.h));
        this.j.b("engagement_image_normal", oVar.b(acVar.m.f));
        this.j.b("engagement_image_down", oVar.b(acVar.m.h));
        this.j.b("engagement_height", acVar.m.c);
        this.j.b("image_overlay_enabled", acVar.n.a);
        this.j.b("image_overlay_filepath", oVar.b(acVar.n.f));
        this.j.b("haptics_enabled", acVar.o.a);
        this.j.b("haptics_filepath", oVar.b(acVar.o.c));
        this.j.b("v4iap_enabled", this.o.B.c);
        this.j.b("product_id", this.o.B.a);
        this.j.b("in_progress", this.o.B.b);
    }

    void b() {
        n.x xVar = this.o.y.h;
        n.j jVar = this.o.y.i;
        o oVar = this.a.c;
        if (!this.o.y.d) {
            this.j.b("end_card_enabled", this.o.y.d);
            return;
        }
        if (jVar.a()) {
            a.ad = true;
            a.ai = jVar.g;
            a.aj = oVar.b(jVar.f.b);
            this.j.b("close_image_normal", oVar.b(jVar.j.f));
            this.j.b("close_image_down", oVar.b(jVar.j.h));
            this.j.b("reload_image_normal", oVar.b(jVar.i.f));
            this.j.b("reload_image_down", oVar.b(jVar.i.h));
        } else {
            a.ad = false;
            this.j.b("end_card_filepath", oVar.b(xVar.d));
            this.j.b("info_image_normal", oVar.b(xVar.f.f));
            this.j.b("info_image_down", oVar.b(xVar.f.h));
            this.j.b("info_url", xVar.f.j);
            this.j.b("replay_image_normal", oVar.b(xVar.h.f));
            this.j.b("replay_image_down", oVar.b(xVar.h.h));
            this.j.b("continue_image_normal", oVar.b(xVar.i.f));
            this.j.b("continue_image_down", oVar.b(xVar.i.h));
            this.j.b("download_image_normal", oVar.b(xVar.g.f));
            this.j.b("download_image_down", oVar.b(xVar.g.h));
            this.j.b("download_url", xVar.g.j);
        }
        n.ac acVar = this.o.z;
        this.j.b("end_card_enabled", this.o.y.d);
        this.j.b("load_timeout_enabled", this.o.y.i.c);
        this.j.b("load_timeout", this.o.y.i.b);
        this.j.b("hardware_acceleration_disabled", this.a.b.i.e);
    }
}
