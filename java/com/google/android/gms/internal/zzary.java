package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzasc;
import com.google.android.gms.location.FusedLocationProviderApi;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;

public class zzary implements FusedLocationProviderApi {

    class 1 extends zza {
        final LocationRequest zzbkv;
        final LocationListener zzbkw;

        1(zzary zzaryVar, GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener) {
            super(googleApiClient);
            this.zzbkv = locationRequest;
            this.zzbkw = locationListener;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkv, zzabi.zzb(this.zzbkw, zzata.zzJl(), LocationListener.class.getSimpleName()), new zzb(this));
        }
    }

    class 10 extends zza {
        final PendingIntent zzbkr;

        10(zzary zzaryVar, GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
            super(googleApiClient);
            this.zzbkr = pendingIntent;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkr, new zzb(this));
        }
    }

    class 2 extends zza {
        final LocationCallback zzbkx;

        2(zzary zzaryVar, GoogleApiClient googleApiClient, LocationCallback locationCallback) {
            super(googleApiClient);
            this.zzbkx = locationCallback;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zzb(zzabi.zza(this.zzbkx, LocationCallback.class.getSimpleName()), new zzb(this));
        }
    }

    class 3 extends zza {
        final boolean zzbky;

        3(zzary zzaryVar, GoogleApiClient googleApiClient, boolean z) {
            super(googleApiClient);
            this.zzbky = z;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zzaH(this.zzbky);
            zzb((Result) Status.zzazx);
        }
    }

    class 4 extends zza {
        final Location zzbkz;

        4(zzary zzaryVar, GoogleApiClient googleApiClient, Location location) {
            super(googleApiClient);
            this.zzbkz = location;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zzd(this.zzbkz);
            zzb((Result) Status.zzazx);
        }
    }

    class 5 extends zza {
        5(zzary zzaryVar, GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza((zzasc) new zzb(this));
        }
    }

    class 6 extends zza {
        final Looper zzbkA;
        final LocationRequest zzbkv;
        final LocationListener zzbkw;

        6(zzary zzaryVar, GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener, Looper looper) {
            super(googleApiClient);
            this.zzbkv = locationRequest;
            this.zzbkw = locationListener;
            this.zzbkA = looper;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkv, zzabi.zzb(this.zzbkw, zzata.zzc(this.zzbkA), LocationListener.class.getSimpleName()), new zzb(this));
        }
    }

    class 7 extends zza {
        final Looper zzbkA;
        final LocationRequest zzbkv;
        final LocationCallback zzbkx;

        7(zzary zzaryVar, GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
            super(googleApiClient);
            this.zzbkv = locationRequest;
            this.zzbkx = locationCallback;
            this.zzbkA = looper;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(zzasi.zzb(this.zzbkv), zzabi.zzb(this.zzbkx, zzata.zzc(this.zzbkA), LocationCallback.class.getSimpleName()), new zzb(this));
        }
    }

    class 8 extends zza {
        final PendingIntent zzbkr;
        final LocationRequest zzbkv;

        8(zzary zzaryVar, GoogleApiClient googleApiClient, LocationRequest locationRequest, PendingIntent pendingIntent) {
            super(googleApiClient);
            this.zzbkv = locationRequest;
            this.zzbkr = pendingIntent;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkv, this.zzbkr, new zzb(this));
        }
    }

    class 9 extends zza {
        final LocationListener zzbkw;

        9(zzary zzaryVar, GoogleApiClient googleApiClient, LocationListener locationListener) {
            super(googleApiClient);
            this.zzbkw = locationListener;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(zzabi.zza(this.zzbkw, LocationListener.class.getSimpleName()), new zzb(this));
        }
    }

    private static abstract class zza extends LocationServices.zza<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        public Status zzc(Status status) {
            return status;
        }
    }

    private static class zzb extends zzasc.zza {
        private final zzaad.zzb zzaGN;

        public zzb(zzaad.zzb zzbVar) {
            this.zzaGN = zzbVar;
        }

        @Override
        public void zza(zzarz zzarzVar) {
            this.zzaGN.setResult(zzarzVar.getStatus());
        }
    }

    @Override
    public PendingResult flushLocations(GoogleApiClient googleApiClient) {
        return googleApiClient.zzb(new 5(this, googleApiClient));
    }

    @Override
    public Location getLastLocation(GoogleApiClient googleApiClient) {
        try {
            return LocationServices.zzj(googleApiClient).getLastLocation();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public LocationAvailability getLocationAvailability(GoogleApiClient googleApiClient) {
        try {
            return LocationServices.zzj(googleApiClient).zzIp();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public PendingResult removeLocationUpdates(GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
        return googleApiClient.zzb(new 10(this, googleApiClient, pendingIntent));
    }

    @Override
    public PendingResult removeLocationUpdates(GoogleApiClient googleApiClient, LocationCallback locationCallback) {
        return googleApiClient.zzb(new 2(this, googleApiClient, locationCallback));
    }

    @Override
    public PendingResult removeLocationUpdates(GoogleApiClient googleApiClient, LocationListener locationListener) {
        return googleApiClient.zzb(new 9(this, googleApiClient, locationListener));
    }

    @Override
    public PendingResult requestLocationUpdates(GoogleApiClient googleApiClient, LocationRequest locationRequest, PendingIntent pendingIntent) {
        return googleApiClient.zzb(new 8(this, googleApiClient, locationRequest, pendingIntent));
    }

    @Override
    public PendingResult requestLocationUpdates(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        return googleApiClient.zzb(new 7(this, googleApiClient, locationRequest, locationCallback, looper));
    }

    @Override
    public PendingResult requestLocationUpdates(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener) {
        com.google.android.gms.common.internal.zzac.zzb(Looper.myLooper(), "Calling thread must be a prepared Looper thread.");
        return googleApiClient.zzb(new 1(this, googleApiClient, locationRequest, locationListener));
    }

    @Override
    public PendingResult requestLocationUpdates(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener, Looper looper) {
        return googleApiClient.zzb(new 6(this, googleApiClient, locationRequest, locationListener, looper));
    }

    @Override
    public PendingResult setMockLocation(GoogleApiClient googleApiClient, Location location) {
        return googleApiClient.zzb(new 4(this, googleApiClient, location));
    }

    @Override
    public PendingResult setMockMode(GoogleApiClient googleApiClient, boolean z) {
        return googleApiClient.zzb(new 3(this, googleApiClient, z));
    }
}
