package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.util.ArrayList;
import java.util.List;

public class zzav extends zzau {
    private static final String TAG = zzav.class.getSimpleName();

    protected zzav(Context context, String str, boolean z) {
        super(context, str, z);
    }

    public static zzav zza(String str, Context context, boolean z) {
        zza(context, z);
        return new zzav(context, str, z);
    }

    @Override
    protected List zzb(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        if (zzbdVar.zzaI() == null || !this.zzpU) {
            return super.zzb(zzbdVar, zzaVar, zzaVar2);
        }
        int iZzQ = zzbdVar.zzQ();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.zzb(zzbdVar, zzaVar, zzaVar2));
        arrayList.add(new zzbo(zzbdVar, zzaz.zzai(), zzaz.zzaj(), zzaVar, iZzQ, 24));
        return arrayList;
    }
}
