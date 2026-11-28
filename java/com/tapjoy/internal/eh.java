package com.tapjoy.internal;

import com.tapjoy.internal.dl;

public final class eh extends dl {
    public static final dn c = new b();
    public static final Long d = 0L;
    public static final Long e = 0L;
    public final String f;
    public final Long g;
    public final Long h;

    public eh(String str, Long l) {
        this(str, l, null, hu.b);
    }

    public eh(String str, Long l, Long l2, hu huVar) {
        super(c, huVar);
        this.f = str;
        this.g = l;
        this.h = l2;
    }

    public final a b() {
        a aVar = new a();
        aVar.c = this.f;
        aVar.d = this.g;
        aVar.e = this.h;
        aVar.a(a());
        return aVar;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof eh)) {
            return false;
        }
        eh ehVar = (eh) other;
        return a().equals(ehVar.a()) && this.f.equals(ehVar.f) && this.g.equals(ehVar.g) && ds.a(this.h, ehVar.h);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (this.h != null ? this.h.hashCode() : 0) + (((((a().hashCode() * 37) + this.f.hashCode()) * 37) + this.g.hashCode()) * 37);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=").append(this.f);
        sb.append(", received=").append(this.g);
        if (this.h != null) {
            sb.append(", clicked=").append(this.h);
        }
        return sb.replace(0, 2, "Push{").append('}').toString();
    }

    public static final class a extends dl.a {
        public String c;
        public Long d;
        public Long e;

        public final eh b() {
            if (this.c == null || this.d == null) {
                throw ds.a(this.c, "id", this.d, "received");
            }
            return new eh(this.c, this.d, this.e, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            eh ehVar = (eh) obj;
            return (ehVar.h != null ? dn.i.a(3, ehVar.h) : 0) + dn.i.a(2, ehVar.g) + dn.p.a(1, ehVar.f) + ehVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            eh ehVar = (eh) obj;
            dn.p.a(dpVar, 1, ehVar.f);
            dn.i.a(dpVar, 2, ehVar.g);
            if (ehVar.h != null) {
                dn.i.a(dpVar, 3, ehVar.h);
            }
            dpVar.a(ehVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, eh.class);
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
                    case 3:
                        aVar.e = (Long) dn.i.a(doVar);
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
