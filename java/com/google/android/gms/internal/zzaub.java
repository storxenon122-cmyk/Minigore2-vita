package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.MainThread;
import com.google.android.gms.measurement.AppMeasurement;

public final class zzaub {
    private final zza zzbty;

    class 1 implements Runnable {
        final long zzbtA;
        final Bundle zzbtB;
        final zzatx zzbtC;
        final zzaue zzbtz;
        final Context zztf;

        1(zzaub zzaubVar, zzaue zzaueVar, long j, Bundle bundle, Context context, zzatx zzatxVar) {
            this.zzbtz = zzaueVar;
            this.zzbtA = j;
            this.zzbtB = bundle;
            this.zztf = context;
            this.zzbtC = zzatxVar;
        }

        @Override
        public void run() throws Throwable {
            zzaus zzausVarZzS = this.zzbtz.zzKg().zzS(this.zzbtz.zzKb().zzke(), "_fot");
            long jLongValue = (zzausVarZzS == null || !(zzausVarZzS.mValue instanceof Long)) ? 0L : ((Long) zzausVarZzS.mValue).longValue();
            long j = this.zzbtA;
            long j2 = (jLongValue <= 0 || (j < jLongValue && j > 0)) ? j : jLongValue - 1;
            if (j2 > 0) {
                this.zzbtB.putLong("click_timestamp", j2);
            }
            AppMeasurement.getInstance(this.zztf).logEventInternal("auto", "_cmp", this.zzbtB);
            this.zzbtC.zzMe().log("Install campaign recorded");
        }
    }

    public interface zza {
        void doStartService(Context context, Intent intent);
    }

    public zzaub(zza zzaVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzaVar);
        this.zzbty = zzaVar;
    }

    public static boolean zzi(Context context, boolean z) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        return zzaut.zza(context, z ? "com.google.android.gms.measurement.PackageMeasurementReceiver" : "com.google.android.gms.measurement.AppMeasurementReceiver", false);
    }

    @MainThread
    public void onReceive(Context context, Intent intent) {
        zzaue zzaueVarZzbM = zzaue.zzbM(context);
        zzatx zzatxVarZzKl = zzaueVarZzbM.zzKl();
        if (intent == null) {
            zzatxVarZzKl.zzMa().log("Receiver called with null intent");
            return;
        }
        zzaueVarZzbM.zzKn().zzLg();
        String action = intent.getAction();
        zzatxVarZzKl.zzMe().zzj("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zzaum.zzj(context, false);
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            this.zzbty.doStartService(context, className);
            return;
        }
        if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra == null) {
                zzatxVarZzKl.zzMe().log("Install referrer extras are null");
                return;
            }
            Bundle bundleZzu = zzaueVarZzbM.zzKh().zzu(Uri.parse(stringExtra));
            if (bundleZzu == null) {
                zzatxVarZzKl.zzMe().log("No campaign defined in install referrer broadcast");
                return;
            }
            long longExtra = 1000 * intent.getLongExtra("referrer_timestamp_seconds", 0L);
            if (longExtra == 0) {
                zzatxVarZzKl.zzMa().log("Install referrer is missing timestamp");
            }
            zzaueVarZzbM.zzKk().zzm(new 1(this, zzaueVarZzbM, longExtra, bundleZzu, context, zzatxVarZzKl));
        }
    }
}
