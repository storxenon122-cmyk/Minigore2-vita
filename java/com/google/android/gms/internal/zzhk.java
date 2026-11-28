package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzhf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzme
public class zzhk extends NativeAppInstallAd {
    private final zzhj zzHr;
    private final zzhg zzHt;
    private final List zzHs = new ArrayList();
    private final VideoController zzAl = new VideoController();

    public zzhk(zzhj zzhjVar) {
        zzhf zzhfVarZzfQ;
        this.zzHr = zzhjVar;
        try {
            List images = this.zzHr.getImages();
            if (images != null) {
                Iterator it = images.iterator();
                while (it.hasNext()) {
                    zzhf zzhfVarZze = zze(it.next());
                    if (zzhfVarZze != null) {
                        this.zzHs.add(new zzhg(zzhfVarZze));
                    }
                }
            }
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get image.", e);
        }
        try {
            zzhfVarZzfQ = this.zzHr.zzfQ();
        } catch (RemoteException e2) {
            zzqf.zzb("Failed to get icon.", e2);
        }
        zzhg zzhgVar = zzhfVarZzfQ != null ? new zzhg(zzhfVarZzfQ) : null;
        this.zzHt = zzhgVar;
    }

    @Override
    public void destroy() {
        try {
            this.zzHr.destroy();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to destroy", e);
        }
    }

    @Override
    public CharSequence getBody() {
        try {
            return this.zzHr.getBody();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get body.", e);
            return null;
        }
    }

    @Override
    public CharSequence getCallToAction() {
        try {
            return this.zzHr.getCallToAction();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get call to action.", e);
            return null;
        }
    }

    @Override
    public Bundle getExtras() {
        try {
            return this.zzHr.getExtras();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get extras", e);
            return null;
        }
    }

    @Override
    public CharSequence getHeadline() {
        try {
            return this.zzHr.getHeadline();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get headline.", e);
            return null;
        }
    }

    @Override
    public NativeAd.Image getIcon() {
        return this.zzHt;
    }

    @Override
    public List getImages() {
        return this.zzHs;
    }

    @Override
    public CharSequence getPrice() {
        try {
            return this.zzHr.getPrice();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get price.", e);
            return null;
        }
    }

    @Override
    public Double getStarRating() {
        try {
            double starRating = this.zzHr.getStarRating();
            if (starRating == -1.0d) {
                return null;
            }
            return Double.valueOf(starRating);
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get star rating.", e);
            return null;
        }
    }

    @Override
    public CharSequence getStore() {
        try {
            return this.zzHr.getStore();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get store", e);
            return null;
        }
    }

    @Override
    public VideoController getVideoController() {
        try {
            if (this.zzHr.zzbF() != null) {
                this.zzAl.zza(this.zzHr.zzbF());
            }
        } catch (RemoteException e) {
            zzqf.zzb("Exception occurred while getting video controller", e);
        }
        return this.zzAl;
    }

    zzhf zze(Object obj) {
        if (obj instanceof IBinder) {
            return zzhf.zza.zzB((IBinder) obj);
        }
        return null;
    }

    @Override
    public IObjectWrapper zzbu() {
        try {
            return this.zzHr.zzfR();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
