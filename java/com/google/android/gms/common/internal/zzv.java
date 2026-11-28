package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzu;

public interface zzv extends IInterface {

    public static abstract class zza extends Binder implements zzv {

        private static class zza implements zzv {
            private final IBinder zzrk;

            zza(IBinder iBinder) {
                this.zzrk = iBinder;
            }

            @Override
            public IBinder asBinder() {
                return this.zzrk;
            }

            @Override
            public void zza(zzu zzuVar, zzj zzjVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                    parcelObtain.writeStrongBinder(zzuVar != null ? zzuVar.asBinder() : null);
                    if (zzjVar != null) {
                        parcelObtain.writeInt(1);
                        zzjVar.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.zzrk.transact(46, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static zzv zzbu(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zzv)) ? new zza(iBinder) : (zzv) iInterfaceQueryLocalInterface;
        }

        @Override
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String string;
            String string2;
            IBinder strongBinder;
            Bundle bundle;
            String[] strArrCreateStringArray;
            String string3;
            if (i > 16777215) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            zzu zzuVarZzbt = zzu.zza.zzbt(parcel.readStrongBinder());
            if (i == 46) {
                zza(zzuVarZzbt, parcel.readInt() != 0 ? (zzj) zzj.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 47) {
                zza(zzuVarZzbt, parcel.readInt() != 0 ? (zzan) zzan.CREATOR.createFromParcel(parcel) : null);
            } else {
                int i3 = parcel.readInt();
                String string4 = i != 4 ? parcel.readString() : null;
                switch (i) {
                    case 1:
                        string2 = parcel.readString();
                        strArrCreateStringArray = parcel.createStringArray();
                        string3 = parcel.readString();
                        if (parcel.readInt() == 0) {
                            string = null;
                            strongBinder = null;
                            bundle = null;
                        } else {
                            string = null;
                            strongBinder = null;
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        break;
                    case 2:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 23:
                    case 25:
                    case 27:
                    case 37:
                    case 38:
                    case 41:
                    case 43:
                        if (parcel.readInt() != 0) {
                            string = null;
                            string2 = null;
                            strongBinder = null;
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                            strArrCreateStringArray = null;
                            string3 = null;
                            break;
                        }
                    case 3:
                    case 4:
                    case 21:
                    case 22:
                    case 24:
                    case 26:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 39:
                    case 40:
                    case 42:
                    default:
                        string = null;
                        string2 = null;
                        strongBinder = null;
                        bundle = null;
                        strArrCreateStringArray = null;
                        string3 = null;
                        break;
                    case 9:
                        string3 = parcel.readString();
                        strArrCreateStringArray = parcel.createStringArray();
                        string2 = parcel.readString();
                        strongBinder = parcel.readStrongBinder();
                        string = parcel.readString();
                        bundle = parcel.readInt() == 0 ? null : (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        break;
                    case 10:
                        string3 = parcel.readString();
                        strArrCreateStringArray = parcel.createStringArray();
                        string = null;
                        string2 = null;
                        strongBinder = null;
                        bundle = null;
                        break;
                    case 19:
                        strongBinder = parcel.readStrongBinder();
                        if (parcel.readInt() == 0) {
                            string = null;
                            string2 = null;
                            bundle = null;
                            strArrCreateStringArray = null;
                            string3 = null;
                        } else {
                            string = null;
                            string2 = null;
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                            strArrCreateStringArray = null;
                            string3 = null;
                        }
                        break;
                    case 20:
                    case 30:
                        strArrCreateStringArray = parcel.createStringArray();
                        string3 = parcel.readString();
                        if (parcel.readInt() == 0) {
                            string = null;
                            string2 = null;
                            strongBinder = null;
                            bundle = null;
                        } else {
                            string = null;
                            string2 = null;
                            strongBinder = null;
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        break;
                    case 34:
                        string3 = parcel.readString();
                        string = null;
                        string2 = null;
                        strongBinder = null;
                        bundle = null;
                        strArrCreateStringArray = null;
                        break;
                }
                zza(i, zzuVarZzbt, i3, string4, string3, strArrCreateStringArray, bundle, strongBinder, string2, string);
            }
            parcel2.writeNoException();
            return true;
        }

        protected void zza(int i, zzu zzuVar, int i2, String str, String str2, String[] strArr, Bundle bundle, IBinder iBinder, String str3, String str4) throws RemoteException {
            throw new UnsupportedOperationException();
        }

        protected void zza(zzu zzuVar, zzan zzanVar) throws RemoteException {
            throw new UnsupportedOperationException();
        }
    }

    void zza(zzu zzuVar, zzj zzjVar) throws RemoteException;
}
