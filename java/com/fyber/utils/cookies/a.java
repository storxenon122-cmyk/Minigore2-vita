package com.fyber.utils.cookies;

import android.os.Parcel;
import android.os.Parcelable;

final class a implements Parcelable.Creator<ParcelableHttpCookie> {
    a() {
    }

    @Override
    public final ParcelableHttpCookie[] newArray(int i) {
        return new ParcelableHttpCookie[i];
    }

    @Override
    public final ParcelableHttpCookie createFromParcel(Parcel parcel) {
        return new ParcelableHttpCookie(parcel);
    }
}
