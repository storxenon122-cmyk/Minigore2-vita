package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;

@KeepName
public final class BinderWrapper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new 1();
    private IBinder zzaFz;

    final class 1 implements Parcelable.Creator<BinderWrapper> {
        1() {
        }

        @Override
        public BinderWrapper createFromParcel(Parcel parcel) {
            return new BinderWrapper(parcel, null);
        }

        @Override
        public BinderWrapper[] newArray(int i) {
            return new BinderWrapper[i];
        }
    }

    public BinderWrapper() {
        this.zzaFz = null;
    }

    public BinderWrapper(IBinder iBinder) {
        this.zzaFz = null;
        this.zzaFz = iBinder;
    }

    private BinderWrapper(Parcel parcel) {
        this.zzaFz = null;
        this.zzaFz = parcel.readStrongBinder();
    }

    BinderWrapper(Parcel parcel, 1 r2) {
        this(parcel);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.zzaFz);
    }
}
