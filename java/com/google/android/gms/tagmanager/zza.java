package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Process;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

public class zza {
    private static Object zzbEI = new Object();
    private static zza zzbEJ;
    private volatile boolean mClosed;
    private final Context mContext;
    private final Thread zzXh;
    private volatile AdvertisingIdClient.Info zzadB;
    private volatile long zzbEC;
    private volatile long zzbED;
    private volatile long zzbEE;
    private volatile long zzbEF;
    private final Object zzbEG;
    private zza zzbEH;
    private final com.google.android.gms.common.util.zze zzuP;

    class 1 implements zza {
        1() {
        }

        @Override
        public AdvertisingIdClient.Info zzQa() {
            try {
                return AdvertisingIdClient.getAdvertisingIdInfo(zza.zza(zza.this));
            } catch (GooglePlayServicesNotAvailableException e) {
                zzbo.zzc("GooglePlayServicesNotAvailableException getting Advertising Id Info", e);
                return null;
            } catch (GooglePlayServicesRepairableException e2) {
                zzbo.zzc("GooglePlayServicesRepairableException getting Advertising Id Info", e2);
                return null;
            } catch (IOException e3) {
                zzbo.zzc("IOException getting Ad Id Info", e3);
                return null;
            } catch (IllegalStateException e4) {
                zzbo.zzc("IllegalStateException getting Advertising Id Info", e4);
                return null;
            } catch (Exception e5) {
                zzbo.zzc("Unknown exception. Could not get the Advertising Id Info.", e5);
                return null;
            }
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            zza.zzb(zza.this);
        }
    }

    public interface zza {
        AdvertisingIdClient.Info zzQa();
    }

    private zza(Context context) {
        this(context, null, com.google.android.gms.common.util.zzi.zzzc());
    }

    public zza(Context context, zza zzaVar, com.google.android.gms.common.util.zze zzeVar) {
        this.zzbEC = 900000L;
        this.zzbED = 30000L;
        this.mClosed = false;
        this.zzbEG = new Object();
        this.zzbEH = new 1();
        this.zzuP = zzeVar;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        } else {
            this.mContext = context;
        }
        if (zzaVar != null) {
            this.zzbEH = zzaVar;
        }
        this.zzbEE = this.zzuP.currentTimeMillis();
        this.zzXh = new Thread(new 2());
    }

    private void zzPW() {
        synchronized (this) {
            try {
                zzPX();
                wait(500L);
            } catch (InterruptedException e) {
            }
        }
    }

    private void zzPX() {
        if (this.zzuP.currentTimeMillis() - this.zzbEE > this.zzbED) {
            synchronized (this.zzbEG) {
                this.zzbEG.notify();
            }
            this.zzbEE = this.zzuP.currentTimeMillis();
        }
    }

    private void zzPY() {
        if (this.zzuP.currentTimeMillis() - this.zzbEF > 3600000) {
            this.zzadB = null;
        }
    }

    private void zzPZ() {
        Process.setThreadPriority(10);
        while (true) {
            boolean z = this.mClosed;
            AdvertisingIdClient.Info infoZzQa = this.zzbEH.zzQa();
            if (infoZzQa != null) {
                this.zzadB = infoZzQa;
                this.zzbEF = this.zzuP.currentTimeMillis();
                zzbo.zzbg("Obtained fresh AdvertisingId info from GmsCore.");
            }
            synchronized (this) {
                notifyAll();
            }
            try {
                synchronized (this.zzbEG) {
                    try {
                        this.zzbEG.wait(this.zzbEC);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException e) {
                zzbo.zzbg("sleep interrupted in AdvertiserDataPoller thread; continuing");
            }
        }
    }

    static Context zza(zza zzaVar) {
        return zzaVar.mContext;
    }

    static void zzb(zza zzaVar) {
        zzaVar.zzPZ();
    }

    public static zza zzbS(Context context) {
        if (zzbEJ == null) {
            synchronized (zzbEI) {
                if (zzbEJ == null) {
                    zzbEJ = new zza(context);
                    zzbEJ.start();
                }
            }
        }
        return zzbEJ;
    }

    public boolean isLimitAdTrackingEnabled() {
        if (this.zzadB == null) {
            zzPW();
        } else {
            zzPX();
        }
        zzPY();
        if (this.zzadB == null) {
            return true;
        }
        return this.zzadB.isLimitAdTrackingEnabled();
    }

    public void start() {
        this.zzXh.start();
    }

    public String zzPV() {
        if (this.zzadB == null) {
            zzPW();
        } else {
            zzPX();
        }
        zzPY();
        if (this.zzadB == null) {
            return null;
        }
        return this.zzadB.getId();
    }
}
