package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.iid.zzh;
import java.io.IOException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

public class FirebaseInstanceId {
    private static Map zzbhH = new ArrayMap();
    private static zze zzclh;
    private final FirebaseApp zzcli;
    private final zzd zzclj;
    private final String zzclk = zzabM();

    private FirebaseInstanceId(FirebaseApp firebaseApp, zzd zzdVar) {
        this.zzcli = firebaseApp;
        this.zzclj = zzdVar;
        if (this.zzclk == null) {
            throw new IllegalStateException("IID failing to initialize, FirebaseApp is missing project ID");
        }
        FirebaseInstanceIdService.zza(this.zzcli.getApplicationContext(), this);
    }

    public static FirebaseInstanceId getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @Keep
    public static synchronized FirebaseInstanceId getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseInstanceId firebaseInstanceId;
        firebaseInstanceId = (FirebaseInstanceId) zzbhH.get(firebaseApp.getOptions().getApplicationId());
        if (firebaseInstanceId == null) {
            zzd zzdVarZzb = zzd.zzb(firebaseApp.getApplicationContext(), null);
            if (zzclh == null) {
                zzclh = new zze(zzdVarZzb.zzabQ());
            }
            firebaseInstanceId = new FirebaseInstanceId(firebaseApp, zzdVarZzb);
            zzbhH.put(firebaseApp.getOptions().getApplicationId(), firebaseInstanceId);
        }
        return firebaseInstanceId;
    }

    static int zzR(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Failed to find package ").append(strValueOf).toString());
            return 0;
        }
    }

    private void zzS(Bundle bundle) {
        bundle.putString("gmp_app_id", this.zzcli.getOptions().getApplicationId());
    }

    static String zza(KeyPair keyPair) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException e) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required alghorithms");
            return null;
        }
    }

    static void zza(Context context, zzh zzhVar) {
        zzhVar.zzHo();
        Intent intent = new Intent();
        intent.putExtra("CMD", "RST");
        zzg.zzabU().zzf(context, intent);
    }

    static String zzbx(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 38).append("Never happens: can't find own package ").append(strValueOf).toString());
            return null;
        }
    }

    static void zzby(Context context) {
        Intent intent = new Intent();
        intent.putExtra("CMD", "SYNC");
        zzg.zzabU().zzf(context, intent);
    }

    static int zzcr(Context context) {
        return zzR(context, context.getPackageName());
    }

    static String zzv(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public void deleteInstanceId() throws IOException {
        this.zzclj.zzb("*", "*", null);
        this.zzclj.zzHi();
    }

    @WorkerThread
    public void deleteToken(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        zzS(bundle);
        this.zzclj.zzb(str, str2, bundle);
    }

    public long getCreationTime() {
        return this.zzclj.getCreationTime();
    }

    public String getId() {
        return zza(this.zzclj.zzHh());
    }

    @Nullable
    public String getToken() {
        zzh.zza zzaVarZzabN = zzabN();
        if (zzaVarZzabN == null || zzaVarZzabN.zzjB(zzd.zzbhN)) {
            FirebaseInstanceIdService.zzcs(this.zzcli.getApplicationContext());
        }
        if (zzaVarZzabN != null) {
            return zzaVarZzabN.zzbxT;
        }
        return null;
    }

    @WorkerThread
    public String getToken(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        zzS(bundle);
        return this.zzclj.getToken(str, str2, bundle);
    }

    String zzabM() {
        String gcmSenderId = this.zzcli.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = this.zzcli.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:")) {
            return applicationId;
        }
        String[] strArrSplit = applicationId.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    @Nullable
    zzh.zza zzabN() {
        return this.zzclj.zzabQ().zzu("", this.zzclk, "*");
    }

    String zzabO() throws IOException {
        return getToken(this.zzclk, "*");
    }

    zze zzabP() {
        return zzclh;
    }

    public String zzc(String str, String str2, Bundle bundle) throws IOException {
        zzS(bundle);
        return this.zzclj.zzc(str, str2, bundle);
    }

    public void zzjt(String str) {
        zzclh.zzjt(str);
        FirebaseInstanceIdService.zzcs(this.zzcli.getApplicationContext());
    }

    void zzju(String str) throws IOException {
        zzh.zza zzaVarZzabN = zzabN();
        if (zzaVarZzabN == null || zzaVarZzabN.zzjB(zzd.zzbhN)) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf("/topics/");
        String strValueOf2 = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        String str2 = zzaVarZzabN.zzbxT;
        String strValueOf3 = String.valueOf("/topics/");
        String strValueOf4 = String.valueOf(str);
        zzc(str2, strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), bundle);
    }

    void zzjv(String str) throws IOException {
        zzh.zza zzaVarZzabN = zzabN();
        if (zzaVarZzabN == null || zzaVarZzabN.zzjB(zzd.zzbhN)) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf("/topics/");
        String strValueOf2 = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        zzd zzdVar = this.zzclj;
        String str2 = zzaVarZzabN.zzbxT;
        String strValueOf3 = String.valueOf("/topics/");
        String strValueOf4 = String.valueOf(str);
        zzdVar.zzb(str2, strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), bundle);
    }
}
