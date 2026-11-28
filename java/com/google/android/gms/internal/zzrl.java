package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrl extends com.google.android.gms.analytics.zzf<zzrl> {
    private String mName;
    private String zzFV;
    private String zzGV;
    private String zzacO;
    private String zzacP;
    private String zzacQ;
    private String zzacR;
    private String zzacS;
    private String zzacT;
    private String zzacU;

    public String getContent() {
        return this.zzFV;
    }

    public String getId() {
        return this.zzGV;
    }

    public String getName() {
        return this.mName;
    }

    public String getSource() {
        return this.zzacO;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("name", this.mName);
        map.put("source", this.zzacO);
        map.put("medium", this.zzacP);
        map.put("keyword", this.zzacQ);
        map.put("content", this.zzFV);
        map.put("id", this.zzGV);
        map.put("adNetworkId", this.zzacR);
        map.put("gclid", this.zzacS);
        map.put("dclid", this.zzacT);
        map.put("aclid", this.zzacU);
        return zzj(map);
    }

    @Override
    public void zzb(zzrl zzrlVar) {
        if (!TextUtils.isEmpty(this.mName)) {
            zzrlVar.setName(this.mName);
        }
        if (!TextUtils.isEmpty(this.zzacO)) {
            zzrlVar.zzbr(this.zzacO);
        }
        if (!TextUtils.isEmpty(this.zzacP)) {
            zzrlVar.zzbs(this.zzacP);
        }
        if (!TextUtils.isEmpty(this.zzacQ)) {
            zzrlVar.zzbt(this.zzacQ);
        }
        if (!TextUtils.isEmpty(this.zzFV)) {
            zzrlVar.zzbu(this.zzFV);
        }
        if (!TextUtils.isEmpty(this.zzGV)) {
            zzrlVar.zzbv(this.zzGV);
        }
        if (!TextUtils.isEmpty(this.zzacR)) {
            zzrlVar.zzbw(this.zzacR);
        }
        if (!TextUtils.isEmpty(this.zzacS)) {
            zzrlVar.zzbx(this.zzacS);
        }
        if (!TextUtils.isEmpty(this.zzacT)) {
            zzrlVar.zzby(this.zzacT);
        }
        if (TextUtils.isEmpty(this.zzacU)) {
            return;
        }
        zzrlVar.zzbz(this.zzacU);
    }

    public void zzbr(String str) {
        this.zzacO = str;
    }

    public void zzbs(String str) {
        this.zzacP = str;
    }

    public void zzbt(String str) {
        this.zzacQ = str;
    }

    public void zzbu(String str) {
        this.zzFV = str;
    }

    public void zzbv(String str) {
        this.zzGV = str;
    }

    public void zzbw(String str) {
        this.zzacR = str;
    }

    public void zzbx(String str) {
        this.zzacS = str;
    }

    public void zzby(String str) {
        this.zzacT = str;
    }

    public void zzbz(String str) {
        this.zzacU = str;
    }

    public String zznb() {
        return this.zzacP;
    }

    public String zznc() {
        return this.zzacQ;
    }

    public String zznd() {
        return this.zzacR;
    }

    public String zzne() {
        return this.zzacS;
    }

    public String zznf() {
        return this.zzacT;
    }

    public String zzng() {
        return this.zzacU;
    }
}
