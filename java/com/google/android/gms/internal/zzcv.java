package com.google.android.gms.internal;

import java.util.Map;
import org.json.JSONObject;

@zzme
public class zzcv implements zzcx {
    private final zzct zzwG;
    private final zzjj zzwH;
    private final zzid zzwI = new 1();
    private final zzid zzwJ = new 2();
    private final zzid zzwK = new 3();

    class 1 implements zzid {
        1() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzcv.zza(zzcv.this).zzb(zzqwVar, map);
        }
    }

    class 2 implements zzid {
        2() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzcv.zza(zzcv.this).zza(zzcv.this, map);
        }
    }

    class 3 implements zzid {
        3() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzcv.zza(zzcv.this).zzc(map);
        }
    }

    public zzcv(zzct zzctVar, zzjj zzjjVar) {
        this.zzwG = zzctVar;
        this.zzwH = zzjjVar;
        zzc(this.zzwH);
        String strValueOf = String.valueOf(this.zzwG.zzdR().zzdC());
        zzpk.zzbf(strValueOf.length() != 0 ? "Custom JS tracking ad unit: ".concat(strValueOf) : new String("Custom JS tracking ad unit: "));
    }

    static zzct zza(zzcv zzcvVar) {
        return zzcvVar.zzwG;
    }

    void zzc(zzjj zzjjVar) {
        zzjjVar.zza("/updateActiveView", this.zzwI);
        zzjjVar.zza("/untrackActiveViewUnit", this.zzwJ);
        zzjjVar.zza("/visibilityChanged", this.zzwK);
    }

    @Override
    public void zzc(JSONObject jSONObject, boolean z) {
        if (z) {
            this.zzwG.zzb(this);
        } else {
            this.zzwH.zza("AFMA_updateActiveView", jSONObject);
        }
    }

    void zzd(zzjj zzjjVar) {
        zzjjVar.zzb("/visibilityChanged", this.zzwK);
        zzjjVar.zzb("/untrackActiveViewUnit", this.zzwJ);
        zzjjVar.zzb("/updateActiveView", this.zzwI);
    }

    @Override
    public boolean zzdV() {
        return true;
    }

    @Override
    public void zzdW() {
        zzd(this.zzwH);
    }
}
