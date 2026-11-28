package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzco;

@zzme
public final class zzcm extends zzco.zza {
    private final zzav zzrO;
    private final zzaw zzrP;
    private final zzat zzrQ;
    private boolean zzrR = false;

    public zzcm(String str, Context context, boolean z) {
        this.zzrO = zzav.zza(str, context, z);
        this.zzrP = new zzaw(this.zzrO);
        this.zzrQ = z ? null : zzat.zzc(context);
    }

    private IObjectWrapper zza(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, boolean z) {
        try {
            Uri uri = (Uri) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
            Context context = (Context) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper2);
            return com.google.android.gms.dynamic.zzd.zzA(z ? this.zzrP.zza(uri, context) : this.zzrP.zzb(uri, context));
        } catch (zzax e) {
            return null;
        }
    }

    @Override
    public IObjectWrapper zza(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return zza(iObjectWrapper, iObjectWrapper2, true);
    }

    @Override
    public String zza(IObjectWrapper iObjectWrapper, String str) {
        return this.zzrO.zzb((Context) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper), str);
    }

    @Override
    public String zza(IObjectWrapper iObjectWrapper, byte[] bArr) {
        Context context = (Context) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
        String strZza = this.zzrO.zza(context, bArr);
        if (this.zzrQ == null || !this.zzrR) {
            return strZza;
        }
        String strZza2 = this.zzrQ.zza(strZza, this.zzrQ.zza(context, bArr));
        this.zzrR = false;
        return strZza2;
    }

    @Override
    public boolean zza(IObjectWrapper iObjectWrapper) {
        return this.zzrP.zza((Uri) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper));
    }

    @Override
    public IObjectWrapper zzb(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return zza(iObjectWrapper, iObjectWrapper2, false);
    }

    @Override
    public void zzb(String str, String str2) {
        this.zzrP.zzb(str, str2);
    }

    @Override
    public boolean zzb(IObjectWrapper iObjectWrapper) {
        return this.zzrP.zzc((Uri) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper));
    }

    @Override
    public boolean zzb(String str, boolean z) {
        if (this.zzrQ == null) {
            return false;
        }
        this.zzrQ.zza(new AdvertisingIdClient.Info(str, z));
        this.zzrR = true;
        return true;
    }

    @Override
    public String zzbt() {
        return "ms";
    }

    @Override
    public String zzc(IObjectWrapper iObjectWrapper) {
        return zza(iObjectWrapper, (byte[]) null);
    }

    @Override
    public void zzd(IObjectWrapper iObjectWrapper) {
        this.zzrP.zza((MotionEvent) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper));
    }

    @Override
    public void zzm(String str) {
        this.zzrP.zzm(str);
    }
}
