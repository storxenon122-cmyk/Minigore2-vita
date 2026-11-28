package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import java.util.List;

public final class ek extends dl {
    public static final dn c = new b();
    public static final Long d = 0L;
    public static final Integer e = 0;
    public static final Integer f = 0;
    public static final Integer g = 0;
    public static final Long h = 0L;
    public static final Long i = 0L;
    public static final Long j = 0L;
    public static final Integer k = 0;
    public static final Double l = Double.valueOf(0.0d);
    public static final Long m = 0L;
    public static final Double n = Double.valueOf(0.0d);
    public static final Boolean o = false;
    public static final Integer p = 0;
    public static final Integer q = 0;
    public static final Boolean r = false;
    public final Long A;
    public final String B;
    public final Integer C;
    public final Double D;
    public final Long E;
    public final Double F;
    public final String G;
    public final Boolean H;
    public final String I;
    public final Integer J;
    public final Integer K;
    public final String L;
    public final String M;
    public final String N;
    public final String O;
    public final String P;
    public final List Q;
    public final Boolean R;
    public final Long s;
    public final String t;
    public final Integer u;
    public final Integer v;
    public final List w;
    public final Integer x;
    public final Long y;
    public final Long z;

    public ek(Long l2, String str, Integer num, Integer num2, List list, Integer num3, Long l3, Long l4, Long l5, String str2, Integer num4, Double d2, Long l6, Double d3, String str3, Boolean bool, String str4, Integer num5, Integer num6, String str5, String str6, String str7, String str8, String str9, List list2, Boolean bool2, hu huVar) {
        super(c, huVar);
        this.s = l2;
        this.t = str;
        this.u = num;
        this.v = num2;
        this.w = ds.a("pushes", list);
        this.x = num3;
        this.y = l3;
        this.z = l4;
        this.A = l5;
        this.B = str2;
        this.C = num4;
        this.D = d2;
        this.E = l6;
        this.F = d3;
        this.G = str3;
        this.H = bool;
        this.I = str4;
        this.J = num5;
        this.K = num6;
        this.L = str5;
        this.M = str6;
        this.N = str7;
        this.O = str8;
        this.P = str9;
        this.Q = ds.a("tags", list2);
        this.R = bool2;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ek)) {
            return false;
        }
        ek ekVar = (ek) other;
        return a().equals(ekVar.a()) && ds.a(this.s, ekVar.s) && ds.a(this.t, ekVar.t) && ds.a(this.u, ekVar.u) && ds.a(this.v, ekVar.v) && this.w.equals(ekVar.w) && ds.a(this.x, ekVar.x) && ds.a(this.y, ekVar.y) && ds.a(this.z, ekVar.z) && ds.a(this.A, ekVar.A) && ds.a(this.B, ekVar.B) && ds.a(this.C, ekVar.C) && ds.a(this.D, ekVar.D) && ds.a(this.E, ekVar.E) && ds.a(this.F, ekVar.F) && ds.a(this.G, ekVar.G) && ds.a(this.H, ekVar.H) && ds.a(this.I, ekVar.I) && ds.a(this.J, ekVar.J) && ds.a(this.K, ekVar.K) && ds.a(this.L, ekVar.L) && ds.a(this.M, ekVar.M) && ds.a(this.N, ekVar.N) && ds.a(this.O, ekVar.O) && ds.a(this.P, ekVar.P) && this.Q.equals(ekVar.Q) && ds.a(this.R, ekVar.R);
    }

    public final int hashCode() {
        int i2 = this.b;
        if (i2 == 0) {
            int iHashCode = (((((this.P != null ? this.P.hashCode() : 0) + (((this.O != null ? this.O.hashCode() : 0) + (((this.N != null ? this.N.hashCode() : 0) + (((this.M != null ? this.M.hashCode() : 0) + (((this.L != null ? this.L.hashCode() : 0) + (((this.K != null ? this.K.hashCode() : 0) + (((this.J != null ? this.J.hashCode() : 0) + (((this.I != null ? this.I.hashCode() : 0) + (((this.H != null ? this.H.hashCode() : 0) + (((this.G != null ? this.G.hashCode() : 0) + (((this.F != null ? this.F.hashCode() : 0) + (((this.E != null ? this.E.hashCode() : 0) + (((this.D != null ? this.D.hashCode() : 0) + (((this.C != null ? this.C.hashCode() : 0) + (((this.B != null ? this.B.hashCode() : 0) + (((this.A != null ? this.A.hashCode() : 0) + (((this.z != null ? this.z.hashCode() : 0) + (((this.y != null ? this.y.hashCode() : 0) + (((this.x != null ? this.x.hashCode() : 0) + (((((this.v != null ? this.v.hashCode() : 0) + (((this.u != null ? this.u.hashCode() : 0) + (((this.t != null ? this.t.hashCode() : 0) + (((this.s != null ? this.s.hashCode() : 0) + (a().hashCode() * 37)) * 37)) * 37)) * 37)) * 37) + this.w.hashCode()) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37) + this.Q.hashCode()) * 37) + (this.R != null ? this.R.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i2;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.s != null) {
            sb.append(", installed=").append(this.s);
        }
        if (this.t != null) {
            sb.append(", referrer=").append(this.t);
        }
        if (this.u != null) {
            sb.append(", fq7=").append(this.u);
        }
        if (this.v != null) {
            sb.append(", fq30=").append(this.v);
        }
        if (!this.w.isEmpty()) {
            sb.append(", pushes=").append(this.w);
        }
        if (this.x != null) {
            sb.append(", sessionTotalCount=").append(this.x);
        }
        if (this.y != null) {
            sb.append(", sessionTotalDuration=").append(this.y);
        }
        if (this.z != null) {
            sb.append(", sessionLastTime=").append(this.z);
        }
        if (this.A != null) {
            sb.append(", sessionLastDuration=").append(this.A);
        }
        if (this.B != null) {
            sb.append(", purchaseCurrency=").append(this.B);
        }
        if (this.C != null) {
            sb.append(", purchaseTotalCount=").append(this.C);
        }
        if (this.D != null) {
            sb.append(", purchaseTotalPrice=").append(this.D);
        }
        if (this.E != null) {
            sb.append(", purchaseLastTime=").append(this.E);
        }
        if (this.F != null) {
            sb.append(", purchaseLastPrice=").append(this.F);
        }
        if (this.G != null) {
            sb.append(", idfa=").append(this.G);
        }
        if (this.H != null) {
            sb.append(", idfaOptout=").append(this.H);
        }
        if (this.I != null) {
            sb.append(", userId=").append(this.I);
        }
        if (this.J != null) {
            sb.append(", userLevel=").append(this.J);
        }
        if (this.K != null) {
            sb.append(", friendCount=").append(this.K);
        }
        if (this.L != null) {
            sb.append(", uv1=").append(this.L);
        }
        if (this.M != null) {
            sb.append(", uv2=").append(this.M);
        }
        if (this.N != null) {
            sb.append(", uv3=").append(this.N);
        }
        if (this.O != null) {
            sb.append(", uv4=").append(this.O);
        }
        if (this.P != null) {
            sb.append(", uv5=").append(this.P);
        }
        if (!this.Q.isEmpty()) {
            sb.append(", tags=").append(this.Q);
        }
        if (this.R != null) {
            sb.append(", pushOptout=").append(this.R);
        }
        return sb.replace(0, 2, "User{").append('}').toString();
    }

    public static final class a extends dl.a {
        public Boolean B;
        public Long c;
        public String d;
        public Integer e;
        public Integer f;
        public Integer h;
        public Long i;
        public Long j;
        public Long k;
        public String l;
        public Integer m;
        public Double n;
        public Long o;
        public Double p;
        public String q;
        public Boolean r;
        public String s;
        public Integer t;
        public Integer u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;
        public List g = ds.a();
        public List A = ds.a();

        public final ek b() {
            return new ek(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ek ekVar = (ek) obj;
            return (ekVar.P != null ? dn.p.a(12, ekVar.P) : 0) + eh.c.a().a(15, ekVar.w) + (ekVar.v != null ? dn.d.a(14, ekVar.v) : 0) + (ekVar.t != null ? dn.p.a(2, ekVar.t) : 0) + (ekVar.s != null ? dn.i.a(1, ekVar.s) : 0) + (ekVar.u != null ? dn.d.a(13, ekVar.u) : 0) + (ekVar.x != null ? dn.d.a(16, ekVar.x) : 0) + (ekVar.y != null ? dn.i.a(17, ekVar.y) : 0) + (ekVar.z != null ? dn.i.a(18, ekVar.z) : 0) + (ekVar.A != null ? dn.i.a(19, ekVar.A) : 0) + (ekVar.B != null ? dn.p.a(20, ekVar.B) : 0) + (ekVar.C != null ? dn.d.a(3, ekVar.C) : 0) + (ekVar.D != null ? dn.o.a(21, ekVar.D) : 0) + (ekVar.E != null ? dn.i.a(4, ekVar.E) : 0) + (ekVar.F != null ? dn.o.a(22, ekVar.F) : 0) + (ekVar.G != null ? dn.p.a(23, ekVar.G) : 0) + (ekVar.H != null ? dn.c.a(24, ekVar.H) : 0) + (ekVar.I != null ? dn.p.a(5, ekVar.I) : 0) + (ekVar.J != null ? dn.d.a(6, ekVar.J) : 0) + (ekVar.K != null ? dn.d.a(7, ekVar.K) : 0) + (ekVar.L != null ? dn.p.a(8, ekVar.L) : 0) + (ekVar.M != null ? dn.p.a(9, ekVar.M) : 0) + (ekVar.N != null ? dn.p.a(10, ekVar.N) : 0) + (ekVar.O != null ? dn.p.a(11, ekVar.O) : 0) + dn.p.a().a(26, ekVar.Q) + (ekVar.R != null ? dn.c.a(25, ekVar.R) : 0) + ekVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ek ekVar = (ek) obj;
            if (ekVar.s != null) {
                dn.i.a(dpVar, 1, ekVar.s);
            }
            if (ekVar.t != null) {
                dn.p.a(dpVar, 2, ekVar.t);
            }
            if (ekVar.u != null) {
                dn.d.a(dpVar, 13, ekVar.u);
            }
            if (ekVar.v != null) {
                dn.d.a(dpVar, 14, ekVar.v);
            }
            eh.c.a().a(dpVar, 15, ekVar.w);
            if (ekVar.x != null) {
                dn.d.a(dpVar, 16, ekVar.x);
            }
            if (ekVar.y != null) {
                dn.i.a(dpVar, 17, ekVar.y);
            }
            if (ekVar.z != null) {
                dn.i.a(dpVar, 18, ekVar.z);
            }
            if (ekVar.A != null) {
                dn.i.a(dpVar, 19, ekVar.A);
            }
            if (ekVar.B != null) {
                dn.p.a(dpVar, 20, ekVar.B);
            }
            if (ekVar.C != null) {
                dn.d.a(dpVar, 3, ekVar.C);
            }
            if (ekVar.D != null) {
                dn.o.a(dpVar, 21, ekVar.D);
            }
            if (ekVar.E != null) {
                dn.i.a(dpVar, 4, ekVar.E);
            }
            if (ekVar.F != null) {
                dn.o.a(dpVar, 22, ekVar.F);
            }
            if (ekVar.G != null) {
                dn.p.a(dpVar, 23, ekVar.G);
            }
            if (ekVar.H != null) {
                dn.c.a(dpVar, 24, ekVar.H);
            }
            if (ekVar.I != null) {
                dn.p.a(dpVar, 5, ekVar.I);
            }
            if (ekVar.J != null) {
                dn.d.a(dpVar, 6, ekVar.J);
            }
            if (ekVar.K != null) {
                dn.d.a(dpVar, 7, ekVar.K);
            }
            if (ekVar.L != null) {
                dn.p.a(dpVar, 8, ekVar.L);
            }
            if (ekVar.M != null) {
                dn.p.a(dpVar, 9, ekVar.M);
            }
            if (ekVar.N != null) {
                dn.p.a(dpVar, 10, ekVar.N);
            }
            if (ekVar.O != null) {
                dn.p.a(dpVar, 11, ekVar.O);
            }
            if (ekVar.P != null) {
                dn.p.a(dpVar, 12, ekVar.P);
            }
            dn.p.a().a(dpVar, 26, ekVar.Q);
            if (ekVar.R != null) {
                dn.c.a(dpVar, 25, ekVar.R);
            }
            dpVar.a(ekVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ek.class);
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
                        aVar.c = (Long) dn.i.a(doVar);
                        break;
                    case 2:
                        aVar.d = (String) dn.p.a(doVar);
                        break;
                    case 3:
                        aVar.m = (Integer) dn.d.a(doVar);
                        break;
                    case 4:
                        aVar.o = (Long) dn.i.a(doVar);
                        break;
                    case 5:
                        aVar.s = (String) dn.p.a(doVar);
                        break;
                    case 6:
                        aVar.t = (Integer) dn.d.a(doVar);
                        break;
                    case 7:
                        aVar.u = (Integer) dn.d.a(doVar);
                        break;
                    case 8:
                        aVar.v = (String) dn.p.a(doVar);
                        break;
                    case 9:
                        aVar.w = (String) dn.p.a(doVar);
                        break;
                    case 10:
                        aVar.x = (String) dn.p.a(doVar);
                        break;
                    case 11:
                        aVar.y = (String) dn.p.a(doVar);
                        break;
                    case 12:
                        aVar.z = (String) dn.p.a(doVar);
                        break;
                    case 13:
                        aVar.e = (Integer) dn.d.a(doVar);
                        break;
                    case 14:
                        aVar.f = (Integer) dn.d.a(doVar);
                        break;
                    case 15:
                        aVar.g.add(eh.c.a(doVar));
                        break;
                    case 16:
                        aVar.h = (Integer) dn.d.a(doVar);
                        break;
                    case 17:
                        aVar.i = (Long) dn.i.a(doVar);
                        break;
                    case 18:
                        aVar.j = (Long) dn.i.a(doVar);
                        break;
                    case 19:
                        aVar.k = (Long) dn.i.a(doVar);
                        break;
                    case 20:
                        aVar.l = (String) dn.p.a(doVar);
                        break;
                    case 21:
                        aVar.n = (Double) dn.o.a(doVar);
                        break;
                    case 22:
                        aVar.p = (Double) dn.o.a(doVar);
                        break;
                    case 23:
                        aVar.q = (String) dn.p.a(doVar);
                        break;
                    case 24:
                        aVar.r = (Boolean) dn.c.a(doVar);
                        break;
                    case 25:
                        aVar.B = (Boolean) dn.c.a(doVar);
                        break;
                    case 26:
                        aVar.A.add(dn.p.a(doVar));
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
