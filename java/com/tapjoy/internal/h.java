package com.tapjoy.internal;

public final class h {
    public String a;
    public String b;
    public String c;
    public long d;
    public int e;
    public String f;
    public String g;

    public h(String str) {
        bs bsVarB = bs.b(str);
        bsVarB.h();
        while (bsVarB.j()) {
            String strL = bsVarB.l();
            if ("orderId".equals(strL)) {
                this.a = bsVarB.m();
            } else if ("packageName".equals(strL)) {
                this.b = bsVarB.m();
            } else if ("productId".equals(strL)) {
                this.c = bsVarB.m();
            } else if ("purchaseTime".equals(strL)) {
                this.d = bsVarB.q();
            } else if ("purchaseState".equals(strL)) {
                this.e = bsVarB.r();
            } else if ("developerPayload".equals(strL)) {
                this.f = bsVarB.m();
            } else if ("purchaseToken".equals(strL)) {
                this.g = bsVarB.m();
            } else {
                bsVarB.s();
            }
        }
        bsVarB.i();
    }
}
