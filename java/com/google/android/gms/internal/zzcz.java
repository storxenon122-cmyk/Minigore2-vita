package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

class zzcz implements Application.ActivityLifecycleCallbacks {
    private final Application zzwS;
    private final WeakReference zzxm;
    private boolean zzxn = false;

    class 1 implements zza {
        final Activity val$activity;
        final Bundle zzxo;

        1(zzcz zzczVar, Activity activity, Bundle bundle) {
            this.val$activity = activity;
            this.zzxo = bundle;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityCreated(this.val$activity, this.zzxo);
        }
    }

    class 2 implements zza {
        final Activity val$activity;

        2(zzcz zzczVar, Activity activity) {
            this.val$activity = activity;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityStarted(this.val$activity);
        }
    }

    class 3 implements zza {
        final Activity val$activity;

        3(zzcz zzczVar, Activity activity) {
            this.val$activity = activity;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityResumed(this.val$activity);
        }
    }

    class 4 implements zza {
        final Activity val$activity;

        4(zzcz zzczVar, Activity activity) {
            this.val$activity = activity;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityPaused(this.val$activity);
        }
    }

    class 5 implements zza {
        final Activity val$activity;

        5(zzcz zzczVar, Activity activity) {
            this.val$activity = activity;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityStopped(this.val$activity);
        }
    }

    class 6 implements zza {
        final Activity val$activity;
        final Bundle zzxo;

        6(zzcz zzczVar, Activity activity, Bundle bundle) {
            this.val$activity = activity;
            this.zzxo = bundle;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivitySaveInstanceState(this.val$activity, this.zzxo);
        }
    }

    class 7 implements zza {
        final Activity val$activity;

        7(zzcz zzczVar, Activity activity) {
            this.val$activity = activity;
        }

        @Override
        public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activityLifecycleCallbacks.onActivityDestroyed(this.val$activity);
        }
    }

    public interface zza {
        void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);
    }

    public zzcz(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.zzxm = new WeakReference(activityLifecycleCallbacks);
        this.zzwS = application;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        zza(new 1(this, activity, bundle));
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
        zza(new 7(this, activity));
    }

    @Override
    public void onActivityPaused(Activity activity) {
        zza(new 4(this, activity));
    }

    @Override
    public void onActivityResumed(Activity activity) {
        zza(new 3(this, activity));
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zza(new 6(this, activity, bundle));
    }

    @Override
    public void onActivityStarted(Activity activity) {
        zza(new 2(this, activity));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        zza(new 5(this, activity));
    }

    protected void zza(zza zzaVar) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) this.zzxm.get();
            if (activityLifecycleCallbacks != null) {
                zzaVar.zza(activityLifecycleCallbacks);
            } else if (!this.zzxn) {
                this.zzwS.unregisterActivityLifecycleCallbacks(this);
                this.zzxn = true;
            }
        } catch (Exception e) {
            zzpk.zzb("Error while dispatching lifecycle callback.", e);
        }
    }
}
