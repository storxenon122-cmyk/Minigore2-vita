package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrp extends com.google.android.gms.analytics.zzf<zzrp> {
    public int zzMy;
    public int zzMz;
    private String zzacX;
    public int zzacY;
    public int zzacZ;
    public int zzada;

    public String getLanguage() {
        return this.zzacX;
    }

    public void setLanguage(String str) {
        this.zzacX = str;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("language", this.zzacX);
        map.put("screenColors", Integer.valueOf(this.zzacY));
        map.put("screenWidth", Integer.valueOf(this.zzMy));
        map.put("screenHeight", Integer.valueOf(this.zzMz));
        map.put("viewportWidth", Integer.valueOf(this.zzacZ));
        map.put("viewportHeight", Integer.valueOf(this.zzada));
        return zzj(map);
    }

    @Override
    public void zzb(zzrp zzrpVar) {
        if (this.zzacY != 0) {
            zzrpVar.zzaA(this.zzacY);
        }
        if (this.zzMy != 0) {
            zzrpVar.zzaB(this.zzMy);
        }
        if (this.zzMz != 0) {
            zzrpVar.zzaC(this.zzMz);
        }
        if (this.zzacZ != 0) {
            zzrpVar.zzaD(this.zzacZ);
        }
        if (this.zzada != 0) {
            zzrpVar.zzaE(this.zzada);
        }
        if (TextUtils.isEmpty(this.zzacX)) {
            return;
        }
        zzrpVar.setLanguage(this.zzacX);
    }

    public void zzaA(int i) {
        this.zzacY = i;
    }

    public void zzaB(int i) {
        this.zzMy = i;
    }

    public void zzaC(int i) {
        this.zzMz = i;
    }

    public void zzaD(int i) {
        this.zzacZ = i;
    }

    public void zzaE(int i) {
        this.zzada = i;
    }

    public int zznk() {
        return this.zzacY;
    }

    public int zznl() {
        return this.zzMy;
    }

    public int zznm() {
        return this.zzMz;
    }

    public int zznn() {
        return this.zzacZ;
    }

    public int zzno() {
        return this.zzada;
    }
}
