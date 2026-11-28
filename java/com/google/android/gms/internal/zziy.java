package com.google.android.gms.internal;

import android.os.RemoteException;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzep;
import java.util.Random;

@zzme
class zziy {

    @Nullable
    zzev zzIV;

    @Nullable
    zzle zzIW;

    @Nullable
    zzgp zzIX;

    @Nullable
    zzeo zzIY;

    @Nullable
    zznw zzIZ;

    @Nullable
    zzep zztk;

    private static class zza extends zzep.zza {
        private final zzep zzJa;

        class 1 implements Runnable {
            1(zza zzaVar) {
            }

            @Override
            public void run() {
                com.google.android.gms.ads.internal.zzw.zzdb().zzgv();
            }
        }

        zza(zzep zzepVar) {
            this.zzJa = zzepVar;
        }

        @Override
        public void onAdClosed() throws RemoteException {
            zzjc zzjcVarZzgC = zzjc.zzgC();
            float fFloatValue = ((Float) zzgd.zzDm.get()).floatValue();
            if (zzjcVarZzgC.zzgI() + zzjcVarZzgC.zzgH() <= zzjcVarZzgC.zzgJ() * fFloatValue || Float.isNaN(fFloatValue)) {
                int iIntValue = ((Integer) zzgd.zzDk.get()).intValue();
                int iIntValue2 = ((Integer) zzgd.zzDl.get()).intValue();
                if (iIntValue <= 0 || iIntValue2 < 0) {
                    com.google.android.gms.ads.internal.zzw.zzdb().zzgv();
                } else {
                    zzpo.zzXC.postDelayed(new 1(this), new Random().nextInt(iIntValue2 + 1) + iIntValue);
                }
            }
            this.zzJa.onAdClosed();
        }

        @Override
        public void onAdFailedToLoad(int i) throws RemoteException {
            this.zzJa.onAdFailedToLoad(i);
        }

        @Override
        public void onAdLeftApplication() throws RemoteException {
            this.zzJa.onAdLeftApplication();
        }

        @Override
        public void onAdLoaded() throws RemoteException {
            this.zzJa.onAdLoaded();
        }

        @Override
        public void onAdOpened() throws RemoteException {
            this.zzJa.onAdOpened();
        }
    }

    zziy() {
    }

    void zzc(com.google.android.gms.ads.internal.zzm zzmVar) {
        if (this.zztk != null) {
            zzmVar.zza(new zza(this.zztk));
        }
        if (this.zzIV != null) {
            zzmVar.zza(this.zzIV);
        }
        if (this.zzIW != null) {
            zzmVar.zza(this.zzIW);
        }
        if (this.zzIX != null) {
            zzmVar.zza(this.zzIX);
        }
        if (this.zzIY != null) {
            zzmVar.zza(this.zzIY);
        }
        if (this.zzIZ != null) {
            zzmVar.zza(this.zzIZ);
        }
    }
}
