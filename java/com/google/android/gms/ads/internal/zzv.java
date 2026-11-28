package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzck;
import com.google.android.gms.internal.zzcl;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzel;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzep;
import com.google.android.gms.internal.zzet;
import com.google.android.gms.internal.zzev;
import com.google.android.gms.internal.zzex;
import com.google.android.gms.internal.zzfa;
import com.google.android.gms.internal.zzfc;
import com.google.android.gms.internal.zzft;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgp;
import com.google.android.gms.internal.zzle;
import com.google.android.gms.internal.zzli;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zznw;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpn;
import com.google.android.gms.internal.zzqh;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzme
public class zzv extends zzet.zza {
    private final Context mContext;

    @Nullable
    private zzep zztk;
    private final zzqh zztt;
    private final zzeg zzus;
    private final Future zzut = zzcC();
    private final zzb zzuu;

    @Nullable
    private WebView zzuv;

    @Nullable
    private zzck zzuw;
    private AsyncTask zzux;

    class 1 extends WebViewClient {
        1() {
        }

        @Override
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (zzv.zza(zzv.this) != null) {
                try {
                    zzv.zza(zzv.this).onAdFailedToLoad(0);
                } catch (RemoteException e) {
                    zzpk.zzc("Could not call AdListener.onAdFailedToLoad().", e);
                }
            }
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith(zzv.this.zzcB())) {
                return false;
            }
            if (str.startsWith((String) zzgd.zzEO.get())) {
                if (zzv.zza(zzv.this) != null) {
                    try {
                        zzv.zza(zzv.this).onAdFailedToLoad(3);
                    } catch (RemoteException e) {
                        zzpk.zzc("Could not call AdListener.onAdFailedToLoad().", e);
                    }
                }
                zzv.this.zzj(0);
                return true;
            }
            if (str.startsWith((String) zzgd.zzEP.get())) {
                if (zzv.zza(zzv.this) != null) {
                    try {
                        zzv.zza(zzv.this).onAdFailedToLoad(0);
                    } catch (RemoteException e2) {
                        zzpk.zzc("Could not call AdListener.onAdFailedToLoad().", e2);
                    }
                }
                zzv.this.zzj(0);
                return true;
            }
            if (str.startsWith((String) zzgd.zzEQ.get())) {
                if (zzv.zza(zzv.this) != null) {
                    try {
                        zzv.zza(zzv.this).onAdLoaded();
                    } catch (RemoteException e3) {
                        zzpk.zzc("Could not call AdListener.onAdLoaded().", e3);
                    }
                }
                zzv.this.zzj(zzv.this.zzA(str));
                return true;
            }
            if (str.startsWith("gmsg://")) {
                return true;
            }
            if (zzv.zza(zzv.this) != null) {
                try {
                    zzv.zza(zzv.this).onAdLeftApplication();
                } catch (RemoteException e4) {
                    zzpk.zzc("Could not call AdListener.onAdLeftApplication().", e4);
                }
            }
            zzv.zzb(zzv.this, zzv.zza(zzv.this, str));
            return true;
        }
    }

    class 2 implements View.OnTouchListener {
        2() {
        }

        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (zzv.zzb(zzv.this) == null) {
                return false;
            }
            try {
                zzv.zzb(zzv.this).zza(motionEvent);
                return false;
            } catch (RemoteException e) {
                zzpk.zzc("Unable to process ad data", e);
                return false;
            }
        }
    }

    class 3 implements Callable<zzck> {
        3() {
        }

        @Override
        public zzck call() throws Exception {
            return new zzck(zzv.zzc(zzv.this).zzba, zzv.zzd(zzv.this), false);
        }
    }

    private class zza extends AsyncTask<Void, Void, String> {
        private zza() {
        }

        zza(zzv zzvVar, 1 r2) {
            this();
        }

        @Override
        public void onPostExecute(String str) {
            if (zzv.zzf(zzv.this) == null || str == null) {
                return;
            }
            zzv.zzf(zzv.this).loadUrl(str);
        }

        @Override
        public String doInBackground(Void... voidArr) {
            try {
                zzv.zza(zzv.this, (zzck) zzv.zze(zzv.this).get(((Long) zzgd.zzET.get()).longValue(), TimeUnit.MILLISECONDS));
            } catch (InterruptedException e) {
                e = e;
                zzpk.zzc("Failed to load ad data", e);
            } catch (ExecutionException e2) {
                e = e2;
                zzpk.zzc("Failed to load ad data", e);
            } catch (TimeoutException e3) {
                zzpk.zzbh("Timed out waiting for ad data");
            }
            return zzv.this.zzcA();
        }
    }

    private static class zzb {
        private final Map zzuA = new TreeMap();
        private String zzuB;
        private String zzuC;
        private final String zzuz;

        public zzb(String str) {
            this.zzuz = str;
        }

        public String getQuery() {
            return this.zzuB;
        }

        public void zza(zzec zzecVar, zzqh zzqhVar) {
            this.zzuB = zzecVar.zzza.zzAT;
            Bundle bundle = zzecVar.zzzd != null ? zzecVar.zzzd.getBundle(AdMobAdapter.class.getName()) : null;
            if (bundle == null) {
                return;
            }
            String str = (String) zzgd.zzES.get();
            for (String str2 : bundle.keySet()) {
                if (str.equals(str2)) {
                    this.zzuC = bundle.getString(str2);
                } else if (str2.startsWith("csa_")) {
                    this.zzuA.put(str2.substring("csa_".length()), bundle.getString(str2));
                }
            }
            this.zzuA.put("SDKVersion", zzqhVar.zzba);
        }

        public String zzcE() {
            return this.zzuC;
        }

        public String zzcF() {
            return this.zzuz;
        }

        public Map zzcG() {
            return this.zzuA;
        }
    }

    public zzv(Context context, zzeg zzegVar, String str, zzqh zzqhVar) {
        this.mContext = context;
        this.zztt = zzqhVar;
        this.zzus = zzegVar;
        this.zzuv = new WebView(this.mContext);
        this.zzuu = new zzb(str);
        zzcz();
    }

    private String zzB(String str) {
        if (this.zzuw == null) {
            return str;
        }
        Uri uriZzd = Uri.parse(str);
        try {
            uriZzd = this.zzuw.zzd(uriZzd, this.mContext);
        } catch (RemoteException e) {
            zzpk.zzc("Unable to process ad data", e);
        } catch (zzcl e2) {
            zzpk.zzc("Unable to parse ad click url", e2);
        }
        return uriZzd.toString();
    }

    private void zzC(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        this.mContext.startActivity(intent);
    }

    static zzck zza(zzv zzvVar, zzck zzckVar) {
        zzvVar.zzuw = zzckVar;
        return zzckVar;
    }

    static zzep zza(zzv zzvVar) {
        return zzvVar.zztk;
    }

    static String zza(zzv zzvVar, String str) {
        return zzvVar.zzB(str);
    }

    static zzck zzb(zzv zzvVar) {
        return zzvVar.zzuw;
    }

    static void zzb(zzv zzvVar, String str) {
        zzvVar.zzC(str);
    }

    static zzqh zzc(zzv zzvVar) {
        return zzvVar.zztt;
    }

    private Future zzcC() {
        return zzpn.zza(new 3());
    }

    private void zzcz() {
        zzj(0);
        this.zzuv.setVerticalScrollBarEnabled(false);
        this.zzuv.getSettings().setJavaScriptEnabled(true);
        this.zzuv.setWebViewClient(new 1());
        this.zzuv.setOnTouchListener(new 2());
    }

    static Context zzd(zzv zzvVar) {
        return zzvVar.mContext;
    }

    static Future zze(zzv zzvVar) {
        return zzvVar.zzut;
    }

    static WebView zzf(zzv zzvVar) {
        return zzvVar.zzuv;
    }

    @Override
    public void destroy() throws RemoteException {
        zzac.zzdj("destroy must be called on the main UI thread.");
        this.zzux.cancel(true);
        this.zzut.cancel(true);
        this.zzuv.destroy();
        this.zzuv = null;
    }

    @Override
    @Nullable
    public String getMediationAdapterClassName() throws RemoteException {
        return null;
    }

    @Override
    public boolean isLoading() throws RemoteException {
        return false;
    }

    @Override
    public boolean isReady() throws RemoteException {
        return false;
    }

    @Override
    public void pause() throws RemoteException {
        zzac.zzdj("pause must be called on the main UI thread.");
    }

    @Override
    public void resume() throws RemoteException {
        zzac.zzdj("resume must be called on the main UI thread.");
    }

    @Override
    public void setManualImpressionsEnabled(boolean z) throws RemoteException {
    }

    @Override
    public void setUserId(String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void showInterstitial() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void stopLoading() throws RemoteException {
    }

    int zzA(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("height");
        if (TextUtils.isEmpty(queryParameter)) {
            return 0;
        }
        try {
            return zzel.zzeT().zzb(this.mContext, Integer.parseInt(queryParameter));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public void zza(zzeg zzegVar) throws RemoteException {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override
    public void zza(zzeo zzeoVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzep zzepVar) throws RemoteException {
        this.zztk = zzepVar;
    }

    @Override
    public void zza(zzev zzevVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzex zzexVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzfc zzfcVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzft zzftVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzgp zzgpVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzle zzleVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzli zzliVar, String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zznw zznwVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public boolean zzb(zzec zzecVar) throws RemoteException {
        zzac.zzb(this.zzuv, "This Search Ad has already been torn down");
        this.zzuu.zza(zzecVar, this.zztt);
        this.zzux = new zza(this, null).execute(new Void[0]);
        return true;
    }

    @Override
    public IObjectWrapper zzbB() throws RemoteException {
        zzac.zzdj("getAdFrame must be called on the main UI thread.");
        return com.google.android.gms.dynamic.zzd.zzA(this.zzuv);
    }

    @Override
    public zzeg zzbC() throws RemoteException {
        return this.zzus;
    }

    @Override
    public void zzbE() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override
    @Nullable
    public zzfa zzbF() {
        return null;
    }

    String zzcA() {
        Uri uriZzc;
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath((String) zzgd.zzER.get());
        builder.appendQueryParameter("query", this.zzuu.getQuery());
        builder.appendQueryParameter("pubId", this.zzuu.zzcF());
        Map mapZzcG = this.zzuu.zzcG();
        for (String str : mapZzcG.keySet()) {
            builder.appendQueryParameter(str, (String) mapZzcG.get(str));
        }
        Uri uriBuild = builder.build();
        if (this.zzuw != null) {
            try {
                uriZzc = this.zzuw.zzc(uriBuild, this.mContext);
            } catch (RemoteException | zzcl e) {
                zzpk.zzc("Unable to process ad data", e);
                uriZzc = uriBuild;
            }
        } else {
            uriZzc = uriBuild;
        }
        String strValueOf = String.valueOf(zzcB());
        String strValueOf2 = String.valueOf(uriZzc.getEncodedQuery());
        return new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length()).append(strValueOf).append("#").append(strValueOf2).toString();
    }

    String zzcB() {
        String strZzcE = this.zzuu.zzcE();
        String str = TextUtils.isEmpty(strZzcE) ? "www.google.com" : strZzcE;
        String strValueOf = String.valueOf("https://");
        String str2 = (String) zzgd.zzER.get();
        return new StringBuilder(String.valueOf(strValueOf).length() + String.valueOf(str).length() + String.valueOf(str2).length()).append(strValueOf).append(str).append(str2).toString();
    }

    void zzj(int i) {
        if (this.zzuv == null) {
            return;
        }
        this.zzuv.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
    }
}
