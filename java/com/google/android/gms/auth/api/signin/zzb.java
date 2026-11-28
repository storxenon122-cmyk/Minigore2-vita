package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.zzg;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import java.util.ArrayList;

public class zzb implements Parcelable.Creator<GoogleSignInOptions> {
    static void zza(GoogleSignInOptions googleSignInOptions, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zzc(parcel, 1, googleSignInOptions.versionCode);
        zzc.zzc(parcel, 2, googleSignInOptions.zzrj(), false);
        zzc.zza(parcel, 3, (Parcelable) googleSignInOptions.getAccount(), i, false);
        zzc.zza(parcel, 4, googleSignInOptions.isIdTokenRequested());
        zzc.zza(parcel, 5, googleSignInOptions.zzrk());
        zzc.zza(parcel, 6, googleSignInOptions.zzrl());
        zzc.zza(parcel, 7, googleSignInOptions.getServerClientId(), false);
        zzc.zza(parcel, 8, googleSignInOptions.zzrm(), false);
        zzc.zzc(parcel, 9, googleSignInOptions.zzrn(), false);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public GoogleSignInOptions createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        ArrayList arrayListZzc = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String strZzq = null;
        String strZzq2 = null;
        boolean zZzc2 = false;
        boolean zZzc3 = false;
        Account account = null;
        ArrayList arrayListZzc2 = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    arrayListZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, Account.CREATOR);
                    break;
                case 4:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 5:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 7:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 8:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX, zzg.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new GoogleSignInOptions(iZzg, arrayListZzc2, account, zZzc3, zZzc2, zZzc, strZzq2, strZzq, arrayListZzc);
    }

    @Override
    public GoogleSignInOptions[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
