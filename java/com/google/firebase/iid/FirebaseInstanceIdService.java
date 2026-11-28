package com.google.firebase.iid;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.annotation.VisibleForTesting;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.firebase.iid.zzh;
import java.io.IOException;

public class FirebaseInstanceIdService extends zzb {
    private static BroadcastReceiver zzcln;

    @VisibleForTesting
    static final Object zzclo = new Object();

    @VisibleForTesting
    static boolean zzclp = false;
    private boolean zzclq = false;

    class 1 extends BroadcastReceiver {
        final int zzclr;

        1(int i) {
            this.zzclr = i;
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            if (FirebaseInstanceIdService.zzcu(context)) {
                if (FirebaseInstanceIdService.zza(FirebaseInstanceIdService.this)) {
                    Log.d("FirebaseInstanceId", "connectivity changed. starting background sync.");
                }
                FirebaseInstanceIdService.this.getApplicationContext().unregisterReceiver(this);
                zzg.zzabU().zzf(context, FirebaseInstanceIdService.zzqH(this.zzclr));
            }
        }
    }

    private String zzG(Intent intent) {
        String stringExtra = intent.getStringExtra("subtype");
        return stringExtra == null ? "" : stringExtra;
    }

    private int zza(Intent intent, boolean z) {
        int intExtra = intent == null ? 10 : intent.getIntExtra("next_retry_delay_in_seconds", 0);
        if (intExtra < 10 && !z) {
            return 30;
        }
        if (intExtra < 10) {
            return 10;
        }
        if (intExtra > 28800) {
            return 28800;
        }
        return intExtra;
    }

    static void zza(Context context, FirebaseInstanceId firebaseInstanceId) {
        synchronized (zzclo) {
            if (zzclp) {
                return;
            }
            zzh.zza zzaVarZzabN = firebaseInstanceId.zzabN();
            if (zzaVarZzabN == null || zzaVarZzabN.zzjB(zzd.zzbhN) || firebaseInstanceId.zzabP().zzabS() != null) {
                zzcs(context);
            }
        }
    }

