package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zzic {
    public static final zzid zzHD = new 1();
    public static final zzid zzHE = new 9();
    public static final zzid zzHF = new 10();
    public static final zzid zzHG = new 11();
    public static final zzid zzHH = new 12();
    public static final zzid zzHI = new 13();
    public static final zzid zzHJ = new 14();
    public static final zzid zzHK = new 15();
    public static final zzid zzHL = new 16();
    public static final zzid zzHM = new 2();
    public static final zzid zzHN = new 3();
    public static final zzid zzHO = new 4();
    public static final zzid zzHP = new 5();
    public static final zzid zzHQ = new zzio();
    public static final zzid zzHR = new zzip();
    public static final zzid zzHS = new zzij();
    public static final zzid zzHT = new zzit();
    public static final zzid zzHU = new zzib();
    public static final zzim zzHV = new zzim();
    public static final zzid zzHW = new 6();
    public static final zzid zzHX = new 7();
    public static final zzid zzHY = new 8();

    final class 1 implements zzid {
        1() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
        }
    }

    final class 10 implements zzid {
        10() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            PackageManager packageManager = zzqwVar.getContext().getPackageManager();
            try {
                try {
                    JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                    JSONObject jSONObject = new JSONObject();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String strOptString = jSONObject2.optString("id");
                            String strOptString2 = jSONObject2.optString("u");
                            String strOptString3 = jSONObject2.optString("i");
                            String strOptString4 = jSONObject2.optString("m");
                            String strOptString5 = jSONObject2.optString("p");
                            String strOptString6 = jSONObject2.optString("c");
                            jSONObject2.optString("f");
                            jSONObject2.optString("e");
                            Intent intent = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                intent.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                intent.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                intent.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                intent.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    intent.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                            try {
                                jSONObject.put(strOptString, packageManager.resolveActivity(intent, 65536) != null);
                            } catch (JSONException e) {
                                zzpk.zzb("Error constructing openable urls response.", e);
                            }
                        } catch (JSONException e2) {
                            zzpk.zzb("Error parsing the intent data.", e2);
                        }
                    }
                    zzqwVar.zzb("openableIntents", jSONObject);
                } catch (JSONException e3) {
                    zzqwVar.zzb("openableIntents", new JSONObject());
                }
            } catch (JSONException e4) {
                zzqwVar.zzb("openableIntents", new JSONObject());
            }
        }
    }

    final class 11 implements zzid {
        11() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzaw zzawVarZzlx;
            String str = (String) map.get("u");
            if (str == null) {
                zzpk.zzbh("URL missing from click GMSG.");
                return;
            }
            Uri uri = Uri.parse(str);
            try {
                zzawVarZzlx = zzqwVar.zzlx();
            } catch (zzax e) {
                String strValueOf = String.valueOf(str);
                zzpk.zzbh(strValueOf.length() != 0 ? "Unable to append parameter to URL: ".concat(strValueOf) : new String("Unable to append parameter to URL: "));
            }
            Uri uriZza = (zzawVarZzlx == null || !zzawVarZzlx.zzc(uri)) ? uri : zzawVarZzlx.zza(uri, zzqwVar.getContext(), zzqwVar.getView());
            if (com.google.android.gms.ads.internal.zzw.zzdl().zzjU() && TextUtils.isEmpty(uriZza.getQueryParameter("fbs_aeid"))) {
                String strZzF = com.google.android.gms.ads.internal.zzw.zzdl().zzF(zzqwVar.getContext());
                uriZza = com.google.android.gms.ads.internal.zzw.zzcM().zza(uriZza, "fbs_aeid", strZzF);
                com.google.android.gms.ads.internal.zzw.zzdl().zzf(zzqwVar.getContext(), strZzF);
            }
            new zzpy(zzqwVar.getContext(), zzqwVar.zzly().zzba, uriZza.toString()).zziP();
        }
    }

    final class 12 implements zzid {
        12() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            com.google.android.gms.ads.internal.overlay.zze zzeVarZzlt = zzqwVar.zzlt();
            if (zzeVarZzlt != null) {
                zzeVarZzlt.close();
                return;
            }
            com.google.android.gms.ads.internal.overlay.zze zzeVarZzlu = zzqwVar.zzlu();
            if (zzeVarZzlu != null) {
                zzeVarZzlu.close();
            } else {
                zzpk.zzbh("A GMSG tried to close something that wasn't an overlay.");
            }
        }
    }

    final class 13 implements zzid {
        13() {
        }

        private void zzd(zzqw zzqwVar) {
            zzpk.zzbg("Received support message, responding.");
            com.google.android.gms.ads.internal.zze zzeVarZzby = zzqwVar.zzby();
            if (zzeVarZzby != null && zzeVarZzby.zzsO != null) {
                zzqwVar.getContext();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event", "checkSupport");
                jSONObject.put("supports", false);
                zzqwVar.zzb("appStreaming", jSONObject);
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "DefaultGmsgHandlers.processCheckSupportsMessage");
            }
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if ("checkSupport".equals(map.get("action"))) {
                zzd(zzqwVar);
                return;
            }
            com.google.android.gms.ads.internal.overlay.zze zzeVarZzlt = zzqwVar.zzlt();
            if (zzeVarZzlt != null) {
                zzeVarZzlt.zzg(zzqwVar, map);
            }
        }
    }

    final class 14 implements zzid {
        14() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzqwVar.zzL("1".equals(map.get("custom_close")));
        }
    }

    final class 15 implements zzid {
        15() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String str = (String) map.get("u");
            if (str == null) {
                zzpk.zzbh("URL missing from httpTrack GMSG.");
            } else {
                new zzpy(zzqwVar.getContext(), zzqwVar.zzly().zzba, str).zziP();
            }
        }
    }

    final class 16 implements zzid {
        16() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String strValueOf = String.valueOf((String) map.get("string"));
            zzpk.zzbg(strValueOf.length() != 0 ? "Received log message: ".concat(strValueOf) : new String("Received log message: "));
        }
    }

    final class 2 implements zzid {
        2() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzgy zzgyVarZzlL = zzqwVar.zzlL();
            if (zzgyVarZzlL != null) {
                zzgyVarZzlL.zzfX();
            }
        }
    }

    final class 3 implements zzid {
        3() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i = Integer.parseInt(str);
                int i2 = Integer.parseInt(str2);
                int i3 = Integer.parseInt(str3);
                zzaw zzawVarZzlx = zzqwVar.zzlx();
                if (zzawVarZzlx != null) {
                    zzawVarZzlx.zzT().zza(i, i2, i3);
                }
            } catch (NumberFormatException e) {
                zzpk.zzbh("Could not parse touch parameters from gmsg.");
            }
        }
    }

    final class 4 implements zzid {
        4() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (((Boolean) zzgd.zzDD.get()).booleanValue()) {
                zzqwVar.zzM(!Boolean.parseBoolean((String) map.get("disabled")));
            }
        }
    }

    final class 5 implements zzid {
        5() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String str = (String) map.get("action");
            if ("pause".equals(str)) {
                zzqwVar.zzbV();
            } else if ("resume".equals(str)) {
                zzqwVar.zzbW();
            }
        }
    }

    final class 6 implements zzid {
        6() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (map.keySet().contains("start")) {
                zzqwVar.zzlv().zzlU();
            } else if (map.keySet().contains("stop")) {
                zzqwVar.zzlv().zzlV();
            } else if (map.keySet().contains("cancel")) {
                zzqwVar.zzlv().zzlW();
            }
        }
    }

    final class 7 implements zzid {
        7() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (map.keySet().contains("start")) {
                zzqwVar.zzN(true);
            }
            if (map.keySet().contains("stop")) {
                zzqwVar.zzN(false);
            }
        }
    }

    final class 8 implements zzid {
        8() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzqwVar.zza("locationReady", com.google.android.gms.ads.internal.zzw.zzcM().zza((View) zzqwVar, (WindowManager) zzqwVar.getContext().getSystemService("window")));
            zzpk.zzbh("GET LOCATION COMPILED");
        }
    }

    final class 9 implements zzid {
        9() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                zzpk.zzbh("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzqwVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                map2.put(str2, Boolean.valueOf(packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) != null));
            }
            zzqwVar.zza("openableURLs", map2);
        }
    }
}
