package com.google.android.gms.internal;

@zzme
public class zziq extends zzpj {
    final zzqw zzIs;
    final zzis zzIw;
    private final String zzIx;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            com.google.android.gms.ads.internal.zzw.zzdj().zzb(zziq.this);
        }
    }

    zziq(zzqw zzqwVar, zzis zzisVar, String str) {
        this.zzIs = zzqwVar;
        this.zzIw = zzisVar;
        this.zzIx = str;
        com.google.android.gms.ads.internal.zzw.zzdj().zza(this);
    }

    @Override
    public void onStop() {
        this.zzIw.abort();
    }

    @Override
    public void zzco() {
        try {
            this.zzIw.zzad(this.zzIx);
        } finally {
            zzpo.zzXC.post(new 1());
        }
    }
}
