package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzhf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzme
public class zzhm extends NativeContentAd {
    private final zzhl zzHu;
    private final zzhg zzHv;
    private final List zzHs = new ArrayList();
    private final VideoController zzAl = new VideoController();

    public zzhm(zzhl zzhlVar) {
        zzhf zzhfVarZzfV;
        this.zzHu = zzhlVar;
        try {
            List images = this.zzHu.getImages();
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
            zzhfVarZzfV = this.zzHu.zzfV();
        } catch (RemoteException e2) {
            zzqf.zzb("Failed to get icon.", e2);
        }
        zzhg zzhgVar = zzhfVarZzfV != null ? new zzhg(zzhfVarZzfV) : null;
        this.zzHv = zzhgVar;
    }

    @Override
    public void destroy() {
        try {
            this.zzHu.destroy();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to destroy", e);
        }
    }

    @Override
    public CharSequence getAdvertiser() {
        try {
            return this.zzHu.getAdvertiser();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get attribution.", e);
            return null;
        }
    }

    @Override
    public CharSequence getBody() {
        try {
            return this.zzHu.getBody();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get body.", e);
            return null;
        }
    }

    @Override
    public CharSequence getCallToAction() {
        try {
            return this.zzHu.getCallToAction();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get call to action.", e);
            return null;
        }
    }

    @Override
    public Bundle getExtras() {
        try {
            return this.zzHu.getExtras();
        } catch (RemoteException e) {
            zzqf.zzc("Failed to get extras", e);
            return null;
        }
    }

    @Override
    public CharSequence getHeadline() {
        try {
            return this.zzHu.getHeadline();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to get headline.", e);
            return null;
        }
    }

    @Override
    public List getImages() {
        return this.zzHs;
    }

    @Override
    public NativeAd.Image getLogo() {
        return this.zzHv;
    }

    @Override
    public VideoController getVideoController() {
        try {
            if (this.zzHu.zzbF() != null) {
                this.zzAl.zza(this.zzHu.zzbF());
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
            return this.zzHu.zzfR();
        } catch (RemoteException e) {
            zzqf.zzb("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
