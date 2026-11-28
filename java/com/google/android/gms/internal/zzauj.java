package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.MainThread;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.internal.zzauk;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public class zzauj extends zzauh {
    protected zza zzbuV;
    private AppMeasurement.zzb zzbuW;
    private final Set zzbuX;
    private boolean zzbuY;
    private String zzbuZ;
    private String zzbva;

    class 1 implements Runnable {
        final boolean zzaiP;

        1(boolean z) {
            this.zzaiP = z;
        }

        @Override
        public void run() {
            zzauj.zza(zzauj.this, this.zzaiP);
        }
    }

    class 10 implements Runnable {
        final AtomicReference zzbvd;
        final boolean zzbve;

        10(AtomicReference atomicReference, boolean z) {
            this.zzbvd = atomicReference;
            this.zzbve = z;
        }

        @Override
        public void run() {
            zzauj.this.zzKd().zza(this.zzbvd, this.zzbve);
        }
    }

    class 11 implements Callable<String> {
        11() {
        }

        @Override
        public String call() throws Exception {
            String strZzMl = zzauj.this.zzKm().zzMl();
            if (strZzMl == null) {
                strZzMl = zzauj.this.zzKa().zzar(120000L);
                if (strZzMl == null) {
                    throw new TimeoutException();
                }
                zzauj.this.zzKm().zzfJ(strZzMl);
            }
            return strZzMl;
        }
    }

    class 12 implements Runnable {
        final AtomicReference zzbvd;

        12(AtomicReference atomicReference) {
            this.zzbvd = atomicReference;
        }

        @Override
        public void run() {
            zzauj.this.zzKd().zza(this.zzbvd);
        }
    }

    class 2 implements Runnable {
        final AppMeasurement.ConditionalUserProperty zzbvc;

        2(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
            this.zzbvc = conditionalUserProperty;
        }

        @Override
        public void run() {
            zzauj.zza(zzauj.this, this.zzbvc);
        }
    }

    class 3 implements Runnable {
        final AppMeasurement.ConditionalUserProperty zzbvc;

        3(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
            this.zzbvc = conditionalUserProperty;
        }

        @Override
        public void run() {
            zzauj.zzb(zzauj.this, this.zzbvc);
        }
    }

    class 4 implements Runnable {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;
        final AtomicReference zzbvd;

        4(AtomicReference atomicReference, String str, String str2, String str3) {
            this.zzbvd = atomicReference;
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
        }

        @Override
        public void run() {
            zzauj.this.zzbqc.zzKd().zza(this.zzbvd, this.zzbkW, this.zzbuO, this.zzbuP);
        }
    }

    class 5 implements Runnable {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;
        final AtomicReference zzbvd;
        final boolean zzbve;

        5(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
            this.zzbvd = atomicReference;
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
            this.zzbve = z;
        }

        @Override
        public void run() {
            zzauj.this.zzbqc.zzKd().zza(this.zzbvd, this.zzbkW, this.zzbuO, this.zzbuP, this.zzbve);
        }
    }

    class 6 implements Runnable {
        final long zzbvf;

        6(long j) {
            this.zzbvf = j;
        }

        @Override
        public void run() {
            zzauj.this.zzKm().zzbtl.set(this.zzbvf);
            zzauj.this.zzKl().zzMd().zzj("Minimum session duration set", Long.valueOf(this.zzbvf));
        }
    }

    class 7 implements Runnable {
        final long zzbvf;

        7(long j) {
            this.zzbvf = j;
        }

        @Override
        public void run() {
            zzauj.this.zzKm().zzbtm.set(this.zzbvf);
            zzauj.this.zzKl().zzMd().zzj("Session timeout duration set", Long.valueOf(this.zzbvf));
        }
    }

    class 8 implements Runnable {
        final String val$name;
        final String zzbkW;
        final String zzbuO;
        final long zzbvg;
        final Bundle zzbvh;
        final boolean zzbvi;
        final boolean zzbvj;
        final boolean zzbvk;

        8(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
            this.zzbuO = str;
            this.val$name = str2;
            this.zzbvg = j;
            this.zzbvh = bundle;
            this.zzbvi = z;
            this.zzbvj = z2;
            this.zzbvk = z3;
            this.zzbkW = str3;
        }

        @Override
        public void run() {
            zzauj.zza(zzauj.this, this.zzbuO, this.val$name, this.zzbvg, this.zzbvh, this.zzbvi, this.zzbvj, this.zzbvk, this.zzbkW);
        }
    }

    class 9 implements Runnable {
        final String val$name;
        final String zzbuO;
        final long zzbvg;
        final Object zzbvl;

        9(String str, String str2, Object obj, long j) {
            this.zzbuO = str;
            this.val$name = str2;
            this.zzbvl = obj;
            this.zzbvg = j;
        }

        @Override
        public void run() {
            zzauj.zza(zzauj.this, this.zzbuO, this.val$name, this.zzbvl, this.zzbvg);
        }
    }

    @TargetApi(14)
    @MainThread
    private class zza implements Application.ActivityLifecycleCallbacks {
        private zza() {
        }

        zza(zzauj zzaujVar, 1 r2) {
            this();
        }

        private boolean zzfR(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            zzauj.this.zzd("auto", "_ldl", str);
            return true;
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Uri data;
            try {
                zzauj.this.zzKl().zzMe().log("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent != null && (data = intent.getData()) != null && data.isHierarchical()) {
                    if (bundle == null) {
                        Bundle bundleZzu = zzauj.this.zzKh().zzu(data);
                        String str = zzauj.this.zzKh().zzA(intent) ? "gs" : "auto";
                        if (bundleZzu != null) {
                            zzauj.this.zze(str, "_cmp", bundleZzu);
                        }
                    }
                    String queryParameter = data.getQueryParameter("referrer");
                    if (TextUtils.isEmpty(queryParameter)) {
                        return;
                    }
                    if (!(queryParameter.contains("gclid") && (queryParameter.contains("utm_campaign") || queryParameter.contains("utm_source") || queryParameter.contains("utm_medium") || queryParameter.contains("utm_term") || queryParameter.contains("utm_content")))) {
                        zzauj.this.zzKl().zzMd().log("Activity created with data 'referrer' param without gclid and at least one utm field");
                        return;
                    } else {
                        zzauj.this.zzKl().zzMd().zzj("Activity created with referrer", queryParameter);
                        zzfR(queryParameter);
                    }
                }
            } catch (Throwable th) {
                zzauj.this.zzKl().zzLY().zzj("Throwable caught in onActivityCreated", th);
            }
            zzauj.this.zzKe().onActivityCreated(activity, bundle);
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            zzauj.this.zzKe().onActivityDestroyed(activity);
        }

        @Override
        @MainThread
        public void onActivityPaused(Activity activity) {
            zzauj.this.zzKe().onActivityPaused(activity);
            zzauj.this.zzKj().zzNe();
        }

        @Override
        @MainThread
        public void onActivityResumed(Activity activity) {
            zzauj.this.zzKe().onActivityResumed(activity);
            zzauj.this.zzKj().zzNc();
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            zzauj.this.zzKe().onActivitySaveInstanceState(activity, bundle);
        }

        @Override
        public void onActivityStarted(Activity activity) {
        }

        @Override
        public void onActivityStopped(Activity activity) {
        }
    }

    protected zzauj(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbuX = new CopyOnWriteArraySet();
        this.zzbuZ = null;
        this.zzbva = null;
    }

    @WorkerThread
    private void zzMS() {
        try {
            zzf(Class.forName(zzMT()));
        } catch (ClassNotFoundException e) {
            zzKl().zzMc().log("Tag Manager is not found and thus will not be used");
        }
    }

    private String zzMT() {
        return "com.google.android.gms.tagmanager.TagManagerService";
    }

    static void zza(zzauj zzaujVar, AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzaujVar.zzb(conditionalUserProperty);
    }

    static void zza(zzauj zzaujVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzaujVar.zzb(str, str2, j, bundle, z, z2, z3, str3);
    }

    static void zza(zzauj zzaujVar, String str, String str2, Object obj, long j) {
        zzaujVar.zza(str, str2, obj, j);
    }

    static void zza(zzauj zzaujVar, boolean z) {
        zzaujVar.zzaM(z);
    }

    private void zza(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mName);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mOrigin);
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty.mValue);
        conditionalUserProperty.mCreationTimestamp = jCurrentTimeMillis;
        String str = conditionalUserProperty.mName;
        Object obj = conditionalUserProperty.mValue;
        if (zzKh().zzfX(str) != 0) {
            zzKl().zzLY().zzj("Invalid conditional user property name", str);
            return;
        }
        if (zzKh().zzm(str, obj) != 0) {
            zzKl().zzLY().zze("Invalid conditional user property value", str, obj);
            return;
        }
        Object objZzn = zzKh().zzn(str, obj);
        if (objZzn == null) {
            zzKl().zzLY().zze("Unable to normalize conditional user property value", str, obj);
            return;
        }
        conditionalUserProperty.mValue = objZzn;
        long j = conditionalUserProperty.mTriggerTimeout;
        if (j > zzKn().zzLa() || j < 1) {
            zzKl().zzLY().zze("Invalid conditional user property timeout", str, Long.valueOf(j));
            return;
        }
        long j2 = conditionalUserProperty.mTimeToLive;
        if (j2 > zzKn().zzLb() || j2 < 1) {
            zzKl().zzLY().zze("Invalid conditional user property time to live", str, Long.valueOf(j2));
        } else {
            zzKk().zzm(new 2(conditionalUserProperty));
        }
    }

    private void zza(String str, String str2, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zza(str, str2, zznR().currentTimeMillis(), bundle, z, z2, z3, str3);
    }

    @WorkerThread
    private void zza(String str, String str2, Object obj, long j) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzJW();
        zzob();
        if (!this.zzbqc.isEnabled()) {
            zzKl().zzMd().log("User property not set since app measurement is disabled");
        } else if (this.zzbqc.zzMt()) {
            zzKl().zzMd().zze("Setting user property (FE)", str2, obj);
            zzKd().zzb(new zzauq(str2, j, obj, str));
        }
    }

    private void zza(String str, String str2, String str3, Bundle bundle) {
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mAppId = str;
        conditionalUserProperty.mName = str2;
        conditionalUserProperty.mCreationTimestamp = jCurrentTimeMillis;
        if (str3 != null) {
            conditionalUserProperty.mExpiredEventName = str3;
            conditionalUserProperty.mExpiredEventParams = bundle;
        }
        zzKk().zzm(new 3(conditionalUserProperty));
    }

    @WorkerThread
    private void zzaM(boolean z) {
        zzmR();
        zzJW();
        zzob();
        zzKl().zzMd().zzj("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        zzKm().setMeasurementEnabled(z);
        zzKd().zzMW();
    }

    private Map zzb(String str, String str2, String str3, boolean z) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            this.zzbqc.zzKk().zzm(new 5(atomicReference, str, str2, str3, z));
            try {
                atomicReference.wait(5000L);
            } catch (InterruptedException e) {
                zzKl().zzMa().zzj("Interrupted waiting for get user properties", e);
            }
        }
        List<zzauq> list = (List) atomicReference.get();
        if (list == null) {
            zzKl().zzMa().log("Timed out waiting for get user properties");
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzauq zzauqVar : list) {
            arrayMap.put(zzauqVar.name, zzauqVar.getValue());
        }
        return arrayMap;
    }

    static void zzb(zzauj zzaujVar, AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzaujVar.zzc(conditionalUserProperty);
    }

    @WorkerThread
    private void zzb(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mName);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mOrigin);
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty.mValue);
        if (!this.zzbqc.isEnabled()) {
            zzKl().zzMd().log("Conditional property not sent since Firebase Analytics is disabled");
            return;
        }
        zzauq zzauqVar = new zzauq(conditionalUserProperty.mName, conditionalUserProperty.mTriggeredTimestamp, conditionalUserProperty.mValue, conditionalUserProperty.mOrigin);
        try {
            zzatq zzatqVarZza = zzKh().zza(conditionalUserProperty.mTriggeredEventName, conditionalUserProperty.mTriggeredEventParams, conditionalUserProperty.mOrigin, 0L, true, false);
            zzKd().zzf(new zzatg(conditionalUserProperty.mAppId, conditionalUserProperty.mOrigin, zzauqVar, conditionalUserProperty.mCreationTimestamp, false, conditionalUserProperty.mTriggerEventName, zzKh().zza(conditionalUserProperty.mTimedOutEventName, conditionalUserProperty.mTimedOutEventParams, conditionalUserProperty.mOrigin, 0L, true, false), conditionalUserProperty.mTriggerTimeout, zzatqVarZza, conditionalUserProperty.mTimeToLive, zzKh().zza(conditionalUserProperty.mExpiredEventName, conditionalUserProperty.mExpiredEventParams, conditionalUserProperty.mOrigin, 0L, true, false)));
        } catch (IllegalArgumentException e) {
        }
    }

    @WorkerThread
    private void zzb(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        com.google.android.gms.common.internal.zzac.zzw(bundle);
        zzmR();
        zzob();
        if (!this.zzbqc.isEnabled()) {
            zzKl().zzMd().log("Event not sent since app measurement is disabled");
            return;
        }
        if (!this.zzbuY) {
            this.zzbuY = true;
            zzMS();
        }
        boolean zEquals = "am".equals(str);
        boolean zZzgd = zzaut.zzgd(str2);
        if (z && this.zzbuW != null && !zZzgd && !zEquals) {
            zzKl().zzMd().zze("Passing event to registered event handler (FE)", str2, bundle);
            this.zzbuW.zzb(str, str2, bundle, j);
            return;
        }
        if (this.zzbqc.zzMt()) {
            int iZzfV = zzKh().zzfV(str2);
            if (iZzfV != 0) {
                this.zzbqc.zzKh().zza(iZzfV, "_ev", zzKh().zza(str2, zzKn().zzKM(), true), str2 != null ? str2.length() : 0);
                return;
            }
            bundle.putString("_o", str);
            Bundle bundleZza = zzKh().zza(str2, bundle, com.google.android.gms.common.util.zzf.zzx("_o"), z3);
            if (!bundle.containsKey("_sc")) {
                zzKn().zzLg();
                zzauk.zza zzaVarZzMU = zzKe().zzMU();
                if (zzaVarZzMU != null) {
                    zzaVarZzMU.zzbvz = true;
                }
                zzauk.zza(zzaVarZzMU, bundleZza);
            }
            Bundle bundleZzM = z2 ? zzKh().zzM(bundleZza) : bundleZza;
            zzKl().zzMd().zze("Logging event (FE)", str2, bundleZzM);
            zzKd().zzc(new zzatq(str2, new zzato(bundleZzM), str, j), str3);
            if (zEquals) {
                return;
            }
            Iterator it = this.zzbuX.iterator();
            while (it.hasNext()) {
                ((AppMeasurement.zzc) it.next()).zzc(str, str2, new Bundle(bundleZzM), j);
            }
        }
    }

    @WorkerThread
    private void zzc(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mName);
        if (!this.zzbqc.isEnabled()) {
            zzKl().zzMd().log("Conditional property not cleared since Firebase Analytics is disabled");
            return;
        }
        try {
            zzKd().zzf(new zzatg(conditionalUserProperty.mAppId, conditionalUserProperty.mOrigin, new zzauq(conditionalUserProperty.mName, 0L, null, null), conditionalUserProperty.mCreationTimestamp, conditionalUserProperty.mActive, conditionalUserProperty.mTriggerEventName, null, conditionalUserProperty.mTriggerTimeout, null, conditionalUserProperty.mTimeToLive, zzKh().zza(conditionalUserProperty.mExpiredEventName, conditionalUserProperty.mExpiredEventParams, conditionalUserProperty.mOrigin, conditionalUserProperty.mCreationTimestamp, true, false)));
        } catch (IllegalArgumentException e) {
        }
    }

    private List zzo(String str, String str2, String str3) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            this.zzbqc.zzKk().zzm(new 4(atomicReference, str, str2, str3));
            try {
                atomicReference.wait(5000L);
            } catch (InterruptedException e) {
                zzKl().zzMa().zze("Interrupted waiting for get conditional user properties", str, e);
            }
        }
        List<zzatg> list = (List) atomicReference.get();
        if (list == null) {
            zzKl().zzMa().zzj("Timed out waiting for get conditional user properties", str);
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (zzatg zzatgVar : list) {
            AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
            conditionalUserProperty.mAppId = str;
            conditionalUserProperty.mOrigin = str2;
            conditionalUserProperty.mCreationTimestamp = zzatgVar.zzbqX;
            conditionalUserProperty.mName = zzatgVar.zzbqW.name;
            conditionalUserProperty.mValue = zzatgVar.zzbqW.getValue();
            conditionalUserProperty.mActive = zzatgVar.zzbqY;
            conditionalUserProperty.mTriggerEventName = zzatgVar.zzbqZ;
            if (zzatgVar.zzbra != null) {
                conditionalUserProperty.mTimedOutEventName = zzatgVar.zzbra.name;
                if (zzatgVar.zzbra.zzbrG != null) {
                    conditionalUserProperty.mTimedOutEventParams = zzatgVar.zzbra.zzbrG.zzLW();
                }
            }
            conditionalUserProperty.mTriggerTimeout = zzatgVar.zzbrb;
            if (zzatgVar.zzbrc != null) {
                conditionalUserProperty.mTriggeredEventName = zzatgVar.zzbrc.name;
                if (zzatgVar.zzbrc.zzbrG != null) {
                    conditionalUserProperty.mTriggeredEventParams = zzatgVar.zzbrc.zzbrG.zzLW();
                }
            }
            conditionalUserProperty.mTriggeredTimestamp = zzatgVar.zzbqW.zzbwc;
            conditionalUserProperty.mTimeToLive = zzatgVar.zzbrd;
            if (zzatgVar.zzbre != null) {
                conditionalUserProperty.mExpiredEventName = zzatgVar.zzbre.name;
                if (zzatgVar.zzbre.zzbrG != null) {
                    conditionalUserProperty.mExpiredEventParams = zzatgVar.zzbre.zzbrG.zzLW();
                }
            }
            arrayList.add(conditionalUserProperty);
        }
        return arrayList;
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        zzJW();
        zza((String) null, str, str2, bundle);
    }

    public void clearConditionalUserPropertyAs(String str, String str2, String str3, Bundle bundle) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzJV();
        zza(str, str2, str3, bundle);
    }

    public Task getAppInstanceId() {
        try {
            String strZzMl = zzKm().zzMl();
            return strZzMl != null ? Tasks.forResult(strZzMl) : Tasks.call(zzKk().zzMr(), new 11());
        } catch (Exception e) {
            zzKl().zzMa().log("Failed to schedule task for getAppInstanceId");
            return Tasks.forException(e);
        }
    }

    public List getConditionalUserProperties(String str, String str2) {
        zzJW();
        return zzo(null, str, str2);
    }

    public List getConditionalUserPropertiesAs(String str, String str2, String str3) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzJV();
        return zzo(str, str2, str3);
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    public int getMaxUserProperties(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        return zzKn().zzKY();
    }

    public Map getUserProperties(String str, String str2, boolean z) {
        zzJW();
        return zzb(null, str, str2, z);
    }

    public Map getUserPropertiesAs(String str, String str2, String str3, boolean z) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzJV();
        return zzb(str, str2, str3, z);
    }

    public void setConditionalUserProperty(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty);
        zzJW();
        AppMeasurement.ConditionalUserProperty conditionalUserProperty2 = new AppMeasurement.ConditionalUserProperty(conditionalUserProperty);
        if (!TextUtils.isEmpty(conditionalUserProperty2.mAppId)) {
            zzKl().zzMa().log("Package name should be null when calling setConditionalUserProperty");
        }
        conditionalUserProperty2.mAppId = null;
        zza(conditionalUserProperty2);
    }

    public void setConditionalUserPropertyAs(AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        com.google.android.gms.common.internal.zzac.zzw(conditionalUserProperty);
        com.google.android.gms.common.internal.zzac.zzdr(conditionalUserProperty.mAppId);
        zzJV();
        zza(new AppMeasurement.ConditionalUserProperty(conditionalUserProperty));
    }

    public void setMeasurementEnabled(boolean z) {
        zzob();
        zzJW();
        zzKk().zzm(new 1(z));
    }

    public void setMinimumSessionDuration(long j) {
        zzJW();
        zzKk().zzm(new 6(j));
    }

    public void setSessionTimeoutDuration(long j) {
        zzJW();
        zzKk().zzm(new 7(j));
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    @TargetApi(14)
    public void zzMQ() {
        if (getContext().getApplicationContext() instanceof Application) {
            Application application = (Application) getContext().getApplicationContext();
            if (this.zzbuV == null) {
                this.zzbuV = new zza(this, null);
            }
            application.unregisterActivityLifecycleCallbacks(this.zzbuV);
            application.registerActivityLifecycleCallbacks(this.zzbuV);
            zzKl().zzMe().log("Registered activity lifecycle callback");
        }
    }

    @WorkerThread
    public void zzMR() {
        zzmR();
        zzJW();
        zzob();
        if (this.zzbqc.zzMt()) {
            zzKd().zzMR();
            String strZzMo = zzKm().zzMo();
            if (TextUtils.isEmpty(strZzMo) || strZzMo.equals(zzKc().zzLS())) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strZzMo);
            zze("auto", "_ou", bundle);
        }
    }

    @WorkerThread
    public void zza(AppMeasurement.zzb zzbVar) {
        zzmR();
        zzJW();
        zzob();
        if (zzbVar != null && zzbVar != this.zzbuW) {
            com.google.android.gms.common.internal.zzac.zza(this.zzbuW == null, "EventInterceptor already set.");
        }
        this.zzbuW = zzbVar;
    }

    public void zza(AppMeasurement.zzc zzcVar) {
        zzJW();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzcVar);
        if (this.zzbuX.add(zzcVar)) {
            return;
        }
        zzKl().zzMa().log("OnEventListener already registered");
    }

    protected void zza(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzKk().zzm(new 8(str, str2, j, bundle != null ? new Bundle(bundle) : new Bundle(), z, z2, z3, str3));
    }

    void zza(String str, String str2, long j, Object obj) {
        zzKk().zzm(new 9(str, str2, obj, j));
    }

    public void zza(String str, String str2, Bundle bundle, boolean z) {
        zzJW();
        zza(str, str2, bundle, true, this.zzbuW == null || zzaut.zzgd(str2), z, null);
    }

    public List zzaN(boolean z) {
        zzJW();
        zzob();
        zzKl().zzMd().log("Fetching user attributes (FE)");
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            this.zzbqc.zzKk().zzm(new 10(atomicReference, z));
            try {
                atomicReference.wait(5000L);
            } catch (InterruptedException e) {
                zzKl().zzMa().zzj("Interrupted waiting for get user properties", e);
            }
        }
        List list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        zzKl().zzMa().log("Timed out waiting for get user properties");
        return Collections.emptyList();
    }

    @Nullable
    public String zzar(long j) {
        String str = null;
        if (zzKk().zzMq()) {
            zzKl().zzLY().log("Cannot retrieve app instance id from analytics worker thread");
        } else if (zzKk().zzbc()) {
            zzKl().zzLY().log("Cannot retrieve app instance id from main thread");
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                zzKk().zzm(new 12(atomicReference));
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException e) {
                    zzKl().zzMa().log("Interrupted waiting for app instance id");
                }
            }
            str = (String) atomicReference.get();
        }
        return str;
    }

    public void zzd(String str, String str2, Bundle bundle, long j) {
        zzJW();
        zza(str, str2, j, bundle, false, true, true, null);
    }

    public void zzd(String str, String str2, Object obj) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        int iZzfX = zzKh().zzfX(str2);
        if (iZzfX != 0) {
            this.zzbqc.zzKh().zza(iZzfX, "_ev", zzKh().zza(str2, zzKn().zzKN(), true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj == null) {
            zza(str, str2, jCurrentTimeMillis, (Object) null);
            return;
        }
        int iZzm = zzKh().zzm(str2, obj);
        if (iZzm != 0) {
            this.zzbqc.zzKh().zza(iZzm, "_ev", zzKh().zza(str2, zzKn().zzKN(), true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
            return;
        }
        Object objZzn = zzKh().zzn(str2, obj);
        if (objZzn != null) {
            zza(str, str2, jCurrentTimeMillis, objZzn);
        }
    }

    public void zze(String str, String str2, Bundle bundle) {
        zzJW();
        zza(str, str2, bundle, true, this.zzbuW == null || zzaut.zzgd(str2), false, null);
    }

    @WorkerThread
    public void zzf(Class cls) {
        try {
            cls.getDeclaredMethod("initialize", Context.class).invoke(null, getContext());
        } catch (Exception e) {
            zzKl().zzMa().zzj("Failed to invoke Tag Manager's initialize() method", e);
        }
    }

    @WorkerThread
    @Nullable
    public synchronized String zzfQ(String str) {
        String str2;
        zzob();
        zzJW();
        if (str == null || !str.equals(this.zzbva)) {
            String strZzar = zzar(30000L);
            if (strZzar == null) {
                str2 = null;
            } else {
                this.zzbva = str;
                this.zzbuZ = strZzar;
                str2 = this.zzbuZ;
            }
        } else {
            str2 = this.zzbuZ;
        }
        return str2;
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
