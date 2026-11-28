package com.tapjoy.internal;

final class gw extends go implements fp {
    public static final bn a = new 1();
    private final String b;
    private final String c;

    gw(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final String b() {
        return this.c;
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            String strC = "";
            String strC2 = "";
            bsVar.h();
            while (bsVar.j()) {
                String strL = bsVar.l();
                if ("campaign_id".equals(strL)) {
                    strC = bsVar.c("");
                } else if ("product_id".equals(strL)) {
                    strC2 = bsVar.c("");
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return new gw(strC, strC2);
        }
    }
}
