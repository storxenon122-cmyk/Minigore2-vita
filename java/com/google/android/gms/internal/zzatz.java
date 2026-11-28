package com.google.android.gms.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.MainThread;
import android.support.annotation.WorkerThread;

class zzatz extends BroadcastReceiver {
    static final String zzagv = zzatz.class.getName();
    private boolean zzagw;
    private boolean zzagx;
    private final zzaue zzbqc;

    class 1 implements Runnable {
        final boolean zzbsV;

        1(boolean z) {
            this.zzbsV = z;
        }

        @Override
        public void run() {
            zzatz.zza(zzatz.this).zzW(this.zzbsV);
        }
    }

    zzatz(zzaue zzaueVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzaueVar);
        this.zzbqc = zzaueVar;
    }

    private Context getContext() {
        return this.zzbqc.getContext();
    }

    private zzatx zzKl() {
        return this.zzbqc.zzKl();
    }

    static zzaue zza(zzatz zzatzVar) {
        return zzatzVar.zzbqc;
    }

    @WorkerThread
    public boolean isRegistered() {
        this.zzbqc.zzmR();
        return this.zzagw;
    }

    @Override
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.zzbqc.zzob();
        String action = intent.getAction();
        zzKl().zzMe().zzj("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            zzKl().zzMa().zzj("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zZzqa = this.zzbqc.zzMy().zzqa();
        if (this.zzagx != zZzqa) {
            this.zzagx = zZzqa;
            this.zzbqc.zzKk().zzm(new 1(zZzqa));
        }
    }

    @WorkerThread
    public void unregister() {
        this.zzbqc.zzob();
        this.zzbqc.zzmR();
        if (isRegistered()) {
            zzKl().zzMe().log("Unregistering connectivity change receiver");
            this.zzagw = false;
            this.zzagx = false;
            try {
                getContext().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                zzKl().zzLY().zzj("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @WorkerThread
    public void zzpX() {
        this.zzbqc.zzob();
        this.zzbqc.zzmR();
        if (this.zzagw) {
            return;
        }
        getContext().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.zzagx = this.zzbqc.zzMy().zzqa();
        zzKl().zzMe().zzj("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.zzagx));
        this.zzagw = true;
    }
}
