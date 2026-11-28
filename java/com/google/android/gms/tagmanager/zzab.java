package com.google.android.gms.tagmanager;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzab extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.DEVICE_ID.toString();
    private final Context mContext;

    public zzab(Context context) {
        super(ID, new String[0]);
        this.mContext = context;
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String strZzbU = zzbU(this.mContext);
        return strZzbU == null ? zzdl.zzRR() : zzdl.zzR(strZzbU);
    }

    protected String zzbU(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }
}
