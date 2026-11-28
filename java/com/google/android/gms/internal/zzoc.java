package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.reward.RewardedVideoAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;

@zzme
public class zzoc implements RewardedVideoAd {
    private final Context mContext;
    private final zznu zzVq;
    private RewardedVideoAdListener zzcJ;
    private final Object zzrJ = new Object();

    public zzoc(Context context, zznu zznuVar) {
        this.zzVq = zznuVar;
        this.mContext = context;
    }

    @Override
    public void destroy() {
        destroy(null);
    }

    @Override
    public void destroy(Context context) {
        synchronized (this.zzrJ) {
            if (this.zzVq == null) {
                return;
            }
            try {
                this.zzVq.zzh(com.google.android.gms.dynamic.zzd.zzA(context));
            } catch (RemoteException e) {
                zzqf.zzc("Could not forward destroy to RewardedVideoAd", e);
            }
        }
    }

    @Override
    public RewardedVideoAdListener getRewardedVideoAdListener() {
        RewardedVideoAdListener rewardedVideoAdListener;
        synchronized (this.zzrJ) {
            rewardedVideoAdListener = this.zzcJ;
        }
        return rewardedVideoAdListener;
    }

    @Override
    public String getUserId() {
        zzqf.zzbh("RewardedVideoAd.getUserId() is deprecated. Please do not call this method.");
        return null;
    }

    @Override
    public boolean isLoaded() {
        boolean zIsLoaded = false;
        synchronized (this.zzrJ) {
            try {
                if (this.zzVq != null) {
                    try {
                        zIsLoaded = this.zzVq.isLoaded();
                    } catch (RemoteException e) {
                        zzqf.zzc("Could not forward isLoaded to RewardedVideoAd", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIsLoaded;
    }

    @Override
    public void loadAd(String str, AdRequest adRequest) {
        synchronized (this.zzrJ) {
            if (this.zzVq == null) {
                return;
            }
            try {
                this.zzVq.zza(zzef.zzeD().zza(this.mContext, adRequest.zzbp(), str));
            } catch (RemoteException e) {
                zzqf.zzc("Could not forward loadAd to RewardedVideoAd", e);
            }
        }
    }

    @Override
    public void pause() {
        pause(null);
    }

    @Override
    public void pause(Context context) {
        synchronized (this.zzrJ) {
            if (this.zzVq == null) {
                return;
            }
            try {
                this.zzVq.zzf(com.google.android.gms.dynamic.zzd.zzA(context));
            } catch (RemoteException e) {
                zzqf.zzc("Could not forward pause to RewardedVideoAd", e);
            }
        }
    }

    @Override
    public void resume() {
        resume(null);
    }

    @Override
    public void resume(Context context) {
        synchronized (this.zzrJ) {
            if (this.zzVq == null) {
                return;
            }
            try {
                this.zzVq.zzg(com.google.android.gms.dynamic.zzd.zzA(context));
            } catch (RemoteException e) {
                zzqf.zzc("Could not forward resume to RewardedVideoAd", e);
            }
        }
    }

    @Override
    public void setRewardedVideoAdListener(RewardedVideoAdListener rewardedVideoAdListener) {
        synchronized (this.zzrJ) {
            this.zzcJ = rewardedVideoAdListener;
            if (this.zzVq != null) {
                try {
                    this.zzVq.zza(new zznz(rewardedVideoAdListener));
                } catch (RemoteException e) {
                    zzqf.zzc("Could not forward setRewardedVideoAdListener to RewardedVideoAd", e);
                }
            }
        }
    }

    @Override
    public void setUserId(String str) {
        zzqf.zzbh("RewardedVideoAd.setUserId() is deprecated. Please do not call this method.");
    }

    @Override
    public void show() {
        synchronized (this.zzrJ) {
            if (this.zzVq == null) {
                return;
            }
            try {
                this.zzVq.show();
            } catch (RemoteException e) {
                zzqf.zzc("Could not forward show to RewardedVideoAd", e);
            }
        }
    }
}
