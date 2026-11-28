package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.internal.zzabh;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.zzj;
import com.google.android.gms.location.zzk;
import java.util.HashMap;
import java.util.Map;

public class zzasg {
    private final Context mContext;
    private final zzaso zzbkt;
    private ContentProviderClient zzbkE = null;
    private boolean zzbkF = false;
    private final Map zzaWg = new HashMap();
    private final Map zzbkG = new HashMap();

    private static class zza extends zzj.zza {
        private final zzabh zzaDf;

        class 1 implements zzabh.zzc<LocationCallback> {
            final LocationResult zzbkH;

            1(zza zzaVar, LocationResult locationResult) {
                this.zzbkH = locationResult;
            }

            @Override
            public void zzs(LocationCallback locationCallback) {
                locationCallback.onLocationResult(this.zzbkH);
            }

            @Override
            public void zzwc() {
            }
        }

        class 2 implements zzabh.zzc<LocationCallback> {
            final LocationAvailability zzbkI;

            2(zza zzaVar, LocationAvailability locationAvailability) {
                this.zzbkI = locationAvailability;
            }

            @Override
            public void zzs(LocationCallback locationCallback) {
                locationCallback.onLocationAvailability(this.zzbkI);
            }

            @Override
            public void zzwc() {
            }
        }

        zza(zzabh zzabhVar) {
            this.zzaDf = zzabhVar;
        }

        @Override
        public void onLocationAvailability(LocationAvailability locationAvailability) {
            this.zzaDf.zza(new 2(this, locationAvailability));
        }

        @Override
        public void onLocationResult(LocationResult locationResult) {
            this.zzaDf.zza(new 1(this, locationResult));
        }

        public synchronized void release() {
            this.zzaDf.clear();
        }
    }

    private static class zzb extends zzk.zza {
        private final zzabh zzaDf;

        class 1 implements zzabh.zzc<LocationListener> {
            final Location zzbkJ;

            1(zzb zzbVar, Location location) {
                this.zzbkJ = location;
            }

            @Override
            public void zzs(LocationListener locationListener) {
                locationListener.onLocationChanged(this.zzbkJ);
            }

            @Override
            public void zzwc() {
            }
        }

        zzb(zzabh zzabhVar) {
            this.zzaDf = zzabhVar;
        }

        @Override
        public synchronized void onLocationChanged(Location location) {
            this.zzaDf.zza(new 1(this, location));
        }

        public synchronized void release() {
            this.zzaDf.clear();
        }
    }

    public zzasg(Context context, zzaso zzasoVar) {
        this.mContext = context;
        this.zzbkt = zzasoVar;
    }

    private zzb zzf(zzabh zzabhVar) {
        zzb zzbVar;
        synchronized (this.zzaWg) {
            zzbVar = (zzb) this.zzaWg.get(zzabhVar.zzwW());
            if (zzbVar == null) {
                zzbVar = new zzb(zzabhVar);
            }
            this.zzaWg.put(zzabhVar.zzwW(), zzbVar);
        }
        return zzbVar;
    }

    private zza zzg(zzabh zzabhVar) {
        zza zzaVar;
        synchronized (this.zzbkG) {
            zzaVar = (zza) this.zzbkG.get(zzabhVar.zzwW());
            if (zzaVar == null) {
                zzaVar = new zza(zzabhVar);
            }
            this.zzbkG.put(zzabhVar.zzwW(), zzaVar);
        }
        return zzaVar;
    }

    public Location getLastLocation() {
        this.zzbkt.zzxC();
        try {
            return ((zzase) this.zzbkt.zzxD()).zzeR(this.mContext.getPackageName());
        } catch (RemoteException e) {
            throw new IllegalStateException(e);
        }
    }

    public void removeAllListeners() {
        try {
            synchronized (this.zzaWg) {
                for (zzb zzbVar : this.zzaWg.values()) {
                    if (zzbVar != null) {
                        ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzbVar, (zzasc) null));
                    }
                }
                this.zzaWg.clear();
            }
            synchronized (this.zzbkG) {
                for (zza zzaVar : this.zzbkG.values()) {
                    if (zzaVar != null) {
                        ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzaVar, (zzasc) null));
                    }
                }
                this.zzbkG.clear();
            }
        } catch (RemoteException e) {
            throw new IllegalStateException(e);
        }
    }

    public LocationAvailability zzIp() {
        this.zzbkt.zzxC();
        try {
            return ((zzase) this.zzbkt.zzxD()).zzeS(this.mContext.getPackageName());
        } catch (RemoteException e) {
            throw new IllegalStateException(e);
        }
    }

    public void zzIq() {
        if (this.zzbkF) {
            try {
                zzaH(false);
            } catch (RemoteException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public void zza(PendingIntent pendingIntent, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zza(zzask.zzb(pendingIntent, zzascVar));
    }

    public void zza(zzabh.zzb zzbVar, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        com.google.android.gms.common.internal.zzac.zzb(zzbVar, "Invalid null listener key");
        synchronized (this.zzaWg) {
            zzb zzbVar2 = (zzb) this.zzaWg.remove(zzbVar);
            if (zzbVar2 != null) {
                zzbVar2.release();
                ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzbVar2, zzascVar));
            }
        }
    }

    public void zza(zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zza(zzascVar);
    }

    public void zza(zzasi zzasiVar, zzabh zzabhVar, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzasiVar, zzg(zzabhVar), zzascVar));
    }

    public void zza(LocationRequest locationRequest, PendingIntent pendingIntent, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzasi.zzb(locationRequest), pendingIntent, zzascVar));
    }

    public void zza(LocationRequest locationRequest, zzabh zzabhVar, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzasi.zzb(locationRequest), zzf(zzabhVar), zzascVar));
    }

    public void zzaH(boolean z) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zzaH(z);
        this.zzbkF = z;
    }

    public void zzb(zzabh.zzb zzbVar, zzasc zzascVar) throws RemoteException {
        this.zzbkt.zzxC();
        com.google.android.gms.common.internal.zzac.zzb(zzbVar, "Invalid null listener key");
        synchronized (this.zzbkG) {
            zza zzaVar = (zza) this.zzbkG.remove(zzbVar);
            if (zzaVar != null) {
                zzaVar.release();
                ((zzase) this.zzbkt.zzxD()).zza(zzask.zza(zzaVar, zzascVar));
            }
        }
    }

    public void zzd(Location location) throws RemoteException {
        this.zzbkt.zzxC();
        ((zzase) this.zzbkt.zzxD()).zzd(location);
    }
}
