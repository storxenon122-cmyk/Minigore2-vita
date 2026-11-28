package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.internal.zzauv;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.IOException;
import java.util.Map;

public class zzauc extends zzauh {
    private final Map zzbtD;
    private final Map zzbtE;
    private final Map zzbtF;
    private final Map zzbtG;
    private final Map zzbtH;

    zzauc(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbtD = new ArrayMap();
        this.zzbtE = new ArrayMap();
        this.zzbtF = new ArrayMap();
        this.zzbtG = new ArrayMap();
        this.zzbtH = new ArrayMap();
    }

    private Map zza(zzauv.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzbVar != null && zzbVar.zzbwP != null) {
            for (zzauv.zzc zzcVar : zzbVar.zzbwP) {
                if (zzcVar != null) {
                    arrayMap.put(zzcVar.zzaB, zzcVar.value);
                }
            }
        }
        return arrayMap;
    }

    private void zza(String str, zzauv.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        if (zzbVar != null && zzbVar.zzbwQ != null) {
            for (zzauv.zza zzaVar : zzbVar.zzbwQ) {
                if (zzaVar != null) {
                    String str2 = (String) AppMeasurement.zza.zzbqd.get(zzaVar.name);
                    if (str2 != null) {
                        zzaVar.name = str2;
                    }
                    arrayMap.put(zzaVar.name, zzaVar.zzbwL);
                    arrayMap2.put(zzaVar.name, zzaVar.zzbwM);
                }
            }
        }
        this.zzbtE.put(str, arrayMap);
        this.zzbtF.put(str, arrayMap2);
    }

    @WorkerThread
    private zzauv.zzb zze(String str, byte[] bArr) {
        if (bArr == null) {
            return new zzauv.zzb();
        }
        zzbxl zzbxlVarZzaf = zzbxl.zzaf(bArr);
        zzauv.zzb zzbVar = new zzauv.zzb();
        try {
            zzbVar.zzb(zzbxlVarZzaf);
            zzKl().zzMe().zze("Parsed config. version, gmp_app_id", zzbVar.zzbwN, zzbVar.zzbqL);
            return zzbVar;
        } catch (IOException e) {
            zzKl().zzMa().zze("Unable to merge remote config. appId", zzatx.zzfE(str), e);
            return null;
        }
    }

    @WorkerThread
    private void zzfK(String str) throws Throwable {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        if (this.zzbtG.get(str) == null) {
            byte[] bArrZzfw = zzKg().zzfw(str);
            if (bArrZzfw == null) {
                this.zzbtD.put(str, null);
                this.zzbtE.put(str, null);
                this.zzbtF.put(str, null);
                this.zzbtG.put(str, null);
                this.zzbtH.put(str, null);
                return;
            }
            zzauv.zzb zzbVarZze = zze(str, bArrZzfw);
            this.zzbtD.put(str, zza(zzbVarZze));
            zza(str, zzbVarZze);
            this.zzbtG.put(str, zzbVarZze);
            this.zzbtH.put(str, null);
        }
    }

    @Override
    public Context getContext() {
        return super.getContext();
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
    String zzZ(String str, String str2) {
        zzmR();
        zzfK(str);
        Map map = (Map) this.zzbtD.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @WorkerThread
    boolean zzaa(String str, String str2) throws Throwable {
        Boolean bool;
        zzmR();
        zzfK(str);
        if (zzKh().zzgg(str) && zzaut.zzgd(str2)) {
            return true;
        }
        if (zzKh().zzgh(str) && zzaut.zzfT(str2)) {
            return true;
        }
        Map map = (Map) this.zzbtE.get(str);
        if (map != null && (bool = (Boolean) map.get(str2)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @WorkerThread
    boolean zzab(String str, String str2) throws Throwable {
        Boolean bool;
        zzmR();
        zzfK(str);
        Map map = (Map) this.zzbtF.get(str);
        if (map != null && (bool = (Boolean) map.get(str2)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @WorkerThread
    protected boolean zzb(String str, byte[] bArr, String str2) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzauv.zzb zzbVarZze = zze(str, bArr);
        if (zzbVarZze == null) {
            return false;
        }
        zza(str, zzbVarZze);
        this.zzbtG.put(str, zzbVarZze);
        this.zzbtH.put(str, str2);
        this.zzbtD.put(str, zza(zzbVarZze));
        zzJZ().zza(str, zzbVarZze.zzbwR);
        try {
            zzbVarZze.zzbwR = null;
            byte[] bArr2 = new byte[zzbVarZze.zzaeT()];
            zzbVarZze.zza(zzbxm.zzag(bArr2));
            bArr = bArr2;
        } catch (IOException e) {
            zzKl().zzMa().zze("Unable to serialize reduced-size config. Storing full config instead. appId", zzatx.zzfE(str), e);
        }
        zzKg().zzd(str, bArr);
        return true;
    }

    @WorkerThread
    protected zzauv.zzb zzfL(String str) throws Throwable {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzfK(str);
        return (zzauv.zzb) this.zzbtG.get(str);
    }

    @WorkerThread
    protected String zzfM(String str) {
        zzmR();
        return (String) this.zzbtH.get(str);
    }

    @WorkerThread
    protected void zzfN(String str) {
        zzmR();
        this.zzbtH.put(str, null);
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
