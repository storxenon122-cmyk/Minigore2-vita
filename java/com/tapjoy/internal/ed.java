package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class ed extends dl {
    public static final dn c = new b();
    public static final Integer d = 0;
    public static final Integer e = 0;
    public static final Integer f = 0;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;

    public ed(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Integer num3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, hu huVar) {
        super(c, huVar);
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = num;
        this.n = num2;
        this.o = num3;
        this.p = str7;
        this.q = str8;
        this.r = str9;
        this.s = str10;
        this.t = str11;
        this.u = str12;
        this.v = str13;
        this.w = str14;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ed)) {
            return false;
        }
        ed edVar = (ed) other;
        return a().equals(edVar.a()) && ds.a(this.g, edVar.g) && ds.a(this.h, edVar.h) && ds.a(this.i, edVar.i) && ds.a(this.j, edVar.j) && ds.a(this.k, edVar.k) && ds.a(this.l, edVar.l) && ds.a(this.m, edVar.m) && ds.a(this.n, edVar.n) && ds.a(this.o, edVar.o) && ds.a(this.p, edVar.p) && ds.a(this.q, edVar.q) && ds.a(this.r, edVar.r) && ds.a(this.s, edVar.s) && ds.a(this.t, edVar.t) && ds.a(this.u, edVar.u) && ds.a(this.v, edVar.v) && ds.a(this.w, edVar.w);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((this.v != null ? this.v.hashCode() : 0) + (((this.u != null ? this.u.hashCode() : 0) + (((this.t != null ? this.t.hashCode() : 0) + (((this.s != null ? this.s.hashCode() : 0) + (((this.r != null ? this.r.hashCode() : 0) + (((this.q != null ? this.q.hashCode() : 0) + (((this.p != null ? this.p.hashCode() : 0) + (((this.o != null ? this.o.hashCode() : 0) + (((this.n != null ? this.n.hashCode() : 0) + (((this.m != null ? this.m.hashCode() : 0) + (((this.l != null ? this.l.hashCode() : 0) + (((this.k != null ? this.k.hashCode() : 0) + (((this.j != null ? this.j.hashCode() : 0) + (((this.i != null ? this.i.hashCode() : 0) + (((this.h != null ? this.h.hashCode() : 0) + (((this.g != null ? this.g.hashCode() : 0) + (a().hashCode() * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37)) * 37) + (this.w != null ? this.w.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", mac=").append(this.g);
        }
        if (this.h != null) {
            sb.append(", deviceId=").append(this.h);
        }
        if (this.i != null) {
            sb.append(", deviceMaker=").append(this.i);
        }
        if (this.j != null) {
            sb.append(", deviceModel=").append(this.j);
        }
        if (this.k != null) {
            sb.append(", osName=").append(this.k);
        }
        if (this.l != null) {
            sb.append(", osVer=").append(this.l);
        }
        if (this.m != null) {
            sb.append(", displayD=").append(this.m);
        }
        if (this.n != null) {
            sb.append(", displayW=").append(this.n);
        }
        if (this.o != null) {
            sb.append(", displayH=").append(this.o);
        }
        if (this.p != null) {
            sb.append(", locale=").append(this.p);
        }
        if (this.q != null) {
            sb.append(", timezone=").append(this.q);
        }
        if (this.r != null) {
            sb.append(", pkgId=").append(this.r);
        }
        if (this.s != null) {
            sb.append(", pkgSign=").append(this.s);
        }
        if (this.t != null) {
            sb.append(", sdk=").append(this.t);
        }
        if (this.u != null) {
            sb.append(", countrySim=").append(this.u);
        }
        if (this.v != null) {
            sb.append(", countryNet=").append(this.v);
        }
        if (this.w != null) {
            sb.append(", imei=").append(this.w);
        }
        return sb.replace(0, 2, "Info{").append('}').toString();
    }

    public static final class a extends dl.a {
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public Integer i;
        public Integer j;
        public Integer k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;

        public final ed b() {
            return new ed(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ed edVar = (ed) obj;
            return (edVar.v != null ? dn.p.a(16, edVar.v) : 0) + (edVar.h != null ? dn.p.a(2, edVar.h) : 0) + (edVar.g != null ? dn.p.a(1, edVar.g) : 0) + (edVar.i != null ? dn.p.a(3, edVar.i) : 0) + (edVar.j != null ? dn.p.a(4, edVar.j) : 0) + (edVar.k != null ? dn.p.a(5, edVar.k) : 0) + (edVar.l != null ? dn.p.a(6, edVar.l) : 0) + (edVar.m != null ? dn.d.a(7, edVar.m) : 0) + (edVar.n != null ? dn.d.a(8, edVar.n) : 0) + (edVar.o != null ? dn.d.a(9, edVar.o) : 0) + (edVar.p != null ? dn.p.a(10, edVar.p) : 0) + (edVar.q != null ? dn.p.a(11, edVar.q) : 0) + (edVar.r != null ? dn.p.a(12, edVar.r) : 0) + (edVar.s != null ? dn.p.a(13, edVar.s) : 0) + (edVar.t != null ? dn.p.a(14, edVar.t) : 0) + (edVar.u != null ? dn.p.a(15, edVar.u) : 0) + (edVar.w != null ? dn.p.a(17, edVar.w) : 0) + edVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ed edVar = (ed) obj;
            if (edVar.g != null) {
                dn.p.a(dpVar, 1, edVar.g);
            }
            if (edVar.h != null) {
                dn.p.a(dpVar, 2, edVar.h);
            }
            if (edVar.i != null) {
                dn.p.a(dpVar, 3, edVar.i);
            }
            if (edVar.j != null) {
                dn.p.a(dpVar, 4, edVar.j);
            }
            if (edVar.k != null) {
                dn.p.a(dpVar, 5, edVar.k);
            }
            if (edVar.l != null) {
                dn.p.a(dpVar, 6, edVar.l);
            }
            if (edVar.m != null) {
                dn.d.a(dpVar, 7, edVar.m);
            }
            if (edVar.n != null) {
                dn.d.a(dpVar, 8, edVar.n);
            }
            if (edVar.o != null) {
                dn.d.a(dpVar, 9, edVar.o);
            }
            if (edVar.p != null) {
                dn.p.a(dpVar, 10, edVar.p);
            }
            if (edVar.q != null) {
                dn.p.a(dpVar, 11, edVar.q);
            }
            if (edVar.r != null) {
                dn.p.a(dpVar, 12, edVar.r);
            }
            if (edVar.s != null) {
                dn.p.a(dpVar, 13, edVar.s);
            }
            if (edVar.t != null) {
                dn.p.a(dpVar, 14, edVar.t);
            }
            if (edVar.u != null) {
                dn.p.a(dpVar, 15, edVar.u);
            }
            if (edVar.v != null) {
                dn.p.a(dpVar, 16, edVar.v);
            }
            if (edVar.w != null) {
                dn.p.a(dpVar, 17, edVar.w);
            }
            dpVar.a(edVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ed.class);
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
                        aVar.d = (String) dn.p.a(doVar);
                        break;
                    case 3:
                        aVar.e = (String) dn.p.a(doVar);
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
                        aVar.i = (Integer) dn.d.a(doVar);
                        break;
                    case 8:
                        aVar.j = (Integer) dn.d.a(doVar);
                        break;
                    case 9:
                        aVar.k = (Integer) dn.d.a(doVar);
                        break;
                    case 10:
                        aVar.l = (String) dn.p.a(doVar);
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
                    case 15:
                        aVar.q = (String) dn.p.a(doVar);
                        break;
                    case 16:
                        aVar.r = (String) dn.p.a(doVar);
                        break;
                    case 17:
                        aVar.s = (String) dn.p.a(doVar);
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
