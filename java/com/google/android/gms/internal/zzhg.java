package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;

@zzme
public class zzhg extends NativeAd.Image {
    private final Drawable mDrawable;
    private final Uri mUri;
    private final double zzGo;
    private final zzhf zzHq;

    public zzhg(zzhf zzhfVar) {
        IObjectWrapper iObjectWrapperZzfP;
        Uri uri = null;
        this.zzHq = zzhfVar;
        try {
            iObjectWrapperZzfP = this.zzHq.zzfP();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get drawable.", e);
        }
        Drawable drawable = iObjectWrapperZzfP != null ? (Drawable) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapperZzfP) : null;
        this.mDrawable = drawable;
        try {
            uri = this.zzHq.getUri();
        } catch (RemoteException e2) {
            zzqf.zzb("Failed to get uri.", e2);
        }
        this.mUri = uri;
        double scale = 1.0d;
        try {
            scale = this.zzHq.getScale();
        } catch (RemoteException e3) {
            zzqf.zzb("Failed to get scale.", e3);
        }
        this.zzGo = scale;
    }

    @Override
    public Drawable getDrawable() {
        return this.mDrawable;
    }

    @Override
    public double getScale() {
        return this.zzGo;
    }

    @Override
    public Uri getUri() {
        return this.mUri;
    }
}
