package com.google.android.gms.internal;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;

public final class zzaab {
    private int zzazT;
    private final TaskCompletionSource zzazS = new TaskCompletionSource();
    private boolean zzazU = false;
    private final ArrayMap zzayL = new ArrayMap();

    public zzaab(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzayL.put(((com.google.android.gms.common.api.zzc) it.next()).getApiKey(), null);
        }
        this.zzazT = this.zzayL.keySet().size();
    }

    public Task getTask() {
        return this.zzazS.getTask();
    }

    public void zza(zzzz zzzzVar, ConnectionResult connectionResult) {
        this.zzayL.put(zzzzVar, connectionResult);
        this.zzazT--;
        if (!connectionResult.isSuccess()) {
            this.zzazU = true;
        }
        if (this.zzazT == 0) {
            if (!this.zzazU) {
                this.zzazS.setResult(null);
            } else {
                this.zzazS.setException(new com.google.android.gms.common.api.zzb(this.zzayL));
            }
        }
    }

    public void zzvA() {
        this.zzazS.setResult(null);
    }

    public Set zzvz() {
        return this.zzayL.keySet();
    }
}
