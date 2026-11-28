package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

class zzdc extends zzdb {
    private static final Object zzbIa = new Object();
    private static zzdc zzbIm;
    private Context zzbIb;
    private zzaw zzbIc;
    private volatile zzau zzbId;
    private zza zzbIj;
    private zzbt zzbIk;
    private int zzbIe = 1800000;
    private boolean zzbIf = true;
    private boolean zzbIg = false;
    private boolean connected = true;
    private boolean zzbIh = true;
    private zzax zzbIi = new 1();
    private boolean zzbIl = false;

    class 1 implements zzax {
        1() {
        }

        @Override
        public void zzaS(boolean z) {
            zzdc.this.zze(z, zzdc.zzd(zzdc.this));
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            zzdc.zze(zzdc.this).dispatch();
        }
    }

    public interface zza {
        void cancel();

        void zzRD();

        void zzy(long j);
    }

    private class zzb implements zza {
        private Handler handler;

        class 1 implements Handler.Callback {
            1() {
            }

            @Override
            public boolean handleMessage(Message message) {
                if (1 == message.what && zzdc.zzRC().equals(message.obj)) {
                    zzdc.this.dispatch();
                    if (!zzdc.zzb(zzdc.this)) {
                        zzb.this.zzy(zzdc.zzc(zzdc.this));
                    }
                }
                return true;
            }
        }

        private zzb() {
            this.handler = new Handler(zzdc.zza(zzdc.this).getMainLooper(), new 1());
        }

        zzb(zzdc zzdcVar, 1 r2) {
            this();
        }

        private Message obtainMessage() {
            return this.handler.obtainMessage(1, zzdc.zzRC());
        }

        @Override
        public void cancel() {
            this.handler.removeMessages(1, zzdc.zzRC());
        }

        @Override
        public void zzRD() {
            this.handler.removeMessages(1, zzdc.zzRC());
            this.handler.sendMessage(obtainMessage());
        }

        @Override
        public void zzy(long j) {
            this.handler.removeMessages(1, zzdc.zzRC());
            this.handler.sendMessageDelayed(obtainMessage(), j);
        }
    }

    private zzdc() {
    }

    private boolean isPowerSaveMode() {
        return this.zzbIl || !this.connected || this.zzbIe <= 0;
    }

    private void zzRA() {
        this.zzbIj = new zzb(this, null);
        if (this.zzbIe > 0) {
            this.zzbIj.zzy(this.zzbIe);
        }
    }

    static Object zzRC() {
        return zzbIa;
    }

    public static zzdc zzRy() {
        if (zzbIm == null) {
            zzbIm = new zzdc();
        }
        return zzbIm;
    }

    private void zzRz() {
        this.zzbIk = new zzbt(this);
        this.zzbIk.zzcb(this.zzbIb);
    }

    static Context zza(zzdc zzdcVar) {
        return zzdcVar.zzbIb;
    }

    static boolean zzb(zzdc zzdcVar) {
        return zzdcVar.isPowerSaveMode();
    }

    static int zzc(zzdc zzdcVar) {
        return zzdcVar.zzbIe;
    }

    static boolean zzd(zzdc zzdcVar) {
        return zzdcVar.connected;
    }

    static zzaw zze(zzdc zzdcVar) {
        return zzdcVar.zzbIc;
    }

    private void zzoH() {
        if (isPowerSaveMode()) {
            this.zzbIj.cancel();
            zzbo.v("PowerSaveMode initiated.");
        } else {
            this.zzbIj.zzy(this.zzbIe);
            zzbo.v("PowerSaveMode terminated.");
        }
    }

    @Override
    public synchronized void dispatch() {
        if (this.zzbIg) {
            this.zzbId.zzp(new 2());
        } else {
            zzbo.v("Dispatch call queued. Dispatch will run once initialization is complete.");
            this.zzbIf = true;
        }
    }

    synchronized zzaw zzRB() {
        if (this.zzbIc == null) {
            if (this.zzbIb == null) {
                throw new IllegalStateException("Cant get a store unless we have a context");
            }
            this.zzbIc = new zzcg(this.zzbIi, this.zzbIb);
        }
        if (this.zzbIj == null) {
            zzRA();
        }
        this.zzbIg = true;
        if (this.zzbIf) {
            dispatch();
            this.zzbIf = false;
        }
        if (this.zzbIk == null && this.zzbIh) {
            zzRz();
        }
        return this.zzbIc;
    }

    synchronized void zza(Context context, zzau zzauVar) {
        if (this.zzbIb == null) {
            this.zzbIb = context.getApplicationContext();
            if (this.zzbId == null) {
                this.zzbId = zzauVar;
            }
        }
    }

    @Override
    public synchronized void zzaT(boolean z) {
        zze(this.zzbIl, z);
    }

    synchronized void zze(boolean z, boolean z2) {
        boolean zIsPowerSaveMode = isPowerSaveMode();
        this.zzbIl = z;
        this.connected = z2;
        if (isPowerSaveMode() != zIsPowerSaveMode) {
            zzoH();
        }
    }

    @Override
    public synchronized void zznO() {
        if (!isPowerSaveMode()) {
            this.zzbIj.zzRD();
        }
    }
}
