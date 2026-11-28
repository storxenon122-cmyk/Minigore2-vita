package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

public class zztn extends zzsa {
    protected boolean zzabJ;
    protected String zzacL;
    protected String zzacM;
    protected int zzafc;
    protected boolean zzagV;
    protected boolean zzagW;
    protected int zzage;

    public zztn(zzsc zzscVar) {
        super(zzscVar);
    }

    private static int zzck(String str) {
        String lowerCase = str.toLowerCase();
        if ("verbose".equals(lowerCase)) {
            return 0;
        }
        if ("info".equals(lowerCase)) {
            return 1;
        }
        if ("warning".equals(lowerCase)) {
            return 2;
        }
        return "error".equals(lowerCase) ? 3 : -1;
    }

    void zza(zzsy zzsyVar) {
        int iZzck;
        zzbP("Loading global XML config values");
        if (zzsyVar.zzpG()) {
            String strZzmY = zzsyVar.zzmY();
            this.zzacL = strZzmY;
            zzb("XML config - app name", strZzmY);
        }
        if (zzsyVar.zzpH()) {
            String strZzmZ = zzsyVar.zzmZ();
            this.zzacM = strZzmZ;
            zzb("XML config - app version", strZzmZ);
        }
        if (zzsyVar.zzpI() && (iZzck = zzck(zzsyVar.zzpJ())) >= 0) {
            this.zzafc = iZzck;
            zza("XML config - log level", Integer.valueOf(iZzck));
        }
        if (zzsyVar.zzpK()) {
            int iZzpL = zzsyVar.zzpL();
            this.zzage = iZzpL;
            this.zzagV = true;
            zzb("XML config - dispatch period (sec)", Integer.valueOf(iZzpL));
        }
        if (zzsyVar.zzpM()) {
            boolean zZzpN = zzsyVar.zzpN();
            this.zzabJ = zZzpN;
            this.zzagW = true;
            zzb("XML config - dry run", Boolean.valueOf(zZzpN));
        }
    }

    @Override
    protected void zzmS() {
        zzqC();
    }

    public String zzmY() {
        zzob();
        return this.zzacL;
    }

    public String zzmZ() {
        zzob();
        return this.zzacM;
    }

    public boolean zzpI() {
        zzob();
        return false;
    }

    public boolean zzpK() {
        zzob();
        return this.zzagV;
    }

    public boolean zzpM() {
        zzob();
        return this.zzagW;
    }

    public boolean zzpN() {
        zzob();
        return this.zzabJ;
    }

    public int zzqB() {
        zzob();
        return this.zzage;
    }

    protected void zzqC() {
        ApplicationInfo applicationInfo;
        int i;
        zzsy zzsyVar;
        Context context = getContext();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 129);
        } catch (PackageManager.NameNotFoundException e) {
            zzd("PackageManager doesn't know about the app package", e);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            zzbS("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null || (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) <= 0 || (zzsyVar = (zzsy) new zzsx(zznQ()).zzaI(i)) == null) {
            return;
        }
        zza(zzsyVar);
    }
}
