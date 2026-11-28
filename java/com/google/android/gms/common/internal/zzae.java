package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzae implements Parcelable.Creator<zzad> {
    static void zza(zzad zzadVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzadVar.zzaiI);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzadVar.getAccount(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzadVar.getSessionId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzadVar.zzyf(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzad createFromParcel(Parcel parcel) {
        GoogleSignInAccount googleSignInAccount;
        int iZzg;
        Account account;
        int iZzg2;
        GoogleSignInAccount googleSignInAccount2 = null;
        int i = 0;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        Account account2 = null;
        int i2 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    GoogleSignInAccount googleSignInAccount3 = googleSignInAccount2;
                    iZzg = i;
                    account = account2;
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    googleSignInAccount = googleSignInAccount3;
                    break;
                case 2:
                    iZzg2 = i2;
                    int i3 = i;
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, Account.CREATOR);
                    googleSignInAccount = googleSignInAccount2;
                    iZzg = i3;
                    break;
                case 3:
                    account = account2;
                    iZzg2 = i2;
                    GoogleSignInAccount googleSignInAccount4 = googleSignInAccount2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    googleSignInAccount = googleSignInAccount4;
                    break;
                case 4:
                    googleSignInAccount = (GoogleSignInAccount) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, GoogleSignInAccount.CREATOR);
                    iZzg = i;
                    account = account2;
                    iZzg2 = i2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    googleSignInAccount = googleSignInAccount2;
                    iZzg = i;
                    account = account2;
                    iZzg2 = i2;
                    break;
            }
            i2 = iZzg2;
            account2 = account;
            i = iZzg;
            googleSignInAccount2 = googleSignInAccount;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzad(i2, account2, i, googleSignInAccount2);
    }

    @Override
    public zzad[] newArray(int i) {
        return new zzad[i];
    }
}
