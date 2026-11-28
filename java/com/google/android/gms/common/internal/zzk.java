package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzk implements Parcelable.Creator<zzj> {
    static void zza(zzj zzjVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzjVar.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzjVar.zzaFK);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzjVar.zzaFL);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzjVar.zzaFM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzjVar.zzaFN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable[]) zzjVar.zzaFO, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzjVar.zzaFP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) zzjVar.zzaFQ, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable[]) zzjVar.zzaFR, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzj createFromParcel(Parcel parcel) {
        int iZzg = 0;
        com.google.android.gms.common.zzc[] zzcVarArr = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        Account account = null;
        Bundle bundleZzs = null;
        Scope[] scopeArr = null;
        IBinder iBinderZzr = null;
        String strZzq = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 3:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 6:
                    scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX, Scope.CREATOR);
                    break;
                case 7:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 8:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, Account.CREATOR);
                    break;
                case 9:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
                case 10:
                    zzcVarArr = (com.google.android.gms.common.zzc[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX, com.google.android.gms.common.zzc.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzj(iZzg3, iZzg2, iZzg, strZzq, iBinderZzr, scopeArr, bundleZzs, account, zzcVarArr);
    }

    @Override
    public zzj[] newArray(int i) {
        return new zzj[i];
    }
}
