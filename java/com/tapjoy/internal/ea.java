package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import com.tapjoy.internal.dn;

public final class ea extends dl {
    public static final dn c = new b();
    public static final eb d = eb.APP;
    public final eb e;
    public final String f;
    public final String g;

    public ea(eb ebVar, String str, String str2, hu huVar) {
        super(c, huVar);
        this.e = ebVar;
        this.f = str;
        this.g = str2;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ea)) {
            return false;
        }
        ea eaVar = (ea) other;
        return a().equals(eaVar.a()) && this.e.equals(eaVar.e) && this.f.equals(eaVar.f) && ds.a(this.g, eaVar.g);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (this.g != null ? this.g.hashCode() : 0) + (((((a().hashCode() * 37) + this.e.hashCode()) * 37) + this.f.hashCode()) * 37);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=").append(this.e);
        sb.append(", name=").append(this.f);
        if (this.g != null) {
            sb.append(", category=").append(this.g);
        }
        return sb.replace(0, 2, "EventGroup{").append('}').toString();
    }

    public static final class a extends dl.a {
        public eb c;
        public String d;
        public String e;

        public final ea b() {
            if (this.c == null || this.d == null) {
                throw ds.a(this.c, "type", this.d, "name");
            }
            return new ea(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ea eaVar = (ea) obj;
            return (eaVar.g != null ? dn.p.a(3, eaVar.g) : 0) + dn.p.a(2, eaVar.f) + eb.ADAPTER.a(1, eaVar.e) + eaVar.a().c();
        }

        @Override
        public final Object a(do doVar) {
            return b(doVar);
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ea eaVar = (ea) obj;
            eb.ADAPTER.a(dpVar, 1, eaVar.e);
            dn.p.a(dpVar, 2, eaVar.f);
            if (eaVar.g != null) {
                dn.p.a(dpVar, 3, eaVar.g);
            }
            dpVar.a(eaVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ea.class);
        }

        private static ea b(do doVar) {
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
