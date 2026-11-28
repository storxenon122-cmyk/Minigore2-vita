package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;

@zzme
public class zzow {
    private final Object zzVW = new Object();

    @Nullable
    private String zzVX = null;
    final AtomicBoolean zzVY = new AtomicBoolean(false);

    private Object zza(Class cls, Context context) {
        try {
            return cls.getDeclaredMethod("getInstance", Context.class).invoke(null, context);
        } catch (Exception e) {
            zza(e, "getInstance");
            return null;
        }
    }

    private Object zza(String str, Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            return clsLoadClass.getDeclaredMethod(str, new Class[0]).invoke(zza(clsLoadClass, context), new Object[0]);
        } catch (Exception e) {
            zza(e, str);
            return null;
        }
    }

    private void zza(Context context, String str, Bundle bundle) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            clsLoadClass.getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class).invoke(zza(clsLoadClass, context), "am", str, bundle);
        } catch (Exception e) {
            zza(e, "logEventInternal");
        }
    }

    private void zza(Exception exc, String str) {
        if (this.zzVY.get()) {
            return;
        }
        zzpk.zzb(new StringBuilder(String.valueOf(str).length() + 190).append("Invoke Scion method ").append(str).append(" error, the Google Mobile Ads SDK will not integrate with Scion. Admob/Scion integration requires the latest Scion SDK jar, but Scion SDK is either missing or out of date").toString(), exc);
        com.google.android.gms.ads.internal.zzw.zzcQ().zza(exc, "ScionApiAdapter.logInvokeScionApiError");
        this.zzVY.set(true);
    }

    private void zzb(Context context, String str, String str2) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            clsLoadClass.getDeclaredMethod(str2, String.class).invoke(zza(clsLoadClass, context), str);
        } catch (Exception e) {
            zza(e, str2);
        }
    }

    private Bundle zzj(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("_aeid", str);
        return bundle;
    }

    @Nullable
    public String zzC(Context context) {
        if (!zzjQ()) {
            return null;
        }
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            return (String) clsLoadClass.getDeclaredMethod("getCurrentScreenName", new Class[0]).invoke(zza(clsLoadClass, context), new Object[0]);
        } catch (Exception e) {
            zza(e, "getCurrentScreenName");
            return null;
        }
    }

    @Nullable
    public String zzD(Context context) {
        String str;
        if (!zzjQ()) {
            return null;
        }
        synchronized (this.zzVW) {
            if (this.zzVX != null) {
                str = this.zzVX;
            } else {
                this.zzVX = (String) zza("getGmpAppId", context);
                str = this.zzVX;
            }
        }
        return str;
    }

    @Nullable
    public String zzE(Context context) {
        if (zzjQ()) {
            return (String) zza("getAppInstanceId", context);
        }
        return null;
    }

    @Nullable
    public String zzF(Context context) {
        Object objZza;
        if (zzjQ() && (objZza = zza("generateEventId", context)) != null) {
            return objZza.toString();
        }
        return null;
    }

    public void zza(Context context, String str, String str2) {
        if (zzjQ() && (context instanceof Activity)) {
            if (!TextUtils.isEmpty(str2)) {
                str = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length()).append(str).append("_").append(str2).toString();
            }
            try {
                Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                clsLoadClass.getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class).invoke(clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, context), (Activity) context, str, context.getPackageName());
            } catch (Exception e) {
                zza(e, "setCurrentScreen");
            }
        }
    }

    public void zzd(Context context, String str) {
        if (zzjQ()) {
            zzb(context, str, "beginAdUnitExposure");
        }
    }

    public void zze(Context context, String str) {
        if (zzjQ()) {
            zzb(context, str, "endAdUnitExposure");
        }
    }

    public void zzf(Context context, String str) {
        if (zzjQ()) {
            Bundle bundleZzj = zzj(context, str);
            bundleZzj.putString("_r", "1");
            zza(context, "_ac", bundleZzj);
        }
    }

    public void zzg(Context context, String str) {
        if (zzjQ()) {
            zza(context, "_ai", zzj(context, str));
        }
    }

    public void zzh(Context context, String str) {
        if (zzjQ()) {
            zza(context, "_aq", zzj(context, str));
        }
    }

    public void zzi(Context context, String str) {
        if (zzjQ()) {
            zza(context, "_aa", zzj(context, str));
        }
    }

    public boolean zzjQ() {
        return ((Boolean) zzgd.zzCA.get()).booleanValue() && !this.zzVY.get();
    }

    public boolean zzjR() {
        return ((Boolean) zzgd.zzCB.get()).booleanValue() && zzjQ();
    }

    public boolean zzjS() {
        return ((Boolean) zzgd.zzCC.get()).booleanValue() && zzjQ();
    }

    public boolean zzjT() {
        return ((Boolean) zzgd.zzCD.get()).booleanValue() && zzjQ();
    }

    public boolean zzjU() {
        return ((Boolean) zzgd.zzCG.get()).booleanValue() && zzjQ();
    }
}
