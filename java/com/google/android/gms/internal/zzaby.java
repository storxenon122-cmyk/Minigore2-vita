package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public class zzaby {
    public static final Status zzaDu = new Status(8, "The connection to Google Play services was lost");
    private static final zzaaf[] zzaDv = new zzaaf[0];
    private final Map zzaBQ;
    final Set zzaDw = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final zzb zzaDx = new 1();

    class 1 implements zzb {
        1() {
        }

        @Override
        public void zzc(zzaaf zzaafVar) {
            zzaby.this.zzaDw.remove(zzaafVar);
            if (zzaafVar.zzvr() != null) {
                zzaby.zza(zzaby.this);
            }
        }
    }

    private static class zza implements IBinder.DeathRecipient, zzb {
        private final WeakReference zzaDA;
        private final WeakReference zzaDB;
        private final WeakReference zzaDz;

        private zza(zzaaf zzaafVar, com.google.android.gms.common.api.zzf zzfVar, IBinder iBinder) {
            this.zzaDA = new WeakReference(zzfVar);
            this.zzaDz = new WeakReference(zzaafVar);
            this.zzaDB = new WeakReference(iBinder);
        }

        zza(zzaaf zzaafVar, com.google.android.gms.common.api.zzf zzfVar, IBinder iBinder, 1 r4) {
            this(zzaafVar, zzfVar, iBinder);
        }

        private void zzxe() {
            zzaaf zzaafVar = (zzaaf) this.zzaDz.get();
            com.google.android.gms.common.api.zzf zzfVar = (com.google.android.gms.common.api.zzf) this.zzaDA.get();
            if (zzfVar != null && zzaafVar != null) {
                zzfVar.remove(zzaafVar.zzvr().intValue());
            }
            IBinder iBinder = (IBinder) this.zzaDB.get();
            if (iBinder != null) {
                iBinder.unlinkToDeath(this, 0);
            }
        }

        @Override
        public void binderDied() {
            zzxe();
        }

        @Override
        public void zzc(zzaaf zzaafVar) {
            zzxe();
        }
    }

    interface zzb {
        void zzc(zzaaf zzaafVar);
    }

    public zzaby(Map map) {
        this.zzaBQ = map;
    }

    static com.google.android.gms.common.api.zzf zza(zzaby zzabyVar) {
        return null;
    }

    private static void zza(zzaaf zzaafVar, com.google.android.gms.common.api.zzf zzfVar, IBinder iBinder) {
        if (zzaafVar.isReady()) {
            zzaafVar.zza(new zza(zzaafVar, zzfVar, iBinder, null));
            return;
        }
        if (iBinder == null || !iBinder.isBinderAlive()) {
            zzaafVar.zza((zzb) null);
            zzaafVar.cancel();
            zzfVar.remove(zzaafVar.zzvr().intValue());
        } else {
            zza zzaVar = new zza(zzaafVar, zzfVar, iBinder, null);
            zzaafVar.zza(zzaVar);
            try {
                iBinder.linkToDeath(zzaVar, 0);
            } catch (RemoteException e) {
                zzaafVar.cancel();
                zzfVar.remove(zzaafVar.zzvr().intValue());
            }
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.zzaDw.size());
    }

    public void release() {
        for (zzaaf zzaafVar : (zzaaf[]) this.zzaDw.toArray(zzaDv)) {
            zzaafVar.zza((zzb) null);
            if (zzaafVar.zzvr() != null) {
                zzaafVar.zzvH();
                zza(zzaafVar, null, ((Api.zze) this.zzaBQ.get(((zzaad.zza) zzaafVar).zzvg())).zzvi());
                this.zzaDw.remove(zzaafVar);
            } else if (zzaafVar.zzvF()) {
                this.zzaDw.remove(zzaafVar);
            }
        }
    }

    void zzb(zzaaf zzaafVar) {
        this.zzaDw.add(zzaafVar);
        zzaafVar.zza(this.zzaDx);
    }

    public void zzxd() {
        for (zzaaf zzaafVar : (zzaaf[]) this.zzaDw.toArray(zzaDv)) {
            zzaafVar.zzC(zzaDu);
        }
    }
}
