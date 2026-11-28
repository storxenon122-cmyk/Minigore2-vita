package com.google.android.gms.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.ConditionVariable;
import android.support.annotation.Nullable;
import java.util.concurrent.Callable;

@zzme
public class zzgc {
    private final Object zzrJ = new Object();
    private final ConditionVariable zzBc = new ConditionVariable();
    private volatile boolean zztZ = false;

    @Nullable
    private SharedPreferences zzBd = null;

    class 1<T> implements Callable<T> {
        final zzfz zzBe;

        1(zzfz zzfzVar) {
            this.zzBe = zzfzVar;
        }

        @Override
        public Object call() {
            return this.zzBe.zza(zzgc.zza(zzgc.this));
        }
    }

    static SharedPreferences zza(zzgc zzgcVar) {
        return zzgcVar.zzBd;
    }

    public void initialize(Context context) {
        if (this.zztZ) {
            return;
        }
        synchronized (this.zzrJ) {
            if (this.zztZ) {
                return;
            }
            try {
                Context remoteContext = com.google.android.gms.common.zzg.getRemoteContext(context);
                if (remoteContext == null) {
                    this.zzBc.open();
                    return;
                }
                this.zzBd = com.google.android.gms.ads.internal.zzw.zzcW().zzn(remoteContext);
                this.zztZ = true;
                this.zzBc.open();
            } catch (Throwable th) {
                this.zzBc.open();
                throw th;
            }
        }
    }

    public <T> Object zzd(zzfz zzfzVar) {
        if (!this.zzBc.block(5000L)) {
            throw new IllegalStateException("Flags.initialize() was not called!");
        }
        if (!this.zztZ) {
            synchronized (this.zzrJ) {
                if (!this.zztZ) {
                    return zzfzVar.zzfr();
                }
            }
        }
        return zzqb.zzb(new 1(zzfzVar));
    }
}
