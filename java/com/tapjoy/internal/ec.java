package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class ec extends dl {
    public static final dn c = new b();
    public static final Long d = 0L;
    public final String e;
    public final Long f;

    public ec(String str, Long l) {
        this(str, l, hu.b);
    }

    public ec(String str, Long l, hu huVar) {
        super(c, huVar);
        this.e = str;
        this.f = l;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) other;
        return a().equals(ecVar.a()) && this.e.equals(ecVar.e) && this.f.equals(ecVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((a().hashCode() * 37) + this.e.hashCode()) * 37) + this.f.hashCode();
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", name=").append(this.e);
        sb.append(", value=").append(this.f);
        return sb.replace(0, 2, "EventValue{").append('}').toString();
    }

    public static final class a extends dl.a {
        public String c;
        public Long d;

        public final ec b() {
            if (this.c == null || this.d == null) {
                throw ds.a(this.c, "name", this.d, "value");
            }
            return new ec(this.c, this.d, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ec ecVar = (ec) obj;
            return dn.p.a(1, ecVar.e) + dn.i.a(2, ecVar.f) + ecVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ec ecVar = (ec) obj;
            dn.p.a(dpVar, 1, ecVar.e);
            dn.i.a(dpVar, 2, ecVar.f);
            dpVar.a(ecVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ec.class);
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
                        aVar.d = (Long) dn.i.a(doVar);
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
