package com.moat.analytics.mobile.tjy;

import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;

class y implements ba {
    final WeakReference a;
    final ap b;
    final String c;
    final v d;

    y(v vVar, WeakReference weakReference, ap apVar, String str) {
        this.d = vVar;
        this.a = weakReference;
        this.b = apVar;
        this.c = str;
    }

    @Override
    public com.moat.analytics.mobile.tjy.base.functional.a a() {
        View view = (View) this.a.get();
        if (view == null) {
            if (this.b.b()) {
                Log.e("MoatFactory", "Target view is null. Not creating NativeDisplayTracker.");
            }
            return com.moat.analytics.mobile.tjy.base.functional.a.a();
        }
        if (this.b.b()) {
            Log.d("MoatFactory", "Creating NativeDisplayTracker for " + view.getClass().getSimpleName() + "@" + view.hashCode());
        }
        return com.moat.analytics.mobile.tjy.base.functional.a.a(new af(view, this.c, v.a(this.d), this.b));
    }
}
