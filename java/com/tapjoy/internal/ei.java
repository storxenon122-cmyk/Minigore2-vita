package com.tapjoy.internal;

import com.tapjoy.internal.dl;
import java.util.List;

public final class ei extends dl {
    public static final dn c = new b();
    public final List d;

    public ei(List list) {
        this(list, hu.b);
    }

    public ei(List list, hu huVar) {
        super(c, huVar);
        this.d = ds.a("pushes", list);
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ei)) {
            return false;
        }
        ei eiVar = (ei) other;
        return a().equals(eiVar.a()) && this.d.equals(eiVar.d);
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
            sb.append(", pushes=").append(this.d);
        }
        return sb.replace(0, 2, "PushList{").append('}').toString();
    }

    public static final class a extends dl.a {
        public List c = ds.a();

        public final ei b() {
            return new ei(this.c, super.a());
        }
    }

    static final class b extends dn {
        @Override
        public final int a(Object obj) {
            ei eiVar = (ei) obj;
            return eh.c.a().a(1, eiVar.d) + eiVar.a().c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            ei eiVar = (ei) obj;
            eh.c.a().a(dpVar, 1, eiVar.d);
            dpVar.a(eiVar.a());
        }

        b() {
            super(dk.LENGTH_DELIMITED, ei.class);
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
                            aVar.c.add(eh.c.a(doVar));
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
