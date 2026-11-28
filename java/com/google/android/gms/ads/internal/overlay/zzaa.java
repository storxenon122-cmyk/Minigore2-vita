package com.google.android.gms.ads.internal.overlay;

import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpo;

@zzme
class zzaa implements Runnable {
    private zzl zzPi;
    private boolean zzxK = false;

    zzaa(zzl zzlVar) {
        this.zzPi = zzlVar;
    }

    private void zziz() {
        zzpo.zzXC.removeCallbacks(this);
        zzpo.zzXC.postDelayed(this, 250L);
    }

    public void pause() {
        this.zzxK = true;
    }

    public void resume() {
        this.zzxK = false;
        zziz();
    }

    @Override
    public void run() {
        if (this.zzxK) {
            return;
        }
        this.zzPi.zzid();
        zziz();
    }
}
