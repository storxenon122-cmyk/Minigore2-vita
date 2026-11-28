package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

class zzg<TResult> {
    private Queue zzbNA;
    private boolean zzbNB;
    private final Object zzrJ = new Object();

    zzg() {
    }

    public void zza(@NonNull Task task) {
        zzf zzfVar;
        synchronized (this.zzrJ) {
            if (this.zzbNA == null || this.zzbNB) {
                return;
            }
            this.zzbNB = true;
            while (true) {
                synchronized (this.zzrJ) {
                    zzfVar = (zzf) this.zzbNA.poll();
                    if (zzfVar == null) {
                        this.zzbNB = false;
                        return;
                    }
                }
                zzfVar.onComplete(task);
            }
        }
    }

    public void zza(@NonNull zzf zzfVar) {
        synchronized (this.zzrJ) {
            if (this.zzbNA == null) {
                this.zzbNA = new ArrayDeque();
            }
            this.zzbNA.add(zzfVar);
        }
    }
}
