package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzal {
    private static void zza(DataLayer dataLayer, zzaj.zzd zzdVar) {
        for (zzak.zza zzaVar : zzdVar.zzkA) {
            
            throw new UnsupportedOperationException("Method not generated: com.google.android.gms.tagmanager.zzal.zza(com.google.android.gms.tagmanager.DataLayer, com.google.android.gms.internal.zzaj$zzd):void");
        }

        public static void zza(DataLayer dataLayer, zzaj.zzi zziVar) {
            if (zziVar.zzlp == null) {
                zzbo.zzbh("supplemental missing experimentSupplemental");
                return;
            }
            zza(dataLayer, zziVar.zzlp);
            zzb(dataLayer, zziVar.zzlp);
            zzc(dataLayer, zziVar.zzlp);
        }

        private static void zzb(DataLayer dataLayer, zzaj.zzd zzdVar) {
            for (zzak.zza zzaVar : zzdVar.zzkz) {
                Map mapZzc = zzc(zzaVar);
                if (mapZzc != null) {
                    dataLayer.push(mapZzc);
                }
            }
        }

        private static Map zzc(zzak.zza zzaVar) {
            Object objZzj = zzdl.zzj(zzaVar);
            if (objZzj instanceof Map) {
                return (Map) objZzj;
            }
            String strValueOf = String.valueOf(objZzj);
            zzbo.zzbh(new StringBuilder(String.valueOf(strValueOf).length() + 36).append("value: ").append(strValueOf).append(" is not a map value, ignored.").toString());
            return null;
        }

        private static void zzc(DataLayer dataLayer, zzaj.zzd zzdVar) {
            Map mapZzo;
            Object obj;
            for (zzaj.zzc zzcVar : zzdVar.zzkB) {
                if (zzcVar.zzaB == null) {
                    zzbo.zzbh("GaExperimentRandom: No key");
                } else {
                    Object objValueOf = dataLayer.get(zzcVar.zzaB);
                    Long lValueOf = !(objValueOf instanceof Number) ? null : Long.valueOf(((Number) objValueOf).longValue());
                    long j = zzcVar.zzkv;
                    long j2 = zzcVar.zzkw;
                    if (zzcVar.zzkx && lValueOf != null && lValueOf.longValue() >= j && lValueOf.longValue() <= j2) {
                        dataLayer.zzha(zzcVar.zzaB);
                        mapZzo = dataLayer.zzo(zzcVar.zzaB, objValueOf);
                        if (zzcVar.zzky > 0) {
                            if (mapZzo.containsKey("gtm")) {
                                obj = mapZzo.get("gtm");
                                if (obj instanceof Map) {
                                    ((Map) obj).put("lifetime", Long.valueOf(zzcVar.zzky));
                                } else {
                                    zzbo.zzbh("GaExperimentRandom: gtm not a map");
                                }
                            } else {
                                mapZzo.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zzcVar.zzky)));
                            }
                        }
                        dataLayer.push(mapZzo);
                    } else if (j <= j2) {
                        objValueOf = Long.valueOf(Math.round((Math.random() * (j2 - j)) + j));
                        dataLayer.zzha(zzcVar.zzaB);
                        mapZzo = dataLayer.zzo(zzcVar.zzaB, objValueOf);
                        if (zzcVar.zzky > 0) {
                            if (mapZzo.containsKey("gtm")) {
                                mapZzo.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zzcVar.zzky)));
                            } else {
                                obj = mapZzo.get("gtm");
                                if (obj instanceof Map) {
                                    ((Map) obj).put("lifetime", Long.valueOf(zzcVar.zzky));
                                } else {
                                    zzbo.zzbh("GaExperimentRandom: gtm not a map");
                                }
                            }
                        }
                        dataLayer.push(mapZzo);
                    } else {
                        zzbo.zzbh("GaExperimentRandom: random range invalid");
                    }
                }
            }
        }
    }
