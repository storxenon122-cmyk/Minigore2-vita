package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;

public class zzsd {
    private final Context zzaeg;
    private final Context zzwi;

    public zzsd(Context context) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.zzac.zzb(applicationContext, "Application context can't be null");
        this.zzwi = applicationContext;
        this.zzaeg = applicationContext;
    }

    public Context getApplicationContext() {
        return this.zzwi;
    }

    protected zzss zza(zzsc zzscVar) {
        return new zzss(zzscVar);
    }

    protected com.google.android.gms.analytics.zzh zzao(Context context) {
        return com.google.android.gms.analytics.zzh.zzam(context);
    }

    protected zzsh zzb(zzsc zzscVar) {
        return new zzsh(zzscVar);
    }

    protected zzrx zzc(zzsc zzscVar) {
        return new zzrx(zzscVar);
    }

    protected zzsk zzd(zzsc zzscVar) {
        return new zzsk(zzscVar);
    }

    protected zztn zze(zzsc zzscVar) {
        return new zztn(zzscVar);
    }

    protected zztd zzf(zzsc zzscVar) {
        return new zztd(zzscVar);
    }

    protected zzsp zzg(zzsc zzscVar) {
        return new zzsp(zzscVar);
    }

    protected com.google.android.gms.common.util.zze zzh(zzsc zzscVar) {
        return com.google.android.gms.common.util.zzi.zzzc();
    }

    protected GoogleAnalytics zzi(zzsc zzscVar) {
        return new GoogleAnalytics(zzscVar);
    }

    zzsi zzj(zzsc zzscVar) {
        return new zzsi(zzscVar, this);
    }

    zzte zzk(zzsc zzscVar) {
        return new zzte(zzscVar);
    }

    protected zzry zzl(zzsc zzscVar) {
        return new zzry(zzscVar, this);
    }

    public zzsg zzm(zzsc zzscVar) {
        return new zzsg(zzscVar);
    }

    public zztf zzn(zzsc zzscVar) {
        return new zztf(zzscVar);
    }

    public zzsf zzo(zzsc zzscVar) {
        return new zzsf(zzscVar);
    }

    public Context zzod() {
        return this.zzaeg;
    }

    public zzst zzp(zzsc zzscVar) {
        return new zzst(zzscVar);
    }

    public zztg zzq(zzsc zzscVar) {
        return new zztg(zzscVar);
    }
}
