package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class eg extends dl {
    public static final dn c = new b();
    public static final Integer d = 1;
    public static final Double e = Double.valueOf(0.0d);
    public static final Integer f = 0;
    public static final Long g = 0L;
    public final String h;
    public final Integer i;
    public final Double j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Integer p;
    public final Long q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;

    public eg(String str, Integer num, Double d2, String str2, String str3, String str4, String str5, String str6, Integer num2, Long l, String str7, String str8, String str9, String str10, hu huVar) {
        super(c, huVar);
        this.h = str;
        this.i = num;
        this.j = d2;
        this.k = str2;
        this.l = str3;
        this.m = str4;
        this.n = str5;
        this.o = str6;
        this.p = num2;
        this.q = l;
        this.r = str7;
        this.s = str8;
        this.t = str9;
        this.u = str10;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof eg)) {
            return false;
        }
        eg egVar = (eg) other;
        return a().equals(egVar.a()) && this.h.equals(egVar.h) && ds.a(this.i, egVar.i) && ds.a(this.j, egVar.j) && ds.a(this.k, egVar.k) && ds.a(this.l, egVar.l) && ds.a(this.m, egVar.m) && ds.a(this.n, egVar.n) && ds.a(this.o, egVar.o) && ds.a(this.p, egVar.p) && ds.a(this.q, egVar.q) && ds.a(this.r, egVar.r) && ds.a(this.s, egVar.s) && ds.a(this.t, egVar.t) && ds.a(this.u, egVar.u);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((this.t != null ? this.t.hashCode() : 0) + (((this.s != null ? this.s.hashCode() : 0) + (((this.r != null ? this.r.hashCode() : 0) + (((this.q != null ? this.q.hashCode() : 0) + (((this.p != null ? this.p.hashCode() : 0) + (((this.o != null ? this.o.hashCode() : 0) + (((this.n != null ? this.n.hashCode() : 0) + (((this.m != null ? this.m.hashCode() : 0) + (((this.l != null ? this.l.hashCode() : 0) + (((this.k != null ? this.k.hashCode() : 0) + (((this.j != null ? this.j.hashCode() : 0) + (((this.i != null ? this.i.hashCode() : 0) + (((a().hashCode() * 37) + this.h.hashCode()) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37) + (this.u != null ? this.u.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", productId=").append(this.h);
        if (this.i != null) {
            sb.append(", productQuantity=").append(this.i);
        }
        if (this.j != null) {
            sb.append(", productPrice=").append(this.j);
        }
        if (this.k != null) {
            sb.append(", productPriceCurrency=").append(this.k);
        }
        if (this.l != null) {
            sb.append(", productType=").append(this.l);
        }
        if (this.m != null) {
            sb.append(", productTitle=").append(this.m);
        }
        if (this.n != null) {
            sb.append(", productDescription=").append(this.n);
        }
        if (this.o != null) {
            sb.append(", transactionId=").append(this.o);
        }
        if (this.p != null) {
            sb.append(", transactionState=").append(this.p);
        }
        if (this.q != null) {
            sb.append(", transactionDate=").append(this.q);
        }
        if (this.r != null) {
            sb.append(", campaignId=").append(this.r);
        }
        if (this.s != null) {
            sb.append(", currencyPrice=").append(this.s);
        }
        if (this.t != null) {
            sb.append(", receipt=").append(this.t);
        }
        if (this.u != null) {
            sb.append(", signature=").append(this.u);
        }
        return sb.replace(0, 2, "Purchase{").append('}').toString();
    }

    public static final class a extends dl.a {
        public String c;
        public Integer d;
        public Double e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public Integer k;
        public Long l;
        public String m;
        public String n;
        public String o;
        public String p;

        public final eg b() {
            if (this.c == null) {
                throw ds.a(this.c, "productId");
            }
            return new eg(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            eg egVar = (eg) obj;
            return (egVar.t != null ? dn.p.a(13, egVar.t) : 0) + dn.p.a(1, egVar.h) + (egVar.i != null ? dn.d.a(2, egVar.i) : 0) + (egVar.j != null ? dn.o.a(3, egVar.j) : 0) + (egVar.k != null ? dn.p.a(4, egVar.k) : 0) + (egVar.l != null ? dn.p.a(5, egVar.l) : 0) + (egVar.m != null ? dn.p.a(6, egVar.m) : 0) + (egVar.n != null ? dn.p.a(7, egVar.n) : 0) + (egVar.o != null ? dn.p.a(8, egVar.o) : 0) + (egVar.p != null ? dn.d.a(9, egVar.p) : 0) + (egVar.q != null ? dn.i.a(10, egVar.q) : 0) + (egVar.r != null ? dn.p.a(11, egVar.r) : 0) + (egVar.s != null ? dn.p.a(12, egVar.s) : 0) + (egVar.u != null ? dn.p.a(14, egVar.u) : 0) + egVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            eg egVar = (eg) obj;
            dn.p.a(dpVar, 1, egVar.h);
            if (egVar.i != null) {
                dn.d.a(dpVar, 2, egVar.i);
            }
            if (egVar.j != null) {
                dn.o.a(dpVar, 3, egVar.j);
            }
            if (egVar.k != null) {
                dn.p.a(dpVar, 4, egVar.k);
            }
            if (egVar.l != null) {
                dn.p.a(dpVar, 5, egVar.l);
            }
            if (egVar.m != null) {
                dn.p.a(dpVar, 6, egVar.m);
            }
            if (egVar.n != null) {
                dn.p.a(dpVar, 7, egVar.n);
            }
            if (egVar.o != null) {
                dn.p.a(dpVar, 8, egVar.o);
            }
            if (egVar.p != null) {
                dn.d.a(dpVar, 9, egVar.p);
            }
            if (egVar.q != null) {
                dn.i.a(dpVar, 10, egVar.q);
            }
            if (egVar.r != null) {
                dn.p.a(dpVar, 11, egVar.r);
            }
            if (egVar.s != null) {
                dn.p.a(dpVar, 12, egVar.s);
            }
            if (egVar.t != null) {
                dn.p.a(dpVar, 13, egVar.t);
            }
            if (egVar.u != null) {
                dn.p.a(dpVar, 14, egVar.u);
            }
            dpVar.a(egVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, eg.class);
        }

        @Override
        public final Object a(do doVar) {
            a aVar = new a();
            long jA = doVar.a();
            while (true) {
                int iB = doVar.b();
                if (iB == -1) {
                    doVar.a(jA);
                    return aVar.b();
                }
                switch (iB) {
                    case 1:
                        aVar.c = (String) dn.p.a(doVar);
                        break;
                    case 2:
                        aVar.d = (Integer) dn.d.a(doVar);
                        break;
                    case 3:
                        aVar.e = (Double) dn.o.a(doVar);
                        break;
                    case 4:
                        aVar.f = (String) dn.p.a(doVar);
                        break;
                    case 5:
                        aVar.g = (String) dn.p.a(doVar);
                        break;
                    case 6:
                        aVar.h = (String) dn.p.a(doVar);
                        break;
                    case 7:
                        aVar.i = (String) dn.p.a(doVar);
                        break;
                    case 8:
                        aVar.j = (String) dn.p.a(doVar);
                        break;
                    case 9:
                        aVar.k = (Integer) dn.d.a(doVar);
                        break;
                    case 10:
                        aVar.l = (Long) dn.i.a(doVar);
                        break;
                    case 11:
                        aVar.m = (String) dn.p.a(doVar);
                        break;
                    case 12:
                        aVar.n = (String) dn.p.a(doVar);
                        break;
                    case 13:
                        aVar.o = (String) dn.p.a(doVar);
                        break;
                    case 14:
                        aVar.p = (String) dn.p.a(doVar);
                        break;
                    default:
                        dk dkVarC = doVar.c();
                        aVar.a(iB, dkVarC, dkVarC.a().a(doVar));
                        break;
                }
            }
        }
    }
}
