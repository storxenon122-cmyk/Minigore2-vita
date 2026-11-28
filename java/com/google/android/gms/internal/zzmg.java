package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.google.android.gms.internal.zzmf;
import com.google.android.gms.internal.zzmh;
import com.google.android.gms.internal.zzmk;
import com.google.android.gms.internal.zzpb;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzmg extends zzpj implements zzmh.zza {
    private final Context mContext;
    zzjr zzKY;
    private zzmk zzLo;
    zzmn zzPS;
    private Runnable zzPT;
    private final Object zzPU = new Object();
    private final zzmf.zza zzRl;
    private final zzmk.zza zzRm;
    zzpq zzRn;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            synchronized (zzmg.zza(zzmg.this)) {
                if (zzmg.this.zzRn == null) {
                    return;
                }
                zzmg.this.onStop();
                zzmg.zza(zzmg.this, 2, "Timed out waiting for ad response.");
            }
        }
    }

    class 2 implements Runnable {
        final zzqp zzRp;

        2(zzqp zzqpVar) {
            this.zzRp = zzqpVar;
        }

        @Override
        public void run() {
            synchronized (zzmg.zza(zzmg.this)) {
                zzmg.this.zzRn = zzmg.this.zza(zzmg.zzb(zzmg.this).zzvn, this.zzRp);
                if (zzmg.this.zzRn == null) {
                    zzmg.zza(zzmg.this, 0, "Could not start the ad request service.");
                    zzpo.zzXC.removeCallbacks(zzmg.zzc(zzmg.this));
                }
            }
        }
    }

    @zzme
    static final class zza extends Exception {
        private final int zzPY;

        public zza(String str, int i) {
            super(str);
            this.zzPY = i;
        }

        public int getErrorCode() {
            return this.zzPY;
        }
    }

    public zzmg(Context context, zzmk.zza zzaVar, zzmf.zza zzaVar2) {
        this.zzRl = zzaVar2;
        this.mContext = context;
        this.zzRm = zzaVar;
    }

    static Object zza(zzmg zzmgVar) {
        return zzmgVar.zzPU;
    }

    static void zza(zzmg zzmgVar, int i, String str) {
        zzmgVar.zzd(i, str);
    }

    static zzmk.zza zzb(zzmg zzmgVar) {
        return zzmgVar.zzRm;
    }

    static Runnable zzc(zzmg zzmgVar) {
        return zzmgVar.zzPT;
    }

    private void zzd(int i, String str) {
        if (i == 3 || i == -1) {
            zzpk.zzbg(str);
        } else {
            zzpk.zzbh(str);
        }
        if (this.zzPS == null) {
            this.zzPS = new zzmn(i);
        } else {
            this.zzPS = new zzmn(i, this.zzPS.zzKL);
        }
        this.zzRl.zza(new zzpb.zza(this.zzLo != null ? this.zzLo : new zzmk(this.zzRm, -1L, null, null, null), this.zzPS, this.zzKY, null, i, -1L, this.zzPS.zzSr, null));
    }

    @Override
    public void onStop() {
        synchronized (this.zzPU) {
            if (this.zzRn != null) {
                this.zzRn.cancel();
            }
        }
    }

    zzpq zza(zzqh zzqhVar, zzqp zzqpVar) {
        return zzmh.zza(this.mContext, zzqhVar, zzqpVar, this);
    }

    @Override
    public void zza(@NonNull zzmn zzmnVar) {
        JSONObject jSONObject;
        zzpk.zzbf("Received ad response.");
        this.zzPS = zzmnVar;
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
        synchronized (this.zzPU) {
            this.zzRn = null;
        }
        com.google.android.gms.ads.internal.zzw.zzcQ().zzd(this.mContext, this.zzPS.zzRV);
        if (((Boolean) zzgd.zzDc.get()).booleanValue()) {
            if (this.zzPS.zzSh) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zzk(this.mContext, this.zzLo.zzvl);
            } else {
                com.google.android.gms.ads.internal.zzw.zzcQ().zzl(this.mContext, this.zzLo.zzvl);
            }
        }
        try {
            if (this.zzPS.errorCode != -2 && this.zzPS.errorCode != -3) {
                throw new zza(new StringBuilder(66).append("There was a problem getting an ad response. ErrorCode: ").append(this.zzPS.errorCode).toString(), this.zzPS.errorCode);
            }
            zzjm();
            zzeg zzegVarZzb = this.zzLo.zzvr.zzzA != null ? zzb(this.zzLo) : null;
            com.google.android.gms.ads.internal.zzw.zzcQ().zzF(this.zzPS.zzSx);
            com.google.android.gms.ads.internal.zzw.zzcQ().zzG(this.zzPS.zzSK);
            if (TextUtils.isEmpty(this.zzPS.zzSv)) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(this.zzPS.zzSv);
                } catch (Exception e) {
                    zzpk.zzb("Error parsing the JSON for Active View.", e);
                    jSONObject = null;
                }
            }
            this.zzRl.zza(new zzpb.zza(this.zzLo, this.zzPS, this.zzKY, zzegVarZzb, -2, jElapsedRealtime, this.zzPS.zzSr, jSONObject));
            zzpo.zzXC.removeCallbacks(this.zzPT);
        } catch (zza e2) {
            zzd(e2.getErrorCode(), e2.getMessage());
            zzpo.zzXC.removeCallbacks(this.zzPT);
        }
    }

    protected zzeg zzb(zzmk zzmkVar) throws zza {
        if (this.zzPS.zzzC) {
            for (zzeg zzegVar : zzmkVar.zzvr.zzzA) {
                if (zzegVar.zzzC) {
                    return new zzeg(zzegVar, zzmkVar.zzvr.zzzA);
                }
            }
        }
        if (this.zzPS.zzSq == null) {
            throw new zza("The ad response must specify one of the supported ad sizes.", 0);
        }
        String[] strArrSplit = this.zzPS.zzSq.split("x");
        if (strArrSplit.length != 2) {
            String strValueOf = String.valueOf(this.zzPS.zzSq);
            throw new zza(strValueOf.length() != 0 ? "Invalid ad size format from the ad response: ".concat(strValueOf) : new String("Invalid ad size format from the ad response: "), 0);
        }
        try {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            for (zzeg zzegVar2 : zzmkVar.zzvr.zzzA) {
                float f = this.mContext.getResources().getDisplayMetrics().density;
                int i3 = zzegVar2.width == -1 ? (int) (zzegVar2.widthPixels / f) : zzegVar2.width;
                int i4 = zzegVar2.height == -2 ? (int) (zzegVar2.heightPixels / f) : zzegVar2.height;
                if (i == i3 && i2 == i4 && !zzegVar2.zzzC) {
                    return new zzeg(zzegVar2, zzmkVar.zzvr.zzzA);
                }
            }
            String strValueOf2 = String.valueOf(this.zzPS.zzSq);
            throw new zza(strValueOf2.length() != 0 ? "The ad size from the ad response was not one of the requested sizes: ".concat(strValueOf2) : new String("The ad size from the ad response was not one of the requested sizes: "), 0);
        } catch (NumberFormatException e) {
            String strValueOf3 = String.valueOf(this.zzPS.zzSq);
            throw new zza(strValueOf3.length() != 0 ? "Invalid ad size number from the ad response: ".concat(strValueOf3) : new String("Invalid ad size number from the ad response: "), 0);
        }
    }

    @Override
    public void zzco() {
        String string;
        zzpk.zzbf("AdLoaderBackgroundTask started.");
        this.zzPT = new 1();
        zzpo.zzXC.postDelayed(this.zzPT, ((Long) zzgd.zzDL.get()).longValue());
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
        if (((Boolean) zzgd.zzDK.get()).booleanValue() && this.zzRm.zzRy.extras != null && (string = this.zzRm.zzRy.extras.getString("_ad")) != null) {
            this.zzLo = new zzmk(this.zzRm, jElapsedRealtime, null, null, null);
            zza(zznd.zza(this.mContext, this.zzLo, string));
            return;
        }
        zzqq zzqqVar = new zzqq();
        zzpn.zza(new 2(zzqqVar));
        String strZzD = com.google.android.gms.ads.internal.zzw.zzdl().zzD(this.mContext);
        String strZzE = com.google.android.gms.ads.internal.zzw.zzdl().zzE(this.mContext);
        String strZzF = com.google.android.gms.ads.internal.zzw.zzdl().zzF(this.mContext);
        com.google.android.gms.ads.internal.zzw.zzdl().zzh(this.mContext, strZzF);
        this.zzLo = new zzmk(this.zzRm, jElapsedRealtime, strZzD, strZzE, strZzF);
        zzqqVar.zzg(this.zzLo);
    }

    protected void zzjm() throws zza {
        if (this.zzPS.errorCode == -3) {
            return;
        }
        if (TextUtils.isEmpty(this.zzPS.body)) {
            throw new zza("No fill from ad server.", 3);
        }
        com.google.android.gms.ads.internal.zzw.zzcQ().zzc(this.mContext, this.zzPS.zzRG);
        if (this.zzPS.zzSn) {
            try {
                this.zzKY = new zzjr(this.zzPS.body);
                com.google.android.gms.ads.internal.zzw.zzcQ().zzH(this.zzKY.zzKJ);
            } catch (JSONException e) {
                zzpk.zzb("Could not parse mediation config.", e);
                String strValueOf = String.valueOf(this.zzPS.body);
                throw new zza(strValueOf.length() != 0 ? "Could not parse mediation config: ".concat(strValueOf) : new String("Could not parse mediation config: "), 0);
            }
        } else {
            com.google.android.gms.ads.internal.zzw.zzcQ().zzH(this.zzPS.zzKJ);
        }
        if (TextUtils.isEmpty(this.zzPS.zzRW) || !((Boolean) zzgd.zzFb.get()).booleanValue()) {
            return;
        }
        zzpk.zzbf("Received cookie from server. Setting webview cookie in CookieManager.");
        CookieManager cookieManagerZzX = com.google.android.gms.ads.internal.zzw.zzcO().zzX(this.mContext);
        if (cookieManagerZzX != null) {
            cookieManagerZzX.setCookie("googleads.g.doubleclick.net", this.zzPS.zzRW);
        }
    }
}
