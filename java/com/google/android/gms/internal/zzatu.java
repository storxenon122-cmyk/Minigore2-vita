package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

public class zzatu extends zzauh {
    private String mAppId;
    private String zzVX;
    private String zzacL;
    private String zzacM;
    private long zzbqA;
    private String zzbqw;
    private int zzbsv;
    private long zzbsw;

    zzatu(zzaue zzaueVar) {
        super(zzaueVar);
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    String getGmpAppId() {
        zzob();
        return this.zzVX;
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

    String zzKu() {
        zzob();
        return this.zzbqw;
    }

    long zzKv() {
        return zzKn().zzKv();
    }

    @WorkerThread
    long zzKw() {
        zzob();
        zzmR();
        if (this.zzbsw == 0) {
            this.zzbsw = this.zzbqc.zzKh().zzL(getContext(), getContext().getPackageName());
        }
        return this.zzbsw;
    }

    int zzLX() {
        zzob();
        return this.zzbsv;
    }

    protected void zzbw(Status status) {
        if (status == null) {
            zzKl().zzLY().log("GoogleService failed to initialize (no status)");
        } else {
            zzKl().zzLY().zze("GoogleService failed to initialize, status", Integer.valueOf(status.getStatusCode()), status.getStatusMessage());
        }
    }

    @WorkerThread
    zzatd zzfD(String str) {
        zzmR();
        return new zzatd(zzke(), getGmpAppId(), zzmZ(), zzLX(), zzKu(), zzKv(), zzKw(), str, this.zzbqc.isEnabled(), !zzKm().zzbtq, zzKm().zzKq(), zzuW());
    }

    String zzke() {
        zzob();
        return this.mAppId;
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
        String string;
        boolean z;
        String installerPackageName = "unknown";
        String str = "Unknown";
        int i = Integer.MIN_VALUE;
        string = "Unknown";
        String packageName = getContext().getPackageName();
        PackageManager packageManager = getContext().getPackageManager();
        if (packageManager == null) {
            zzKl().zzLY().zzj("PackageManager is null, app identity information might be inaccurate. appId", zzatx.zzfE(packageName));
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException e) {
                zzKl().zzLY().zzj("Error retrieving app installer package name. appId", zzatx.zzfE(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(getContext().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    string = TextUtils.isEmpty(applicationLabel) ? "Unknown" : applicationLabel.toString();
                    str = packageInfo.versionName;
                    i = packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                zzKl().zzLY().zze("Error retrieving package info. appId, appName", zzatx.zzfE(packageName), string);
            }
        }
        this.mAppId = packageName;
        this.zzbqw = installerPackageName;
        this.zzacM = str;
        this.zzbsv = i;
        this.zzacL = string;
        this.zzbsw = 0L;
        zzKn().zzLg();
        Status statusZzaQ = zzaba.zzaQ(getContext());
        boolean z2 = statusZzaQ != null && statusZzaQ.isSuccess();
        if (!z2) {
            zzbw(statusZzaQ);
        }
        if (z2) {
            Boolean boolZzLi = zzKn().zzLi();
            if (zzKn().zzLh()) {
                zzKl().zzMc().log("Collection disabled with firebase_analytics_collection_deactivated=1");
                z = false;
            } else if (boolZzLi != null && !boolZzLi.booleanValue()) {
                zzKl().zzMc().log("Collection disabled with firebase_analytics_collection_enabled=0");
                z = false;
            } else if (boolZzLi == null && zzKn().zzwR()) {
                zzKl().zzMc().log("Collection disabled with google_app_measurement_enable=0");
                z = false;
            } else {
                zzKl().zzMe().log("Collection enabled");
                z = true;
            }
        } else {
            z = false;
        }
        this.zzVX = "";
        this.zzbqA = 0L;
        zzKn().zzLg();
        try {
            String strZzwQ = zzaba.zzwQ();
            if (TextUtils.isEmpty(strZzwQ)) {
                strZzwQ = "";
            }
            this.zzVX = strZzwQ;
            if (z) {
                zzKl().zzMe().zze("App package, google app id", this.mAppId, this.zzVX);
            }
        } catch (IllegalStateException e3) {
            zzKl().zzLY().zze("getGoogleAppId or isMeasurementEnabled failed with exception. appId", zzatx.zzfE(packageName), e3);
        }
    }

    String zzmZ() {
        zzob();
        return this.zzacM;
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    long zzuW() {
        zzob();
        return 0L;
    }
}
