package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzme
public class zzjy implements zzjp {
    private final Context mContext;
    private final zzjr zzKY;
    private final boolean zzLa;
    private final zzmk zzLo;
    private final long zzLp;
    private final long zzLq;
    private zzju zzLy;
    private final zzgl zzsn;
    private final zzka zzsz;
    private final boolean zzwf;
    private final Object zzrJ = new Object();
    private boolean zzLs = false;
    private List zzLu = new ArrayList();

    class 1 implements Runnable {
        final zzjv zzLz;

        1(zzjy zzjyVar, zzjv zzjvVar) {
            this.zzLz = zzjvVar;
        }

        @Override
        public void run() {
            try {
                this.zzLz.zzLj.destroy();
            } catch (RemoteException e) {
                zzpk.zzc("Could not destroy mediation adapter.", e);
            }
        }
    }

    public zzjy(Context context, zzmk zzmkVar, zzka zzkaVar, zzjr zzjrVar, boolean z, boolean z2, long j, long j2, zzgl zzglVar) {
        this.mContext = context;
        this.zzLo = zzmkVar;
        this.zzsz = zzkaVar;
        this.zzKY = zzjrVar;
        this.zzwf = z;
        this.zzLa = z2;
        this.zzLp = j;
        this.zzLq = j2;
        this.zzsn = zzglVar;
    }

    @Override
    public void cancel() {
        synchronized (this.zzrJ) {
            this.zzLs = true;
            if (this.zzLy != null) {
                this.zzLy.cancel();
            }
        }
    }

    @Override
    public zzjv zzd(List list) {
        zzpk.zzbf("Starting mediation.");
        ArrayList arrayList = new ArrayList();
        zzgj zzgjVarZzfB = this.zzsn.zzfB();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzjq zzjqVar = (zzjq) it.next();
            String strValueOf = String.valueOf(zzjqVar.zzKo);
            zzpk.zzbg(strValueOf.length() != 0 ? "Trying mediation network: ".concat(strValueOf) : new String("Trying mediation network: "));
            for (String str : zzjqVar.zzKp) {
                zzgj zzgjVarZzfB2 = this.zzsn.zzfB();
                synchronized (this.zzrJ) {
                    if (this.zzLs) {
                        return new zzjv(-1);
                    }
                    this.zzLy = new zzju(this.mContext, str, this.zzsz, this.zzKY, zzjqVar, this.zzLo.zzRy, this.zzLo.zzvr, this.zzLo.zzvn, this.zzwf, this.zzLa, this.zzLo.zzvF, this.zzLo.zzvK);
                    zzjv zzjvVarZza = this.zzLy.zza(this.zzLp, this.zzLq);
                    this.zzLu.add(zzjvVarZza);
                    if (zzjvVarZza.zzLh == 0) {
                        zzpk.zzbf("Adapter succeeded.");
                        this.zzsn.zzh("mediation_network_succeed", str);
                        if (!arrayList.isEmpty()) {
                            this.zzsn.zzh("mediation_networks_fail", TextUtils.join(",", arrayList));
                        }
                        this.zzsn.zza(zzgjVarZzfB2, "mls");
                        this.zzsn.zza(zzgjVarZzfB, "ttm");
                        return zzjvVarZza;
                    }
                    arrayList.add(str);
                    this.zzsn.zza(zzgjVarZzfB2, "mlf");
                    if (zzjvVarZza.zzLj != null) {
                        zzpo.zzXC.post(new 1(this, zzjvVarZza));
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.zzsn.zzh("mediation_networks_fail", TextUtils.join(",", arrayList));
        }
        return new zzjv(1);
    }

    @Override
    public List zzgU() {
        return this.zzLu;
    }
}
