package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

public final class eo {
    private static final eo a = new eo();
    private Application b;
    private Application.ActivityLifecycleCallbacks c;

    static Application a(eo eoVar, Application application) {
        eoVar.b = application;
        return application;
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 14 && context != null) {
            eo eoVar = a;
            Context applicationContext = context.getApplicationContext();
            if (eoVar.b == null) {
                try {
                    if (applicationContext instanceof Application) {
                        eoVar.b = (Application) applicationContext;
                    } else {
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        TapjoyUtil.runOnMainThread(eoVar.new 1(countDownLatch));
                        countDownLatch.await();
                    }
                } catch (Exception e) {
                    TapjoyLog.w("Tapjoy.ActivityLifecycleTracker", Log.getStackTraceString(e));
                }
                if (eoVar.b == null) {
                    return;
                }
            }
            synchronized (eoVar) {
                if (eoVar.c == null) {
                    eoVar.c = eoVar.new 2();
                    eoVar.b.registerActivityLifecycleCallbacks(eoVar.c);
                    fn.a();
                }
            }
        }
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 14) {
            eo eoVar = a;
            if (eoVar.b != null) {
                synchronized (eoVar) {
                    if (eoVar.c != null) {
                        eoVar.b.unregisterActivityLifecycleCallbacks(eoVar.c);
                        eoVar.c = null;
                    }
                }
            }
        }
    }

    final class 1 implements Runnable {
        final CountDownLatch a;

        1(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override
        public final void run() {
            try {
                eo.a(eo.this, eo.b());
            } catch (Exception e) {
                TapjoyLog.w("Tapjoy.ActivityLifecycleTracker", Log.getStackTraceString(e));
            } finally {
                this.a.countDown();
            }
        }
    }

    final class 2 implements Application.ActivityLifecycleCallbacks {
        private final HashSet b = new HashSet();

        2() {
        }

        @Override
        public final void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        }

        @Override
        public final void onActivityStarted(Activity activity) {
            this.b.add(a(activity));
            if (this.b.size() == 1) {
                fn.a();
            }
            d.a(activity);
        }

        @Override
        public final void onActivityResumed(Activity activity) {
        }

        @Override
        public final void onActivityPaused(Activity activity) {
        }

        @Override
        public final void onActivityStopped(Activity activity) {
            this.b.remove(a(activity));
            if (this.b.size() <= 0) {
                fn.b();
            }
        }

        @Override
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        }

        @Override
        public final void onActivityDestroyed(Activity activity) {
        }

        private static String a(Activity activity) {
            return activity.getClass().getName() + "@" + System.identityHashCode(activity);
        }
    }

    static Application b() {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }
}