    private void zza(Intent intent, boolean z, boolean z2) {
        synchronized (zzclo) {
            zzclp = false;
        }
        if (zzf.zzbA(this) == null) {
            return;
        }
        FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance();
        zzh.zza zzaVarZzabN = firebaseInstanceId.zzabN();
        if (zzaVarZzabN == null || zzaVarZzabN.zzjB(zzd.zzbhN)) {
            try {
                String strZzabO = firebaseInstanceId.zzabO();
                if (strZzabO == null) {
                    zzd(intent, "returned token is null");
                    return;
                }
                if (this.zzclq) {
                    Log.d("FirebaseInstanceId", "get master token succeeded");
                }
                zza(this, firebaseInstanceId);
                if (z2 || zzaVarZzabN == null || !(zzaVarZzabN == null || strZzabO.equals(zzaVarZzabN.zzbxT))) {
                    onTokenRefresh();
                    return;
                }
                return;
            } catch (IOException e) {
                zzd(intent, e.getMessage());
                return;
            } catch (SecurityException e2) {
                Log.e("FirebaseInstanceId", "Unable to get master token", e2);
                return;
            }
        }
        zze zzeVarZzabP = firebaseInstanceId.zzabP();
        for (String strZzabS = zzeVarZzabP.zzabS(); strZzabS != null; strZzabS = zzeVarZzabP.zzabS()) {
            String[] strArrSplit = strZzabS.split("!");
            if (strArrSplit.length == 2) {
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                try {
                    switch (str) {
                        case "S":
                            FirebaseInstanceId.getInstance().zzju(str2);
                            if (this.zzclq) {
                                Log.d("FirebaseInstanceId", "subscribe operation succeeded");
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "U":
                            FirebaseInstanceId.getInstance().zzjv(str2);
                            if (this.zzclq) {
                                Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
                                break;
                            } else {
                                break;
                            }
                            break;
                    }
                } catch (IOException e3) {
                    zzd(intent, e3.getMessage());
                    return;
                }
            }
            zzeVarZzabP.zzjx(strZzabS);
        }
        Log.d("FirebaseInstanceId", "topic sync succeeded");
    }

    private void zza(zzf zzfVar, Bundle bundle) {
        String strZzbA = zzf.zzbA(this);
        if (strZzbA == null) {
            Log.w("FirebaseInstanceId", "Unable to respond to ping due to missing target package");
            return;
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        intent.setPackage(strZzbA);
        intent.putExtras(bundle);
        zzfVar.zzp(intent);
        intent.putExtra("google.to", "google.com/iid");
        intent.putExtra("google.message_id", zzf.zzHn());
        sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    static boolean zza(FirebaseInstanceIdService firebaseInstanceIdService) {
        return firebaseInstanceIdService.zzclq;
    }

    static void zzcs(Context context) {
        if (zzf.zzbA(context) == null) {
            return;
        }
        synchronized (zzclo) {
            if (!zzclp) {
                zzg.zzabU().zzf(context, zzqF(0));
                zzclp = true;
            }
        }
    }

    private static boolean zzct(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    static boolean zzcu(Context context) {
        return zzct(context);
    }

    private void zzd(Intent intent, String str) {
        boolean zZzct = zzct(this);
        int iZza = zza(intent, zZzct);
        Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(str).length() + 47).append("background sync failed: ").append(str).append(", retry in ").append(iZza).append("s").toString());
        synchronized (zzclo) {
            zzqG(iZza);
            zzclp = true;
        }
        if (zZzct) {
            return;
        }
        if (this.zzclq) {
            Log.d("FirebaseInstanceId", "device not connected. Connectivity change received registered");
        }
        if (zzcln == null) {
            zzcln = new 1(iZza);
        }
        getApplicationContext().registerReceiver(zzcln, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private zzd zzjw(String str) {
        if (str == null) {
            return zzd.zzb(this, null);
        }
        Bundle bundle = new Bundle();
        bundle.putString("subtype", str);
        return zzd.zzb(this, bundle);
    }

    private static Intent zzqF(int i) {
        Intent intent = new Intent("ACTION_TOKEN_REFRESH_RETRY");
        intent.putExtra("next_retry_delay_in_seconds", i);
        return intent;
    }

    private void zzqG(int i) {
        ((AlarmManager) getSystemService("alarm")).set(3, SystemClock.elapsedRealtime() + ((long) (i * 1000)), zzg.zza(this, 0, zzqF(i * 2), 134217728));
    }

    static Intent zzqH(int i) {
        return zzqF(i);
    }

    @Override
    public void handleIntent(Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "ACTION_TOKEN_REFRESH_RETRY":
                zza(intent, false, false);
                break;
            default:
                zzF(intent);
                break;
        }
    }

    @WorkerThread
    public void onTokenRefresh() {
    }

    @Override
    protected Intent zzD(Intent intent) {
        return zzg.zzabU().zzabV();
    }

    @Override
    public boolean zzE(Intent intent) {
        this.zzclq = Log.isLoggable("FirebaseInstanceId", 3);
        if (intent.getStringExtra("error") == null && intent.getStringExtra("registration_id") == null) {
            return false;
        }
        String strZzG = zzG(intent);
        if (this.zzclq) {
            String strValueOf = String.valueOf(strZzG);
            Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Register result in service ".concat(strValueOf) : new String("Register result in service "));
        }
        zzjw(strZzG).zzabR().zzs(intent);
        return true;
    }

    public void zzF(Intent intent) {
        String strZzG = zzG(intent);
        zzd zzdVarZzjw = zzjw(strZzG);
        String stringExtra = intent.getStringExtra("CMD");
        if (this.zzclq) {
            String strValueOf = String.valueOf(intent.getExtras());
            Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strZzG).length() + 18 + String.valueOf(stringExtra).length() + String.valueOf(strValueOf).length()).append("Service command ").append(strZzG).append(" ").append(stringExtra).append(" ").append(strValueOf).toString());
        }
        if (intent.getStringExtra("unregistered") != null) {
            zzh zzhVarZzabQ = zzdVarZzjw.zzabQ();
            if (strZzG == null) {
                strZzG = "";
            }
            zzhVarZzabQ.zzeK(strZzG);
            zzdVarZzjw.zzabR().zzs(intent);
            return;
        }
        if ("gcm.googleapis.com/refresh".equals(intent.getStringExtra("from"))) {
            zzdVarZzjw.zzabQ().zzeK(strZzG);
            zza(intent, false, true);
            return;
        }
        if ("RST".equals(stringExtra)) {
            zzdVarZzjw.zzHi();
            zza(intent, true, true);
            return;
        }
        if ("RST_FULL".equals(stringExtra)) {
            if (zzdVarZzjw.zzabQ().isEmpty()) {
                return;
            }
            zzdVarZzjw.zzHi();
            zzdVarZzjw.zzabQ().zzHo();
            zza(intent, true, true);
            return;
        }
        if ("SYNC".equals(stringExtra)) {
            zzdVarZzjw.zzabQ().zzeK(strZzG);
            zza(intent, false, true);
        } else if ("PING".equals(stringExtra)) {
            zza(zzdVarZzjw.zzabR(), intent.getExtras());
        }
    }
}
