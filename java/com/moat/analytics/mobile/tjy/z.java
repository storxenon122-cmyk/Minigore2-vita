package com.moat.analytics.mobile.tjy;

import android.util.Log;

class z implements ba {
    final ap a;
    final String b;
    final v c;

    z(v vVar, ap apVar, String str) {
        this.c = vVar;
        this.a = apVar;
        this.b = str;
    }

    @Override
    public com.moat.analytics.mobile.tjy.base.functional.a a() {
        if (this.a.b()) {
            Log.d("MoatFactory", "Creating NativeVideo tracker.");
        }
        return com.moat.analytics.mobile.tjy.base.functional.a.a(new ah(this.b, v.a(this.c), this.a));
    }
}
