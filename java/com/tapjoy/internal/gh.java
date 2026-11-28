package com.tapjoy.internal;

import com.tapjoy.internal.hj;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class gh implements ck {
    public final fz a;
    private final Map c = Collections.synchronizedMap(new HashMap());
    private final Map d = cx.a();
    Set b = null;

    public gh(fz fzVar) {
        this.a = fzVar;
    }

    @Override
    public void a(cf cfVar, hj.a aVar) {
        if (cfVar instanceof hj) {
            if (aVar.b != null) {
                List list = aVar.b;
                synchronized (this) {
                    this.b = list instanceof Collection ? new HashSet(cv.a(list)) : cy.a(list.iterator());
                }
            }
            hj hjVar = (hj) cfVar;
            String str = hjVar.c;
            boolean z = hjVar.d;
            this.d.remove(str);
            if (!z) {
                this.c.put(str, aVar.a);
            }
            gg ggVar = aVar.a;
            ga gaVar = this.a.p;
            if (ggVar instanceof gf) {
                fw.a("No content for \"{}\"", str);
                gaVar.a(str);
                return;
            }
            fw.a("New content for \"{}\" is ready", str);
            if (z) {
                ggVar.a(gaVar, new ev());
                return;
            } else {
                gaVar.b(str);
                return;
            }
        }
        throw new IllegalStateException(cfVar.getClass().getName());
    }

    @Override
    public final void a(cf cfVar) {
        a(cfVar, new hj.a(new gf(), null));
    }
}
