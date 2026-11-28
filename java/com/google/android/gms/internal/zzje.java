package com.google.android.gms.internal;

import android.os.Parcel;
import android.util.Base64;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

@zzme
class zzje {
    final int zzJf;
    final String zzts;
    final zzec zzum;

    zzje(zzec zzecVar, String str, int i) {
        this.zzum = zzecVar;
        this.zzts = str;
        this.zzJf = i;
    }

    zzje(zzjb zzjbVar) {
        this(zzjbVar.zzgx(), zzjbVar.getAdUnitId(), zzjbVar.getNetworkType());
    }

    static zzje zzal(String str) throws IOException {
        String[] strArrSplit = str.split("\u0000");
        if (strArrSplit.length != 3) {
            throw new IOException("Incorrect field count for QueueSeed.");
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                String str2 = new String(Base64.decode(strArrSplit[0], 0), "UTF-8");
                int i = Integer.parseInt(strArrSplit[1]);
                byte[] bArrDecode = Base64.decode(strArrSplit[2], 0);
                parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                parcelObtain.setDataPosition(0);
                zzje zzjeVar = new zzje((zzec) zzec.CREATOR.createFromParcel(parcelObtain), str2, i);
                parcelObtain.recycle();
                return zzjeVar;
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "QueueSeed.decode");
                throw new IOException("Malformed QueueSeed encoding.", th);
            }
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    String zzgL() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                String strEncodeToString = Base64.encodeToString(this.zzts.getBytes("UTF-8"), 0);
                String string2 = Integer.toString(this.zzJf);
                this.zzum.writeToParcel(parcelObtain, 0);
                String strEncodeToString2 = Base64.encodeToString(parcelObtain.marshall(), 0);
                string = new StringBuilder(String.valueOf(strEncodeToString).length() + 2 + String.valueOf(string2).length() + String.valueOf(strEncodeToString2).length()).append(strEncodeToString).append("\u0000").append(string2).append("\u0000").append(strEncodeToString2).toString();
                parcelObtain.recycle();
            } catch (UnsupportedEncodingException e) {
                zzpk.e("QueueSeed encode failed because UTF-8 is not available.");
                parcelObtain.recycle();
                string = "";
            }
            return string;
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
