package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.util.SimpleArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.zzt;
import com.google.android.gms.iid.MessengerCompat;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.util.Iterator;
import java.util.Random;

public class zzf {
    static String zzbhQ = null;
    static boolean zzbhR = false;
    static int zzbhS = 0;
    static int zzbhT = 0;
    static int zzbhU = 0;
    static BroadcastReceiver zzbhV = null;
    PendingIntent zzbgG;
    Messenger zzbgK;
    Messenger zzbhX;
    MessengerCompat zzbhY;
    long zzbhZ;
    long zzbia;
    int zzbib;
    int zzbic;
    long zzbid;
    private final SimpleArrayMap zzclw = new SimpleArrayMap();
    Context zzqn;

    class 1 extends Handler {
        1(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            zzf.this.zze(message);
        }
    }

    class 2 extends BroadcastReceiver {
        2() {
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String strValueOf = String.valueOf(intent.getExtras());
                Log.d("InstanceID/Rpc", new StringBuilder(String.valueOf(strValueOf).length() + 44).append("Received GSF callback via dynamic receiver: ").append(strValueOf).toString());
            }
            zzf.this.zzs(intent);
        }
    }

    private static class zza implements zzb {
        private Intent intent;
        private final ConditionVariable zzcly;
        private String zzclz;

        private zza() {
            this.zzcly = new ConditionVariable();
        }

        zza(1 r1) {
            this();
        }

        @Override
        public void onError(String str) {
            this.zzclz = str;
            this.zzcly.open();
        }

        @Override
        public void zzH(Intent intent) {
            this.intent = intent;
            this.zzcly.open();
        }

        public Intent zzabT() throws IOException {
            if (!this.zzcly.block(30000L)) {
                Log.w("InstanceID/Rpc", "No response");
                throw new IOException("TIMEOUT");
            }
            if (this.zzclz != null) {
                throw new IOException(this.zzclz);
            }
            return this.intent;
        }
    }

    private interface zzb {
        void onError(String str);

        void zzH(Intent intent);
    }

    public zzf(Context context) {
        this.zzqn = context;
    }

    public static synchronized String zzHn() {
        int i;
        i = zzbhU;
        zzbhU = i + 1;
        return Integer.toString(i);
    }

    static String zza(KeyPair keyPair, String... strArr) {
        try {
            byte[] bytes = TextUtils.join("\n", strArr).getBytes("UTF-8");
            try {
                PrivateKey privateKey = keyPair.getPrivate();
                Signature signature = Signature.getInstance(privateKey instanceof RSAPrivateKey ? "SHA256withRSA" : "SHA256withECDSA");
                signature.initSign(privateKey);
                signature.update(bytes);
                return FirebaseInstanceId.zzv(signature.sign());
            } catch (GeneralSecurityException e) {
                Log.e("InstanceID/Rpc", "Unable to sign registration request", e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            Log.e("InstanceID/Rpc", "Unable to encode string", e2);
            return null;
        }
    }

    private static boolean zza(PackageManager packageManager) {
        Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
        while (it.hasNext()) {
            if (zza(packageManager, it.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                zzbhR = false;
                return true;
            }
        }
        return false;
    }

    private static boolean zza(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzb(packageManager, str);
        }
        Log.w("InstanceID/Rpc", new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length()).append("Possible malicious package ").append(str).append(" declares ").append(str2).append(" without permission").toString());
        return false;
    }

    private void zzay(String str, String str2) {
        synchronized (this.zzclw) {
            try {
                if (str == null) {
                    for (int i = 0; i < this.zzclw.size(); i++) {
                        ((zzb) this.zzclw.valueAt(i)).onError(str2);
                    }
                    this.zzclw.clear();
                } else {
                    zzb zzbVar = (zzb) this.zzclw.remove(str);
                    if (zzbVar == null) {
                        String strValueOf = String.valueOf(str);
                        Log.w("InstanceID/Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
                        return;
                    }
                    zzbVar.onError(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Intent zzb(Bundle bundle, KeyPair keyPair) throws IOException {
        String strZzHn = zzHn();
        zza zzaVar = new zza(null);
        synchronized (this.zzclw) {
            this.zzclw.put(strZzHn, zzaVar);
        }
        zza(bundle, keyPair, strZzHn);
        try {
            Intent intentZzabT = zzaVar.zzabT();
            synchronized (this.zzclw) {
                this.zzclw.remove(strZzHn);
            }
            return intentZzabT;
        } catch (Throwable th) {
            synchronized (this.zzclw) {
                this.zzclw.remove(strZzHn);
                throw th;
            }
        }
    }

    private void zzb(String str, Intent intent) {
        synchronized (this.zzclw) {
            zzb zzbVar = (zzb) this.zzclw.remove(str);
            if (zzbVar != null) {
                zzbVar.zzH(intent);
            } else {
                String strValueOf = String.valueOf(str);
                Log.w("InstanceID/Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            }
        }
    }

    private static boolean zzb(PackageManager packageManager) {
        Iterator<ResolveInfo> it = packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0).iterator();
        while (it.hasNext()) {
            if (zza(packageManager, it.next().activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzbhR = true;
                return true;
            }
        }
        return false;
    }

    private static boolean zzb(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzbhQ = applicationInfo.packageName;
            zzbhT = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static String zzbA(Context context) {
        if (zzbhQ != null) {
            return zzbhQ;
        }
        zzbhS = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        if (zzt.zzzq()) {
            if (zzb(packageManager) || zza(packageManager)) {
                return zzbhQ;
            }
        } else if (zza(packageManager) || zzb(packageManager)) {
            return zzbhQ;
        }
        Log.w("InstanceID/Rpc", "Failed to resolve IID implementation package, falling back");
        if (zzb(packageManager, "com.google.android.gms")) {
            zzbhR = zzt.zzzq();
            return zzbhQ;
        }
        if (Build.VERSION.SDK_INT >= 21 || !zzb(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID/Rpc", "Google Play services is missing, unable to get tokens");
            return null;
        }
        zzbhR = false;
        return zzbhQ;
    }

    private void zzeF(String str) {
        if ("com.google.android.gsf".equals(zzbhQ)) {
            this.zzbib++;
            if (this.zzbib >= 3) {
                if (this.zzbib == 3) {
                    this.zzbic = new Random().nextInt(1000) + 1000;
                }
                this.zzbic *= 2;
                this.zzbid = SystemClock.elapsedRealtime() + ((long) this.zzbic);
                Log.w("InstanceID/Rpc", new StringBuilder(String.valueOf(str).length() + 31).append("Backoff due to ").append(str).append(" for ").append(this.zzbic).toString());
            }
        }
    }

    void zzHl() {
        if (this.zzbgK != null) {
            return;
        }
        zzbA(this.zzqn);
        this.zzbgK = new Messenger(new 1(Looper.getMainLooper()));
    }

    void zzHm() {
        synchronized (this) {
            if (zzbhV == null) {
                zzbhV = new 2();
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Registered GSF callback receiver");
                }
                IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                intentFilter.addCategory(this.zzqn.getPackageName());
                this.zzqn.registerReceiver(zzbhV, intentFilter, "com.google.android.c2dm.permission.SEND", null);
            }
        }
    }

    Intent zza(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent intentZzb = zzb(bundle, keyPair);
        if (intentZzb == null || !intentZzb.hasExtra("google.messenger")) {
            return intentZzb;
        }
        Intent intentZzb2 = zzb(bundle, keyPair);
        if (intentZzb2 == null || !intentZzb2.hasExtra("google.messenger")) {
            return intentZzb2;
        }
        return null;
    }

    public void zza(Bundle bundle, KeyPair keyPair, String str) throws IOException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzbid != 0 && jElapsedRealtime <= this.zzbid) {
            Log.w("InstanceID/Rpc", new StringBuilder(78).append("Backoff mode, next request attempt: ").append(this.zzbid - jElapsedRealtime).append(" interval: ").append(this.zzbic).toString());
            throw new IOException("RETRY_LATER");
        }
        zzHl();
        if (zzbhQ == null) {
            throw new IOException("MISSING_INSTANCEID_SERVICE");
        }
        this.zzbhZ = SystemClock.elapsedRealtime();
        Intent intent = new Intent(zzbhR ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzbhQ);
        bundle.putString("gmsv", Integer.toString(FirebaseInstanceId.zzR(this.zzqn, zzbA(this.zzqn))));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", Integer.toString(FirebaseInstanceId.zzcr(this.zzqn)));
        bundle.putString("app_ver_name", FirebaseInstanceId.zzbx(this.zzqn));
        bundle.putString("cliv", "fiid-10240000");
        bundle.putString("appid", FirebaseInstanceId.zza(keyPair));
        String strZzv = FirebaseInstanceId.zzv(keyPair.getPublic().getEncoded());
        bundle.putString("pub2", strZzv);
        bundle.putString("sig", zza(keyPair, this.zzqn.getPackageName(), strZzv));
        intent.putExtras(bundle);
        zzp(intent);
        zzb(intent, str);
    }

    protected void zzb(Intent intent, String str) {
        this.zzbhZ = SystemClock.elapsedRealtime();
        intent.putExtra("kid", new StringBuilder(String.valueOf(str).length() + 5).append("|ID|").append(str).append("|").toString());
        intent.putExtra("X-kid", new StringBuilder(String.valueOf(str).length() + 5).append("|ID|").append(str).append("|").toString());
        boolean zEquals = "com.google.android.gsf".equals(zzbhQ);
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            Log.d("InstanceID/Rpc", new StringBuilder(String.valueOf(strValueOf).length() + 8).append("Sending ").append(strValueOf).toString());
        }
        if (zEquals) {
            zzHm();
            this.zzqn.startService(intent);
            return;
        }
        intent.putExtra("google.messenger", this.zzbgK);
        if (this.zzbhX != null || this.zzbhY != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                if (this.zzbhX != null) {
                    this.zzbhX.send(messageObtain);
                } else {
                    this.zzbhY.send(messageObtain);
                }
                return;
            } catch (RemoteException e) {
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                }
            }
        }
        if (zzbhR) {
            this.zzqn.sendBroadcast(intent);
        } else {
            this.zzqn.startService(intent);
        }
    }

    void zze(Message message) {
        if (message == null) {
            return;
        }
        if (!(message.obj instanceof Intent)) {
            Log.w("InstanceID/Rpc", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof MessengerCompat) {
                this.zzbhY = (MessengerCompat) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.zzbhX = (Messenger) parcelableExtra;
            }
        }
        zzs((Intent) message.obj);
    }

    synchronized void zzp(Intent intent) {
        if (this.zzbgG == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzbgG = PendingIntent.getBroadcast(this.zzqn, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzbgG);
    }

    String zzq(Intent intent) throws IOException {
        if (intent == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra != null) {
            return stringExtra;
        }
        String stringExtra2 = intent.getStringExtra("error");
        if (stringExtra2 != null) {
            throw new IOException(stringExtra2);
        }
        String strValueOf = String.valueOf(intent.getExtras());
        Log.w("InstanceID/Rpc", new StringBuilder(String.valueOf(strValueOf).length() + 29).append("Unexpected response from GCM ").append(strValueOf).toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    void zzr(Intent intent) {
        String str;
        String strSubstring;
        String stringExtra = intent.getStringExtra("error");
        if (stringExtra == null) {
            String strValueOf = String.valueOf(intent.getExtras());
            Log.w("InstanceID/Rpc", new StringBuilder(String.valueOf(strValueOf).length() + 49).append("Unexpected response, no error or registration id ").append(strValueOf).toString());
            return;
        }
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            String strValueOf2 = String.valueOf(stringExtra);
            Log.d("InstanceID/Rpc", strValueOf2.length() != 0 ? "Received InstanceID error ".concat(strValueOf2) : new String("Received InstanceID error "));
        }
        if (stringExtra.startsWith("|")) {
            String[] strArrSplit = stringExtra.split("\\|");
            if (!"ID".equals(strArrSplit[1])) {
                String strValueOf3 = String.valueOf(stringExtra);
                Log.w("InstanceID/Rpc", strValueOf3.length() != 0 ? "Unexpected structured response ".concat(strValueOf3) : new String("Unexpected structured response "));
            }
            if (strArrSplit.length > 2) {
                str = strArrSplit[2];
                strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
            } else {
                strSubstring = "UNKNOWN";
                str = null;
            }
            intent.putExtra("error", strSubstring);
        } else {
            str = null;
            strSubstring = stringExtra;
        }
        zzay(str, strSubstring);
        long longExtra = intent.getLongExtra("Retry-After", 0L);
        if (longExtra > 0) {
            this.zzbia = SystemClock.elapsedRealtime();
            this.zzbic = ((int) longExtra) * 1000;
            this.zzbid = SystemClock.elapsedRealtime() + ((long) this.zzbic);
            Log.w("InstanceID/Rpc", new StringBuilder(52).append("Explicit request from server to backoff: ").append(this.zzbic).toString());
            return;
        }
        if ("SERVICE_NOT_AVAILABLE".equals(strSubstring) || "AUTHENTICATION_FAILED".equals(strSubstring)) {
            zzeF(strSubstring);
        }
    }

    void zzs(Intent intent) {
        String str;
        if (intent == null) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                Log.d("InstanceID/Rpc", "Unexpected response: null");
                return;
            }
            return;
        }
        if (!"com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String strValueOf = String.valueOf(intent.getAction());
                Log.d("InstanceID/Rpc", strValueOf.length() != 0 ? "Unexpected response ".concat(strValueOf) : new String("Unexpected response "));
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra == null) {
            zzr(intent);
            return;
        }
        this.zzbhZ = SystemClock.elapsedRealtime();
        this.zzbid = 0L;
        this.zzbib = 0;
        this.zzbic = 0;
        if (stringExtra.startsWith("|")) {
            String[] strArrSplit = stringExtra.split("\\|");
            if (!"ID".equals(strArrSplit[1])) {
                String strValueOf2 = String.valueOf(stringExtra);
                Log.w("InstanceID/Rpc", strValueOf2.length() != 0 ? "Unexpected structured response ".concat(strValueOf2) : new String("Unexpected structured response "));
            }
            String str2 = strArrSplit[2];
            if (strArrSplit.length > 4) {
                if ("SYNC".equals(strArrSplit[3])) {
                    FirebaseInstanceId.zzby(this.zzqn);
                } else if ("RST".equals(strArrSplit[3])) {
                    FirebaseInstanceId.zza(this.zzqn, zzd.zzb(this.zzqn, null).zzabQ());
                    intent.removeExtra("registration_id");
                    zzb(str2, intent);
                    return;
                }
            }
            String strSubstring = strArrSplit[strArrSplit.length - 1];
            if (strSubstring.startsWith(":")) {
                strSubstring = strSubstring.substring(1);
            }
            intent.putExtra("registration_id", strSubstring);
            str = str2;
        } else {
            str = null;
        }
        if (str != null) {
            zzb(str, intent);
        } else if (Log.isLoggable("InstanceID/Rpc", 3)) {
            Log.d("InstanceID/Rpc", "Ignoring response without a request ID");
        }
    }
}
