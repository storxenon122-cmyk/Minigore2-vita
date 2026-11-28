package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import java.util.List;

public final class dz extends dl {
    public static final dn c = new b();
    public final List d;

    public dz(List list, hu huVar) {
        super(c, huVar);
        this.d = ds.a("events", list);
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) other;
        return a().equals(dzVar.a()) && this.d.equals(dzVar.d);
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
            sb.append(", events=").append(this.d);
        }
        return sb.replace(0, 2, "EventBatch{").append('}').toString();
    }

    public static final class a extends dl.a {
        public List c = ds.a();

        public final dz b() {
            return new dz(this.c, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            dz dzVar = (dz) obj;
            return dy.c.a().a(1, dzVar.d) + dzVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dz dzVar = (dz) obj;
            dy.c.a().a(dpVar, 1, dzVar.d);
            dpVar.a(dzVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, dz.class);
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
                            aVar.c.add(dy.c.a(doVar));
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
