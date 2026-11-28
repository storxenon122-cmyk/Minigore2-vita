package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.BinderThread;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.internal.zzu;
import com.google.android.gms.common.internal.zzv;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class zzf<T extends IInterface> {
    public static final String[] zzaFs = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;
    private final com.google.android.gms.common.zze zzaAQ;
    private int zzaFa;
    private long zzaFb;
    private long zzaFc;
    private int zzaFd;
    private long zzaFe;
    private final zzn zzaFf;
    private final Object zzaFg;
    private zzv zzaFh;
    protected zzf zzaFi;
    private IInterface zzaFj;
    private final ArrayList zzaFk;
    private zzh zzaFl;
    private int zzaFm;
    private final zzb zzaFn;
    private final zzc zzaFo;
    private final int zzaFp;
    private final String zzaFq;
    protected AtomicInteger zzaFr;
    private final Object zzrJ;
    private final Looper zzrs;

    private abstract class zza extends zze<Boolean> {
        public final int statusCode;
        public final Bundle zzaFt;

        @BinderThread
        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.zzaFt = bundle;
        }

        @Override
        public void zzu(Boolean bool) {
            if (bool == null) {
                zzf.zza(zzf.this, 1, (IInterface) null);
                return;
            }
            switch (this.statusCode) {
                case 0:
                    if (zzxG()) {
                        return;
                    }
                    zzf.zza(zzf.this, 1, (IInterface) null);
                    zzm(new ConnectionResult(8, null));
                    return;
                case 10:
                    zzf.zza(zzf.this, 1, (IInterface) null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                default:
                    zzf.zza(zzf.this, 1, (IInterface) null);
                    zzm(new ConnectionResult(this.statusCode, this.zzaFt != null ? (PendingIntent) this.zzaFt.getParcelable("pendingIntent") : null));
                    return;
            }
        }

        protected abstract void zzm(ConnectionResult connectionResult);

        protected abstract boolean zzxG();
    }

    public interface zzb {
        void onConnected(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface zzc {
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    final class zzd extends Handler {
        public zzd(Looper looper) {
            super(looper);
        }

        private void zza(Message message) {
            ((zze) message.obj).unregister();
        }

        private boolean zzb(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 5;
        }

        @Override
        public void handleMessage(Message message) {
            if (zzf.this.zzaFr.get() != message.arg1) {
                if (zzb(message)) {
                    zza(message);
                    return;
                }
                return;
            }
            if ((message.what == 1 || message.what == 5) && !zzf.this.isConnecting()) {
                zza(message);
                return;
            }
            if (message.what == 3) {
                ConnectionResult connectionResult = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                zzf.this.zzaFi.zzg(connectionResult);
                zzf.this.onConnectionFailed(connectionResult);
                return;
            }
            if (message.what == 4) {
                zzf.zza(zzf.this, 4, (IInterface) null);
                if (zzf.zzb(zzf.this) != null) {
                    zzf.zzb(zzf.this).onConnectionSuspended(message.arg2);
                }
                zzf.this.onConnectionSuspended(message.arg2);
                zzf.zza(zzf.this, 4, 1, (IInterface) null);
                return;
            }
            if (message.what == 2 && !zzf.this.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((zze) message.obj).zzxH();
            } else {
                Log.wtf("GmsClient", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
            }
        }
    }

    protected abstract class zze<TListener> {
        private Object mListener;
        private boolean zzaFv = false;

        public zze(Object obj) {
            this.mListener = obj;
        }

        public void unregister() {
            zzxI();
            synchronized (zzf.zzc(zzf.this)) {
                zzf.zzc(zzf.this).remove(this);
            }
        }

        protected abstract void zzu(Object obj);

        public void zzxH() {
            Object obj;
            synchronized (this) {
                obj = this.mListener;
                if (this.zzaFv) {
                    String strValueOf = String.valueOf(this);
                    Log.w("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Callback proxy ").append(strValueOf).append(" being reused. This is not safe.").toString());
                }
            }
            if (obj != null) {
                try {
                    zzu(obj);
                } catch (RuntimeException e) {
                    throw e;
                }
            }
            synchronized (this) {
                this.zzaFv = true;
            }
            unregister();
        }

        public void zzxI() {
            synchronized (this) {
                this.mListener = null;
            }
        }
    }

    public interface zzf {
        void zzg(@NonNull ConnectionResult connectionResult);
    }

    public static final class zzg extends zzu.zza {
        private zzf zzaFw;
        private final int zzaFx;

        public zzg(@NonNull zzf zzfVar, int i) {
            this.zzaFw = zzfVar;
            this.zzaFx = i;
        }

        private void zzxJ() {
            this.zzaFw = null;
        }

        @Override
        @BinderThread
        public void zza(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            zzac.zzb(this.zzaFw, "onPostInitComplete can be called only once per call to getRemoteService");
            this.zzaFw.zza(i, iBinder, bundle, this.zzaFx);
            zzxJ();
        }

        @Override
        @BinderThread
        public void zzb(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }
    }

    public final class zzh implements ServiceConnection {
        private final int zzaFx;

        public zzh(int i) {
            this.zzaFx = i;
        }

        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder == null) {
                zzf.this.zza(8, (Bundle) null, this.zzaFx);
                return;
            }
            synchronized (zzf.zza(zzf.this)) {
                zzf.zza(zzf.this, zzv.zza.zzbu(iBinder));
            }
            zzf.this.zza(0, (Bundle) null, this.zzaFx);
        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zzf.zza(zzf.this)) {
                zzf.zza(zzf.this, (zzv) null);
            }
            zzf.this.mHandler.sendMessage(zzf.this.mHandler.obtainMessage(4, this.zzaFx, 1));
        }
    }

    protected class zzi implements zzf {
        public zzi() {
        }

        @Override
        public void zzg(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                zzf.this.zza((zzr) null, zzf.this.zzxF());
            } else if (zzf.zzd(zzf.this) != null) {
                zzf.zzd(zzf.this).onConnectionFailed(connectionResult);
            }
        }
    }

    protected final class zzj extends zza {
        public final IBinder zzaFy;

        @BinderThread
        public zzj(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.zzaFy = iBinder;
        }

        @Override
        protected void zzm(ConnectionResult connectionResult) {
            if (zzf.zzd(zzf.this) != null) {
                zzf.zzd(zzf.this).onConnectionFailed(connectionResult);
            }
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override
        protected boolean zzxG() {
            try {
                String interfaceDescriptor = this.zzaFy.getInterfaceDescriptor();
                if (!zzf.this.zzeA().equals(interfaceDescriptor)) {
                    String strValueOf = String.valueOf(zzf.this.zzeA());
                    Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 34 + String.valueOf(interfaceDescriptor).length()).append("service descriptor mismatch: ").append(strValueOf).append(" vs. ").append(interfaceDescriptor).toString());
                    return false;
                }
                IInterface iInterfaceZzh = zzf.this.zzh(this.zzaFy);
                if (iInterfaceZzh == null || !zzf.zza(zzf.this, 2, 3, iInterfaceZzh)) {
                    return false;
                }
                Bundle bundleZzuC = zzf.this.zzuC();
                if (zzf.zzb(zzf.this) != null) {
                    zzf.zzb(zzf.this).onConnected(bundleZzuC);
                }
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    protected final class zzk extends zza {
        @BinderThread
        public zzk(int i, Bundle bundle) {
            super(i, bundle);
        }

        @Override
        protected void zzm(ConnectionResult connectionResult) {
            zzf.this.zzaFi.zzg(connectionResult);
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override
        protected boolean zzxG() {
            zzf.this.zzaFi.zzg(ConnectionResult.zzayj);
            return true;
        }
    }

    protected zzf(Context context, Looper looper, int i, zzb zzbVar, zzc zzcVar, String str) {
        this(context, looper, zzn.zzaU(context), com.google.android.gms.common.zze.zzuY(), i, (zzb) zzac.zzw(zzbVar), (zzc) zzac.zzw(zzcVar), str);
    }

    protected zzf(Context context, Looper looper, zzn zznVar, com.google.android.gms.common.zze zzeVar, int i, zzb zzbVar, zzc zzcVar, String str) {
        this.zzrJ = new Object();
        this.zzaFg = new Object();
        this.zzaFk = new ArrayList();
        this.zzaFm = 1;
        this.zzaFr = new AtomicInteger(0);
        this.mContext = (Context) zzac.zzb(context, "Context must not be null");
        this.zzrs = (Looper) zzac.zzb(looper, "Looper must not be null");
        this.zzaFf = (zzn) zzac.zzb(zznVar, "Supervisor must not be null");
        this.zzaAQ = (com.google.android.gms.common.zze) zzac.zzb(zzeVar, "API availability must not be null");
        this.mHandler = new zzd(looper);
        this.zzaFp = i;
        this.zzaFn = zzbVar;
        this.zzaFo = zzcVar;
        this.zzaFq = str;
    }

    static zzv zza(zzf zzfVar, zzv zzvVar) {
        zzfVar.zzaFh = zzvVar;
        return zzvVar;
    }

    static Object zza(zzf zzfVar) {
        return zzfVar.zzaFg;
    }

    private void zza(int i, IInterface iInterface) {
        zzac.zzax((i == 3) == (iInterface != null));
        synchronized (this.zzrJ) {
            this.zzaFm = i;
            this.zzaFj = iInterface;
            switch (i) {
                case 1:
                    zzxy();
                    break;
                case 2:
                    zzxx();
                    break;
                case 3:
                    zza(iInterface);
                    break;
            }
        }
    }

    static void zza(zzf zzfVar, int i, IInterface iInterface) {
        zzfVar.zza(i, iInterface);
    }

    private boolean zza(int i, int i2, IInterface iInterface) {
        boolean z;
        synchronized (this.zzrJ) {
            if (this.zzaFm != i) {
                z = false;
            } else {
                zza(i2, iInterface);
                z = true;
            }
        }
        return z;
    }

    static boolean zza(zzf zzfVar, int i, int i2, IInterface iInterface) {
        return zzfVar.zza(i, i2, iInterface);
    }

    static zzb zzb(zzf zzfVar) {
        return zzfVar.zzaFn;
    }

    static ArrayList zzc(zzf zzfVar) {
        return zzfVar.zzaFk;
    }

    static zzc zzd(zzf zzfVar) {
        return zzfVar.zzaFo;
    }

    private void zzxx() {
        if (this.zzaFl != null) {
            String strValueOf = String.valueOf(zzez());
            String strValueOf2 = String.valueOf(zzxv());
            Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(strValueOf2).length()).append("Calling connect() while still connected, missing disconnect() for ").append(strValueOf).append(" on ").append(strValueOf2).toString());
            this.zzaFf.zzb(zzez(), zzxv(), this.zzaFl, zzxw());
            this.zzaFr.incrementAndGet();
        }
        this.zzaFl = new zzh(this.zzaFr.get());
        if (this.zzaFf.zza(zzez(), zzxv(), this.zzaFl, zzxw())) {
            return;
        }
        String strValueOf3 = String.valueOf(zzez());
        String strValueOf4 = String.valueOf(zzxv());
        Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf3).length() + 34 + String.valueOf(strValueOf4).length()).append("unable to connect to service: ").append(strValueOf3).append(" on ").append(strValueOf4).toString());
        zza(16, (Bundle) null, this.zzaFr.get());
    }

    private void zzxy() {
        if (this.zzaFl != null) {
            this.zzaFf.zzb(zzez(), zzxv(), this.zzaFl, zzxw());
            this.zzaFl = null;
        }
    }

    public void disconnect() {
        this.zzaFr.incrementAndGet();
        synchronized (this.zzaFk) {
            int size = this.zzaFk.size();
            for (int i = 0; i < size; i++) {
                ((zze) this.zzaFk.get(i)).zzxI();
            }
            this.zzaFk.clear();
        }
        synchronized (this.zzaFg) {
            this.zzaFh = null;
        }
        zza(1, (IInterface) null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        IInterface iInterface;
        zzv zzvVar;
        synchronized (this.zzrJ) {
            i = this.zzaFm;
            iInterface = this.zzaFj;
        }
        synchronized (this.zzaFg) {
            zzvVar = this.zzaFh;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                printWriter.print("DISCONNECTED");
                break;
            case 2:
                printWriter.print("CONNECTING");
                break;
            case 3:
                printWriter.print("CONNECTED");
                break;
            case 4:
                printWriter.print("DISCONNECTING");
                break;
            default:
                printWriter.print("UNKNOWN");
                break;
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) zzeA()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (zzvVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(zzvVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzaFc > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.zzaFc;
            String strValueOf = String.valueOf(simpleDateFormat.format(new Date(this.zzaFc)));
            printWriterAppend.println(new StringBuilder(String.valueOf(strValueOf).length() + 21).append(j).append(" ").append(strValueOf).toString());
        }
        if (this.zzaFb > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            switch (this.zzaFa) {
                case 1:
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                    break;
                case 2:
                    printWriter.append("CAUSE_NETWORK_LOST");
                    break;
                default:
                    printWriter.append((CharSequence) String.valueOf(this.zzaFa));
                    break;
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.zzaFb;
            String strValueOf2 = String.valueOf(simpleDateFormat.format(new Date(this.zzaFb)));
            printWriterAppend2.println(new StringBuilder(String.valueOf(strValueOf2).length() + 21).append(j2).append(" ").append(strValueOf2).toString());
        }
        if (this.zzaFe > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.zzaFd));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.zzaFe;
            String strValueOf3 = String.valueOf(simpleDateFormat.format(new Date(this.zzaFe)));
            printWriterAppend3.println(new StringBuilder(String.valueOf(strValueOf3).length() + 21).append(j3).append(" ").append(strValueOf3).toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzrs;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzaFm == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzaFm == 2;
        }
        return z;
    }

    @CallSuper
    protected void onConnectionFailed(ConnectionResult connectionResult) {
        this.zzaFd = connectionResult.getErrorCode();
        this.zzaFe = System.currentTimeMillis();
    }

    @CallSuper
    protected void onConnectionSuspended(int i) {
        this.zzaFa = i;
        this.zzaFb = System.currentTimeMillis();
    }

    protected void zza(int i, @Nullable Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i2, -1, new zzk(i, bundle)));
    }

    protected void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, i2, -1, new zzj(i, iBinder, bundle)));
    }

    @CallSuper
    protected void zza(@NonNull IInterface iInterface) {
        this.zzaFc = System.currentTimeMillis();
    }

    public void zza(@NonNull zzf zzfVar) {
        this.zzaFi = (zzf) zzac.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        zza(2, (IInterface) null);
    }

    public void zza(@NonNull zzf zzfVar, int i, @Nullable PendingIntent pendingIntent) {
        this.zzaFi = (zzf) zzac.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.zzaFr.get(), i, pendingIntent));
    }

    @WorkerThread
    public void zza(zzr zzrVar, Set set) {
        com.google.android.gms.common.internal.zzj zzjVarZzp = new com.google.android.gms.common.internal.zzj(this.zzaFp).zzdm(this.mContext.getPackageName()).zzp(zzqL());
        if (set != null) {
            zzjVarZzp.zzf(set);
        }
        if (zzrd()) {
            zzjVarZzp.zzf(zzxB()).zzb(zzrVar);
        } else if (zzxE()) {
            zzjVarZzp.zzf(getAccount());
        }
        zzjVarZzp.zza(zzxA());
        try {
            synchronized (this.zzaFg) {
                try {
                    if (this.zzaFh != null) {
                        this.zzaFh.zza(new zzg(this, this.zzaFr.get()), zzjVarZzp);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zzcS(1);
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zza(8, (IBinder) null, (Bundle) null, this.zzaFr.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zza(8, (IBinder) null, (Bundle) null, this.zzaFr.get());
        }
    }

    public void zzcS(int i) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, this.zzaFr.get(), i));
    }

    @NonNull
    protected abstract String zzeA();

    @NonNull
    protected abstract String zzez();

    @Nullable
    protected abstract IInterface zzh(IBinder iBinder);

    protected Bundle zzqL() {
        return new Bundle();
    }

    public boolean zzrd() {
        return false;
    }

    public boolean zzrr() {
        return false;
    }

    public Intent zzrs() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public Bundle zzuC() {
        return null;
    }

    public boolean zzvh() {
        return true;
    }

    @Nullable
    public IBinder zzvi() {
        IBinder iBinderAsBinder;
        synchronized (this.zzaFg) {
            iBinderAsBinder = this.zzaFh == null ? null : this.zzaFh.asBinder();
        }
        return iBinderAsBinder;
    }

    public com.google.android.gms.common.zzc[] zzxA() {
        return new com.google.android.gms.common.zzc[0];
    }

    public final Account zzxB() {
        return getAccount() != null ? getAccount() : new Account("<<default account>>", "com.google");
    }

    protected final void zzxC() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final IInterface zzxD() throws DeadObjectException {
        IInterface iInterface;
        synchronized (this.zzrJ) {
            if (this.zzaFm == 4) {
                throw new DeadObjectException();
            }
            zzxC();
            zzac.zza(this.zzaFj != null, "Client is connected but service is null");
            iInterface = this.zzaFj;
        }
        return iInterface;
    }

    public boolean zzxE() {
        return false;
    }

    protected Set zzxF() {
        return Collections.EMPTY_SET;
    }

    protected String zzxv() {
        return "com.google.android.gms";
    }

    @Nullable
    protected final String zzxw() {
        return this.zzaFq == null ? this.mContext.getClass().getName() : this.zzaFq;
    }

    public void zzxz() {
        int iIsGooglePlayServicesAvailable = this.zzaAQ.isGooglePlayServicesAvailable(this.mContext);
        if (iIsGooglePlayServicesAvailable == 0) {
            zza(new zzi());
        } else {
            zza(1, (IInterface) null);
            zza(new zzi(), iIsGooglePlayServicesAvailable, (PendingIntent) null);
        }
    }
}
