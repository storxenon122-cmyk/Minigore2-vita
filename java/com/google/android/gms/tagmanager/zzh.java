package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzh extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.APP_VERSION.toString();
    private final Context mContext;

    public zzh(Context context) {
        super(ID, new String[0]);
        this.mContext = context;
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        try {
            return zzdl.zzR(Integer.valueOf(this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionCode));
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(this.mContext.getPackageName());
            String strValueOf2 = String.valueOf(e.getMessage());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 25 + String.valueOf(strValueOf2).length()).append("Package name ").append(strValueOf).append(" not found. ").append(strValueOf2).toString());
            return zzdl.zzRR();
        }
    }
}
