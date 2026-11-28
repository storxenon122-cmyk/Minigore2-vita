package com.tapjoy.internal;

import com.tapjoy.internal.ff;

public final class ev {
    public volatile ff.a a;
    public int b;
    public volatile ff.a c;
    public volatile ff.a d;

    public final void a() {
        a(16);
        ff.a aVar = this.c;
        if (aVar != null) {
            this.c = null;
            aVar.b().c();
        }
    }

    public final synchronized void a(int i) {
        ff.a aVar = this.a;
        if (aVar != null && this.b < i) {
            this.b |= i;
            aVar.a("state", Integer.valueOf(this.b)).b().c();
        }
    }
}
