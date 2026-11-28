package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.zzak;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class zzj extends zzdj {
    private static final String ID = com.google.android.gms.internal.zzah.ARBITRARY_PIXEL.toString();
    private static final String URL = com.google.android.gms.internal.zzai.URL.toString();
    private static final String zzbEO = com.google.android.gms.internal.zzai.ADDITIONAL_PARAMS.toString();
    private static final String zzbEP = com.google.android.gms.internal.zzai.UNREPEATABLE.toString();
    static final String zzbEQ;
    private static final Set zzbER;
    private final Context mContext;
    private final zza zzbES;

    class 1 implements zza {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public zzat zzQc() {
            return zzaa.zzbT(this.zztf);
        }
    }

    public interface zza {
        zzat zzQc();
    }

    static {
        String str = ID;
        zzbEQ = new StringBuilder(String.valueOf(str).length() + 17).append("gtm_").append(str).append("_unrepeatable").toString();
        zzbER = new HashSet();
    }

    public zzj(Context context) {
        this(context, new 1(context));
    }

    zzj(Context context, zza zzaVar) {
        super(ID, URL);
        this.zzbES = zzaVar;
        this.mContext = context;
    }

    private synchronized boolean zzgO(String str) {
        boolean z = true;
        synchronized (this) {
            if (!zzgQ(str)) {
                if (zzgP(str)) {
                    zzbER.add(str);
                } else {
                    z = false;
                }
            }
        }
        return z;
    }

    @Override
    public void zzab(Map map) {
        String strZze = map.get(zzbEP) != null ? zzdl.zze((zzak.zza) map.get(zzbEP)) : null;
        if (strZze == null || !zzgO(strZze)) {
            Uri.Builder builderBuildUpon = Uri.parse(zzdl.zze((zzak.zza) map.get(URL))).buildUpon();
            zzak.zza zzaVar = (zzak.zza) map.get(zzbEO);
            if (zzaVar != null) {
                Object objZzj = zzdl.zzj(zzaVar);
                if (!(objZzj instanceof List)) {
                    String strValueOf = String.valueOf(builderBuildUpon.build().toString());
                    zzbo.e(strValueOf.length() != 0 ? "ArbitraryPixel: additional params not a list: not sending partial hit: ".concat(strValueOf) : new String("ArbitraryPixel: additional params not a list: not sending partial hit: "));
                    return;
                }
                for (Object obj : (List) objZzj) {
                    if (!(obj instanceof Map)) {
                        String strValueOf2 = String.valueOf(builderBuildUpon.build().toString());
                        zzbo.e(strValueOf2.length() != 0 ? "ArbitraryPixel: additional params contains non-map: not sending partial hit: ".concat(strValueOf2) : new String("ArbitraryPixel: additional params contains non-map: not sending partial hit: "));
                        return;
                    } else {
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            builderBuildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                        }
                    }
                }
            }
            String string = builderBuildUpon.build().toString();
            this.zzbES.zzQc().zzhf(string);
            String strValueOf3 = String.valueOf(string);
            zzbo.v(strValueOf3.length() != 0 ? "ArbitraryPixel: url = ".concat(strValueOf3) : new String("ArbitraryPixel: url = "));
            if (strZze != null) {
                synchronized (zzj.class) {
                    zzbER.add(strZze);
                    zzdd.zzd(this.mContext, zzbEQ, strZze, "true");
                }
            }
        }
    }

    boolean zzgP(String str) {
        return this.mContext.getSharedPreferences(zzbEQ, 0).contains(str);
    }

    boolean zzgQ(String str) {
        return zzbER.contains(str);
    }
}
