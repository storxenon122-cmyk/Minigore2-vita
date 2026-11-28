package com.google.android.gms.internal;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.internal.zzauk;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Iterator;
import java.util.Map;

public class zzatb extends zzaug {
    private final Map zzbql;
    private final Map zzbqm;
    private long zzbqn;

    class 1 implements Runnable {
        final long zzbqo;
        final String zztd;

        1(String str, long j) {
            this.zztd = str;
            this.zzbqo = j;
        }

        @Override
        public void run() {
            zzatb.zza(zzatb.this, this.zztd, this.zzbqo);
        }
    }

    class 2 implements Runnable {
        final long zzbqo;
        final String zztd;

        2(String str, long j) {
            this.zztd = str;
            this.zzbqo = j;
        }

        @Override
        public void run() {
            zzatb.zzb(zzatb.this, this.zztd, this.zzbqo);
        }
    }

    class 3 implements Runnable {
        final long zzbqo;

        3(long j) {
            this.zzbqo = j;
        }

        @Override
        public void run() {
            zzatb.zza(zzatb.this, this.zzbqo);
        }
    }

    public zzatb(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbqm = new ArrayMap();
        this.zzbql = new ArrayMap();
    }

    @WorkerThread
    private void zzX(long j) {
        Iterator it = this.zzbql.keySet().iterator();
        while (it.hasNext()) {
            this.zzbql.put((String) it.next(), Long.valueOf(j));
        }
        if (this.zzbql.isEmpty()) {
            return;
        }
        this.zzbqn = j;
    }

    @WorkerThread
    private void zza(long j, AppMeasurement.zzf zzfVar) {
        if (zzfVar == null) {
            zzKl().zzMe().log("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzKl().zzMe().zzj("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        zzauk.zza(zzfVar, bundle);
        zzKa().zze("am", "_xa", bundle);
    }

    static void zza(zzatb zzatbVar, long j) {
        zzatbVar.zzX(j);
    }

    static void zza(zzatb zzatbVar, String str, long j) {
        zzatbVar.zzf(str, j);
    }

    @WorkerThread
    private void zza(String str, long j, AppMeasurement.zzf zzfVar) {
        if (zzfVar == null) {
            zzKl().zzMe().log("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzKl().zzMe().zzj("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        zzauk.zza(zzfVar, bundle);
        zzKa().zze("am", "_xu", bundle);
    }

    static void zzb(zzatb zzatbVar, String str, long j) {
        zzatbVar.zzg(str, j);
    }

    @WorkerThread
    private void zzf(String str, long j) {
        zzJW();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        if (this.zzbqm.isEmpty()) {
            this.zzbqn = j;
        }
        Integer num = (Integer) this.zzbqm.get(str);
        if (num != null) {
            this.zzbqm.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.zzbqm.size() >= 100) {
            zzKl().zzMa().log("Too many ads visible");
        } else {
            this.zzbqm.put(str, 1);
            this.zzbql.put(str, Long.valueOf(j));
        }
    }

    @WorkerThread
    private void zzg(String str, long j) {
        zzJW();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        Integer num = (Integer) this.zzbqm.get(str);
        if (num == null) {
            zzKl().zzLY().zzj("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        zzauk.zza zzaVarZzMU = zzKe().zzMU();
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            this.zzbqm.put(str, Integer.valueOf(iIntValue));
            return;
        }
        this.zzbqm.remove(str);
        Long l = (Long) this.zzbql.get(str);
        if (l == null) {
            zzKl().zzLY().log("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            this.zzbql.remove(str);
            zza(str, jLongValue, zzaVarZzMU);
        }
        if (this.zzbqm.isEmpty()) {
            if (this.zzbqn == 0) {
                zzKl().zzLY().log("First ad exposure time was never set");
            } else {
                zza(j - this.zzbqn, zzaVarZzMU);
                this.zzbqn = 0L;
            }
        }
    }

    public void beginAdUnitExposure(String str) {
        int i = Build.VERSION.SDK_INT;
        if (str == null || str.length() == 0) {
            zzKl().zzLY().log("Ad unit id must be a non-empty string");
        } else {
            zzKk().zzm(new 1(str, zznR().elapsedRealtime()));
        }
    }

    public void endAdUnitExposure(String str) {
        int i = Build.VERSION.SDK_INT;
        if (str == null || str.length() == 0) {
            zzKl().zzLY().log("Ad unit id must be a non-empty string");
        } else {
            zzKk().zzm(new 2(str, zznR().elapsedRealtime()));
        }
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    public void zzJU() {
        zzKk().zzm(new 3(zznR().elapsedRealtime()));
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    @WorkerThread
    public void zzW(long j) {
        zzauk.zza zzaVarZzMU = zzKe().zzMU();
        for (String str : this.zzbql.keySet()) {
            zza(str, j - ((Long) this.zzbql.get(str)).longValue(), zzaVarZzMU);
        }
        if (!this.zzbql.isEmpty()) {
            zza(j - this.zzbqn, zzaVarZzMU);
        }
        zzX(j);
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
