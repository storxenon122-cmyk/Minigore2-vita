package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzrk;
import com.google.android.gms.internal.zzrl;
import com.google.android.gms.internal.zzrm;
import com.google.android.gms.internal.zzrn;
import com.google.android.gms.internal.zzro;
import com.google.android.gms.internal.zzrp;
import com.google.android.gms.internal.zzrq;
import com.google.android.gms.internal.zzrr;
import com.google.android.gms.internal.zzrs;
import com.google.android.gms.internal.zzrt;
import com.google.android.gms.internal.zzru;
import com.google.android.gms.internal.zzrv;
import com.google.android.gms.internal.zzrw;
import com.google.android.gms.internal.zzrz;
import com.google.android.gms.internal.zzsb;
import com.google.android.gms.internal.zzsc;
import com.google.android.gms.internal.zzse;
import com.google.android.gms.internal.zzsz;
import com.google.android.gms.internal.zztm;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class zzb extends zzrz implements zzi {
    private static DecimalFormat zzabr;
    private final zzsc zzabn;
    private final String zzabs;
    private final Uri zzabt;
    private final boolean zzabu;
    private final boolean zzabv;

    public zzb(zzsc zzscVar, String str) {
        this(zzscVar, str, true, false);
    }

    public zzb(zzsc zzscVar, String str, boolean z, boolean z2) {
        super(zzscVar);
        zzac.zzdr(str);
        this.zzabn = zzscVar;
        this.zzabs = str;
        this.zzabu = z;
        this.zzabv = z2;
        this.zzabt = zzbq(this.zzabs);
    }

    private static String zzR(Map map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    private static void zza(Map map, String str, double d) {
        if (d != 0.0d) {
            map.put(str, zzb(d));
        }
    }

    private static void zza(Map map, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        map.put(str, new StringBuilder(23).append(i).append("x").append(i2).toString());
    }

    private static void zza(Map map, String str, boolean z) {
        if (z) {
            map.put(str, "1");
        }
    }

    static String zzb(double d) {
        if (zzabr == null) {
            zzabr = new DecimalFormat("0.######");
        }
        return zzabr.format(d);
    }

    private static void zzb(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    static Uri zzbq(String str) {
        zzac.zzdr(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        return builder.build();
    }

    public static Map zzc(zze zzeVar) {
        HashMap map = new HashMap();
        zzro zzroVar = (zzro) zzeVar.zza(zzro.class);
        if (zzroVar != null) {
            for (Map.Entry entry : zzroVar.zznj().entrySet()) {
                String strZzi = zzi(entry.getValue());
                if (strZzi != null) {
                    map.put((String) entry.getKey(), strZzi);
                }
            }
        }
        zzrt zzrtVar = (zzrt) zzeVar.zza(zzrt.class);
        if (zzrtVar != null) {
            zzb(map, "t", zzrtVar.zznu());
            zzb(map, "cid", zzrtVar.zzmy());
            zzb(map, "uid", zzrtVar.getUserId());
            zzb(map, "sc", zzrtVar.zznx());
            zza(map, "sf", zzrtVar.zznz());
            zza(map, "ni", zzrtVar.zzny());
            zzb(map, "adid", zzrtVar.zznv());
            zza(map, "ate", zzrtVar.zznw());
        }
        zzru zzruVar = (zzru) zzeVar.zza(zzru.class);
        if (zzruVar != null) {
            zzb(map, "cd", zzruVar.zznB());
            zza(map, "a", zzruVar.zznC());
            zzb(map, "dr", zzruVar.zznD());
        }
        zzrr zzrrVar = (zzrr) zzeVar.zza(zzrr.class);
        if (zzrrVar != null) {
            zzb(map, "ec", zzrrVar.getCategory());
            zzb(map, "ea", zzrrVar.getAction());
            zzb(map, "el", zzrrVar.getLabel());
            zza(map, "ev", zzrrVar.getValue());
        }
        zzrl zzrlVar = (zzrl) zzeVar.zza(zzrl.class);
        if (zzrlVar != null) {
            zzb(map, "cn", zzrlVar.getName());
            zzb(map, "cs", zzrlVar.getSource());
            zzb(map, "cm", zzrlVar.zznb());
            zzb(map, "ck", zzrlVar.zznc());
            zzb(map, "cc", zzrlVar.getContent());
            zzb(map, "ci", zzrlVar.getId());
            zzb(map, "anid", zzrlVar.zznd());
            zzb(map, "gclid", zzrlVar.zzne());
            zzb(map, "dclid", zzrlVar.zznf());
            zzb(map, "aclid", zzrlVar.zzng());
        }
        zzrs zzrsVar = (zzrs) zzeVar.zza(zzrs.class);
        if (zzrsVar != null) {
            zzb(map, "exd", zzrsVar.getDescription());
            zza(map, "exf", zzrsVar.zznt());
        }
        zzrv zzrvVar = (zzrv) zzeVar.zza(zzrv.class);
        if (zzrvVar != null) {
            zzb(map, "sn", zzrvVar.zznE());
            zzb(map, "sa", zzrvVar.getAction());
            zzb(map, "st", zzrvVar.getTarget());
        }
        zzrw zzrwVar = (zzrw) zzeVar.zza(zzrw.class);
        if (zzrwVar != null) {
            zzb(map, "utv", zzrwVar.zznF());
            zza(map, "utt", zzrwVar.getTimeInMillis());
            zzb(map, "utc", zzrwVar.getCategory());
            zzb(map, "utl", zzrwVar.getLabel());
        }
        zzrm zzrmVar = (zzrm) zzeVar.zza(zzrm.class);
        if (zzrmVar != null) {
            for (Map.Entry entry2 : zzrmVar.zznh().entrySet()) {
                String strZzao = zzc.zzao(((Integer) entry2.getKey()).intValue());
                if (!TextUtils.isEmpty(strZzao)) {
                    map.put(strZzao, (String) entry2.getValue());
                }
            }
        }
        zzrn zzrnVar = (zzrn) zzeVar.zza(zzrn.class);
        if (zzrnVar != null) {
            for (Map.Entry entry3 : zzrnVar.zzni().entrySet()) {
                String strZzaq = zzc.zzaq(((Integer) entry3.getKey()).intValue());
                if (!TextUtils.isEmpty(strZzaq)) {
                    map.put(strZzaq, zzb(((Double) entry3.getValue()).doubleValue()));
                }
            }
        }
        zzrq zzrqVar = (zzrq) zzeVar.zza(zzrq.class);
        if (zzrqVar != null) {
            ProductAction productActionZznp = zzrqVar.zznp();
            if (productActionZznp != null) {
                for (Map.Entry entry4 : productActionZznp.build().entrySet()) {
                    if (((String) entry4.getKey()).startsWith("&")) {
                        map.put(((String) entry4.getKey()).substring(1), (String) entry4.getValue());
                    } else {
                        map.put((String) entry4.getKey(), (String) entry4.getValue());
                    }
                }
            }
            Iterator it = zzrqVar.zzns().iterator();
            int i = 1;
            while (it.hasNext()) {
                map.putAll(((Promotion) it.next()).zzbM(zzc.zzau(i)));
                i++;
            }
            Iterator it2 = zzrqVar.zznq().iterator();
            int i2 = 1;
            while (it2.hasNext()) {
                map.putAll(((Product) it2.next()).zzbM(zzc.zzas(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry entry5 : zzrqVar.zznr().entrySet()) {
                List<Product> list = (List) entry5.getValue();
                String strZzax = zzc.zzax(i3);
                int i4 = 1;
                for (Product product : list) {
                    String strValueOf = String.valueOf(strZzax);
                    String strValueOf2 = String.valueOf(zzc.zzav(i4));
                    map.putAll(product.zzbM(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)));
                    i4++;
                }
                if (!TextUtils.isEmpty((CharSequence) entry5.getKey())) {
                    String strValueOf3 = String.valueOf(strZzax);
                    String strValueOf4 = String.valueOf("nm");
                    map.put(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), (String) entry5.getKey());
                }
                i3++;
            }
        }
        zzrp zzrpVar = (zzrp) zzeVar.zza(zzrp.class);
        if (zzrpVar != null) {
            zzb(map, "ul", zzrpVar.getLanguage());
            zza(map, "sd", zzrpVar.zznk());
            zza(map, "sr", zzrpVar.zznl(), zzrpVar.zznm());
            zza(map, "vp", zzrpVar.zznn(), zzrpVar.zzno());
        }
        zzrk zzrkVar = (zzrk) zzeVar.zza(zzrk.class);
        if (zzrkVar != null) {
            zzb(map, "an", zzrkVar.zzmY());
            zzb(map, "aid", zzrkVar.zzke());
            zzb(map, "aiid", zzrkVar.zzna());
            zzb(map, "av", zzrkVar.zzmZ());
        }
        return map;
    }

    private static String zzi(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.doubleValue() != 0.0d) {
                return zzb(d.doubleValue());
            }
            return null;
        }
        if (!(obj instanceof Boolean)) {
            return String.valueOf(obj);
        }
        if (obj != Boolean.FALSE) {
            return "1";
        }
        return null;
    }

    @Override
    public void zzb(zze zzeVar) {
        zzac.zzw(zzeVar);
        zzac.zzb(zzeVar.zzmH(), "Can't deliver not submitted measurement");
        zzac.zzdk("deliver should be called on worker thread");
        zze zzeVarZzmC = zzeVar.zzmC();
        zzrt zzrtVar = (zzrt) zzeVarZzmC.zzb(zzrt.class);
        if (TextUtils.isEmpty(zzrtVar.zznu())) {
            zznS().zzg(zzc(zzeVarZzmC), "Ignoring measurement without type");
            return;
        }
        if (TextUtils.isEmpty(zzrtVar.zzmy())) {
            zznS().zzg(zzc(zzeVarZzmC), "Ignoring measurement without client id");
            return;
        }
        if (this.zzabn.zzof().getAppOptOut()) {
            return;
        }
        double dZznz = zzrtVar.zznz();
        if (zztm.zza(dZznz, zzrtVar.zzmy())) {
            zzb("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(dZznz));
            return;
        }
        Map mapZzc = zzc(zzeVarZzmC);
        mapZzc.put("v", "1");
        mapZzc.put("_v", zzsb.zzadQ);
        mapZzc.put("tid", this.zzabs);
        if (this.zzabn.zzof().isDryRunEnabled()) {
            zzc("Dry run is enabled. GoogleAnalytics would have sent", zzR(mapZzc));
            return;
        }
        HashMap map = new HashMap();
        zztm.zzc(map, "uid", zzrtVar.getUserId());
        zzrk zzrkVar = (zzrk) zzeVar.zza(zzrk.class);
        if (zzrkVar != null) {
            zztm.zzc(map, "an", zzrkVar.zzmY());
            zztm.zzc(map, "aid", zzrkVar.zzke());
            zztm.zzc(map, "av", zzrkVar.zzmZ());
            zztm.zzc(map, "aiid", zzrkVar.zzna());
        }
        mapZzc.put("_s", String.valueOf(zzmA().zza(new zzse(0L, zzrtVar.zzmy(), this.zzabs, !TextUtils.isEmpty(zzrtVar.zznv()), 0L, map))));
        zzmA().zza(new zzsz(zznS(), mapZzc, zzeVar.zzmF(), true));
    }

    @Override
    public Uri zzmr() {
        return this.zzabt;
    }
}
