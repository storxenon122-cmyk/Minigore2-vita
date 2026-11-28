package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@zzme
public final class zzmv extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzmw();
    ParcelFileDescriptor zzSQ;
    private Parcelable zzSR;
    private boolean zzSS;

    class 1 implements Runnable {
        final OutputStream zzST;
        final byte[] zzSU;

        1(zzmv zzmvVar, OutputStream outputStream, byte[] bArr) {
            this.zzST = outputStream;
            this.zzSU = bArr;
        }

        @Override
        public void run() throws Throwable {
            DataOutputStream dataOutputStream;
            try {
                try {
                    dataOutputStream = new DataOutputStream(this.zzST);
                    try {
                        dataOutputStream.writeInt(this.zzSU.length);
                        dataOutputStream.write(this.zzSU);
                        com.google.android.gms.common.util.zzp.zzb(dataOutputStream);
                    } catch (IOException e) {
                        e = e;
                        zzpk.zzb("Error transporting the ad response", e);
                        com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "LargeParcelTeleporter.pipeData.1");
                        if (dataOutputStream == null) {
                            com.google.android.gms.common.util.zzp.zzb(this.zzST);
                        } else {
                            com.google.android.gms.common.util.zzp.zzb(dataOutputStream);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (dataOutputStream == null) {
                        com.google.android.gms.common.util.zzp.zzb(this.zzST);
                    } else {
                        com.google.android.gms.common.util.zzp.zzb(dataOutputStream);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                dataOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
                if (dataOutputStream == null) {
                    com.google.android.gms.common.util.zzp.zzb(this.zzST);
                } else {
                    com.google.android.gms.common.util.zzp.zzb(dataOutputStream);
                }
                throw th;
            }
        }
    }

    zzmv(ParcelFileDescriptor parcelFileDescriptor) {
        this.zzSQ = parcelFileDescriptor;
        this.zzSR = null;
        this.zzSS = true;
    }

    public zzmv(SafeParcelable safeParcelable) {
        this.zzSQ = null;
        this.zzSR = safeParcelable;
        this.zzSS = false;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        if (this.zzSQ == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                this.zzSR.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                this.zzSQ = zzj(bArrMarshall);
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        zzmw.zza(this, parcel, i);
    }

    public <T extends SafeParcelable> SafeParcelable zza(Parcelable.Creator creator) {
        if (this.zzSS) {
            if (this.zzSQ == null) {
                zzpk.e("File descriptor is empty, returning null.");
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zzSQ));
            try {
                try {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr, 0, bArr.length);
                    com.google.android.gms.common.util.zzp.zzb(dataInputStream);
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.unmarshall(bArr, 0, bArr.length);
                        parcelObtain.setDataPosition(0);
                        this.zzSR = (SafeParcelable) creator.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        this.zzSS = false;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (IOException e) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e);
                }
            } catch (Throwable th2) {
                com.google.android.gms.common.util.zzp.zzb(dataInputStream);
                throw th2;
            }
        }
        return (SafeParcelable) this.zzSR;
    }

    protected <T> ParcelFileDescriptor zzj(byte[] bArr) {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        try {
            ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
            autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
            try {
                new Thread(new 1(this, autoCloseOutputStream, bArr)).start();
                return parcelFileDescriptorArrCreatePipe[0];
            } catch (IOException e) {
                e = e;
                zzpk.zzb("Error transporting the ad response", e);
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "LargeParcelTeleporter.pipeData.2");
                com.google.android.gms.common.util.zzp.zzb(autoCloseOutputStream);
                return null;
            }
        } catch (IOException e2) {
            e = e2;
            autoCloseOutputStream = null;
        }
    }
}
