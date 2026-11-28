package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.Size;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class zzauk extends zzauh {
    protected zza zzbvm;
    private volatile AppMeasurement.zzf zzbvn;
    private AppMeasurement.zzf zzbvo;
    private long zzbvp;
    private final Map zzbvq;
    private final CopyOnWriteArrayList zzbvr;
    private boolean zzbvs;
    private AppMeasurement.zzf zzbvt;
    private String zzbvu;

    class 1 implements Runnable {
        final boolean zzbvv;
        final zza zzbvw;

        1(boolean z, zza zzaVar) {
            this.zzbvv = z;
            this.zzbvw = zzaVar;
        }

        @Override
        public void run() {
            if (this.zzbvv && zzauk.this.zzbvm != null) {
                zzauk.zza(zzauk.this, zzauk.this.zzbvm);
            }
            zzauk.this.zzbvm = this.zzbvw;
            zzauk.this.zzKd().zza(this.zzbvw);
        }
    }

    class 2 implements Runnable {
        final zza zzbvy;

        2(zza zzaVar) {
            this.zzbvy = zzaVar;
        }

        @Override
        public void run() {
            zzauk.zza(zzauk.this, this.zzbvy);
            zzauk.this.zzbvm = null;
            zzauk.this.zzKd().zza((AppMeasurement.zzf) null);
        }
    }

    static class zza extends AppMeasurement.zzf {
        public boolean zzbvz;

        public zza(zza zzaVar) {
            this.zzbqf = zzaVar.zzbqf;
            this.zzbqg = zzaVar.zzbqg;
            this.zzbqh = zzaVar.zzbqh;
            this.zzbvz = zzaVar.zzbvz;
        }

        public zza(String str, String str2, long j) {
            this.zzbqf = str;
            this.zzbqg = str2;
            this.zzbqh = j;
            this.zzbvz = false;
        }
    }

    public zzauk(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbvq = new ArrayMap();
        this.zzbvr = new CopyOnWriteArrayList();
    }

    @MainThread
    private void zza(Activity activity, zza zzaVar, boolean z) {
        boolean zZza;
        boolean z2 = true;
        AppMeasurement.zzf zzfVar = this.zzbvn != null ? this.zzbvn : (this.zzbvo == null || Math.abs(zznR().elapsedRealtime() - this.zzbvp) >= 1000) ? null : this.zzbvo;
        AppMeasurement.zzf zzfVar2 = zzfVar != null ? new AppMeasurement.zzf(zzfVar) : null;
        this.zzbvs = true;
        try {
            Iterator it = this.zzbvr.iterator();
            while (it.hasNext()) {
                try {
                    zZza = ((AppMeasurement.zzd) it.next()).zza(zzfVar2, zzaVar) & z2;
                } catch (Exception e) {
                    zzKl().zzLY().zzj("onScreenChangeCallback threw exception", e);
                    zZza = z2;
                }
                z2 = zZza;
            }
        } catch (Exception e2) {
            zzKl().zzLY().zzj("onScreenChangeCallback loop threw exception", e2);
        } finally {
            this.zzbvs = false;
        }
        if (z2) {
            if (zzaVar.zzbqg == null) {
                zzaVar.zzbqg = zzfS(activity.getClass().getCanonicalName());
            }
            zza zzaVar2 = new zza(zzaVar);
            this.zzbvo = this.zzbvn;
            this.zzbvp = zznR().elapsedRealtime();
            this.zzbvn = zzaVar2;
            zzKk().zzm(new 1(z, zzaVar2));
        }
    }

    @WorkerThread
    private void zza(@NonNull zza zzaVar) {
        zzJY().zzW(zznR().elapsedRealtime());
        if (zzKj().zzaO(zzaVar.zzbvz)) {
            zzaVar.zzbvz = false;
        }
    }

    static void zza(zzauk zzaukVar, zza zzaVar) {
        zzaukVar.zza(zzaVar);
    }

    public static void zza(AppMeasurement.zzf zzfVar, Bundle bundle) {
        if (bundle == null || zzfVar == null || bundle.containsKey("_sc")) {
            return;
        }
        if (zzfVar.zzbqf != null) {
            bundle.putString("_sn", zzfVar.zzbqf);
        }
        bundle.putString("_sc", zzfVar.zzbqg);
        bundle.putLong("_si", zzfVar.zzbqh);
    }

    static String zzfS(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 0) {
            return str.substring(0, 36);
        }
        String str2 = strArrSplit[strArrSplit.length - 1];
        return str2.length() > 36 ? str2.substring(0, 36) : str2;
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @MainThread
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (bundle == null || (bundle2 = bundle.getBundle("com.google.firebase.analytics.screen_service")) == null) {
            return;
        }
        zza zzaVarZzv = zzv(activity);
        zzaVarZzv.zzbqh = bundle2.getLong("id");
        zzaVarZzv.zzbqf = bundle2.getString("name");
        zzaVarZzv.zzbqg = bundle2.getString("referrer_name");
    }

    @MainThread
    public void onActivityDestroyed(Activity activity) {
        this.zzbvq.remove(activity);
    }

    @MainThread
    public void onActivityPaused(Activity activity) {
        zza zzaVarZzv = zzv(activity);
        this.zzbvo = this.zzbvn;
        this.zzbvp = zznR().elapsedRealtime();
        this.zzbvn = null;
        zzKk().zzm(new 2(zzaVarZzv));
    }

    @MainThread
    public void onActivityResumed(Activity activity) {
        zza(activity, zzv(activity), false);
        zzJY().zzJU();
    }

    @MainThread
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zza zzaVar;
        if (bundle == null || (zzaVar = (zza) this.zzbvq.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzaVar.zzbqh);
        bundle2.putString("name", zzaVar.zzbqf);
        bundle2.putString("referrer_name", zzaVar.zzbqg);
        bundle.putBundle("com.google.firebase.analytics.screen_service", bundle2);
    }

    @MainThread
    public void registerOnScreenChangeCallback(@NonNull AppMeasurement.zzd zzdVar) {
        zzJW();
        if (zzdVar == null) {
            zzKl().zzMa().log("Attempting to register null OnScreenChangeCallback");
        } else {
            this.zzbvr.remove(zzdVar);
            this.zzbvr.add(zzdVar);
        }
    }

    @MainThread
    public void setCurrentScreen(@NonNull Activity activity, @Size(max = 36, min = 1) @Nullable String str, @Size(max = 36, min = 1) @Nullable String str2) {
        int i = Build.VERSION.SDK_INT;
        if (activity == null) {
            zzKl().zzMa().log("setCurrentScreen must be called with a non-null activity");
            return;
        }
        if (!zzKk().zzbc()) {
            zzKl().zzMa().log("setCurrentScreen must be called from the main thread");
            return;
        }
        if (this.zzbvs) {
            zzKl().zzMa().log("Cannot call setCurrentScreen from onScreenChangeCallback");
            return;
        }
        if (this.zzbvn == null) {
            zzKl().zzMa().log("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.zzbvq.get(activity) == null) {
            zzKl().zzMa().log("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = zzfS(activity.getClass().getCanonicalName());
        }
        boolean zEquals = this.zzbvn.zzbqg.equals(str2);
        boolean z = (this.zzbvn.zzbqf == null && str == null) || (this.zzbvn.zzbqf != null && this.zzbvn.zzbqf.equals(str));
        if (zEquals && z) {
            zzKl().zzMb().log("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() < 1 || str.length() > zzKn().zzKP())) {
            zzKl().zzMa().zzj("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() < 1 || str2.length() > zzKn().zzKP())) {
            zzKl().zzMa().zzj("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        zzKl().zzMe().zze("Setting current screen to name, class", str == null ? "null" : str, str2);
        zza zzaVar = new zza(str, str2, zzKh().zzNi());
        this.zzbvq.put(activity, zzaVar);
        zza(activity, zzaVar, true);
    }

    @MainThread
    public void unregisterOnScreenChangeCallback(@NonNull AppMeasurement.zzd zzdVar) {
        zzJW();
        this.zzbvr.remove(zzdVar);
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

    @WorkerThread
    public zza zzMU() {
        zzob();
        zzmR();
        return this.zzbvm;
    }

    public AppMeasurement.zzf zzMV() {
        zzJW();
        AppMeasurement.zzf zzfVar = this.zzbvn;
        if (zzfVar == null) {
            return null;
        }
        return new AppMeasurement.zzf(zzfVar);
    }

    @WorkerThread
    public void zza(String str, AppMeasurement.zzf zzfVar) {
        zzmR();
        synchronized (this) {
            if (this.zzbvu == null || this.zzbvu.equals(str) || zzfVar != null) {
                this.zzbvu = str;
                this.zzbvt = zzfVar;
            }
        }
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

    @MainThread
    zza zzv(@NonNull Activity activity) {
        com.google.android.gms.common.internal.zzac.zzw(activity);
        zza zzaVar = (zza) this.zzbvq.get(activity);
        if (zzaVar != null) {
            return zzaVar;
        }
        zza zzaVar2 = new zza(null, zzfS(activity.getClass().getCanonicalName()), zzKh().zzNi());
        this.zzbvq.put(activity, zzaVar2);
        return zzaVar2;
    }
}
