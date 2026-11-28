package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzme
class zzqn {
    private final Object zzZk = new Object();
    private final List zzZl = new ArrayList();
    private final List zzZm = new ArrayList();
    private boolean zzZn = false;

    private void zze(Runnable runnable) {
        zzpn.zza(runnable);
    }

    private void zzf(Runnable runnable) {
        zzqe.zzYP.post(runnable);
    }

    public void zzc(Runnable runnable) {
        synchronized (this.zzZk) {
            if (this.zzZn) {
                zze(runnable);
            } else {
                this.zzZl.add(runnable);
            }
        }
    }

    public void zzd(Runnable runnable) {
        synchronized (this.zzZk) {
            if (this.zzZn) {
                zzf(runnable);
            } else {
                this.zzZm.add(runnable);
            }
        }
    }

    public void zzlm() {
        synchronized (this.zzZk) {
            if (this.zzZn) {
                return;
            }
            Iterator it = this.zzZl.iterator();
            while (it.hasNext()) {
                zze((Runnable) it.next());
            }
            Iterator it2 = this.zzZm.iterator();
            while (it2.hasNext()) {
                zzf((Runnable) it2.next());
            }
            this.zzZl.clear();
            this.zzZm.clear();
            this.zzZn = true;
        }
    }
}
