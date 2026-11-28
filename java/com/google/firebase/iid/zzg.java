package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.annotation.VisibleForTesting;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import java.util.LinkedList;
import java.util.Queue;

public class zzg {
    private static zzg zzclA;
    private final SimpleArrayMap zzclB = new SimpleArrayMap();
    private Boolean zzclC = null;

    @VisibleForTesting
    final Queue zzclD = new LinkedList();

    @VisibleForTesting
    final Queue zzclE = new LinkedList();

    private zzg() {
    }

    public static PendingIntent zza(Context context, int i, Intent intent, int i2) {
        return zza(context, i, "com.google.firebase.INSTANCE_ID_EVENT", intent, i2);
    }

    private static PendingIntent zza(Context context, int i, String str, Intent intent, int i2) {
        Intent intent2 = new Intent(context, (Class<?>) FirebaseInstanceIdInternalReceiver.class);
        intent2.setAction(str);
        intent2.putExtra("wrapped_intent", intent);
        return PendingIntent.getBroadcast(context, i, intent2, i2);
    }

    public static synchronized zzg zzabU() {
        if (zzclA == null) {
            zzclA = new zzg();
        }
        return zzclA;
    }

    public static PendingIntent zzb(Context context, int i, Intent intent, int i2) {
        return zza(context, i, "com.google.firebase.MESSAGING_EVENT", intent, i2);
    }

    private boolean zzcv(Context context) {
        if (this.zzclC == null) {
            this.zzclC = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        return this.zzclC.booleanValue();
    }

    private void zze(Context context, Intent intent) {
        String strConcat;
        synchronized (this.zzclB) {
            strConcat = (String) this.zzclB.get(intent.getAction());
        }
        if (strConcat == null) {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) {
                Log.e("FirebaseInstanceId", "Failed to resolve target intent service, skipping classname enforcement");
                return;
            }
            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
            if (!context.getPackageName().equals(serviceInfo.packageName) || serviceInfo.name == null) {
                String strValueOf = String.valueOf(serviceInfo.packageName);
                String strValueOf2 = String.valueOf(serviceInfo.name);
                Log.e("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 94 + String.valueOf(strValueOf2).length()).append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ").append(strValueOf).append("/").append(strValueOf2).toString());
                return;
            } else {
                strConcat = serviceInfo.name;
                if (strConcat.startsWith(".")) {
                    String strValueOf3 = String.valueOf(context.getPackageName());
                    String strValueOf4 = String.valueOf(strConcat);
                    strConcat = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                }
                synchronized (this.zzclB) {
                    this.zzclB.put(intent.getAction(), strConcat);
                }
            }
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf5 = String.valueOf(strConcat);
            Log.d("FirebaseInstanceId", strValueOf5.length() != 0 ? "Restricting intent to a specific service: ".concat(strValueOf5) : new String("Restricting intent to a specific service: "));
        }
        intent.setClassName(context.getPackageName(), strConcat);
    }

    private int zzg(Context context, Intent intent) {
        ComponentName componentNameStartService;
        zze(context, intent);
        try {
            if (zzcv(context)) {
                componentNameStartService = WakefulBroadcastReceiver.startWakefulService(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
                Log.d("FirebaseInstanceId", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameStartService != null) {
                return -1;
            }
            Log.e("FirebaseInstanceId", "Error while delivering the message: ServiceIntent not found.");
            return 404;
        } catch (SecurityException e) {
            Log.e("FirebaseInstanceId", "Error while delivering the message to the serviceIntent", e);
            return 401;
        }
    }

    public Intent zzabV() {
        return (Intent) this.zzclD.poll();
    }

    public Intent zzabW() {
        return (Intent) this.zzclE.poll();
    }

    public int zzb(Context context, String str, Intent intent) {
        switch (str) {
            case "com.google.firebase.INSTANCE_ID_EVENT":
                this.zzclD.offer(intent);
                break;
            case "com.google.firebase.MESSAGING_EVENT":
                this.zzclE.offer(intent);
                break;
            default:
                String strValueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", strValueOf.length() != 0 ? "Unknown service action: ".concat(strValueOf) : new String("Unknown service action: "));
                return 500;
        }
        Intent intent2 = new Intent(str);
        intent2.setPackage(context.getPackageName());
        return zzg(context, intent2);
    }

    public void zzf(Context context, Intent intent) {
        zzb(context, "com.google.firebase.INSTANCE_ID_EVENT", intent);
    }
}
