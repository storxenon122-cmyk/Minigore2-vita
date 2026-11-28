package com.google.android.gms.internal;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.zzag;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class zzbo extends zzca {
    public zzbo(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    private void zzbi() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zzqV) {
            this.zzqV.zzbW = (String) this.zzre.invoke(null, this.zzpz.getApplicationContext());
        }
    }

    private void zzbj() {
        AdvertisingIdClient advertisingIdClientZzaY = this.zzpz.zzaY();
        if (advertisingIdClientZzaY == null) {
            return;
        }
        try {
            AdvertisingIdClient.Info info = advertisingIdClientZzaY.getInfo();
            String strZzr = zzbf.zzr(info.getId());
            if (strZzr != null) {
                synchronized (this.zzqV) {
                    this.zzqV.zzbW = strZzr;
                    this.zzqV.zzbY = Boolean.valueOf(info.isLimitAdTrackingEnabled());
                    this.zzqV.zzbX = 5;
                }
            }
        } catch (IOException e) {
        }
    }

    @Override
    protected void zzbd() throws IllegalAccessException, InvocationTargetException {
        if (this.zzpz.zzaN()) {
            zzbj();
        } else {
            zzbi();
        }
    }
}
