package com.google.android.gms.internal;

import com.google.android.gms.internal.zzji;
import java.util.Map;
import java.util.concurrent.Future;

@zzme
public final class zzne {
    private String zzOV;
    private String zzTK;
    zzji.zzc zzTM;
    private final Object zzrJ = new Object();
    private zzqj zzTL = new zzqj();
    public final zzid zzTN = new 1();
    public final zzid zzTO = new 2();
    public final zzid zzTP = new 3();

    class 1 implements zzid {
        1() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            synchronized (zzne.zza(zzne.this)) {
                if (zzne.zzb(zzne.this).isDone()) {
                    return;
                }
                if (zzne.zzc(zzne.this).equals(map.get("request_id"))) {
                    zznh zznhVar = new zznh(1, map);
                    String strValueOf = String.valueOf(zznhVar.getType());
                    String strValueOf2 = String.valueOf(zznhVar.zzjx());
                    zzpk.zzbh(new StringBuilder(String.valueOf(strValueOf).length() + 24 + String.valueOf(strValueOf2).length()).append("Invalid ").append(strValueOf).append(" request error: ").append(strValueOf2).toString());
                    zzne.zzb(zzne.this).zzh(zznhVar);
                }
            }
        }
    }

    class 2 implements zzid {
        2() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            synchronized (zzne.zza(zzne.this)) {
                if (zzne.zzb(zzne.this).isDone()) {
                    return;
                }
                zznh zznhVar = new zznh(-2, map);
                if (zzne.zzc(zzne.this).equals(zznhVar.getRequestId())) {
                    String url = zznhVar.getUrl();
                    if (url == null) {
                        zzpk.zzbh("URL missing in loadAdUrl GMSG.");
                        return;
                    }
                    if (url.contains("%40mediation_adapters%40")) {
                        String strReplaceAll = url.replaceAll("%40mediation_adapters%40", zzpi.zzc(zzqwVar.getContext(), (String) map.get("check_adapters"), zzne.zzd(zzne.this)));
                        zznhVar.setUrl(strReplaceAll);
                        String strValueOf = String.valueOf(strReplaceAll);
                        zzpk.v(strValueOf.length() != 0 ? "Ad request URL modified to ".concat(strValueOf) : new String("Ad request URL modified to "));
                    }
                    zzne.zzb(zzne.this).zzh(zznhVar);
                }
            }
        }
    }

    class 3 implements zzid {
        3() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            synchronized (zzne.zza(zzne.this)) {
                if (zzne.zzb(zzne.this).isDone()) {
                    return;
                }
                zznh zznhVar = new zznh(-2, map);
                if (zzne.zzc(zzne.this).equals(zznhVar.getRequestId())) {
                    zzne.zzb(zzne.this).zzh(zznhVar);
                }
            }
        }
    }

    public zzne(String str, String str2) {
        this.zzTK = str2;
        this.zzOV = str;
    }

    static Object zza(zzne zzneVar) {
        return zzneVar.zzrJ;
    }

    static zzqj zzb(zzne zzneVar) {
        return zzneVar.zzTL;
    }

    static String zzc(zzne zzneVar) {
        return zzneVar.zzOV;
    }

    static String zzd(zzne zzneVar) {
        return zzneVar.zzTK;
    }

    public void zzb(zzji.zzc zzcVar) {
        this.zzTM = zzcVar;
    }

    public zzji.zzc zzjv() {
        return this.zzTM;
    }

    public Future zzjw() {
        return this.zzTL;
    }
}
