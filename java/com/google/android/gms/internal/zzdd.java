package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzme
public class zzdd {
    private final Object zzxG = new Object();
    private zza zzxH = null;
    private boolean zzxI = false;

    @TargetApi(14)
    static class zza implements Application.ActivityLifecycleCallbacks {

        @Nullable
        private Activity mActivity;
        private Context mContext;
        private Runnable zzxL;
        private long zzxM;
        private final Object zzrJ = new Object();
        private boolean zzxJ = true;
        private boolean zzxK = false;
        private List mListeners = new ArrayList();
        private boolean zztZ = false;

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                synchronized (zza.zza(zza.this)) {
                    if (zza.zzb(zza.this) && zza.zzc(zza.this)) {
                        zza.zza(zza.this, false);
                        zzpk.zzbf("App went background");
                        Iterator it = zza.zzd(zza.this).iterator();
                        while (it.hasNext()) {
                            try {
                                ((zzb) it.next()).zzk(false);
                            } catch (Exception e) {
                                zzpk.zzb("OnForegroundStateChangedListener threw exception.", e);
                            }
                        }
                    } else {
                        zzpk.zzbf("App is still foreground");
                    }
                }
            }
        }

        zza() {
        }

        private void setActivity(Activity activity) {
            synchronized (this.zzrJ) {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.mActivity = activity;
                }
            }
        }

        static Object zza(zza zzaVar) {
            return zzaVar.zzrJ;
        }

        static boolean zza(zza zzaVar, boolean z) {
            zzaVar.zzxJ = z;
            return z;
        }

        static boolean zzb(zza zzaVar) {
            return zzaVar.zzxJ;
        }

        static boolean zzc(zza zzaVar) {
            return zzaVar.zzxK;
        }

        static List zzd(zza zzaVar) {
            return zzaVar.mListeners;
        }

        @Nullable
        public Activity getActivity() {
            return this.mActivity;
        }

        @Nullable
        public Context getContext() {
            return this.mContext;
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            synchronized (this.zzrJ) {
                if (this.mActivity == null) {
                    return;
                }
                if (this.mActivity.equals(activity)) {
                    this.mActivity = null;
                }
            }
        }

        @Override
        public void onActivityPaused(Activity activity) {
            setActivity(activity);
            this.zzxK = true;
            if (this.zzxL != null) {
                zzpo.zzXC.removeCallbacks(this.zzxL);
            }
            Handler handler = zzpo.zzXC;
            1 r1 = new 1();
            this.zzxL = r1;
            handler.postDelayed(r1, this.zzxM);
        }

        @Override
        public void onActivityResumed(Activity activity) {
            setActivity(activity);
            this.zzxK = false;
            boolean z = this.zzxJ ? false : true;
            this.zzxJ = true;
            if (this.zzxL != null) {
                zzpo.zzXC.removeCallbacks(this.zzxL);
            }
            synchronized (this.zzrJ) {
                try {
                    if (z) {
                        Iterator it = this.mListeners.iterator();
                        while (it.hasNext()) {
                            try {
                                ((zzb) it.next()).zzk(true);
                            } catch (Exception e) {
                                zzpk.zzb("OnForegroundStateChangedListener threw exception.", e);
                            }
                        }
                    } else {
                        zzpk.zzbf("App is still foreground.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override
        public void onActivityStarted(Activity activity) {
            setActivity(activity);
        }

        @Override
        public void onActivityStopped(Activity activity) {
        }

        public void zza(Application application, Context context) {
            if (this.zztZ) {
                return;
            }
            application.registerActivityLifecycleCallbacks(this);
            if (context instanceof Activity) {
                setActivity((Activity) context);
            }
            this.mContext = context;
            this.zzxM = ((Long) zzgd.zzCQ.get()).longValue();
            this.zztZ = true;
        }

        public void zza(zzb zzbVar) {
            this.mListeners.add(zzbVar);
        }
    }

    public interface zzb {
        void zzk(boolean z);
    }

    @Nullable
    public Activity getActivity() {
        Activity activity;
        synchronized (this.zzxG) {
            com.google.android.gms.common.util.zzt.zzzg();
            activity = this.zzxH != null ? this.zzxH.getActivity() : null;
        }
        return activity;
    }

    @Nullable
    public Context getContext() {
        Context context;
        synchronized (this.zzxG) {
            com.google.android.gms.common.util.zzt.zzzg();
            context = this.zzxH != null ? this.zzxH.getContext() : null;
        }
        return context;
    }

    public void initialize(Context context) {
        synchronized (this.zzxG) {
            if (!this.zzxI) {
                com.google.android.gms.common.util.zzt.zzzg();
                if (!((Boolean) zzgd.zzCP.get()).booleanValue()) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    zzpk.zzbh("Can not cast Context to Application");
                    return;
                }
                if (this.zzxH == null) {
                    this.zzxH = new zza();
                }
                this.zzxH.zza(application, context);
                this.zzxI = true;
            }
        }
    }

    public void zza(zzb zzbVar) {
        synchronized (this.zzxG) {
            com.google.android.gms.common.util.zzt.zzzg();
            if (((Boolean) zzgd.zzCP.get()).booleanValue()) {
                if (this.zzxH == null) {
                    this.zzxH = new zza();
                }
                this.zzxH.zza(zzbVar);
            }
        }
    }
}
