package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzjv;
import com.google.android.gms.internal.zzkc;

@zzme
public final class zzjt extends zzkc.zza {
    private zzjv.zza zzKU;
    private zzjs zzKV;
    private final Object zzrJ = new Object();

    @Override
    public void onAdClicked() {
        synchronized (this.zzrJ) {
            if (this.zzKV != null) {
                this.zzKV.zzbP();
            }
        }
    }

    @Override
    public void onAdClosed() {
        synchronized (this.zzrJ) {
            if (this.zzKV != null) {
                this.zzKV.zzbQ();
            }
        }
    }

    @Override
    public void onAdFailedToLoad(int i) {
        synchronized (this.zzrJ) {
            if (this.zzKU != null) {
                this.zzKU.zzF(i == 3 ? 1 : 2);
                this.zzKU = null;
            }
        }
    }

    @Override
    public void onAdImpression() {
        synchronized (this.zzrJ) {
            if (this.zzKV != null) {
                this.zzKV.zzbU();
            }
        }
    }

    @Override
    public void onAdLeftApplication() {
        synchronized (this.zzrJ) {
            if (this.zzKV != null) {
                this.zzKV.zzbR();
            }
        }
    }

    @Override
    public void onAdLoaded() {
        synchronized (this.zzrJ) {
            if (this.zzKU != null) {
                this.zzKU.zzF(0);
                this.zzKU = null;
            } else {
                if (this.zzKV != null) {
                    this.zzKV.zzbT();
                }
            }
        }
    }

    @Override
    public void onAdOpened() {
        synchronized (this.zzrJ) {
            if (this.zzKV != null) {
                this.zzKV.zzbS();
            }
        }
    }

    public void zza(@Nullable zzjs zzjsVar) {
        synchronized (this.zzrJ) {
            this.zzKV = zzjsVar;
        }
    }

    public void zza(zzjv.zza zzaVar) {
        synchronized (this.zzrJ) {
            this.zzKU = zzaVar;
        }
    }

    @Override
    public void zza(zzkd zzkdVar) {
        synchronized (this.zzrJ) {
            if (this.zzKU != null) {
                this.zzKU.zza(0, zzkdVar);
                this.zzKU = null;
            } else {
                if (this.zzKV != null) {
                    this.zzKV.zzbT();
                }
            }
        }
    }
}
