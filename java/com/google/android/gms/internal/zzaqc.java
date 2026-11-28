package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.zzaqd;

public class zzaqc {
    private boolean zztZ = false;
    private zzaqd zzaXk = null;

    public void initialize(Context context) {
        synchronized (this) {
            if (this.zztZ) {
                return;
            }
            try {
                this.zzaXk = zzaqd.zza.asInterface(DynamiteModule.zza(context, DynamiteModule.zzaRY, "com.google.android.gms.flags").zzdT("com.google.android.gms.flags.impl.FlagProviderImpl"));
                this.zzaXk.init(com.google.android.gms.dynamic.zzd.zzA(context));
                this.zztZ = true;
            } catch (RemoteException | DynamiteModule.zza e) {
                Log.w("FlagValueProvider", "Failed to initialize flags module.", e);
            }
        }
    }

    public <T> Object zzb(zzaqa zzaqaVar) {
        synchronized (this) {
            if (this.zztZ) {
                return zzaqaVar.zza(this.zzaXk);
            }
            return zzaqaVar.zzfr();
        }
    }
}
