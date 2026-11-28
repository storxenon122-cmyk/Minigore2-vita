package com.google.firebase.iid;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Log;
import android.util.Pair;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class zzb extends Service {
    private Binder zzckU;
    private int zzckV;

    @VisibleForTesting
    final ExecutorService zzbtI = Executors.newSingleThreadExecutor();
    private final Object zzrJ = new Object();
    private int zzckW = 0;

    class 1 implements Runnable {
        final Intent val$intent;
        final Intent zzckX;

        1(Intent intent, Intent intent2) {
            this.val$intent = intent;
            this.zzckX = intent2;
        }

        @Override
        public void run() {
            zzb.this.handleIntent(this.val$intent);
            zzb.zza(zzb.this, this.zzckX);
        }
    }

    public static class zza extends Binder {
        private final zzb zzckZ;

        class 1 implements Runnable {
            final Intent val$intent;
            final BroadcastReceiver.PendingResult zzcla;

            1(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
                this.val$intent = intent;
                this.zzcla = pendingResult;
            }

            @Override
            public void run() {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    Log.d("EnhancedIntentService", "bg processing of the intent starting now");
                }
                zza.zza(zza.this).handleIntent(this.val$intent);
                zza.zzb(this.zzcla);
            }
        }

        zza(zzb zzbVar) {
            this.zzckZ = zzbVar;
        }

        static zzb zza(zza zzaVar) {
            return zzaVar.zzckZ;
        }

        private static void zza(@Nullable BroadcastReceiver.PendingResult pendingResult) {
            if (pendingResult != null) {
                pendingResult.finish();
            }
        }

        static void zzb(BroadcastReceiver.PendingResult pendingResult) {
            zza(pendingResult);
        }

        public void zza(Intent intent, @Nullable BroadcastReceiver.PendingResult pendingResult) {
            if (Binder.getCallingUid() != Process.myUid()) {
                throw new SecurityException("Binding only allowed within app");
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "service received new intent via bind strategy");
            }
            if (this.zzckZ.zzE(intent)) {
                zza(pendingResult);
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "intent being queued for bg execution");
            }
            this.zzckZ.zzbtI.execute(new 1(intent, pendingResult));
        }
    }

    public static class zzb implements ServiceConnection {
        private final Intent zzclc;
        private zza zzcle;
        private final Context zzqn;
        private final Queue zzcld = new LinkedList();
        private boolean zzclf = false;

        public zzb(Context context, String str) {
            this.zzqn = context.getApplicationContext();
            this.zzclc = new Intent(str).setPackage(this.zzqn.getPackageName());
        }

        private synchronized void zzwH() {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "flush queue called");
            }
            while (!this.zzcld.isEmpty()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    Log.d("EnhancedIntentService", "found intent to be delivered");
                }
                if (this.zzcle == null || !this.zzcle.isBinderAlive()) {
                    if (Log.isLoggable("EnhancedIntentService", 3)) {
                        Log.d("EnhancedIntentService", new StringBuilder(39).append("binder is dead. start connection? ").append(!this.zzclf).toString());
                    }
                    if (!this.zzclf) {
                        this.zzclf = true;
                        try {
                        } catch (SecurityException e) {
                            Log.e("EnhancedIntentService", "Exception while binding the service", e);
                        }
                        if (!com.google.android.gms.common.stats.zza.zzyJ().zza(this.zzqn, this.zzclc, this, 65)) {
                            Log.e("EnhancedIntentService", "binding to the service failed");
                            while (!this.zzcld.isEmpty()) {
                                ((BroadcastReceiver.PendingResult) ((Pair) this.zzcld.poll()).second).finish();
                            }
                            break;
                        }
                        break;
                    }
                    break;
                }
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    Log.d("EnhancedIntentService", "binder is alive, sending the intent.");
                }
                Pair pair = (Pair) this.zzcld.poll();
                this.zzcle.zza((Intent) pair.first, (BroadcastReceiver.PendingResult) pair.second);
            }
        }

        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                this.zzclf = false;
                this.zzcle = (zza) iBinder;
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    String strValueOf = String.valueOf(componentName);
                    Log.d("EnhancedIntentService", new StringBuilder(String.valueOf(strValueOf).length() + 20).append("onServiceConnected: ").append(strValueOf).toString());
                }
                zzwH();
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                String strValueOf = String.valueOf(componentName);
                Log.d("EnhancedIntentService", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("onServiceDisconnected: ").append(strValueOf).toString());
            }
            zzwH();
        }

        public synchronized void zzb(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "new intent queued in the bind-strategy delivery");
            }
            this.zzcld.add(new Pair(intent, pendingResult));
            zzwH();
        }
    }

    private void zzC(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.completeWakefulIntent(intent);
        }
        synchronized (this.zzrJ) {
            this.zzckW--;
            if (this.zzckW == 0) {
                zzqE(this.zzckV);
            }
        }
    }

    static void zza(zzb zzbVar, Intent intent) {
        zzbVar.zzC(intent);
    }

    public abstract void handleIntent(Intent intent);

    @Override
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.zzckU == null) {
            this.zzckU = new zza(this);
        }
        return this.zzckU;
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.zzrJ) {
            this.zzckV = i2;
            this.zzckW++;
        }
        Intent intentZzD = zzD(intent);
        if (intentZzD == null) {
            zzC(intent);
            return 2;
        }
        if (zzE(intentZzD)) {
            zzC(intent);
            return 2;
        }
        this.zzbtI.execute(new 1(intentZzD, intent));
        return 3;
    }

    protected Intent zzD(Intent intent) {
        return intent;
    }

    public boolean zzE(Intent intent) {
        return false;
    }

    boolean zzqE(int i) {
        return stopSelfResult(i);
    }
}
