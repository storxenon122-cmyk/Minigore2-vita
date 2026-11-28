package com.google.android.gms.internal;

import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutionException;

public class zzbk extends zzca {
    private zzae.zza zzqU;
    private static volatile zzan zzqT = null;
    private static final Object zzqS = new Object();

    public zzbk(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2, zzae.zza zzaVar2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzqU = null;
        this.zzqU = zzaVar2;
    }

    public static Boolean zza(zzae.zza zzaVar) {
        boolean z = false;
        if (!zzbf.zzs(zzb(zzaVar))) {
            return false;
        }
        if (zzaVar != null && zzaVar.zzaK != null && zzaVar.zzaK.zzaM.intValue() == 3) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static String zzb(zzae.zza zzaVar) {
        if (zzaVar == null || zzaVar.zzaL == null || zzbf.zzs(zzaVar.zzaL.zzaN)) {
            return null;
        }
        return zzaVar.zzaL.zzaN;
    }

    private boolean zzbe() {
        return zzqT == null || zzbf.zzs(zzqT.zzaN) || zzqT.zzaN.equals("E");
    }

    private int zzbf() {
        if (zzbf.zzs(zzb(this.zzqU))) {
            return (zza(this.zzqU).booleanValue() && zzbg()) ? 3 : 2;
        }
        return 4;
    }

    private boolean zzbg() {
        return this.zzpz.zzaQ() && ((Boolean) zzgd.zzDW.get()).booleanValue() && ((Boolean) zzgd.zzDX.get()).booleanValue() && ((Boolean) zzgd.zzDV.get()).booleanValue();
    }

    private String zzbh() {
        try {
            if (this.zzpz.zzaS() != null) {
                this.zzpz.zzaS().get();
            }
            zzag.zza zzaVarZzaR = this.zzpz.zzaR();
            if (zzaVarZzaR != null && zzaVarZzaR.zzaN != null) {
                return zzaVarZzaR.zzaN;
            }
        } catch (InterruptedException e) {
        } catch (ExecutionException e2) {
        }
        return null;
    }

    private void zze(int i) throws IllegalAccessException, InvocationTargetException {
        Method method = this.zzre;
        Object[] objArr = new Object[2];
        objArr[0] = this.zzpz.getContext();
        objArr[1] = Boolean.valueOf(i == 2);
        zzqT = new zzan((String) method.invoke(null, objArr));
        if (zzbf.zzs(zzqT.zzaN) || zzqT.zzaN.equals("E")) {
            switch (i) {
                case 3:
                    String strZzbh = zzbh();
                    if (!zzbf.zzs(strZzbh)) {
                        zzqT.zzaN = strZzbh;
                    }
                    break;
                case 4:
                    zzqT.zzaN = this.zzqU.zzaL.zzaN;
                    break;
            }
        }
    }

    @Override
    protected void zzbd() throws IllegalAccessException, InvocationTargetException {
        if (zzbe()) {
            synchronized (zzqS) {
                int iZzbf = zzbf();
                if (iZzbf == 3) {
                    this.zzpz.zzaV();
                }
                zze(iZzbf);
            }
        }
        synchronized (this.zzqV) {
            if (zzqT != null) {
                this.zzqV.zzaN = zzqT.zzaN;
                this.zzqV.zzbA = Long.valueOf(zzqT.zzlE);
                this.zzqV.zzaP = zzqT.zzaP;
                this.zzqV.zzaQ = zzqT.zzaQ;
                this.zzqV.zzaR = zzqT.zzaR;
            }
        }
    }
}
