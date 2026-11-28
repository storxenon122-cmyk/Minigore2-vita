package com.google.android.gms.internal;

import com.google.android.gms.internal.zzn;
import java.io.UnsupportedEncodingException;

public class zzac extends zzl<String> {
    private final zzn.zzb zzaG;

    public zzac(int i, String str, zzn.zzb zzbVar, zzn.zza zzaVar) {
        super(i, str, zzaVar);
        this.zzaG = zzbVar;
    }

    @Override
    protected zzn zza(zzj zzjVar) {
        String str;
        try {
            str = new String(zzjVar.data, zzy.zza(zzjVar.zzz));
        } catch (UnsupportedEncodingException e) {
            str = new String(zzjVar.data);
        }
        return zzn.zza(str, zzy.zzb(zzjVar));
    }

    @Override
    public void zza(String str) {
        this.zzaG.zzb(str);
    }
}
