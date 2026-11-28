package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;

public final class zzabh<L> {
    private volatile Object mListener;
    private final zza zzaCX;
    private final zzb zzaCY;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            com.google.android.gms.common.internal.zzac.zzax(message.what == 1);
            zzabh.this.zzb((zzc) message.obj);
        }
    }

    public static final class zzb<L> {
        private final Object mListener;
        private final String zzaDa;

        zzb(Object obj, String str) {
            this.mListener = obj;
            this.zzaDa = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            return this.mListener == zzbVar.mListener && this.zzaDa.equals(zzbVar.zzaDa);
        }

        public int hashCode() {
            return (System.identityHashCode(this.mListener) * 31) + this.zzaDa.hashCode();
        }
    }

    public interface zzc<L> {
        void zzs(Object obj);

        void zzwc();
    }

    zzabh(@NonNull Looper looper, @NonNull Object obj, @NonNull String str) {
        this.zzaCX = new zza(looper);
        this.mListener = com.google.android.gms.common.internal.zzac.zzb(obj, "Listener must not be null");
        this.zzaCY = new zzb(obj, com.google.android.gms.common.internal.zzac.zzdr(str));
    }

    public void clear() {
        this.mListener = null;
    }

    public void zza(zzc zzcVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzcVar, "Notifier must not be null");
        this.zzaCX.sendMessage(this.zzaCX.obtainMessage(1, zzcVar));
    }

    void zzb(zzc zzcVar) {
        Object obj = this.mListener;
        if (obj == null) {
            zzcVar.zzwc();
            return;
        }
        try {
            zzcVar.zzs(obj);
        } catch (RuntimeException e) {
            zzcVar.zzwc();
            throw e;
        }
    }

    public boolean zztK() {
        return this.mListener != null;
    }

    @NonNull
    public zzb zzwW() {
        return this.zzaCY;
    }
}
