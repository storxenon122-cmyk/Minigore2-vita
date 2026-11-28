package com.fyber.utils;

import android.content.Context;

final class j extends Thread {
    final Context a;
    final i b;

    j(i iVar, String str, Context context) {
        super(str);
        this.b = iVar;
        this.a = context;
    }

    @Override
    public final void run() {
        i.a(this.b, this.a);
    }
}
