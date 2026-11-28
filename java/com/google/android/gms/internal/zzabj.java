package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

public class zzabj extends zzaae {
    private TaskCompletionSource zzazE;

    private zzabj(zzabf zzabfVar) {
        super(zzabfVar);
        this.zzazE = new TaskCompletionSource();
        this.zzaCR.zza("GmsAvailabilityHelper", this);
    }

    public static zzabj zzu(Activity activity) {
        zzabf zzabfVarZzs = zzs(activity);
        zzabj zzabjVar = (zzabj) zzabfVarZzs.zza("GmsAvailabilityHelper", zzabj.class);
        if (zzabjVar == null) {
            return new zzabj(zzabfVarZzs);
        }
        if (!zzabjVar.zzazE.getTask().isComplete()) {
            return zzabjVar;
        }
        zzabjVar.zzazE = new TaskCompletionSource();
        return zzabjVar;
    }

    public Task getTask() {
        return this.zzazE.getTask();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        this.zzazE.setException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override
    protected void zza(ConnectionResult connectionResult, int i) {
        this.zzazE.setException(com.google.android.gms.common.internal.zzb.zzl(connectionResult));
    }

    public void zzk(ConnectionResult connectionResult) {
        zzb(connectionResult, 0);
    }

    @Override
    protected void zzvx() {
        int iIsGooglePlayServicesAvailable = this.zzazn.isGooglePlayServicesAvailable(this.zzaCR.zzwV());
        if (iIsGooglePlayServicesAvailable == 0) {
            this.zzazE.setResult(null);
        } else {
            zzk(new ConnectionResult(iIsGooglePlayServicesAvailable, null));
        }
    }
}
