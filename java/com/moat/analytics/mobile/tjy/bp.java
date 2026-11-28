package com.moat.analytics.mobile.tjy;

import android.view.View;
import java.util.Iterator;

class bp implements Iterator {
    final bo a;
    private int b;

    private bp(bo boVar) {
        this.a = boVar;
        this.b = -1;
    }

    bp(bo boVar, bn bnVar) {
        this(boVar);
    }

    @Override
    public View next() {
        this.b++;
        return bo.a(this.a).getChildAt(this.b);
    }

    @Override
    public boolean hasNext() {
        return this.b + 1 < bo.a(this.a).getChildCount();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Not implemented. Under development.");
    }
}
