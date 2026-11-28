package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzjf;
import com.google.android.gms.internal.zzqx;
import org.json.JSONObject;

@zzme
public class zzjh implements zzjf {
    private final zzqw zzIs;

    class 1 implements Runnable {
        final String zzJE;
        final JSONObject zzJF;

        1(String str, JSONObject jSONObject) {
            this.zzJE = str;
            this.zzJF = jSONObject;
        }

        @Override
        public void run() {
            zzjh.zza(zzjh.this).zza(this.zzJE, this.zzJF);
        }
    }

    class 2 implements Runnable {
        final String zzJE;
        final String zzJH;

        2(String str, String str2) {
            this.zzJE = str;
            this.zzJH = str2;
        }

        @Override
        public void run() {
            zzjh.zza(zzjh.this).zzj(this.zzJE, this.zzJH);
        }
    }

    class 3 implements Runnable {
        final String zzJI;

        3(String str) {
            this.zzJI = str;
        }

        @Override
        public void run() {
            zzjh.zza(zzjh.this).loadData(this.zzJI, "text/html", "UTF-8");
        }
    }

    class 4 implements Runnable {
        final String zzJI;

        4(String str) {
            this.zzJI = str;
        }

        @Override
        public void run() {
            zzjh.zza(zzjh.this).loadData(this.zzJI, "text/html", "UTF-8");
        }
    }

    class 5 implements Runnable {
        final String zzJB;

        5(String str) {
            this.zzJB = str;
        }

        @Override
        public void run() {
            zzjh.zza(zzjh.this).loadUrl(this.zzJB);
        }
    }

    class 6 implements zzqx.zza {
        final zzjf.zza zzJJ;

        6(zzjh zzjhVar, zzjf.zza zzaVar) {
            this.zzJJ = zzaVar;
        }

        @Override
        public void zza(zzqw zzqwVar, boolean z) {
            this.zzJJ.zzgN();
        }
    }

    public zzjh(Context context, zzqh zzqhVar, @Nullable zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar) {
        this.zzIs = com.google.android.gms.ads.internal.zzw.zzcN().zza(context, new zzeg(), false, false, zzawVar, zzqhVar, null, null, zzeVar);
        this.zzIs.getWebView().setWillNotDraw(true);
    }

    private void runOnUiThread(Runnable runnable) {
        if (zzel.zzeT().zzlj()) {
            runnable.run();
        } else {
            zzpo.zzXC.post(runnable);
        }
    }

    static zzqw zza(zzjh zzjhVar) {
        return zzjhVar.zzIs;
    }

    @Override
    public void destroy() {
        this.zzIs.destroy();
    }

    @Override
    public void zza(zzdx zzdxVar, com.google.android.gms.ads.internal.overlay.zzh zzhVar, zzhz zzhzVar, com.google.android.gms.ads.internal.overlay.zzq zzqVar, boolean z, zzif zzifVar, zzih zzihVar, com.google.android.gms.ads.internal.zzf zzfVar, zzkx zzkxVar) {
        this.zzIs.zzlv().zza(zzdxVar, zzhVar, zzhzVar, zzqVar, z, zzifVar, zzihVar, new com.google.android.gms.ads.internal.zzf(this.zzIs.getContext(), false), zzkxVar, null);
    }

    @Override
    public void zza(zzjf.zza zzaVar) {
        this.zzIs.zzlv().zza(new 6(this, zzaVar));
    }

    @Override
    public void zza(String str, zzid zzidVar) {
        this.zzIs.zzlv().zza(str, zzidVar);
    }

    @Override
    public void zza(String str, JSONObject jSONObject) {
        runOnUiThread(new 1(str, jSONObject));
    }

    @Override
    public void zzam(String str) {
        runOnUiThread(new 3(String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", str)));
    }

    @Override
    public void zzan(String str) {
        runOnUiThread(new 5(str));
    }

    @Override
    public void zzao(String str) {
        runOnUiThread(new 4(str));
    }

    @Override
    public void zzb(String str, zzid zzidVar) {
        this.zzIs.zzlv().zzb(str, zzidVar);
    }

    @Override
    public void zzb(String str, JSONObject jSONObject) {
        this.zzIs.zzb(str, jSONObject);
    }

    @Override
    public zzjk zzgM() {
        return new zzjl(this);
    }

    @Override
    public void zzj(String str, String str2) {
        runOnUiThread(new 2(str, str2));
    }
}
