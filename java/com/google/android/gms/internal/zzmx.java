package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.internal.zzji;
import com.google.android.gms.internal.zzmf;
import com.google.android.gms.internal.zzmk;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzqp;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzmx extends zzpj {
    private final Context mContext;
    private final Object zzPU;
    private final zzmf.zza zzRl;
    private final zzmk.zza zzRm;
    private zzji.zzc zzTa;
    static final long zzSV = TimeUnit.SECONDS.toMillis(10);
    private static final Object zztX = new Object();
    static boolean zzSW = false;
    private static zzji zzQn = null;
    private static zzie zzSX = null;
    private static zzii zzSY = null;
    private static zzid zzSZ = null;

    class 1 implements Runnable {
        final zzpb.zza zzsI;

        1(zzpb.zza zzaVar) {
            this.zzsI = zzaVar;
        }

        @Override
        public void run() {
            zzmx.zza(zzmx.this).zza(this.zzsI);
            if (zzmx.zzb(zzmx.this) != null) {
                zzmx.zzb(zzmx.this).release();
                zzmx.zza(zzmx.this, (zzji.zzc) null);
            }
        }
    }

    class 2 implements Runnable {
        final JSONObject zzTc;
        final String zzTd;

        class 1 implements zzqp.zzc<zzjj> {
            1() {
            }

            @Override
            public void zzd(zzjj zzjjVar) {
                try {
                    zzjjVar.zza("AFMA_getAdapterLessMediationAd", 2.this.zzTc);
                } catch (Exception e) {
                    zzpk.zzb("Error requesting an ad url", e);
                    zzmx.zzjr().zzac(2.this.zzTd);
                }
            }
        }

        class 2 implements zzqp.zza {
            2() {
            }

            @Override
            public void run() {
                zzmx.zzjr().zzac(2.this.zzTd);
            }
        }

        2(JSONObject jSONObject, String str) {
            this.zzTc = jSONObject;
            this.zzTd = str;
        }

        @Override
        public void run() {
            zzmx.zza(zzmx.this, zzmx.zzjs().zzgO());
            zzmx.zzb(zzmx.this).zza(new 1(), new 2());
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            if (zzmx.zzb(zzmx.this) != null) {
                zzmx.zzb(zzmx.this).release();
                zzmx.zza(zzmx.this, (zzji.zzc) null);
            }
        }
    }

    public static class zza implements zzpt<zzjf> {
        @Override
        public void zzd(zzjf zzjfVar) {
            zzmx.zzc(zzjfVar);
        }
    }

    public static class zzb implements zzpt<zzjf> {
        @Override
        public void zzd(zzjf zzjfVar) {
            zzmx.zzb(zzjfVar);
        }
    }

    public static class zzc implements zzid {
        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String str = (String) map.get("request_id");
            String strValueOf = String.valueOf((String) map.get("errors"));
            zzpk.zzbh(strValueOf.length() != 0 ? "Invalid request: ".concat(strValueOf) : new String("Invalid request: "));
            zzmx.zzjr().zzac(str);
        }
    }

    public zzmx(Context context, zzmk.zza zzaVar, zzmf.zza zzaVar2) {
        super(true);
        this.zzPU = new Object();
        this.zzRl = zzaVar2;
        this.mContext = context;
        this.zzRm = zzaVar;
        synchronized (zztX) {
            if (!zzSW) {
                zzSY = new zzii();
                zzSX = new zzie(context.getApplicationContext(), zzaVar.zzvn);
                zzSZ = new zzc();
                zzQn = new zzji(this.mContext.getApplicationContext(), this.zzRm.zzvn, (String) zzgd.zzBh.get(), new zzb(), new zza());
                zzSW = true;
            }
        }
    }

    static zzji.zzc zza(zzmx zzmxVar, zzji.zzc zzcVar) {
        zzmxVar.zzTa = zzcVar;
        return zzcVar;
    }

    static zzmf.zza zza(zzmx zzmxVar) {
        return zzmxVar.zzRl;
    }

    private JSONObject zza(zzmk zzmkVar, String str) {
        zzni zzniVar;
        AdvertisingIdClient.Info advertisingIdInfo;
        Bundle bundle = zzmkVar.zzRy.extras.getBundle("sdk_less_server_data");
        if (bundle == null) {
            return null;
        }
        try {
            zzniVar = (zzni) com.google.android.gms.ads.internal.zzw.zzcV().zzA(this.mContext).get();
        } catch (Exception e) {
            zzpk.zzc("Error grabbing device info: ", e);
            zzniVar = null;
        }
        JSONObject jSONObjectZza = zznd.zza(this.mContext, new zzna().zzf(zzmkVar).zza(zzniVar));
        if (jSONObjectZza == null) {
            return null;
        }
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.mContext);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e2) {
            zzpk.zzc("Cannot get advertising id info", e2);
            advertisingIdInfo = null;
        }
        HashMap map = new HashMap();
        map.put("request_id", str);
        map.put("request_param", jSONObjectZza);
        map.put("data", bundle);
        if (advertisingIdInfo != null) {
            map.put("adid", advertisingIdInfo.getId());
            map.put("lat", Integer.valueOf(advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0));
        }
        try {
            return com.google.android.gms.ads.internal.zzw.zzcM().zzQ(map);
        } catch (JSONException e3) {
            return null;
        }
    }

    static zzji.zzc zzb(zzmx zzmxVar) {
        return zzmxVar.zzTa;
    }

    protected static void zzb(zzjf zzjfVar) {
        zzjfVar.zza("/loadAd", zzSY);
        zzjfVar.zza("/fetchHttpRequest", zzSX);
        zzjfVar.zza("/invalidRequest", zzSZ);
    }

    protected static void zzc(zzjf zzjfVar) {
        zzjfVar.zzb("/loadAd", zzSY);
        zzjfVar.zzb("/fetchHttpRequest", zzSX);
        zzjfVar.zzb("/invalidRequest", zzSZ);
    }

    private zzmn zze(zzmk zzmkVar) {
        String strZzkL = com.google.android.gms.ads.internal.zzw.zzcM().zzkL();
        JSONObject jSONObjectZza = zza(zzmkVar, strZzkL);
        if (jSONObjectZza == null) {
            return new zzmn(0);
        }
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
        Future futureZzab = zzSY.zzab(strZzkL);
        zzqe.zzYP.post(new 2(jSONObjectZza, strZzkL));
        try {
            JSONObject jSONObject = (JSONObject) futureZzab.get(zzSV - (com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - jElapsedRealtime), TimeUnit.MILLISECONDS);
            if (jSONObject == null) {
                return new zzmn(-1);
            }
            zzmn zzmnVarZza = zznd.zza(this.mContext, zzmkVar, jSONObject.toString());
            return (zzmnVarZza.errorCode == -3 || !TextUtils.isEmpty(zzmnVarZza.body)) ? zzmnVarZza : new zzmn(3);
        } catch (InterruptedException e) {
            return new zzmn(-1);
        } catch (CancellationException e2) {
            return new zzmn(-1);
        } catch (ExecutionException e3) {
            return new zzmn(0);
        } catch (TimeoutException e4) {
            return new zzmn(2);
        }
    }

    static zzii zzjr() {
        return zzSY;
    }

    static zzji zzjs() {
        return zzQn;
    }

    @Override
    public void onStop() {
        synchronized (this.zzPU) {
            zzqe.zzYP.post(new 3());
        }
    }

    @Override
    public void zzco() {
        zzpk.zzbf("SdkLessAdLoaderBackgroundTask started.");
        String strZzF = com.google.android.gms.ads.internal.zzw.zzdl().zzF(this.mContext);
        zzmk zzmkVar = new zzmk(this.zzRm, -1L, com.google.android.gms.ads.internal.zzw.zzdl().zzD(this.mContext), com.google.android.gms.ads.internal.zzw.zzdl().zzE(this.mContext), strZzF);
        com.google.android.gms.ads.internal.zzw.zzdl().zzh(this.mContext, strZzF);
        zzmn zzmnVarZze = zze(zzmkVar);
        zzqe.zzYP.post(new 1(new zzpb.zza(zzmkVar, zzmnVarZze, null, null, zzmnVarZze.errorCode, com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime(), zzmnVarZze.zzSr, null)));
    }
}
