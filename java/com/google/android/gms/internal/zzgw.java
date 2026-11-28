package com.google.android.gms.internal;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzhl;
import java.util.List;

@zzme
public class zzgw extends zzhl.zza implements zzha.zzb {
    private Bundle mExtras;
    private zzha zzGA;
    private zzhf zzGB;
    private String zzGC;
    private String zzGp;
    private List zzGq;
    private String zzGr;
    private String zzGt;

    @Nullable
    private zzgs zzGx;

    @Nullable
    private zzfa zzGy;

    @Nullable
    private View zzGz;
    private Object zzrJ = new Object();

    public zzgw(String str, List list, String str2, zzhf zzhfVar, String str3, String str4, @Nullable zzgs zzgsVar, Bundle bundle, zzfa zzfaVar, View view) {
        this.zzGp = str;
        this.zzGq = list;
        this.zzGr = str2;
        this.zzGB = zzhfVar;
        this.zzGt = str3;
        this.zzGC = str4;
        this.zzGx = zzgsVar;
        this.mExtras = bundle;
        this.zzGy = zzfaVar;
        this.zzGz = view;
    }

    @Override
    public void destroy() {
        this.zzGp = null;
        this.zzGq = null;
        this.zzGr = null;
        this.zzGB = null;
        this.zzGt = null;
        this.zzGC = null;
        this.zzGx = null;
        this.mExtras = null;
        this.zzrJ = null;
        this.zzGA = null;
        this.zzGy = null;
        this.zzGz = null;
    }

    @Override
    public String getAdvertiser() {
        return this.zzGC;
    }

    @Override
    public String getBody() {
        return this.zzGr;
    }

    @Override
    public String getCallToAction() {
        return this.zzGt;
    }

    @Override
    public String getCustomTemplateId() {
        return "";
    }

    @Override
    public Bundle getExtras() {
        return this.mExtras;
    }

    @Override
    public String getHeadline() {
        return this.zzGp;
    }

    @Override
    public List getImages() {
        return this.zzGq;
    }

    @Override
    public void zzb(zzha zzhaVar) {
        synchronized (this.zzrJ) {
            this.zzGA = zzhaVar;
        }
    }

    @Override
    public zzfa zzbF() {
        return this.zzGy;
    }

    @Override
    public IObjectWrapper zzfR() {
        return com.google.android.gms.dynamic.zzd.zzA(this.zzGA);
    }

    @Override
    public String zzfS() {
        return "1";
    }

    @Override
    public zzgs zzfT() {
        return this.zzGx;
    }

    @Override
    public View zzfU() {
        return this.zzGz;
    }

    @Override
    public zzhf zzfV() {
        return this.zzGB;
    }
}
