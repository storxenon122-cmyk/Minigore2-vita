package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.zzx;
import java.io.File;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

class zzh {
    SharedPreferences zzbif;
    Context zzqn;

    static class zza {
        private static final long zzclF = TimeUnit.DAYS.toMillis(7);
        final long timestamp;
        final String zzbhN;
        final String zzbxT;

        private zza(String str, String str2, long j) {
            this.zzbxT = str;
            this.zzbhN = str2;
            this.timestamp = j;
        }

        static String zzd(String str, String str2, long j) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j);
                return jSONObject.toString();
            } catch (JSONException e) {
                String strValueOf = String.valueOf(e);
                Log.w("InstanceID/Store", new StringBuilder(String.valueOf(strValueOf).length() + 24).append("Failed to encode token: ").append(strValueOf).toString());
                return null;
            }
        }

        static zza zzjA(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new zza(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new zza(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e) {
                String strValueOf = String.valueOf(e);
                Log.w("InstanceID/Store", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Failed to parse token: ").append(strValueOf).toString());
                return null;
            }
        }

        boolean zzjB(String str) {
            return System.currentTimeMillis() > this.timestamp + zzclF || !str.equals(this.zzbhN);
        }
    }

    public zzh(Context context) {
        this(context, "com.google.android.gms.appid");
    }

    public zzh(Context context, String str) {
        this.zzqn = context;
        this.zzbif = context.getSharedPreferences(str, 0);
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("-no-backup");
        zzeG(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    private String zzaz(String str, String str2) {
        String strValueOf = String.valueOf("|S|");
        return new StringBuilder(String.valueOf(str).length() + String.valueOf(strValueOf).length() + String.valueOf(str2).length()).append(str).append(strValueOf).append(str2).toString();
    }

    private void zzeG(String str) {
        File file = new File(zzx.getNoBackupFilesDir(this.zzqn), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || isEmpty()) {
                return;
            }
            Log.i("InstanceID/Store", "App restored, clearing state");
            FirebaseInstanceId.zza(this.zzqn, this);
        } catch (IOException e) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.d("InstanceID/Store", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    private void zzeH(String str) {
        SharedPreferences.Editor editorEdit = this.zzbif.edit();
        for (String str2 : this.zzbif.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    private String zzt(String str, String str2, String str3) {
        String strValueOf = String.valueOf("|T|");
        return new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strValueOf).length() + String.valueOf(str2).length() + String.valueOf(str3).length()).append(str).append(strValueOf).append(str2).append("|").append(str3).toString();
    }

    public synchronized boolean isEmpty() {
        return this.zzbif.getAll().isEmpty();
    }

    public synchronized void zzHo() {
        this.zzbif.edit().clear().commit();
    }

    public synchronized void zza(String str, String str2, String str3, String str4, String str5) {
        String strZzd = zza.zzd(str4, str5, System.currentTimeMillis());
        if (strZzd != null) {
            SharedPreferences.Editor editorEdit = this.zzbif.edit();
            editorEdit.putString(zzt(str, str2, str3), strZzd);
            editorEdit.commit();
        }
    }

    public SharedPreferences zzabX() {
        return this.zzbif;
    }

    public synchronized KeyPair zzeI(String str) {
        KeyPair keyPair;
        String string = this.zzbif.getString(zzaz(str, "|P|"), null);
        String string2 = this.zzbif.getString(zzaz(str, "|K|"), null);
        if (string == null || string2 == null) {
            keyPair = null;
        } else {
            try {
                byte[] bArrDecode = Base64.decode(string, 8);
                byte[] bArrDecode2 = Base64.decode(string2, 8);
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                keyPair = new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                String strValueOf = String.valueOf(e);
                Log.w("InstanceID/Store", new StringBuilder(String.valueOf(strValueOf).length() + 19).append("Invalid key stored ").append(strValueOf).toString());
                FirebaseInstanceId.zza(this.zzqn, this);
                keyPair = null;
            }
        }
        return keyPair;
    }

    synchronized void zzeJ(String str) {
        zzeH(String.valueOf(str).concat("|"));
    }

    public synchronized void zzeK(String str) {
        zzeH(String.valueOf(str).concat("|T|"));
    }

    public synchronized void zzi(String str, String str2, String str3) {
        String strZzt = zzt(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.zzbif.edit();
        editorEdit.remove(strZzt);
        editorEdit.commit();
    }

    public synchronized long zzjy(String str) {
        long j;
        String string = this.zzbif.getString(zzaz(str, "cre"), null);
        if (string != null) {
            try {
                j = Long.parseLong(string);
            } catch (NumberFormatException e) {
                j = 0;
            }
        } else {
            j = 0;
        }
        return j;
    }

    synchronized KeyPair zzjz(String str) {
        KeyPair keyPairZzHg;
        keyPairZzHg = com.google.firebase.iid.zza.zzHg();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzbif.edit();
        editorEdit.putString(zzaz(str, "|P|"), FirebaseInstanceId.zzv(keyPairZzHg.getPublic().getEncoded()));
        editorEdit.putString(zzaz(str, "|K|"), FirebaseInstanceId.zzv(keyPairZzHg.getPrivate().getEncoded()));
        editorEdit.putString(zzaz(str, "cre"), Long.toString(jCurrentTimeMillis));
        editorEdit.commit();
        return keyPairZzHg;
    }

    public synchronized zza zzu(String str, String str2, String str3) {
        return zza.zzjA(this.zzbif.getString(zzt(str, str2, str3), null));
    }
}
