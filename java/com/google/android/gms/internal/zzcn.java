package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzco;
import com.google.android.gms.internal.zzcp;

public final class zzcn extends com.google.android.gms.dynamic.zzf<zzcp> {
    private static final zzcn zzrS = new zzcn();

    private zzcn() {
        super("com.google.android.gms.ads.adshield.AdShieldCreatorImpl");
    }

    public static zzco zzb(String str, Context context, boolean z) {
        zzco zzcoVarZzc;
        return (com.google.android.gms.common.zze.zzuY().isGooglePlayServicesAvailable(context) != 0 || (zzcoVarZzc = zzrS.zzc(str, context, z)) == null) ? new zzcm(str, context, z) : zzcoVarZzc;
    }

    private zzco zzc(String str, Context context, boolean z) {
        IObjectWrapper iObjectWrapperZzA = com.google.android.gms.dynamic.zzd.zzA(context);
        try {
            return zzco.zza.zzd(z ? ((zzcp) zzbl(context)).zza(str, iObjectWrapperZzA) : ((zzcp) zzbl(context)).zzb(str, iObjectWrapperZzA));
        } catch (RemoteException | zzf.zza e) {
            return null;
        }
    }

    @Override
    public zzcp zzc(IBinder iBinder) {
        return zzcp.zza.zze(iBinder);
    }
}
