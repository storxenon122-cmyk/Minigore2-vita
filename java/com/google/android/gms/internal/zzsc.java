package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import java.lang.Thread;

public class zzsc {
    private static volatile zzsc zzadR;
    private final Context mContext;
    private final Context zzadS;
    private final zzsp zzadT;
    private final zztd zzadU;
    private final com.google.android.gms.analytics.zzh zzadV;
    private final zzry zzadW;
    private final zzst zzadX;
    private final zztn zzadY;
    private final zztg zzadZ;
    private final GoogleAnalytics zzaea;
    private final zzsk zzaeb;
    private final zzrx zzaec;
    private final zzsh zzaed;
    private final zzss zzaee;
    private final com.google.android.gms.common.util.zze zzuP;

    class 1 implements Thread.UncaughtExceptionHandler {
        1() {
        }

        @Override
        public void uncaughtException(Thread thread, Throwable th) {
            zztd zztdVarZzoe = zzsc.this.zzoe();
            if (zztdVarZzoe != null) {
                zztdVarZzoe.zze("Job execution failed", th);
            }
        }
    }

    protected zzsc(zzsd zzsdVar) {
        Context applicationContext = zzsdVar.getApplicationContext();
        com.google.android.gms.common.internal.zzac.zzb(applicationContext, "Application context can't be null");
        Context contextZzod = zzsdVar.zzod();
        com.google.android.gms.common.internal.zzac.zzw(contextZzod);
        this.mContext = applicationContext;
        this.zzadS = contextZzod;
        this.zzuP = zzsdVar.zzh(this);
        this.zzadT = zzsdVar.zzg(this);
        zztd zztdVarZzf = zzsdVar.zzf(this);
        zztdVarZzf.initialize();
        this.zzadU = zztdVarZzf;
        zztd zztdVarZznS = zznS();
        String str = zzsb.VERSION;
        zztdVarZznS.zzbR(new StringBuilder(String.valueOf(str).length() + 134).append("Google Analytics ").append(str).append(" is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4").toString());
        zztg zztgVarZzq = zzsdVar.zzq(this);
        zztgVarZzq.initialize();
        this.zzadZ = zztgVarZzq;
        zztn zztnVarZze = zzsdVar.zze(this);
        zztnVarZze.initialize();
        this.zzadY = zztnVarZze;
        zzry zzryVarZzl = zzsdVar.zzl(this);
        zzsk zzskVarZzd = zzsdVar.zzd(this);
        zzrx zzrxVarZzc = zzsdVar.zzc(this);
        zzsh zzshVarZzb = zzsdVar.zzb(this);
        zzss zzssVarZza = zzsdVar.zza(this);
        com.google.android.gms.analytics.zzh zzhVarZzao = zzsdVar.zzao(applicationContext);
        zzhVarZzao.zza(zzoc());
        this.zzadV = zzhVarZzao;
        GoogleAnalytics googleAnalyticsZzi = zzsdVar.zzi(this);
        zzskVarZzd.initialize();
        this.zzaeb = zzskVarZzd;
        zzrxVarZzc.initialize();
        this.zzaec = zzrxVarZzc;
        zzshVarZzb.initialize();
        this.zzaed = zzshVarZzb;
        zzssVarZza.initialize();
        this.zzaee = zzssVarZza;
        zzst zzstVarZzp = zzsdVar.zzp(this);
        zzstVarZzp.initialize();
        this.zzadX = zzstVarZzp;
        zzryVarZzl.initialize();
        this.zzadW = zzryVarZzl;
        googleAnalyticsZzi.initialize();
        this.zzaea = googleAnalyticsZzi;
        zzryVarZzl.start();
    }

    private void zza(zzsa zzsaVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzsaVar, "Analytics service not created/initialized");
        com.google.android.gms.common.internal.zzac.zzb(zzsaVar.isInitialized(), "Analytics service not initialized");
    }

    public static zzsc zzan(Context context) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        if (zzadR == null) {
            synchronized (zzsc.class) {
                if (zzadR == null) {
                    com.google.android.gms.common.util.zze zzeVarZzzc = com.google.android.gms.common.util.zzi.zzzc();
                    long jElapsedRealtime = zzeVarZzzc.elapsedRealtime();
                    zzsc zzscVar = new zzsc(new zzsd(context));
                    zzadR = zzscVar;
                    GoogleAnalytics.zzmx();
                    long jElapsedRealtime2 = zzeVarZzzc.elapsedRealtime() - jElapsedRealtime;
                    long jLongValue = ((Long) zzsw.zzafZ.get()).longValue();
                    if (jElapsedRealtime2 > jLongValue) {
                        zzscVar.zznS().zzc("Slow initialization (ms)", Long.valueOf(jElapsedRealtime2), Long.valueOf(jLongValue));
                    }
                }
            }
        }
        return zzadR;
    }

    public Context getContext() {
        return this.mContext;
    }

    public zzry zzmA() {
        zza(this.zzadW);
        return this.zzadW;
    }

    public zztn zzmB() {
        zza(this.zzadY);
        return this.zzadY;
    }

    public void zzmR() {
        com.google.android.gms.analytics.zzh.zzmR();
    }

    public com.google.android.gms.common.util.zze zznR() {
        return this.zzuP;
    }

    public zztd zznS() {
        zza(this.zzadU);
        return this.zzadU;
    }

    public zzsp zznT() {
        return this.zzadT;
    }

    public com.google.android.gms.analytics.zzh zznU() {
        com.google.android.gms.common.internal.zzac.zzw(this.zzadV);
        return this.zzadV;
    }

    public zzst zznV() {
        zza(this.zzadX);
        return this.zzadX;
    }

    public zztg zznW() {
        zza(this.zzadZ);
        return this.zzadZ;
    }

    public zzsh zznZ() {
        zza(this.zzaed);
        return this.zzaed;
    }

    public zzss zzoa() {
        return this.zzaee;
    }

    protected Thread.UncaughtExceptionHandler zzoc() {
        return new 1();
    }

    public Context zzod() {
        return this.zzadS;
    }

    public zztd zzoe() {
        return this.zzadU;
    }

    public GoogleAnalytics zzof() {
        com.google.android.gms.common.internal.zzac.zzw(this.zzaea);
        com.google.android.gms.common.internal.zzac.zzb(this.zzaea.isInitialized(), "Analytics instance not initialized");
        return this.zzaea;
    }

    public zztg zzog() {
        if (this.zzadZ == null || !this.zzadZ.isInitialized()) {
            return null;
        }
        return this.zzadZ;
    }

    public zzrx zzoh() {
        zza(this.zzaec);
        return this.zzaec;
    }

    public zzsk zzoi() {
        zza(this.zzaeb);
        return this.zzaeb;
    }
}
