package com.moat.analytics.mobile.tjy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

class e implements Application.ActivityLifecycleCallbacks {
    final c a;

    private e(c cVar) {
        this.a = cVar;
    }

    e(c cVar, d dVar) {
        this(cVar);
    }

    private boolean a(Activity activity) {
        Activity activity2 = (Activity) c.c(this.a).get();
        return activity2 != null && activity2.equals(activity);
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
        try {
            if (c.a(this.a).b()) {
                Log.d("MoatActivityState", "Activity destroyed: " + activity.getClass() + "@" + activity.hashCode());
            }
            if (a(activity)) {
                c.a(this.a, false);
                ((Application) c.b(this.a).get()).unregisterActivityLifecycleCallbacks(this);
            }
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        if (c.a(this.a).b()) {
            Log.d("MoatActivityState", "Activity paused: " + activity.getClass() + "@" + activity.hashCode());
        }
        if (a(activity)) {
            c.a(this.a, true);
        }
    }

    @Override
    public void onActivityResumed(Activity activity) {
        if (c.a(this.a).b()) {
            Log.d("MoatActivityState", "Activity resumed: " + activity.getClass() + "@" + activity.hashCode());
        }
        if (a(activity)) {
            c.a(this.a, false);
        }
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override
    public void onActivityStarted(Activity activity) {
        if (c.a(this.a).b()) {
            Log.d("MoatActivityState", "Activity started: " + activity.getClass() + "@" + activity.hashCode());
        }
        if (a(activity)) {
            c.a(this.a, false);
        }
    }

    @Override
    public void onActivityStopped(Activity activity) {
        if (c.a(this.a).b()) {
            Log.d("MoatActivityState", "Activity stopped: " + activity.getClass() + "@" + activity.hashCode());
        }
        if (a(activity)) {
            c.a(this.a, true);
        }
    }
}
