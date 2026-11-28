package com.google.android.gms.internal;

import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.internal.zzabh;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public class zzabi {
    private final Set zzasL = Collections.newSetFromMap(new WeakHashMap());

    public static <L> zzabh.zzb zza(@NonNull Object obj, @NonNull String str) {
        com.google.android.gms.common.internal.zzac.zzb(obj, "Listener must not be null");
        com.google.android.gms.common.internal.zzac.zzb(str, "Listener type must not be null");
        com.google.android.gms.common.internal.zzac.zzh(str, "Listener type must not be empty");
        return new zzabh.zzb(obj, str);
    }

    public static <L> zzabh zzb(@NonNull Object obj, @NonNull Looper looper, @NonNull String str) {
        com.google.android.gms.common.internal.zzac.zzb(obj, "Listener must not be null");
        com.google.android.gms.common.internal.zzac.zzb(looper, "Looper must not be null");
        com.google.android.gms.common.internal.zzac.zzb(str, "Listener type must not be null");
        return new zzabh(looper, obj, str);
    }

    public void release() {
        Iterator it = this.zzasL.iterator();
        while (it.hasNext()) {
            ((zzabh) it.next()).clear();
        }
        this.zzasL.clear();
    }

    public <L> zzabh zza(@NonNull Object obj, @NonNull Looper looper, @NonNull String str) {
        zzabh zzabhVarZzb = zzb(obj, looper, str);
        this.zzasL.add(zzabhVarZzb);
        return zzabhVarZzb;
    }

    public <L> zzabh zzb(@NonNull Object obj, Looper looper) {
        return zza(obj, looper, "NO_TYPE");
    }
}
