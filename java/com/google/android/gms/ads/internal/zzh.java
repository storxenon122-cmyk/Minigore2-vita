package com.google.android.gms.ads.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzid;
import com.google.android.gms.internal.zzji;
import com.google.android.gms.internal.zzjj;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpd;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import com.google.android.gms.internal.zzqp;
import com.google.android.gms.internal.zzqw;
import java.util.Map;
import org.json.JSONObject;

@zzme
public class zzh {
    private Context mContext;
    private final Object zzrJ = new Object();

    class 1 implements zzid {
        final Runnable zzsY;

        1(Runnable runnable) {
            this.zzsY = runnable;
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzqwVar.zzb("/appSettingsFetched", this);
            synchronized (zzh.zza(zzh.this)) {
                if (map != null) {
                    if ("true".equalsIgnoreCase((String) map.get("isSuccessful"))) {
                        zzw.zzcQ().zzn(zzh.zzb(zzh.this), (String) map.get("appSettingsJson"));
                        try {
                            if (this.zzsY != null) {
                                this.zzsY.run();
                            }
                        } catch (Throwable th) {
                            zzw.zzcQ().zza(th, "ConfigLoader.maybeFetchNewAppSettings");
                            zzpk.zzc("ConfigLoader post task failed.", th);
                        }
                    }
                }
            }
        }
    }

    class 2 implements Runnable {
        final zzji zzta;
        final zzid zztb;
        final String zztc;
        final String zztd;
        final boolean zzte;
        final Context zztf;

        class 1 implements zzqp.zzc<zzjj> {
            1() {
            }

            @Override
            public void zzd(zzjj zzjjVar) {
                zzjjVar.zza("/appSettingsFetched", 2.this.zztb);
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(2.this.zztc)) {
                        jSONObject.put("app_id", 2.this.zztc);
                    } else if (!TextUtils.isEmpty(2.this.zztd)) {
                        jSONObject.put("ad_unit_id", 2.this.zztd);
                    }
                    jSONObject.put("is_init", 2.this.zzte);
                    jSONObject.put("pn", 2.this.zztf.getPackageName());
                    zzjjVar.zza("AFMA_fetchAppSettings", jSONObject);
                } catch (Exception e) {
                    zzjjVar.zzb("/appSettingsFetched", 2.this.zztb);
                    zzpk.zzb("Error requesting application settings", e);
                }
            }
        }

        2(zzh zzhVar, zzji zzjiVar, zzid zzidVar, String str, String str2, boolean z, Context context) {
            this.zzta = zzjiVar;
            this.zztb = zzidVar;
            this.zztc = str;
            this.zztd = str2;
            this.zzte = z;
            this.zztf = context;
        }

        @Override
        public void run() {
            this.zzta.zzgO().zza(new 1(), new zzqp.zzb());
        }
    }

    static Object zza(zzh zzhVar) {
        return zzhVar.zzrJ;
    }

    private static boolean zza(@Nullable zzpd zzpdVar) {
        if (zzpdVar == null) {
            return true;
        }
        return (((zzw.zzcS().currentTimeMillis() - zzpdVar.zzkb()) > ((Long) zzgd.zzEL.get()).longValue() ? 1 : ((zzw.zzcS().currentTimeMillis() - zzpdVar.zzkb()) == ((Long) zzgd.zzEL.get()).longValue() ? 0 : -1)) > 0) || !zzpdVar.zzkc();
    }

    static Context zzb(zzh zzhVar) {
        return zzhVar.mContext;
    }

    public void zza(Context context, zzqh zzqhVar, String str, zzpd zzpdVar) {
        zza(context, zzqhVar, false, zzpdVar, zzpdVar != null ? null : zzpdVar.zzke(), str, null);
    }

    public void zza(Context context, zzqh zzqhVar, String str, @Nullable Runnable runnable) {
        zza(context, zzqhVar, true, null, str, null, runnable);
    }

    void zza(Context context, zzqh zzqhVar, boolean z, @Nullable zzpd zzpdVar, String str, @Nullable String str2, @Nullable Runnable runnable) {
        if (zza(zzpdVar)) {
            if (context == null) {
                zzpk.zzbh("Context not provided to fetch application settings");
                return;
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                zzpk.zzbh("App settings could not be fetched. Required parameters missing");
                return;
            }
            this.mContext = context;
            zzpo.zzXC.post(new 2(this, zzw.zzcM().zzd(context, zzqhVar), new 1(runnable), str, str2, z, context));
        }
    }
}
