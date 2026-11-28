package com.fyber.b;

import android.widget.Toast;

final class u extends com.fyber.utils.c {
    final String a;
    final s b;

    u(s sVar, String str) {
        this.b = sVar;
        this.a = str;
    }

    @Override
    public final void a() {
        Toast.makeText(s.b(this.b), this.a, 1).show();
    }
}
