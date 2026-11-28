package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.ac;
import java.io.File;

class c extends ac<Void> {
    final a a;
    private final d i;

    c(d dVar, a aVar, File file) {
        super(ac.a.GET, aVar.c, null, file);
        this.h = 1;
        this.i = dVar;
        this.a = aVar;
    }

    @Override
    public ae a(ah ahVar) {
        return ae.b();
    }

    @Override
    public aq a() {
        return new aq(this.i.a.a(), null, null);
    }

    @Override
    public void a(Void r3) {
        this.i.a(this, null);
    }

    @Override
    public void a(ad adVar) {
        this.i.a(this, adVar);
    }
}
