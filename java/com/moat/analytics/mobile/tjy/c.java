package com.moat.analytics.mobile.tjy;

import android.app.Activity;
import android.app.Application;
import android.util.Log;
import java.lang.ref.WeakReference;

class c implements a {
    private final WeakReference a;
    private final WeakReference b;
    private boolean c;
    private final ap d;
    private boolean e;

    c(Activity activity, ap apVar) {
        com.moat.analytics.mobile.tjy.base.asserts.a.a(activity);
        if (apVar.b()) {
            Log.d("MoatActivityState", "Listening to Activity: " + (activity != null ? activity.getClass() + "@" + activity.hashCode() : "null"));
        }
        this.a = new WeakReference(activity.getApplication());
        this.b = new WeakReference(activity);
        this.d = apVar;
        this.c = false;
    }

    static ap a(c cVar) {
        return cVar.d;
    }

    static boolean a(c cVar, boolean z) {
        cVar.e = z;
        return z;
    }

    static WeakReference b(c cVar) {
        return cVar.a;
    }

    static WeakReference c(c cVar) {
        return cVar.b;
    }

    @Override
    public boolean a() {
        return this.e;
    }

    @Override
    public void b() {
        if (this.c) {
            return;
        }
        ((Application) this.a.get()).registerActivityLifecycleCallbacks(new e(this, null));
    }

    @Override
    public Activity c() {
        return (Activity) this.b.get();
    }
}
