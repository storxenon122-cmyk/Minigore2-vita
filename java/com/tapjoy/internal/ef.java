package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class ef extends dl {
    public static final dn c = new b();
    public final String d;
    public final String e;
    public final String f;

    public ef(String str, String str2, String str3) {
        this(str, str2, str3, hu.b);
    }

    public ef(String str, String str2, String str3, hu huVar) {
        super(c, huVar);
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ef)) {
            return false;
        }
        ef efVar = (ef) other;
        return a().equals(efVar.a()) && ds.a(this.d, efVar.d) && ds.a(this.e, efVar.e) && ds.a(this.f, efVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((this.e != null ? this.e.hashCode() : 0) + (((this.d != null ? this.d.hashCode() : 0) + (a().hashCode() * 37)) * 37)) * 37) + (this.f != null ? this.f.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", fq7Change=").append(this.d);
        }
        if (this.e != null) {
            sb.append(", fq30Change=").append(this.e);
        }
        if (this.f != null) {
            sb.append(", pushId=").append(this.f);
        }
        return sb.replace(0, 2, "Meta{").append('}').toString();
    }

    public static final class a extends dl.a {
        public String c;
        public String d;
        public String e;

        public final ef b() {
            return new ef(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ef efVar = (ef) obj;
            return (efVar.d != null ? dn.p.a(1, efVar.d) : 0) + (efVar.e != null ? dn.p.a(2, efVar.e) : 0) + (efVar.f != null ? dn.p.a(3, efVar.f) : 0) + efVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ef efVar = (ef) obj;
            if (efVar.d != null) {
                dn.p.a(dpVar, 1, efVar.d);
            }
            if (efVar.e != null) {
                dn.p.a(dpVar, 2, efVar.e);
            }
            if (efVar.f != null) {
                dn.p.a(dpVar, 3, efVar.f);
            }
            dpVar.a(efVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ef.class);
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
                    default:
                        dk dkVarC = doVar.c();
                        aVar.a(iB, dkVarC, dkVarC.a().a(doVar));
                        break;
                }
            }
        }
    }
}
