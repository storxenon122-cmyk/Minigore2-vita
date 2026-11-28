package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import java.util.List;

public final class ej extends dl {
    public static final dn c = new b();
    public final List d;

    public ej(List list) {
        this(list, hu.b);
    }

    public ej(List list, hu huVar) {
        super(c, huVar);
        this.d = ds.a("elements", list);
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) other;
        return a().equals(ejVar.a()) && this.d.equals(ejVar.d);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (a().hashCode() * 37) + this.d.hashCode();
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.d.isEmpty()) {
            sb.append(", elements=").append(this.d);
        }
        return sb.replace(0, 2, "StringList{").append('}').toString();
    }

    public static final class a extends dl.a {
        public List c = ds.a();

        public final ej b() {
            return new ej(this.c, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ej ejVar = (ej) obj;
            return dn.p.a().a(1, ejVar.d) + ejVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ej ejVar = (ej) obj;
            dn.p.a().a(dpVar, 1, ejVar.d);
            dpVar.a(ejVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ej.class);
        }

        @Override
        public final Object a(do doVar) {
            a aVar = new a();
            long jA = doVar.a();
            while (true) {
                int iB = doVar.b();
                if (iB != -1) {
                    switch (iB) {
                        case 1:
                            aVar.c.add(dn.p.a(doVar));
                            break;
                        default:
                            dk dkVarC = doVar.c();
                            aVar.a(iB, dkVarC, dkVarC.a().a(doVar));
                            break;
                    }
                } else {
                    doVar.a(jA);
                    return aVar.b();
                }
            }
        }
    }
}
