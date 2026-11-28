package com.fyber.utils;

import android.net.Uri;
import android.util.SparseArray;
import com.fyber.utils.i;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class u {
    private static SparseArray a;
    private String b;
    private com.fyber.a.a c;
    private String d;
    private String e;
    private Map f;
    private boolean g = false;
    private boolean h = false;
    private boolean i = true;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;

    private u(String str, com.fyber.a.a aVar) {
        this.b = str;
        this.c = aVar;
    }

    public final u a(Map map) {
        if (map != null) {
            g().putAll(map);
        }
        return this;
    }

    public final u a(String str, String str2) {
        if (StringUtils.notNullNorEmpty(str)) {
            g().put(str, str2);
        }
        return this;
    }

    public final u a() {
        this.g = true;
        return this;
    }

    public final u b() {
        this.h = true;
        return this;
    }

    public final u a(boolean z) {
        this.i = z;
        return this;
    }

    public final u c() {
        this.k = true;
        this.j = true;
        return this;
    }

    public final u d() {
        this.l = true;
        return this;
    }

    public final u a(String str) {
        this.d = str;
        return this;
    }

    public final u b(String str) {
        this.e = str;
        return this;
    }

    public final u e() {
        this.m = true;
        return this;
    }

    public final String f() {
        HashMap map = new HashMap();
        a(map, 6);
        if (o.b(this.f)) {
            map.putAll(this.f);
        }
        map.put("appid", this.c.a());
        if (this.i) {
            map.put("uid", this.c.b());
        }
        a(map, 0);
        a(map, 2);
        a(map, 1);
        if (this.e != null) {
            map.put("placement_id", this.e);
        }
        if (this.g) {
            a(map, 3);
        }
        if (this.h) {
            a(map, 4);
        }
        if (this.j) {
            map.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        }
        a(map, 5);
        if (StringUtils.notNullNorEmpty(this.d)) {
            map.put("request_id", this.d);
        } else if (this.l) {
            map.put("request_id", UUID.randomUUID().toString());
        }
        Uri.Builder builderBuildUpon = Uri.parse(this.b).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue() != null ? (String) entry.getValue() : "");
        }
        if (this.k) {
            String strC = this.c.c();
            if (StringUtils.notNullNorEmpty(strC)) {
                builderBuildUpon.appendQueryParameter("signature", s.a(map, strC));
            } else {
                FyberLogger.d("UrlBuilder", "It was impossible to add the signature, the SecretKey has not been provided");
            }
        }
        if (this.m) {
            builderBuildUpon.scheme("http");
        }
        return builderBuildUpon.build().toString();
    }

    private static void a(Map map, int i) {
        p pVar = (p) a.get(i);
        if (pVar != null) {
            map.putAll(pVar.a());
        }
    }

    private Map g() {
        if (this.f == null) {
            this.f = new HashMap();
        }
        return this.f;
    }

    public static u a(String str, com.fyber.a.a aVar) {
        return new u(str, aVar);
    }

    static {
        SparseArray sparseArray = new SparseArray(7);
        sparseArray.put(6, new h());
        sparseArray.put(3, new i.e());
        sparseArray.put(4, new i.d());
        sparseArray.put(5, new i.c());
        sparseArray.put(2, new i.b());
        sparseArray.put(1, new i.a());
        sparseArray.put(0, new q());
        a = sparseArray;
    }
}
