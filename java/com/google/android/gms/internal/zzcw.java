package com.google.android.gms.internal;

import com.google.android.gms.internal.zzji;
import com.google.android.gms.internal.zzqp;
import java.util.Map;
import org.json.JSONObject;

@zzme
public class zzcw implements zzcx {
    private final zzct zzwG;
    private zzji.zzc zzwM;
    private boolean zzwN;
    private final zzid zzwI = new 5();
    private final zzid zzwJ = new 6();
    private final zzid zzwK = new 7();
    private final zzid zzwO = new 8();

    class 1 implements zzqp.zzc<zzjj> {
        1() {
        }

        @Override
        public void zzd(zzjj zzjjVar) {
            zzcw.zza(zzcw.this, true);
            zzcw.this.zzc(zzjjVar);
        }
    }

    class 2 implements zzqp.zza {
        2() {
        }

        @Override
        public void run() {
            zzcw.zza(zzcw.this).zzb(zzcw.this);
        }
    }

    class 3 implements zzqp.zzc<zzjj> {
        final JSONObject zzwQ;

        3(zzcw zzcwVar, JSONObject jSONObject) {
            this.zzwQ = jSONObject;
        }

        @Override
        public void zzd(zzjj zzjjVar) {
            zzjjVar.zza("AFMA_updateActiveView", this.zzwQ);
        }
    }

    class 4 implements zzqp.zzc<zzjj> {
        4() {
        }

        @Override
        public void zzd(zzjj zzjjVar) {
            zzcw.this.zzd(zzjjVar);
        }
    }

    class 5 implements zzid {
        5() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (zzcw.zza(zzcw.this).zzb(map)) {
                zzcw.zza(zzcw.this).zzb(zzqwVar, map);
            }
        }
    }

    class 6 implements zzid {
        6() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (zzcw.zza(zzcw.this).zzb(map)) {
                zzcw.zza(zzcw.this).zza(zzcw.this, map);
            }
        }
    }

    class 7 implements zzid {
        7() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (zzcw.zza(zzcw.this).zzb(map)) {
                zzcw.zza(zzcw.this).zzc(map);
            }
        }
    }

    class 8 implements zzid {
        8() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (zzcw.zza(zzcw.this).zzb(map)) {
                zzic.zzHS.zza(zzqwVar, map);
            }
        }
    }

    public zzcw(zzct zzctVar, zzji zzjiVar) {
        this.zzwG = zzctVar;
        this.zzwM = zzjiVar.zzgO();
        this.zzwM.zza(new 1(), new 2());
        String strValueOf = String.valueOf(this.zzwG.zzdR().zzdC());
        zzpk.zzbf(strValueOf.length() != 0 ? "Core JS tracking ad unit: ".concat(strValueOf) : new String("Core JS tracking ad unit: "));
    }

    static zzct zza(zzcw zzcwVar) {
        return zzcwVar.zzwG;
    }

    static boolean zza(zzcw zzcwVar, boolean z) {
        zzcwVar.zzwN = z;
        return z;
    }

    void zzc(zzjj zzjjVar) {
        zzjjVar.zza("/updateActiveView", this.zzwI);
        zzjjVar.zza("/untrackActiveViewUnit", this.zzwJ);
        zzjjVar.zza("/visibilityChanged", this.zzwK);
        if (com.google.android.gms.ads.internal.zzw.zzdl().zzjQ()) {
            zzjjVar.zza("/logScionEvent", this.zzwO);
        }
    }

    @Override
    public void zzc(JSONObject jSONObject, boolean z) {
        this.zzwM.zza(new 3(this, jSONObject), new zzqp.zzb());
    }

    void zzd(zzjj zzjjVar) {
        zzjjVar.zzb("/visibilityChanged", this.zzwK);
        zzjjVar.zzb("/untrackActiveViewUnit", this.zzwJ);
        zzjjVar.zzb("/updateActiveView", this.zzwI);
        if (com.google.android.gms.ads.internal.zzw.zzdl().zzjQ()) {
            zzjjVar.zzb("/logScionEvent", this.zzwO);
        }
    }

    @Override
    public boolean zzdV() {
        return this.zzwN;
    }

    @Override
    public void zzdW() {
        this.zzwM.zza(new 4(), new zzqp.zzb());
        this.zzwM.release();
    }
}
