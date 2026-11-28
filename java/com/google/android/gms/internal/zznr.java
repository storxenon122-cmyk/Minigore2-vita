package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zznu;

@zzme
public class zznr extends zznu.zza {
    private final Context mContext;
    private final zzns zzVj;
    private final Object zzrJ;
    private final zzqh zztt;

    public zznr(Context context, com.google.android.gms.ads.internal.zze zzeVar, zzka zzkaVar, zzqh zzqhVar) {
        this(context, zzqhVar, new zzns(context, zzeVar, zzeg.zzeE(), zzkaVar, zzqhVar));
    }

    zznr(Context context, zzqh zzqhVar, zzns zznsVar) {
        this.zzrJ = new Object();
        this.mContext = context;
        this.zztt = zzqhVar;
        this.zzVj = zznsVar;
    }

    @Override
    public void destroy() {
        zzh(null);
    }

    @Override
    public boolean isLoaded() {
        boolean zIsLoaded;
        synchronized (this.zzrJ) {
            zIsLoaded = this.zzVj.isLoaded();
        }
        return zIsLoaded;
    }

    @Override
    public void pause() {
        zzf(null);
    }

    @Override
    public void resume() {
        zzg(null);
    }

    @Override
    public void setUserId(String str) {
        zzpk.zzbh("RewardedVideoAd.setUserId() is deprecated. Please do not call this method.");
    }

    @Override
    public void show() {
        synchronized (this.zzrJ) {
            this.zzVj.zzjF();
        }
    }

    @Override
    public void zza(zznw zznwVar) {
        synchronized (this.zzrJ) {
            this.zzVj.zza(zznwVar);
        }
    }

    @Override
    public void zza(zzoa zzoaVar) {
        synchronized (this.zzrJ) {
            this.zzVj.zza(zzoaVar);
        }
    }

    @Override
    public void zzf(IObjectWrapper iObjectWrapper) {
        synchronized (this.zzrJ) {
            this.zzVj.pause();
        }
    }

    @Override
    public void zzg(IObjectWrapper iObjectWrapper) {
        Context context;
        synchronized (this.zzrJ) {
            if (iObjectWrapper == null) {
                context = null;
            } else {
                try {
                    context = (Context) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
                } catch (Exception e) {
                    zzpk.zzc("Unable to extract updated context.", e);
                }
            }
            if (context != null) {
                this.zzVj.onContextChanged(context);
            }
            this.zzVj.resume();
        }
    }

    @Override
    public void zzh(IObjectWrapper iObjectWrapper) {
        synchronized (this.zzrJ) {
            this.zzVj.destroy();
        }
    }
}
