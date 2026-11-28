package com.tapjoy.internal;

public final class g {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;

    public g(String str) {
        bs bsVarB = bs.b(str);
        bsVarB.h();
        while (bsVarB.j()) {
            String strL = bsVarB.l();
            if ("productId".equals(strL)) {
                this.a = bsVarB.m();
            } else if ("type".equals(strL)) {
                this.b = bsVarB.m();
            } else if ("price".equals(strL)) {
                this.c = bsVarB.m();
            } else if ("title".equals(strL)) {
                this.d = bsVarB.m();
            } else if ("description".equals(strL)) {
                this.e = bsVarB.m();
            } else if ("price_currency_code".equals(strL)) {
                this.f = bsVarB.m();
            } else if ("price_amount_micros".equals(strL)) {
                this.g = bsVarB.q();
            } else {
                bsVarB.s();
            }
        }
        bsVarB.i();
    }
}
