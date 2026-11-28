package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import com.tapjoy.internal.dn;
import java.util.List;

public final class dy extends dl {
    public static final dn c = new b();
    public static final eb d = eb.APP;
    public static final Long e = 0L;
    public static final Long f = 0L;
    public static final Long g = 0L;
    public static final Long h = 0L;
    public static final Integer i = 0;
    public static final Integer j = 0;
    public static final Integer k = 0;
    public static final Long l = 0L;
    public static final Long m = 0L;
    public final eg A;
    public final String B;
    public final String C;
    public final ef D;
    public final String E;
    public final String F;
    public final String G;
    public final List H;
    public final String I;
    public final Integer J;
    public final Long K;
    public final Long L;
    public final eb n;
    public final String o;
    public final Long p;
    public final Long q;
    public final String r;
    public final Long s;
    public final Long t;
    public final ed u;
    public final dx v;
    public final ek w;
    public final Integer x;
    public final Integer y;
    public final ea z;

    public dy(eb ebVar, String str, Long l2, Long l3, String str2, Long l4, Long l5, ed edVar, dx dxVar, ek ekVar, Integer num, Integer num2, ea eaVar, eg egVar, String str3, String str4, ef efVar, String str5, String str6, String str7, List list, String str8, Integer num3, Long l6, Long l7, hu huVar) {
        super(c, huVar);
        this.n = ebVar;
        this.o = str;
        this.p = l2;
        this.q = l3;
        this.r = str2;
        this.s = l4;
        this.t = l5;
        this.u = edVar;
        this.v = dxVar;
        this.w = ekVar;
        this.x = num;
        this.y = num2;
        this.z = eaVar;
        this.A = egVar;
        this.B = str3;
        this.C = str4;
        this.D = efVar;
        this.E = str5;
        this.F = str6;
        this.G = str7;
        this.H = ds.a("values", list);
        this.I = str8;
        this.J = num3;
        this.K = l6;
        this.L = l7;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof dy)) {
            return false;
        }
        dy dyVar = (dy) other;
        return a().equals(dyVar.a()) && this.n.equals(dyVar.n) && this.o.equals(dyVar.o) && this.p.equals(dyVar.p) && ds.a(this.q, dyVar.q) && ds.a(this.r, dyVar.r) && ds.a(this.s, dyVar.s) && ds.a(this.t, dyVar.t) && ds.a(this.u, dyVar.u) && ds.a(this.v, dyVar.v) && ds.a(this.w, dyVar.w) && ds.a(this.x, dyVar.x) && ds.a(this.y, dyVar.y) && ds.a(this.z, dyVar.z) && ds.a(this.A, dyVar.A) && ds.a(this.B, dyVar.B) && ds.a(this.C, dyVar.C) && ds.a(this.D, dyVar.D) && ds.a(this.E, dyVar.E) && ds.a(this.F, dyVar.F) && ds.a(this.G, dyVar.G) && this.H.equals(dyVar.H) && ds.a(this.I, dyVar.I) && ds.a(this.J, dyVar.J) && ds.a(this.K, dyVar.K) && ds.a(this.L, dyVar.L);
    }

    public final int hashCode() {
        int i2 = this.b;
        if (i2 == 0) {
            int iHashCode = (((this.K != null ? this.K.hashCode() : 0) + (((this.J != null ? this.J.hashCode() : 0) + (((this.I != null ? this.I.hashCode() : 0) + (((((this.G != null ? this.G.hashCode() : 0) + (((this.F != null ? this.F.hashCode() : 0) + (((this.E != null ? this.E.hashCode() : 0) + (((this.D != null ? this.D.hashCode() : 0) + (((this.C != null ? this.C.hashCode() : 0) + (((this.B != null ? this.B.hashCode() : 0) + (((this.A != null ? this.A.hashCode() : 0) + (((this.z != null ? this.z.hashCode() : 0) + (((this.y != null ? this.y.hashCode() : 0) + (((this.x != null ? this.x.hashCode() : 0) + (((this.w != null ? this.w.hashCode() : 0) + (((this.v != null ? this.v.hashCode() : 0) + (((this.u != null ? this.u.hashCode() : 0) + (((this.t != null ? this.t.hashCode() : 0) + (((this.s != null ? this.s.hashCode() : 0) + (((this.r != null ? this.r.hashCode() : 0) + (((this.q != null ? this.q.hashCode() : 0) + (((((((a().hashCode() * 37) + this.n.hashCode()) * 37) + this.o.hashCode()) * 37) + this.p.hashCode()) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37) + this.H.hashCode()) * 37)) * 37)) * 37)) * 37) + (this.L != null ? this.L.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i2;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=").append(this.n);
        sb.append(", name=").append(this.o);
        sb.append(", time=").append(this.p);
        if (this.q != null) {
            sb.append(", systemTime=").append(this.q);
        }
        if (this.r != null) {
            sb.append(", instanceId=").append(this.r);
        }
        if (this.s != null) {
            sb.append(", elapsedRealtime=").append(this.s);
        }
        if (this.t != null) {
            sb.append(", duration=").append(this.t);
        }
        if (this.u != null) {
            sb.append(", info=").append(this.u);
        }
        if (this.v != null) {
            sb.append(", app=").append(this.v);
        }
        if (this.w != null) {
            sb.append(", user=").append(this.w);
        }
        if (this.x != null) {
            sb.append(", xxx_session_seq=").append(this.x);
        }
        if (this.y != null) {
            sb.append(", eventSeq=").append(this.y);
        }
        if (this.z != null) {
            sb.append(", eventPrev=").append(this.z);
        }
        if (this.A != null) {
            sb.append(", purchase=").append(this.A);
        }
        if (this.B != null) {
            sb.append(", exception=").append(this.B);
        }
        if (this.C != null) {
            sb.append(", metaBase=").append(this.C);
        }
        if (this.D != null) {
            sb.append(", meta=").append(this.D);
        }
        if (this.E != null) {
            sb.append(", category=").append(this.E);
        }
        if (this.F != null) {
            sb.append(", p1=").append(this.F);
        }
        if (this.G != null) {
            sb.append(", p2=").append(this.G);
        }
        if (!this.H.isEmpty()) {
            sb.append(", values=").append(this.H);
        }
        if (this.I != null) {
            sb.append(", dimensions=").append(this.I);
        }
        if (this.J != null) {
            sb.append(", count=").append(this.J);
        }
        if (this.K != null) {
            sb.append(", firstTime=").append(this.K);
        }
        if (this.L != null) {
            sb.append(", lastTime=").append(this.L);
        }
        return sb.replace(0, 2, "Event{").append('}').toString();
    }

    public static final class a extends dl.a {
        public Long A;
        public eb c;
        public String d;
        public Long e;
        public Long f;
        public String g;
        public Long h;
        public Long i;
        public ed j;
        public dx k;
        public ek l;
        public Integer m;
        public Integer n;
        public ea o;
        public eg p;
        public String q;
        public String r;
        public ef s;
        public String t;
        public String u;
        public String v;
        public List w = ds.a();
        public String x;
        public Integer y;
        public Long z;

        public final dy b() {
            if (this.c == null || this.d == null || this.e == null) {
                throw ds.a(this.c, "type", this.d, "name", this.e, "time");
            }
            return new dy(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            dy dyVar = (dy) obj;
            return (dyVar.K != null ? dn.i.a(24, dyVar.K) : 0) + ec.c.a().a(17, dyVar.H) + (dyVar.G != null ? dn.p.a(16, dyVar.G) : 0) + dn.i.a(3, dyVar.p) + eb.ADAPTER.a(1, dyVar.n) + dn.p.a(2, dyVar.o) + (dyVar.q != null ? dn.i.a(19, dyVar.q) : 0) + (dyVar.r != null ? dn.p.a(20, dyVar.r) : 0) + (dyVar.s != null ? dn.i.a(21, dyVar.s) : 0) + (dyVar.t != null ? dn.i.a(4, dyVar.t) : 0) + (dyVar.u != null ? ed.c.a(5, dyVar.u) : 0) + (dyVar.v != null ? dx.c.a(6, dyVar.v) : 0) + (dyVar.w != null ? ek.c.a(7, dyVar.w) : 0) + (dyVar.x != null ? dn.d.a(8, dyVar.x) : 0) + (dyVar.y != null ? dn.d.a(9, dyVar.y) : 0) + (dyVar.z != null ? ea.c.a(10, dyVar.z) : 0) + (dyVar.A != null ? eg.c.a(11, dyVar.A) : 0) + (dyVar.B != null ? dn.p.a(12, dyVar.B) : 0) + (dyVar.C != null ? dn.p.a(13, dyVar.C) : 0) + (dyVar.D != null ? ef.c.a(18, dyVar.D) : 0) + (dyVar.E != null ? dn.p.a(14, dyVar.E) : 0) + (dyVar.F != null ? dn.p.a(15, dyVar.F) : 0) + (dyVar.I != null ? dn.p.a(22, dyVar.I) : 0) + (dyVar.J != null ? dn.d.a(23, dyVar.J) : 0) + (dyVar.L != null ? dn.i.a(25, dyVar.L) : 0) + dyVar.a().c();
        }

        @Override
        public final Object a(do doVar) {
            return b(doVar);
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dy dyVar = (dy) obj;
            eb.ADAPTER.a(dpVar, 1, dyVar.n);
            dn.p.a(dpVar, 2, dyVar.o);
            dn.i.a(dpVar, 3, dyVar.p);
            if (dyVar.q != null) {
                dn.i.a(dpVar, 19, dyVar.q);
            }
            if (dyVar.r != null) {
                dn.p.a(dpVar, 20, dyVar.r);
            }
            if (dyVar.s != null) {
                dn.i.a(dpVar, 21, dyVar.s);
            }
            if (dyVar.t != null) {
                dn.i.a(dpVar, 4, dyVar.t);
            }
            if (dyVar.u != null) {
                ed.c.a(dpVar, 5, dyVar.u);
            }
            if (dyVar.v != null) {
                dx.c.a(dpVar, 6, dyVar.v);
            }
            if (dyVar.w != null) {
                ek.c.a(dpVar, 7, dyVar.w);
            }
            if (dyVar.x != null) {
                dn.d.a(dpVar, 8, dyVar.x);
            }
            if (dyVar.y != null) {
                dn.d.a(dpVar, 9, dyVar.y);
            }
            if (dyVar.z != null) {
                ea.c.a(dpVar, 10, dyVar.z);
            }
            if (dyVar.A != null) {
                eg.c.a(dpVar, 11, dyVar.A);
            }
            if (dyVar.B != null) {
                dn.p.a(dpVar, 12, dyVar.B);
            }
            if (dyVar.C != null) {
                dn.p.a(dpVar, 13, dyVar.C);
            }
            if (dyVar.D != null) {
                ef.c.a(dpVar, 18, dyVar.D);
            }
            if (dyVar.E != null) {
                dn.p.a(dpVar, 14, dyVar.E);
            }
            if (dyVar.F != null) {
                dn.p.a(dpVar, 15, dyVar.F);
            }
            if (dyVar.G != null) {
                dn.p.a(dpVar, 16, dyVar.G);
            }
            ec.c.a().a(dpVar, 17, dyVar.H);
            if (dyVar.I != null) {
                dn.p.a(dpVar, 22, dyVar.I);
            }
            if (dyVar.J != null) {
                dn.d.a(dpVar, 23, dyVar.J);
            }
            if (dyVar.K != null) {
                dn.i.a(dpVar, 24, dyVar.K);
            }
            if (dyVar.L != null) {
                dn.i.a(dpVar, 25, dyVar.L);
            }
            dpVar.a(dyVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, dy.class);
        }

        private static dy b(do doVar) {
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
                        try {
                            aVar.c = (eb) eb.ADAPTER.a(doVar);
                        } catch (dn.a e) {
                            aVar.a(iB, dk.VARINT, Long.valueOf(e.a));
                        }
                        break;
                    case 2:
                        aVar.d = (String) dn.p.a(doVar);
                        break;
                    case 3:
                        aVar.e = (Long) dn.i.a(doVar);
                        break;
                    case 4:
                        aVar.i = (Long) dn.i.a(doVar);
                        break;
                    case 5:
                        aVar.j = (ed) ed.c.a(doVar);
                        break;
                    case 6:
                        aVar.k = (dx) dx.c.a(doVar);
                        break;
                    case 7:
                        aVar.l = (ek) ek.c.a(doVar);
                        break;
                    case 8:
                        aVar.m = (Integer) dn.d.a(doVar);
                        break;
                    case 9:
                        aVar.n = (Integer) dn.d.a(doVar);
                        break;
                    case 10:
                        aVar.o = (ea) ea.c.a(doVar);
                        break;
                    case 11:
                        aVar.p = (eg) eg.c.a(doVar);
                        break;
                    case 12:
                        aVar.q = (String) dn.p.a(doVar);
                        break;
                    case 13:
                        aVar.r = (String) dn.p.a(doVar);
                        break;
                    case 14:
                        aVar.t = (String) dn.p.a(doVar);
                        break;
                    case 15:
                        aVar.u = (String) dn.p.a(doVar);
                        break;
                    case 16:
                        aVar.v = (String) dn.p.a(doVar);
                        break;
                    case 17:
                        aVar.w.add(ec.c.a(doVar));
                        break;
                    case 18:
                        aVar.s = (ef) ef.c.a(doVar);
                        break;
                    case 19:
                        aVar.f = (Long) dn.i.a(doVar);
                        break;
                    case 20:
                        aVar.g = (String) dn.p.a(doVar);
                        break;
                    case 21:
                        aVar.h = (Long) dn.i.a(doVar);
                        break;
                    case 22:
                        aVar.x = (String) dn.p.a(doVar);
                        break;
                    case 23:
                        aVar.y = (Integer) dn.d.a(doVar);
                        break;
                    case 24:
                        aVar.z = (Long) dn.i.a(doVar);
                        break;
                    case 25:
                        aVar.A = (Long) dn.i.a(doVar);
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
