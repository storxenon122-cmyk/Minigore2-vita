package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzey;
import com.google.android.gms.internal.zzez;

@zzme
public class zzfj extends com.google.android.gms.dynamic.zzf<zzez> {
    public zzfj() {
        super("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl");
    }

    public zzey zzm(Context context) {
        try {
            return zzey.zza.zzu(((zzez) zzbl(context)).zza(com.google.android.gms.dynamic.zzd.zzA(context), 10240000));
        } catch (RemoteException e) {
            zzqf.zzc("Could not get remote MobileAdsSettingManager.", e);
            return null;
        } catch (zzf.zza e2) {
            zzqf.zzc("Could not get remote MobileAdsSettingManager.", e2);
            return null;
        }
    }

    @Override
    public zzez zzc(IBinder iBinder) {
        return zzez.zza.zzv(iBinder);
    }
}
