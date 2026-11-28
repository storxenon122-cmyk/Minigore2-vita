package com.google.android.gms.internal;

import com.google.android.gms.internal.zzqp;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@zzme
public class zzqq<T> implements zzqp<T> {
    protected Object zzZp;
    private final Object zzrJ = new Object();
    protected int zzJO = 0;
    protected final BlockingQueue zzZo = new LinkedBlockingQueue();

    class zza {
        public final zzqp.zzc zzZq;
        public final zzqp.zza zzZr;

        public zza(zzqq zzqqVar, zzqp.zzc zzcVar, zzqp.zza zzaVar) {
            this.zzZq = zzcVar;
            this.zzZr = zzaVar;
        }
    }

    public int getStatus() {
        return this.zzJO;
    }

    public void reject() {
        synchronized (this.zzrJ) {
            if (this.zzJO != 0) {
                throw new UnsupportedOperationException();
            }
            this.zzJO = -1;
            Iterator it = this.zzZo.iterator();
            while (it.hasNext()) {
                ((zza) it.next()).zzZr.run();
            }
            this.zzZo.clear();
        }
    }

    @Override
    public void zza(zzqp.zzc zzcVar, zzqp.zza zzaVar) {
        synchronized (this.zzrJ) {
            if (this.zzJO == 1) {
                zzcVar.zzd(this.zzZp);
            } else if (this.zzJO == -1) {
                zzaVar.run();
            } else if (this.zzJO == 0) {
                this.zzZo.add(new zza(this, zzcVar, zzaVar));
            }
        }
    }

    @Override
    public void zzg(Object obj) {
        synchronized (this.zzrJ) {
            if (this.zzJO != 0) {
                throw new UnsupportedOperationException();
            }
            this.zzZp = obj;
            this.zzJO = 1;
            Iterator it = this.zzZo.iterator();
            while (it.hasNext()) {
                ((zza) it.next()).zzZq.zzd(obj);
            }
            this.zzZo.clear();
        }
    }
}
