package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;

public class zzaam extends zzaae {
    private final com.google.android.gms.common.util.zza zzaBh;
    private zzaax zzayX;

    private zzaam(zzabf zzabfVar) {
        super(zzabfVar);
        this.zzaBh = new com.google.android.gms.common.util.zza();
        this.zzaCR.zza("ConnectionlessLifecycleHelper", this);
    }

    public static void zza(Activity activity, zzaax zzaaxVar, zzzz zzzzVar) {
        zzabf zzabfVarZzs = zzs(activity);
        zzaam zzaamVar = (zzaam) zzabfVarZzs.zza("ConnectionlessLifecycleHelper", zzaam.class);
        if (zzaamVar == null) {
            zzaamVar = new zzaam(zzabfVarZzs);
        }
        zzaamVar.zzayX = zzaaxVar;
        zzaamVar.zza(zzzzVar);
        zzaaxVar.zza(zzaamVar);
    }

    private void zza(zzzz zzzzVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzzzVar, "ApiKey cannot be null");
        this.zzaBh.add(zzzzVar);
    }

    @Override
    public void onStart() {
        super.onStart();
        if (this.zzaBh.isEmpty()) {
            return;
        }
        this.zzayX.zza(this);
    }

    @Override
    public void onStop() {
        super.onStop();
        this.zzayX.zzb(this);
    }

    @Override
    protected void zza(ConnectionResult connectionResult, int i) {
        this.zzayX.zza(connectionResult, i);
    }

    @Override
    protected void zzvx() {
        this.zzayX.zzvx();
    }

    com.google.android.gms.common.util.zza zzwb() {
        return this.zzaBh;
    }
}
