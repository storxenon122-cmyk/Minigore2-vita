package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class ee extends dl {
    public static final dn c = new b();
    public final ed d;
    public final dx e;
    public final ek f;

    public ee(ed edVar, dx dxVar, ek ekVar) {
        this(edVar, dxVar, ekVar, hu.b);
    }

    public ee(ed edVar, dx dxVar, ek ekVar, hu huVar) {
        super(c, huVar);
        this.d = edVar;
        this.e = dxVar;
        this.f = ekVar;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) other;
        return a().equals(eeVar.a()) && ds.a(this.d, eeVar.d) && ds.a(this.e, eeVar.e) && ds.a(this.f, eeVar.f);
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
            sb.append(", info=").append(this.d);
        }
        if (this.e != null) {
            sb.append(", app=").append(this.e);
        }
        if (this.f != null) {
            sb.append(", user=").append(this.f);
        }
        return sb.replace(0, 2, "InfoSet{").append('}').toString();
    }

    public static final class a extends dl.a {
        public ed c;
        public dx d;
        public ek e;

        public final ee b() {
            return new ee(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ee eeVar = (ee) obj;
            return (eeVar.d != null ? ed.c.a(1, eeVar.d) : 0) + (eeVar.e != null ? dx.c.a(2, eeVar.e) : 0) + (eeVar.f != null ? ek.c.a(3, eeVar.f) : 0) + eeVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ee eeVar = (ee) obj;
            if (eeVar.d != null) {
                ed.c.a(dpVar, 1, eeVar.d);
            }
            if (eeVar.e != null) {
                dx.c.a(dpVar, 2, eeVar.e);
            }
            if (eeVar.f != null) {
                ek.c.a(dpVar, 3, eeVar.f);
            }
            dpVar.a(eeVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ee.class);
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
                        aVar.c = (ed) ed.c.a(doVar);
                        break;
                    case 2:
                        aVar.d = (dx) dx.c.a(doVar);
                        break;
                    case 3:
                        aVar.e = (ek) ek.c.a(doVar);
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
