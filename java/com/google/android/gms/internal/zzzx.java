package com.google.android.gms.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import android.support.annotation.NonNull;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaax;
import com.google.android.gms.internal.zzabh;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class zzzx {
    public final int zzakD;

    private static abstract class zza extends zzzx {
        protected final TaskCompletionSource zzazE;

        public zza(int i, TaskCompletionSource taskCompletionSource) {
            super(i);
            this.zzazE = taskCompletionSource;
        }

        @Override
        public void zza(@NonNull zzaal zzaalVar, boolean z) {
        }

        @Override
        public final void zza(zzaax.zza zzaVar) throws DeadObjectException {
            try {
                zzb(zzaVar);
            } catch (DeadObjectException e) {
                zzz(zzzx.zzb(e));
                throw e;
            } catch (RemoteException e2) {
                zzz(zzzx.zzb(e2));
            }
        }

        protected abstract void zzb(zzaax.zza zzaVar) throws RemoteException;

        @Override
        public void zzz(@NonNull Status status) {
            this.zzazE.trySetException(new com.google.android.gms.common.api.zza(status));
        }
    }

    public static class zzb<A extends zzaad.zza<? extends Result, Api.zzb>> extends zzzx {
        protected final zzaad.zza zzazF;

        public zzb(int i, zzaad.zza zzaVar) {
            super(i);
            this.zzazF = zzaVar;
        }

        @Override
        public void zza(@NonNull zzaal zzaalVar, boolean z) {
            zzaalVar.zza(this.zzazF, z);
        }

        @Override
        public void zza(zzaax.zza zzaVar) throws DeadObjectException {
            this.zzazF.zzb(zzaVar.zzvU());
        }

        @Override
        public void zzz(@NonNull Status status) {
            this.zzazF.zzB(status);
        }
    }

    public static final class zzc extends zza {
        public final zzabm zzazG;
        public final zzabz zzazH;

        public zzc(zzabn zzabnVar, TaskCompletionSource taskCompletionSource) {
            super(3, taskCompletionSource);
            this.zzazG = zzabnVar.zzazG;
            this.zzazH = zzabnVar.zzazH;
        }

        @Override
        public void zza(@NonNull zzaal zzaalVar, boolean z) {
            super.zza(zzaalVar, z);
        }

        @Override
        public void zzb(zzaax.zza zzaVar) throws RemoteException {
            if (this.zzazG.zzwW() != null) {
                zzaVar.zzwI().put(this.zzazG.zzwW(), new zzabn(this.zzazG, this.zzazH));
            }
        }

        @Override
        public void zzz(@NonNull Status status) {
            super.zzz(status);
        }
    }

    public static final class zzd<TResult> extends zzzx {
        private final TaskCompletionSource zzazE;
        private final zzabv zzazI;
        private final zzabs zzazJ;

        public zzd(int i, zzabv zzabvVar, TaskCompletionSource taskCompletionSource, zzabs zzabsVar) {
            super(i);
            this.zzazE = taskCompletionSource;
            this.zzazI = zzabvVar;
            this.zzazJ = zzabsVar;
        }

        @Override
        public void zza(@NonNull zzaal zzaalVar, boolean z) {
            zzaalVar.zza(this.zzazE, z);
        }

        @Override
        public void zza(zzaax.zza zzaVar) throws DeadObjectException {
            try {
                this.zzazI.zza(zzaVar.zzvU(), this.zzazE);
            } catch (DeadObjectException e) {
                throw e;
            } catch (RemoteException e2) {
                zzz(zzzx.zzb(e2));
            }
        }

        @Override
        public void zzz(@NonNull Status status) {
            this.zzazE.trySetException(this.zzazJ.zzA(status));
        }
    }

    public static final class zze extends zza {
        public final zzabh.zzb zzazK;

        public zze(zzabh.zzb zzbVar, TaskCompletionSource taskCompletionSource) {
            super(4, taskCompletionSource);
            this.zzazK = zzbVar;
        }

        @Override
        public void zza(@NonNull zzaal zzaalVar, boolean z) {
            super.zza(zzaalVar, z);
        }

        @Override
        public void zzb(zzaax.zza zzaVar) throws RemoteException {
            zzabn zzabnVar = (zzabn) zzaVar.zzwI().remove(this.zzazK);
            if (zzabnVar != null) {
                zzabnVar.zzazG.zzwX();
            } else {
                Log.wtf("UnregisterListenerTask", "Received call to unregister a listener without a matching registration call.", new Exception());
                this.zzazE.trySetException(new com.google.android.gms.common.api.zza(Status.zzazz));
            }
        }

        @Override
        public void zzz(@NonNull Status status) {
            super.zzz(status);
        }
    }

    public zzzx(int i) {
        this.zzakD = i;
    }

    private static Status zza(RemoteException remoteException) {
        StringBuilder sb = new StringBuilder();
        if (com.google.android.gms.common.util.zzt.zzzh() && (remoteException instanceof TransactionTooLargeException)) {
            sb.append("TransactionTooLargeException: ");
        }
        sb.append(remoteException.getLocalizedMessage());
        return new Status(8, sb.toString());
    }

    static Status zzb(RemoteException remoteException) {
        return zza(remoteException);
    }

    public abstract void zza(@NonNull zzaal zzaalVar, boolean z);

    public abstract void zza(zzaax.zza zzaVar) throws DeadObjectException;

    public abstract void zzz(@NonNull Status status);
}
