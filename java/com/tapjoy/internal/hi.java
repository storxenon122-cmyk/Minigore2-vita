package com.tapjoy.internal;

import java.util.Map;

public abstract class hi extends ce {
    @Override
    public final String b() {
        return "POST";
    }

    @Override
    public final String d() {
        return "application/json";
    }

    @Override
    public Map e() {
        Map mapE = super.e();
        fz fzVarA = fz.a();
        mapE.put("sdk_ver", fzVarA.m + "/Android");
        mapE.put("api_key", fzVarA.l);
        if (fw.a) {
            mapE.put("debug", true);
        }
        return mapE;
    }

    @Override
    public Object f() throws Exception {
        try {
            return super.f();
        } catch (Exception e) {
            new Object[1][0] = this;
            throw e;
        }
    }

    @Override
    public Object a(bs bsVar) {
        bsVar.s();
        return null;
    }
}
