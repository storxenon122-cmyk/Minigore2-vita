package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzasc;
import com.google.android.gms.location.zzj;
import com.google.android.gms.location.zzk;

public class zzask extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzasl();
    PendingIntent mPendingIntent;
    int zzbkP;
    zzasi zzbkQ;
    com.google.android.gms.location.zzk zzbkR;
    com.google.android.gms.location.zzj zzbkS;
    zzasc zzbkT;

    zzask(int i, zzasi zzasiVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.zzbkP = i;
        this.zzbkQ = zzasiVar;
        this.zzbkR = iBinder == null ? null : zzk.zza.zzde(iBinder);
        this.mPendingIntent = pendingIntent;
        this.zzbkS = iBinder2 == null ? null : zzj.zza.zzdd(iBinder2);
        this.zzbkT = iBinder3 != null ? zzasc.zza.zzdg(iBinder3) : null;
    }

    public static zzask zza(zzasi zzasiVar, PendingIntent pendingIntent, @Nullable zzasc zzascVar) {
        return new zzask(1, zzasiVar, null, pendingIntent, null, zzascVar != null ? zzascVar.asBinder() : null);
    }

    public static zzask zza(zzasi zzasiVar, com.google.android.gms.location.zzj zzjVar, @Nullable zzasc zzascVar) {
        return new zzask(1, zzasiVar, null, null, zzjVar.asBinder(), zzascVar != null ? zzascVar.asBinder() : null);
    }

    public static zzask zza(zzasi zzasiVar, com.google.android.gms.location.zzk zzkVar, @Nullable zzasc zzascVar) {
        return new zzask(1, zzasiVar, zzkVar.asBinder(), null, null, zzascVar != null ? zzascVar.asBinder() : null);
    }

    public static zzask zza(com.google.android.gms.location.zzj zzjVar, @Nullable zzasc zzascVar) {
        return new zzask(2, null, null, null, zzjVar.asBinder(), zzascVar != null ? zzascVar.asBinder() : null);
    }

    public static zzask zza(com.google.android.gms.location.zzk zzkVar, @Nullable zzasc zzascVar) {
        return new zzask(2, null, zzkVar.asBinder(), null, null, zzascVar != null ? zzascVar.asBinder() : null);
    }

    public static zzask zzb(PendingIntent pendingIntent, @Nullable zzasc zzascVar) {
        return new zzask(2, null, null, pendingIntent, null, zzascVar != null ? zzascVar.asBinder() : null);
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzasl.zza(this, parcel, i);
    }

    IBinder zzIr() {
        if (this.zzbkR == null) {
            return null;
        }
        return this.zzbkR.asBinder();
    }

    IBinder zzIs() {
        if (this.zzbkS == null) {
            return null;
        }
        return this.zzbkS.asBinder();
    }

    IBinder zzIt() {
        if (this.zzbkT == null) {
            return null;
        }
        return this.zzbkT.asBinder();
    }
}
