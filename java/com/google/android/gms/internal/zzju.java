package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.internal.zzjv;
import com.google.android.gms.internal.zzkd;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzju implements zzjv.zza {
    private final Context mContext;
    private final String zzKW;
    private final long zzKX;
    private final zzjr zzKY;
    private final zzjq zzKZ;
    private final boolean zzLa;
    private zzkb zzLb;
    private zzkd zzLd;
    private final zzka zzsz;
    private final zzhc zztp;
    private final List zztq;
    private final zzqh zztt;
    private zzec zzum;
    private final zzeg zzus;
    private final boolean zzwf;
    private final Object zzrJ = new Object();
    private int zzLc = -2;

    class 1 implements Runnable {
        final zzjt zzLe;

        1(zzjt zzjtVar) {
            this.zzLe = zzjtVar;
        }

        @Override
        public void run() {
            synchronized (zzju.zza(zzju.this)) {
                if (zzju.zzb(zzju.this) != -2) {
                    return;
                }
                zzju.zza(zzju.this, zzju.zzc(zzju.this));
                if (zzju.zzd(zzju.this) == null) {
                    zzju.this.zzF(4);
                    return;
                }
                if (!zzju.zze(zzju.this) || zzju.zza(zzju.this, 1)) {
                    this.zzLe.zza(zzju.this);
                    zzju.zza(zzju.this, this.zzLe);
                } else {
                    String strZzf = zzju.zzf(zzju.this);
                    zzpk.zzbh(new StringBuilder(String.valueOf(strZzf).length() + 56).append("Ignoring adapter ").append(strZzf).append(" as delayed impression is not supported").toString());
                    zzju.this.zzF(2);
                }
            }
        }
    }

    final class 2 extends zzkd.zza {
        final int zzLg;

        2(int i) {
            this.zzLg = i;
        }

        @Override
        public int zzha() throws RemoteException {
            return this.zzLg;
        }
    }

    public zzju(Context context, String str, zzka zzkaVar, zzjr zzjrVar, zzjq zzjqVar, zzec zzecVar, zzeg zzegVar, zzqh zzqhVar, boolean z, boolean z2, zzhc zzhcVar, List list) {
        this.mContext = context;
        this.zzsz = zzkaVar;
        this.zzKZ = zzjqVar;
        if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
            this.zzKW = zzgV();
        } else {
            this.zzKW = str;
        }
        this.zzKY = zzjrVar;
        this.zzKX = zzjrVar.zzKE != -1 ? zzjrVar.zzKE : 10000L;
        this.zzum = zzecVar;
        this.zzus = zzegVar;
        this.zztt = zzqhVar;
        this.zzwf = z;
        this.zzLa = z2;
        this.zztp = zzhcVar;
        this.zztq = list;
    }

    private boolean zzG(int i) {
        try {
            Bundle bundleZzhf = this.zzwf ? this.zzLb.zzhf() : this.zzus.zzzz ? this.zzLb.getInterstitialAdapterInfo() : this.zzLb.zzhe();
            if (bundleZzhf != null) {
                return (bundleZzhf.getInt("capabilities", 0) & i) == i;
            }
            return false;
        } catch (RemoteException e) {
            zzpk.zzbh("Could not get adapter info. Returning false");
            return false;
        }
    }

    private static zzkd zzH(int i) {
        return new 2(i);
    }

    private long zza(long j, long j2, long j3, long j4) {
        while (this.zzLc == -2) {
            zzb(j, j2, j3, j4);
        }
        return com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - j;
    }

    static zzkb zza(zzju zzjuVar, zzkb zzkbVar) {
        zzjuVar.zzLb = zzkbVar;
        return zzkbVar;
    }

    static Object zza(zzju zzjuVar) {
        return zzjuVar.zzrJ;
    }

    private void zza(zzjt zzjtVar) {
        String strZzap = zzap(this.zzKZ.zzKv);
        try {
            if (this.zztt.zzYX < 4100000) {
                if (this.zzus.zzzz) {
                    this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzum, strZzap, zzjtVar);
                } else {
                    this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzus, this.zzum, strZzap, zzjtVar);
                }
            } else if (this.zzwf) {
                this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzum, strZzap, this.zzKZ.zzKn, zzjtVar, this.zztp, this.zztq);
            } else if (this.zzus.zzzz) {
                this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzum, strZzap, this.zzKZ.zzKn, zzjtVar);
            } else if (!this.zzLa || this.zzKZ.zzKy == null) {
                this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzus, this.zzum, strZzap, this.zzKZ.zzKn, zzjtVar);
            } else {
                this.zzLb.zza(com.google.android.gms.dynamic.zzd.zzA(this.mContext), this.zzum, strZzap, this.zzKZ.zzKn, zzjtVar, new zzhc(zzaq(this.zzKZ.zzKC)), this.zzKZ.zzKB);
            }
        } catch (RemoteException e) {
            zzpk.zzc("Could not request ad from mediation adapter.", e);
            zzF(5);
        }
    }

    static void zza(zzju zzjuVar, zzjt zzjtVar) {
        zzjuVar.zza(zzjtVar);
    }

    static boolean zza(zzju zzjuVar, int i) {
        return zzjuVar.zzG(i);
    }

    private String zzap(String str) {
        if (str == null || !zzgY() || zzG(2)) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.remove("cpm_floor_cents");
            return jSONObject.toString();
        } catch (JSONException e) {
            zzpk.zzbh("Could not remove field. Returning the original value");
            return str;
        }
    }

    private static NativeAdOptions zzaq(String str) {
        NativeAdOptions.Builder builder = new NativeAdOptions.Builder();
        if (str == null) {
            return builder.build();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            builder.setRequestMultipleImages(jSONObject.optBoolean("multiple_images", false));
            builder.setReturnUrlsForImageAssets(jSONObject.optBoolean("only_urls", false));
            builder.setImageOrientation(zzar(jSONObject.optString("native_image_orientation", "any")));
        } catch (JSONException e) {
            zzpk.zzc("Exception occurred when creating native ad options", e);
        }
        return builder.build();
    }

    private static int zzar(String str) {
        if ("landscape".equals(str)) {
            return 2;
        }
        return "portrait".equals(str) ? 1 : 0;
    }

    static int zzb(zzju zzjuVar) {
        return zzjuVar.zzLc;
    }

    private void zzb(long j, long j2, long j3, long j4) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j5 = j2 - (jElapsedRealtime - j);
        long j6 = j4 - (jElapsedRealtime - j3);
        if (j5 <= 0 || j6 <= 0) {
            zzpk.zzbg("Timed out waiting for adapter.");
            this.zzLc = 3;
        } else {
            try {
                this.zzrJ.wait(Math.min(j5, j6));
            } catch (InterruptedException e) {
                this.zzLc = -1;
            }
        }
    }

    static zzkb zzc(zzju zzjuVar) {
        return zzjuVar.zzgX();
    }

    static zzkb zzd(zzju zzjuVar) {
        return zzjuVar.zzLb;
    }

    static boolean zze(zzju zzjuVar) {
        return zzjuVar.zzgY();
    }

    static String zzf(zzju zzjuVar) {
        return zzjuVar.zzKW;
    }

    private String zzgV() {
        try {
            return (TextUtils.isEmpty(this.zzKZ.zzKr) || !this.zzsz.zzat(this.zzKZ.zzKr)) ? "com.google.ads.mediation.customevent.CustomEventAdapter" : "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter";
        } catch (RemoteException e) {
            zzpk.zzbh("Fail to determine the custom event's version, assuming the old one.");
        }
        return "com.google.ads.mediation.customevent.CustomEventAdapter";
    }

    private zzkd zzgW() {
        if (this.zzLc != 0 || !zzgY()) {
            return null;
        }
        try {
            if (zzG(4) && this.zzLd != null && this.zzLd.zzha() != 0) {
                return this.zzLd;
            }
        } catch (RemoteException e) {
            zzpk.zzbh("Could not get cpm value from MediationResponseMetadata");
        }
        return zzH(zzgZ());
    }

    private zzkb zzgX() {
        String strValueOf = String.valueOf(this.zzKW);
        zzpk.zzbg(strValueOf.length() != 0 ? "Instantiating mediation adapter: ".concat(strValueOf) : new String("Instantiating mediation adapter: "));
        if (!this.zzwf) {
            if (((Boolean) zzgd.zzDI.get()).booleanValue() && "com.google.ads.mediation.admob.AdMobAdapter".equals(this.zzKW)) {
                return zza(new AdMobAdapter());
            }
            if (((Boolean) zzgd.zzDJ.get()).booleanValue() && "com.google.ads.mediation.AdUrlAdapter".equals(this.zzKW)) {
                return zza(new AdUrlAdapter());
            }
            if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(this.zzKW)) {
                return new zzkh(new zzkp());
            }
        }
        try {
            return this.zzsz.zzas(this.zzKW);
        } catch (RemoteException e) {
            String strValueOf2 = String.valueOf(this.zzKW);
            zzpk.zza(strValueOf2.length() != 0 ? "Could not instantiate mediation adapter: ".concat(strValueOf2) : new String("Could not instantiate mediation adapter: "), e);
            return null;
        }
    }

    private boolean zzgY() {
        return this.zzKY.zzKO != -1;
    }

    private int zzgZ() {
        if (this.zzKZ.zzKv == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.zzKZ.zzKv);
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(this.zzKW)) {
                return jSONObject.optInt("cpm_cents", 0);
            }
            int iOptInt = zzG(2) ? jSONObject.optInt("cpm_floor_cents", 0) : 0;
            return iOptInt == 0 ? jSONObject.optInt("penalized_average_cpm_cents", 0) : iOptInt;
        } catch (JSONException e) {
            zzpk.zzbh("Could not convert to json. Returning 0");
            return 0;
        }
    }

    public void cancel() {
        synchronized (this.zzrJ) {
            try {
                if (this.zzLb != null) {
                    this.zzLb.destroy();
                }
            } catch (RemoteException e) {
                zzpk.zzc("Could not destroy mediation adapter.", e);
            }
            this.zzLc = -1;
            this.zzrJ.notify();
        }
    }

    @Override
    public void zzF(int i) {
        synchronized (this.zzrJ) {
            this.zzLc = i;
            this.zzrJ.notify();
        }
    }

    public zzjv zza(long j, long j2) {
        zzjv zzjvVar;
        synchronized (this.zzrJ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzjt zzjtVar = new zzjt();
            zzpo.zzXC.post(new 1(zzjtVar));
            zzjvVar = new zzjv(this.zzKZ, this.zzLb, this.zzKW, zzjtVar, this.zzLc, zzgW(), zza(jElapsedRealtime, this.zzKX, j, j2));
        }
        return zzjvVar;
    }

    protected zzkb zza(MediationAdapter mediationAdapter) {
        return new zzkh(mediationAdapter);
    }

    @Override
    public void zza(int i, zzkd zzkdVar) {
        synchronized (this.zzrJ) {
            this.zzLc = i;
            this.zzLd = zzkdVar;
            this.zzrJ.notify();
        }
    }
}
