package com.google.android.gms.internal;

import android.os.Process;
import com.google.android.gms.internal.zzb;
import java.util.concurrent.BlockingQueue;

public class zzc extends Thread {
    private static final boolean DEBUG = zzt.DEBUG;
    private final BlockingQueue zzg;
    private final BlockingQueue zzh;
    private final zzb zzi;
    private final zzo zzj;
    private volatile boolean zzk = false;

    class 1 implements Runnable {
        final zzl zzl;

        1(zzl zzlVar) {
            this.zzl = zzlVar;
        }

        @Override
        public void run() {
            try {
                zzc.zza(zzc.this).put(this.zzl);
            } catch (InterruptedException e) {
            }
        }
    }

    public zzc(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, zzb zzbVar, zzo zzoVar) {
        this.zzg = blockingQueue;
        this.zzh = blockingQueue2;
        this.zzi = zzbVar;
        this.zzj = zzoVar;
    }

    static BlockingQueue zza(zzc zzcVar) {
        return zzcVar.zzh;
    }

    public void quit() {
        this.zzk = true;
        interrupt();
    }

    @Override
    public void run() {
        if (DEBUG) {
            zzt.zza("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzi.initialize();
        while (true) {
            try {
                zzl zzlVar = (zzl) this.zzg.take();
                zzlVar.zzc("cache-queue-take");
                zzb.zza zzaVarZza = this.zzi.zza(zzlVar.zzg());
                if (zzaVarZza == null) {
                    zzlVar.zzc("cache-miss");
                    this.zzh.put(zzlVar);
                } else if (zzaVarZza.zza()) {
                    zzlVar.zzc("cache-hit-expired");
                    zzlVar.zza(zzaVarZza);
                    this.zzh.put(zzlVar);
                } else {
                    zzlVar.zzc("cache-hit");
                    zzn zznVarZza = zzlVar.zza(new zzj(zzaVarZza.data, zzaVarZza.zzf));
                    zzlVar.zzc("cache-hit-parsed");
                    if (zzaVarZza.zzb()) {
                        zzlVar.zzc("cache-hit-refresh-needed");
                        zzlVar.zza(zzaVarZza);
                        zznVarZza.zzah = true;
                        this.zzj.zza(zzlVar, zznVarZza, new 1(zzlVar));
                    } else {
                        this.zzj.zza(zzlVar, zznVarZza);
                    }
                }
            } catch (InterruptedException e) {
                if (this.zzk) {
                    return;
                }
            }
        }
    }
}
