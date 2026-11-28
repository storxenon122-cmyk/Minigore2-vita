package com.google.android.gms.internal;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.zzji;
import com.google.android.gms.internal.zzmt;
import com.google.android.gms.internal.zznm;
import com.google.android.gms.internal.zzqp;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zznc extends zzmt.zza {
    private static zznc zzTv;
    private static final Object zztX = new Object();
    private final Context mContext;
    private final zznb zzTw;
    private final zzfw zzTx;
    private final zzji zzTy;

    final class 1 implements Callable<Void> {
        final zzmk zzTA;
        final Bundle zzTB;
        final zznb zzTz;
        final Context zztf;

        1(zznb zznbVar, Context context, zzmk zzmkVar, Bundle bundle) {
            this.zzTz = zznbVar;
            this.zztf = context;
            this.zzTA = zzmkVar;
            this.zzTB = bundle;
        }

        @Override
        public Void call() throws Exception {
            String str = this.zzTA.zzRz.packageName;
            return null;
        }
    }

    final class 2 implements Runnable {
        final zzne zzTC;
        final zzgj zzTD;
        final String zzTE;
        final zzgl zzsK;
        final zzji zzta;

        class 1 implements zzqp.zzc<zzjj> {
            final zzgj zzTF;

            1(zzgj zzgjVar) {
                this.zzTF = zzgjVar;
            }

            @Override
            public void zzd(zzjj zzjjVar) {
                2.this.zzsK.zza(this.zzTF, "jsf");
                2.this.zzsK.zzfC();
                zzjjVar.zza("/invalidRequest", 2.this.zzTC.zzTN);
                zzjjVar.zza("/loadAdURL", 2.this.zzTC.zzTO);
                zzjjVar.zza("/loadAd", 2.this.zzTC.zzTP);
                try {
                    zzjjVar.zzj("AFMA_getAd", 2.this.zzTE);
                } catch (Exception e) {
                    zzpk.zzb("Error requesting an ad url", e);
                }
            }
        }

        class 2 implements zzqp.zza {
            2(2 r1) {
            }

            @Override
            public void run() {
            }
        }

        2(zzji zzjiVar, zzne zzneVar, zzgl zzglVar, zzgj zzgjVar, String str) {
            this.zzta = zzjiVar;
            this.zzTC = zzneVar;
            this.zzsK = zzglVar;
            this.zzTD = zzgjVar;
            this.zzTE = str;
        }

        @Override
        public void run() {
            zzji.zzc zzcVarZzgO = this.zzta.zzgO();
            this.zzTC.zzb(zzcVarZzgO);
            this.zzsK.zza(this.zzTD, "rwc");
            zzcVarZzgO.zza(new 1(this.zzsK.zzfB()), new 2(this));
        }
    }

    final class 3 implements Runnable {
        final zzmk zzTA;
        final zzne zzTC;
        final zznb zzTz;
        final Context zztf;

        3(zznb zznbVar, Context context, zzne zzneVar, zzmk zzmkVar) {
            this.zzTz = zznbVar;
            this.zztf = context;
            this.zzTC = zzneVar;
            this.zzTA = zzmkVar;
        }

        @Override
        public void run() {
            this.zzTz.zzTp.zza(this.zztf, this.zzTC, this.zzTA.zzvn);
        }
    }

    class 4 implements zzpt<zzjf> {
        4(zznc zzncVar) {
        }

        @Override
        public void zzd(zzjf zzjfVar) {
            zzjfVar.zza("/log", zzic.zzHL);
        }
    }

    class 5 implements Runnable {
        final zzmk zzTA;
        final zzmu zzTH;

        5(zzmk zzmkVar, zzmu zzmuVar) {
            this.zzTA = zzmkVar;
            this.zzTH = zzmuVar;
        }

        @Override
        public void run() {
            zzmn zzmnVar;
            try {
                zzmnVar = zznc.this.zzd(this.zzTA);
            } catch (Exception e) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "AdRequestServiceImpl.loadAdAsync");
                zzpk.zzc("Could not fetch ad response due to an Exception.", e);
                zzmnVar = null;
            }
            if (zzmnVar == null) {
                zzmnVar = new zzmn(0);
            }
            try {
                this.zzTH.zza(zzmnVar);
            } catch (RemoteException e2) {
                zzpk.zzc("Fail to forward ad response.", e2);
            }
        }
    }

    zznc(Context context, zzfw zzfwVar, zznb zznbVar) {
        this.mContext = context;
        this.zzTw = zznbVar;
        this.zzTx = zzfwVar;
        this.zzTy = new zzji(context.getApplicationContext() != null ? context.getApplicationContext() : context, zzqh.zzlk(), zzfwVar.zzfq(), new 4(this), new zzji.zzb());
    }

    private static zzmn zza(Context context, zzji zzjiVar, zzfw zzfwVar, zznb zznbVar, zzmk zzmkVar) {
        Bundle bundle;
        zzqm zzqmVarZza;
        String str;
        String string;
        zzpk.zzbf("Starting ad request from service using: AFMA_getAd");
        zzgd.initialize(context);
        zzgl zzglVar = new zzgl(((Boolean) zzgd.zzBZ.get()).booleanValue(), "load_ad", zzmkVar.zzvr.zzzy);
        if (zzmkVar.versionCode > 10 && zzmkVar.zzRO != -1) {
            zzglVar.zza(zzglVar.zzc(zzmkVar.zzRO), "cts");
        }
        zzgj zzgjVarZzfB = zzglVar.zzfB();
        zzqm zzqmVarZzt = zznbVar.zzTt.zzt(context);
        Future futureZzB = zznbVar.zzTs.zzB(context);
        Future futureZzaS = zznbVar.zzTn.zzaS(zzmkVar.zzRz.packageName);
        zzqm zzqmVarZzg = zznbVar.zzTu.zzg(zzmkVar);
        Future futureZzA = com.google.android.gms.ads.internal.zzw.zzcV().zzA(context);
        zzqk zzqkVar = new zzqk(null);
        Bundle bundle2 = zzmkVar.zzRy.extras;
        zzqm zzqmVarZza2 = (!zzmkVar.zzRV || (bundle2 != null && bundle2.getString("_ad") != null)) ? zzqkVar : zznbVar.zzTq.zza(zzmkVar.applicationInfo);
        zzqm zzqmVarZzG = ((Boolean) zzgd.zzCS.get()).booleanValue() ? zznbVar.zzTu.zzG(context) : new zzqk(null);
        Bundle bundle3 = (zzmkVar.versionCode < 4 || zzmkVar.zzRF == null) ? null : zzmkVar.zzRF;
        if (!((Boolean) zzgd.zzCp.get()).booleanValue() || zznbVar.zzTl == null) {
            bundle = bundle3;
            zzqmVarZza = null;
        } else {
            if (bundle3 == null && ((Boolean) zzgd.zzCq.get()).booleanValue()) {
                zzpk.v("contentInfo is not present, but we'll still launch the app index task");
                bundle3 = new Bundle();
            }
            if (bundle3 != null) {
                bundle = bundle3;
                zzqmVarZza = zzpn.zza(new 1(zznbVar, context, zzmkVar, bundle3));
            } else {
                bundle = bundle3;
                zzqmVarZza = null;
            }
        }
        if (com.google.android.gms.ads.internal.zzw.zzcM().zze(context, context.getPackageName(), "android.permission.ACCESS_NETWORK_STATE") && ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() == null) {
            zzpk.zzbf("Device is offline.");
        }
        String string2 = zzmkVar.versionCode >= 7 ? zzmkVar.zzRL : UUID.randomUUID().toString();
        zzne zzneVar = new zzne(string2, zzmkVar.applicationInfo.packageName);
        if (zzmkVar.zzRy.extras != null && (string = zzmkVar.zzRy.extras.getString("_ad")) != null) {
            return zznd.zza(context, zzmkVar, string);
        }
        List listZza = zznbVar.zzTo.zza(zzmkVar);
        if (zzqmVarZza != null) {
            try {
                zzpk.v("Waiting for app index fetching task.");
                zzqmVarZza.get(((Long) zzgd.zzCr.get()).longValue(), TimeUnit.MILLISECONDS);
                zzpk.v("App index fetching task completed.");
            } catch (InterruptedException e) {
                e = e;
                zzpk.zzc("Failed to fetch app index signal", e);
            } catch (ExecutionException e2) {
                e = e2;
                zzpk.zzc("Failed to fetch app index signal", e);
            } catch (TimeoutException e3) {
                zzpk.zzbf("Timed out waiting for app index fetching task");
            }
        }
        Bundle bundle4 = (Bundle) zza(zzqmVarZzt, (Long) zzgd.zzEX.get());
        zznm.zza zzaVar = (zznm.zza) zza(futureZzB, (Long) zzgd.zzDH.get());
        Location location = (Location) zza(zzqmVarZza2, (Long) zzgd.zzEF.get());
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) zza(zzqmVarZzG, (Long) zzgd.zzCT.get());
        try {
            str = (String) zzqmVarZzg.get();
        } catch (Exception e4) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e4, "AdRequestServiceImpl.loadAdAsync.qs");
            zzpk.zzc("Error fetching qs signals. Continuing.", e4);
            str = null;
        }
        String str2 = null;
        try {
            str2 = (String) futureZzaS.get();
        } catch (Exception e5) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e5, "AdRequestServiceImpl.loadAdAsync.ds");
            zzpk.zzc("Error fetching drt signals. Continuing.", e5);
        }
        try {
            JSONObject jSONObjectZza = zznd.zza(context, new zzna().zzf(zzmkVar).zza((zzni) futureZzA.get()).zza(zzaVar).zzc(location).zze(bundle4).zzaK(str).zzb(info).zzk(listZza).zzf(bundle).zzaL(str2).zzg(zznbVar.zzTm.zzj(context)));
            if (jSONObjectZza == null) {
                return new zzmn(0);
            }
            if (zzmkVar.versionCode < 7) {
                try {
                    jSONObjectZza.put("request_id", string2);
                } catch (JSONException e6) {
                }
            }
            String string3 = jSONObjectZza.toString();
            zzglVar.zza(zzgjVarZzfB, "arc");
            zzpo.zzXC.post(new 2(zzjiVar, zzneVar, zzglVar, zzglVar.zzfB(), string3));
            try {
                zznh zznhVar = (zznh) zzneVar.zzjw().get(10L, TimeUnit.SECONDS);
                if (zznhVar == null) {
                    return new zzmn(0);
                }
                if (zznhVar.getErrorCode() != -2) {
                    return new zzmn(zznhVar.getErrorCode());
                }
                if (zzglVar.zzfF() != null) {
                    zzglVar.zza(zzglVar.zzfF(), "rur");
                }
                zzmn zzmnVarZza = TextUtils.isEmpty(zznhVar.zzjB()) ? null : zznd.zza(context, zzmkVar, zznhVar.zzjB());
                if (zzmnVarZza == null && !TextUtils.isEmpty(zznhVar.getUrl())) {
                    zzmnVarZza = zza(zzmkVar, context, zzmkVar.zzvn.zzba, zznhVar.getUrl(), str2, zznhVar, zzglVar, zznbVar);
                }
                if (zzmnVarZza == null) {
                    zzmnVarZza = new zzmn(0);
                }
                zzglVar.zza(zzgjVarZzfB, "tts");
                zzmnVarZza.zzSA = zzglVar.zzfD();
                return zzmnVarZza;
            } catch (Exception e7) {
                return new zzmn(0);
            } finally {
                zzpo.zzXC.post(new 3(zznbVar, context, zzneVar, zzmkVar));
            }
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "AdRequestServiceImpl.loadAdAsync.di");
            zzpk.zzc("Error fetching device info. This is not recoverable.", th);
            return new zzmn(0);
        }
    }

    public static zzmn zza(zzmk zzmkVar, Context context, String str, String str2, String str3, zznh zznhVar, zzgl zzglVar, zznb zznbVar) {
        InputStreamReader inputStreamReader;
        BufferedOutputStream bufferedOutputStream;
        zzgj zzgjVarZzfB = zzglVar != null ? zzglVar.zzfB() : null;
        try {
            zznf zznfVar = new zznf(zzmkVar, zznhVar.zzjy());
            String strValueOf = String.valueOf(str2);
            zzpk.zzbf(strValueOf.length() != 0 ? "AdRequestServiceImpl: Sending request: ".concat(strValueOf) : new String("AdRequestServiceImpl: Sending request: "));
            URL url = new URL(str2);
            long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
            int i = 0;
            URL url2 = url;
            while (true) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
                try {
                    com.google.android.gms.ads.internal.zzw.zzcM().zza(context, str, false, httpURLConnection);
                    if (!TextUtils.isEmpty(str3) && zznhVar.zzjA()) {
                        httpURLConnection.addRequestProperty("x-afma-drt-cookie", str3);
                    }
                    String str4 = zzmkVar.zzRW;
                    if (!TextUtils.isEmpty(str4)) {
                        zzpk.zzbf("Sending webview cookie in ad request header.");
                        httpURLConnection.addRequestProperty("Cookie", str4);
                    }
                    if (zznhVar != null && !TextUtils.isEmpty(zznhVar.zzjz())) {
                        httpURLConnection.setDoOutput(true);
                        byte[] bytes = zznhVar.zzjz().getBytes();
                        httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                        try {
                            bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = null;
                        }
                        try {
                            bufferedOutputStream.write(bytes);
                            com.google.android.gms.common.util.zzp.zzb(bufferedOutputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            com.google.android.gms.common.util.zzp.zzb(bufferedOutputStream);
                            throw th;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    if (responseCode >= 200 && responseCode < 300) {
                        String string = url2.toString();
                        try {
                            inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamReader = null;
                        }
                        try {
                            String strZza = com.google.android.gms.ads.internal.zzw.zzcM().zza(inputStreamReader);
                            com.google.android.gms.common.util.zzp.zzb(inputStreamReader);
                            zza(string, headerFields, strZza, responseCode);
                            zznfVar.zzb(string, headerFields, strZza);
                            if (zzglVar != null) {
                                zzglVar.zza(zzgjVarZzfB, "ufe");
                            }
                            zzmn zzmnVarZzj = zznfVar.zzj(jElapsedRealtime);
                            httpURLConnection.disconnect();
                            return zzmnVarZzj;
                        } catch (Throwable th4) {
                            th = th4;
                            com.google.android.gms.common.util.zzp.zzb(inputStreamReader);
                            throw th;
                        }
                    }
                    zza(url2.toString(), headerFields, null, responseCode);
                    if (responseCode < 300 || responseCode >= 400) {
                        zzpk.zzbh(new StringBuilder(46).append("Received error HTTP response code: ").append(responseCode).toString());
                        zzmn zzmnVar = new zzmn(0);
                        httpURLConnection.disconnect();
                        return zzmnVar;
                    }
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (TextUtils.isEmpty(headerField)) {
                        zzpk.zzbh("No location header to follow redirect.");
                        zzmn zzmnVar2 = new zzmn(0);
                        httpURLConnection.disconnect();
                        return zzmnVar2;
                    }
                    URL url3 = new URL(headerField);
                    int i2 = i + 1;
                    if (i2 > 5) {
                        zzpk.zzbh("Too many redirects.");
                        zzmn zzmnVar3 = new zzmn(0);
                        httpURLConnection.disconnect();
                        return zzmnVar3;
                    }
                    zznfVar.zzk(headerFields);
                    httpURLConnection.disconnect();
                    if (zznbVar != null) {
                    }
                    i = i2;
                    url2 = url3;
                } catch (Throwable th5) {
                    httpURLConnection.disconnect();
                    throw th5;
                }
            }
        } catch (IOException e) {
            String strValueOf2 = String.valueOf(e.getMessage());
            zzpk.zzbh(strValueOf2.length() != 0 ? "Error while connecting to ad server: ".concat(strValueOf2) : new String("Error while connecting to ad server: "));
            return new zzmn(2);
        }
    }

    public static zznc zza(Context context, zzfw zzfwVar, zznb zznbVar) {
        zznc zzncVar;
        synchronized (zztX) {
            if (zzTv == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zzTv = new zznc(context, zzfwVar, zznbVar);
            }
            zzncVar = zzTv;
        }
        return zzncVar;
    }

    @Nullable
    private static <T> Object zza(Future future, Long l) {
        try {
            return future.get(l.longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zzpk.zzc("InterruptedException caught while resolving future.", e);
            Thread.currentThread().interrupt();
            return null;
        } catch (RuntimeException e2) {
            e = e2;
            zzpk.zzc("Exception caught while resolving future", e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            zzpk.zzc("Exception caught while resolving future", e);
            return null;
        } catch (TimeoutException e4) {
            e = e4;
            zzpk.zzc("Exception caught while resolving future", e);
            return null;
        }
    }

    private static void zza(String str, Map map, String str2, int i) {
        if (zzpk.zzak(2)) {
            zzpk.v(new StringBuilder(String.valueOf(str).length() + 39).append("Http Response: {\n  URL:\n    ").append(str).append("\n  Headers:").toString());
            if (map != null) {
                for (String str3 : map.keySet()) {
                    zzpk.v(new StringBuilder(String.valueOf(str3).length() + 5).append("    ").append(str3).append(":").toString());
                    Iterator it = ((List) map.get(str3)).iterator();
                    while (it.hasNext()) {
                        String strValueOf = String.valueOf((String) it.next());
                        zzpk.v(strValueOf.length() != 0 ? "      ".concat(strValueOf) : new String("      "));
                    }
                }
            }
            zzpk.v("  Body:");
            if (str2 != null) {
                for (int i2 = 0; i2 < Math.min(str2.length(), 100000); i2 += 1000) {
                    zzpk.v(str2.substring(i2, Math.min(str2.length(), i2 + 1000)));
                }
            } else {
                zzpk.v("    null");
            }
            zzpk.v(new StringBuilder(34).append("  Response Code:\n    ").append(i).append("\n}").toString());
        }
    }

    @Override
    public void zza(zzmk zzmkVar, zzmu zzmuVar) {
        com.google.android.gms.ads.internal.zzw.zzcQ().zzc(this.mContext, zzmkVar.zzvn);
        zzpn.zza(new 5(zzmkVar, zzmuVar));
    }

    @Override
    public zzmn zzd(zzmk zzmkVar) {
        return zza(this.mContext, this.zzTy, this.zzTx, this.zzTw, zzmkVar);
    }
}
