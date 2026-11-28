package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

public class zzbn extends zzca {
    private long startTime;

    public zzbn(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, long j, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.startTime = j;
    }

    @Override
    protected void zzbd() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zzre.invoke(null, new Object[0])).longValue();
        synchronized (this.zzqV) {
            this.zzqV.zzca = Long.valueOf(jLongValue);
            if (this.startTime != 0) {
                this.zzqV.zzbq = Long.valueOf(jLongValue - this.startTime);
                this.zzqV.zzbv = Long.valueOf(this.startTime);
            }
        }
    }
}
