package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.support.annotation.Size;
import android.text.TextUtils;
import com.google.android.gms.internal.zzats;
import java.lang.reflect.InvocationTargetException;

public class zzati extends zzaug {
    static final String zzbrf = String.valueOf(com.google.android.gms.common.zze.GOOGLE_PLAY_SERVICES_VERSION_CODE / 1000).replaceAll("(\\d+)(\\d)(\\d\\d)", "$1.$2.$3");
    private Boolean zzaeZ;

    zzati(zzaue zzaueVar) {
        super(zzaueVar);
    }

    @Override
    public Context getContext() {
        return super.getContext();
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

    String zzKK() {
        return (String) zzats.zzbrO.get();
    }

    public int zzKL() {
        return 25;
    }

    public int zzKM() {
        return 40;
    }

    public int zzKN() {
        return 24;
    }

    int zzKO() {
        return 40;
    }

    int zzKP() {
        return 100;
    }

    int zzKQ() {
        return 256;
    }

    public int zzKR() {
        return 36;
    }

    public int zzKS() {
        return 2048;
    }

    int zzKT() {
        return 500;
    }

    public long zzKU() {
        return ((Integer) zzats.zzbrY.get()).intValue();
    }

    public long zzKV() {
        return ((Integer) zzats.zzbsa.get()).intValue();
    }

    int zzKW() {
        return 25;
    }

    int zzKX() {
        return 1000;
    }

    int zzKY() {
        return 25;
    }

    int zzKZ() {
        return 1000;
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

    public long zzKv() {
        return 10240L;
    }

    public long zzLA() {
        return Math.max(0L, ((Long) zzats.zzbsp.get()).longValue());
    }

    public int zzLB() {
        return Math.min(20, Math.max(0, ((Integer) zzats.zzbsq.get()).intValue()));
    }

    public String zzLC() {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "debug.firebase.analytics.app", "");
        } catch (ClassNotFoundException e) {
            zzKl().zzLY().zzj("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            zzKl().zzLY().zzj("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            zzKl().zzLY().zzj("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            zzKl().zzLY().zzj("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    long zzLa() {
        return 15552000000L;
    }

    long zzLb() {
        return 15552000000L;
    }

    long zzLc() {
        return 3600000L;
    }

    long zzLd() {
        return 60000L;
    }

    long zzLe() {
        return 61000L;
    }

    String zzLf() {
        return "google_app_measurement_local.db";
    }

    public boolean zzLg() {
        return false;
    }

    public boolean zzLh() {
        Boolean boolZzfp = zzfp("firebase_analytics_collection_deactivated");
        return boolZzfp != null && boolZzfp.booleanValue();
    }

    public Boolean zzLi() {
        return zzfp("firebase_analytics_collection_enabled");
    }

    public long zzLj() {
        return ((Long) zzats.zzbsr.get()).longValue();
    }

    public long zzLk() {
        return ((Long) zzats.zzbsm.get()).longValue();
    }

    public long zzLl() {
        return ((Long) zzats.zzbsn.get()).longValue();
    }

    public long zzLm() {
        return 1000L;
    }

    public int zzLn() {
        return Math.max(0, ((Integer) zzats.zzbrW.get()).intValue());
    }

    public int zzLo() {
        return Math.max(1, ((Integer) zzats.zzbrX.get()).intValue());
    }

    public int zzLp() {
        return 100000;
    }

    public String zzLq() {
        return (String) zzats.zzbse.get();
    }

    public long zzLr() {
        return ((Long) zzats.zzbrR.get()).longValue();
    }

    public long zzLs() {
        return Math.max(0L, ((Long) zzats.zzbsf.get()).longValue());
    }

    public long zzLt() {
        return Math.max(0L, ((Long) zzats.zzbsh.get()).longValue());
    }

    public long zzLu() {
        return Math.max(0L, ((Long) zzats.zzbsi.get()).longValue());
    }

    public long zzLv() {
        return Math.max(0L, ((Long) zzats.zzbsj.get()).longValue());
    }

    public long zzLw() {
        return Math.max(0L, ((Long) zzats.zzbsk.get()).longValue());
    }

    public long zzLx() {
        return Math.max(0L, ((Long) zzats.zzbsl.get()).longValue());
    }

    public long zzLy() {
        return ((Long) zzats.zzbsg.get()).longValue();
    }

    public long zzLz() {
        return Math.max(0L, ((Long) zzats.zzbso.get()).longValue());
    }

    public String zzP(String str, String str2) {
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderEncodedAuthority = builder.scheme((String) zzats.zzbrS.get()).encodedAuthority((String) zzats.zzbrT.get());
        String strValueOf = String.valueOf(str);
        builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", str2).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(10240L));
        return builder.build().toString();
    }

    public long zza(String str, zzats.zza zzaVar) {
        if (str == null) {
            return ((Long) zzaVar.get()).longValue();
        }
        String strZzZ = zzKi().zzZ(str, zzaVar.getKey());
        if (TextUtils.isEmpty(strZzZ)) {
            return ((Long) zzaVar.get()).longValue();
        }
        try {
            return ((Long) zzaVar.get(Long.valueOf(Long.valueOf(strZzZ).longValue()))).longValue();
        } catch (NumberFormatException e) {
            return ((Long) zzaVar.get()).longValue();
        }
    }

    public int zzb(String str, zzats.zza zzaVar) {
        if (str == null) {
            return ((Integer) zzaVar.get()).intValue();
        }
        String strZzZ = zzKi().zzZ(str, zzaVar.getKey());
        if (TextUtils.isEmpty(strZzZ)) {
            return ((Integer) zzaVar.get()).intValue();
        }
        try {
            return ((Integer) zzaVar.get(Integer.valueOf(Integer.valueOf(strZzZ).intValue()))).intValue();
        } catch (NumberFormatException e) {
            return ((Integer) zzaVar.get()).intValue();
        }
    }

    public int zzfj(@Size(min = 1) String str) {
        return Math.max(0, Math.min(1000000, zzb(str, zzats.zzbrZ)));
    }

    public int zzfk(@Size(min = 1) String str) {
        return zzb(str, zzats.zzbsb);
    }

    public int zzfl(@Size(min = 1) String str) {
        return zzb(str, zzats.zzbsc);
    }

    long zzfm(String str) {
        return zza(str, zzats.zzbrP);
    }

    int zzfn(String str) {
        return zzb(str, zzats.zzbss);
    }

    int zzfo(String str) {
        return Math.max(0, Math.min(2000, zzb(str, zzats.zzbst)));
    }

    @Nullable
    Boolean zzfp(@Size(min = 1) String str) {
        Boolean boolValueOf = null;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        try {
            if (getContext().getPackageManager() == null) {
                zzKl().zzLY().log("Failed to load metadata: PackageManager is null");
            } else {
                ApplicationInfo applicationInfo = zzadg.zzbi(getContext()).getApplicationInfo(getContext().getPackageName(), 128);
                if (applicationInfo == null) {
                    zzKl().zzLY().log("Failed to load metadata: ApplicationInfo is null");
                } else if (applicationInfo.metaData == null) {
                    zzKl().zzLY().log("Failed to load metadata: Metadata bundle is null");
                } else if (applicationInfo.metaData.containsKey(str)) {
                    boolValueOf = Boolean.valueOf(applicationInfo.metaData.getBoolean(str));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            zzKl().zzLY().zzj("Failed to load metadata: Package name not found", e);
        }
        return boolValueOf;
    }

    public int zzfq(String str) {
        return zzb(str, zzats.zzbrU);
    }

    public int zzfr(String str) {
        return Math.max(0, zzb(str, zzats.zzbrV));
    }

    public int zzfs(String str) {
        return Math.max(0, Math.min(1000000, zzb(str, zzats.zzbsd)));
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    public boolean zzoW() {
        if (this.zzaeZ == null) {
            synchronized (this) {
                if (this.zzaeZ == null) {
                    ApplicationInfo applicationInfo = getContext().getApplicationInfo();
                    String strZzzr = com.google.android.gms.common.util.zzu.zzzr();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.zzaeZ = Boolean.valueOf(str != null && str.equals(strZzzr));
                    }
                    if (this.zzaeZ == null) {
                        this.zzaeZ = Boolean.TRUE;
                        zzKl().zzLY().log("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.zzaeZ.booleanValue();
    }

    long zzpq() {
        return ((Long) zzats.zzbsu.get()).longValue();
    }

    public String zzpv() {
        return "google_app_measurement.db";
    }

    public long zzpz() {
        return Math.max(0L, ((Long) zzats.zzbrQ.get()).longValue());
    }

    public boolean zzwR() {
        return zzaba.zzwR();
    }
}
