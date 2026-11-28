package com.jirbo.adcolony;

abstract class j {
    d q;

    abstract void a();

    j(d dVar) {
        this(dVar, true);
    }

    j(d dVar, boolean z) {
        this.q = dVar;
        if (z) {
            dVar.a(this);
        }
    }
}
