package com.google.android.gms.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.MediationAdapter;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzkb;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@zzme
public final class zzkm<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> extends zzkb.zza {
    private final MediationAdapter zzLI;
    private final NetworkExtras zzLJ;

    public zzkm(MediationAdapter mediationAdapter, NetworkExtras networkExtras) {
        this.zzLI = mediationAdapter;
        this.zzLJ = networkExtras;
    }

    private MediationServerParameters zza(String str, int i, String str2) throws RemoteException {
        HashMap map;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                map = new HashMap(jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } else {
                map = new HashMap(0);
            }
            Class serverParametersType = this.zzLI.getServerParametersType();
            if (serverParametersType == null) {
                return null;
            }
            MediationServerParameters mediationServerParameters = (MediationServerParameters) serverParametersType.newInstance();
            mediationServerParameters.load(map);
            return mediationServerParameters;
        } catch (Throwable th) {
            zzqf.zzc("Could not get MediationServerParameters.", th);
            throw new RemoteException();
        }
    }

    @Override
    public void destroy() throws RemoteException {
        try {
            this.zzLI.destroy();
        } catch (Throwable th) {
            zzqf.zzc("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override
    public Bundle getInterstitialAdapterInfo() {
        return new Bundle();
    }

    @Override
    public IObjectWrapper getView() throws RemoteException {
        if (!(this.zzLI instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzLI.getClass().getCanonicalName());
            zzqf.zzbh(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zzd.zzA(((MediationBannerAdapter) this.zzLI).getBannerView());
        } catch (Throwable th) {
            zzqf.zzc("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override
    public boolean isInitialized() {
        return true;
    }

    @Override
    public void pause() throws RemoteException {
        throw new RemoteException();
    }

    @Override
    public void resume() throws RemoteException {
        throw new RemoteException();
    }

    @Override
    public void showInterstitial() throws RemoteException {
        if (!(this.zzLI instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzLI.getClass().getCanonicalName());
            zzqf.zzbh(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqf.zzbf("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLI).showInterstitial();
        } catch (Throwable th) {
            zzqf.zzc("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override
    public void showVideo() {
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzec zzecVar, String str, zzkc zzkcVar) throws RemoteException {
        zza(iObjectWrapper, zzecVar, str, (String) null, zzkcVar);
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzec zzecVar, String str, zzom zzomVar, String str2) throws RemoteException {
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzec zzecVar, String str, String str2, zzkc zzkcVar) throws RemoteException {
        if (!(this.zzLI instanceof MediationInterstitialAdapter)) {
            String strValueOf = String.valueOf(this.zzLI.getClass().getCanonicalName());
            zzqf.zzbh(strValueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqf.zzbf("Requesting interstitial ad from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLI).requestInterstitialAd(new zzkn(zzkcVar), (Activity) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper), zza(str, zzecVar.zzyX, str2), zzko.zzr(zzecVar), this.zzLJ);
        } catch (Throwable th) {
            zzqf.zzc("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzec zzecVar, String str, String str2, zzkc zzkcVar, zzhc zzhcVar, List list) {
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzeg zzegVar, zzec zzecVar, String str, zzkc zzkcVar) throws RemoteException {
        zza(iObjectWrapper, zzegVar, zzecVar, str, null, zzkcVar);
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzeg zzegVar, zzec zzecVar, String str, String str2, zzkc zzkcVar) throws RemoteException {
        if (!(this.zzLI instanceof MediationBannerAdapter)) {
            String strValueOf = String.valueOf(this.zzLI.getClass().getCanonicalName());
            zzqf.zzbh(strValueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(strValueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzqf.zzbf("Requesting banner ad from adapter.");
        try {
            ((MediationBannerAdapter) this.zzLI).requestBannerAd(new zzkn(zzkcVar), (Activity) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper), zza(str, zzecVar.zzyX, str2), zzko.zzc(zzegVar), zzko.zzr(zzecVar), this.zzLJ);
        } catch (Throwable th) {
            zzqf.zzc("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override
    public void zza(IObjectWrapper iObjectWrapper, zzom zzomVar, List list) {
    }

    @Override
    public void zza(zzec zzecVar, String str, String str2) {
    }

    @Override
    public void zzd(zzec zzecVar, String str) {
    }

    @Override
    public zzke zzhc() {
        return null;
    }

    @Override
    public zzkf zzhd() {
        return null;
    }

    @Override
    public Bundle zzhe() {
        return new Bundle();
    }

    @Override
    public Bundle zzhf() {
        return new Bundle();
    }

    @Override
    public boolean zzhg() {
        return false;
    }

    @Override
    public void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
    }
}
