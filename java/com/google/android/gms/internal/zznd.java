package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.internal.zznm;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zznd {
    private static final SimpleDateFormat zzTJ = new SimpleDateFormat("yyyyMMdd", Locale.US);

    private static Integer zzB(boolean z) {
        return Integer.valueOf(z ? 1 : 0);
    }

    public static zzmn zza(Context context, zzmk zzmkVar, String str) {
        String str2;
        long j;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("ad_base_url", null);
            String strOptString2 = jSONObject.optString("ad_url", null);
            String strOptString3 = jSONObject.optString("ad_size", null);
            String strOptString4 = jSONObject.optString("ad_slot_size", strOptString3);
            boolean z = (zzmkVar == null || zzmkVar.zzRE == 0) ? false : true;
            String strOptString5 = jSONObject.optString("ad_json", null);
            if (strOptString5 == null) {
                strOptString5 = jSONObject.optString("ad_html", null);
            }
            if (strOptString5 == null) {
                strOptString5 = jSONObject.optString("body", null);
            }
            long j2 = -1;
            String strOptString6 = jSONObject.optString("debug_dialog", null);
            String strOptString7 = jSONObject.optString("debug_signals", null);
            long j3 = jSONObject.has("interstitial_timeout") ? (long) (jSONObject.getDouble("interstitial_timeout") * 1000.0d) : -1L;
            String strOptString8 = jSONObject.optString("orientation", null);
            int iZzkQ = -1;
            if ("portrait".equals(strOptString8)) {
                iZzkQ = com.google.android.gms.ads.internal.zzw.zzcO().zzkR();
            } else if ("landscape".equals(strOptString8)) {
                iZzkQ = com.google.android.gms.ads.internal.zzw.zzcO().zzkQ();
            }
            zzmn zzmnVarZza = null;
            if (!TextUtils.isEmpty(strOptString5) || TextUtils.isEmpty(strOptString2)) {
                str2 = strOptString5;
            } else {
                zzmnVarZza = zznc.zza(zzmkVar, context, zzmkVar.zzvn.zzba, strOptString2, null, null, null, null);
                strOptString = zzmnVarZza.zzNJ;
                str2 = zzmnVarZza.body;
                j2 = zzmnVarZza.zzSr;
            }
            if (str2 == null) {
                return new zzmn(0);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_urls");
            List listZza = zzmnVarZza == null ? null : zzmnVarZza.zzKF;
            if (jSONArrayOptJSONArray != null) {
                listZza = zza(jSONArrayOptJSONArray, listZza);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("impression_urls");
            List listZza2 = zzmnVarZza == null ? null : zzmnVarZza.zzKG;
            if (jSONArrayOptJSONArray2 != null) {
                listZza2 = zza(jSONArrayOptJSONArray2, listZza2);
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("manual_impression_urls");
            List listZza3 = zzmnVarZza == null ? null : zzmnVarZza.zzSp;
            if (jSONArrayOptJSONArray3 != null) {
                listZza3 = zza(jSONArrayOptJSONArray3, listZza3);
            }
            if (zzmnVarZza != null) {
                if (zzmnVarZza.orientation != -1) {
                    iZzkQ = zzmnVarZza.orientation;
                }
                j = zzmnVarZza.zzSm > 0 ? zzmnVarZza.zzSm : j3;
            }
            String strOptString9 = jSONObject.optString("active_view");
            boolean zOptBoolean = jSONObject.optBoolean("ad_is_javascript", false);
            String strOptString10 = zOptBoolean ? jSONObject.optString("ad_passback_url", null) : null;
            boolean zOptBoolean2 = jSONObject.optBoolean("mediation", false);
            boolean zOptBoolean3 = jSONObject.optBoolean("custom_render_allowed", false);
            boolean zOptBoolean4 = jSONObject.optBoolean("content_url_opted_out", true);
            boolean zOptBoolean5 = jSONObject.optBoolean("content_vertical_opted_out", true);
            boolean zOptBoolean6 = jSONObject.optBoolean("prefetch", false);
            long jOptLong = jSONObject.optLong("refresh_interval_milliseconds", -1L);
            return new zzmn(zzmkVar, strOptString, str2, listZza, listZza2, j, zOptBoolean2, jSONObject.optLong("mediation_config_cache_time_milliseconds", -1L), listZza3, jOptLong, iZzkQ, strOptString3, j2, strOptString6, zOptBoolean, strOptString10, strOptString9, zOptBoolean3, z, zzmkVar.zzRG, zOptBoolean4, zOptBoolean6, jSONObject.optString("gws_query_id", ""), "height".equals(jSONObject.optString("fluid", "")), jSONObject.optBoolean("native_express", false), zzoo.zza(jSONObject.optJSONArray("rewards")), zza(jSONObject.optJSONArray("video_start_urls"), (List) null), zza(jSONObject.optJSONArray("video_complete_urls"), (List) null), jSONObject.optBoolean("use_displayed_impression", false), zzmp.zzf(jSONObject.optJSONObject("auto_protection_configuration")), zzmkVar.zzRV, jSONObject.optString("set_cookie", ""), zza(jSONObject.optJSONArray("remote_ping_urls"), (List) null), jSONObject.optBoolean("render_in_browser", zzmkVar.zzKJ), strOptString4, zzor.zzh(jSONObject.optJSONObject("safe_browsing")), strOptString7, zOptBoolean5, zzmkVar.zzSh);
        } catch (JSONException e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzpk.zzbh(strValueOf.length() != 0 ? "Could not parse the inline ad response: ".concat(strValueOf) : new String("Could not parse the inline ad response: "));
            return new zzmn(0);
        }
    }

    @Nullable
    private static List zza(@Nullable JSONArray jSONArray, @Nullable List list) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        if (list == null) {
            list = new LinkedList();
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            list.add(jSONArray.getString(i));
        }
        return list;
    }

    @Nullable
    public static JSONObject zza(Context context, zzna zznaVar) {
        zzmk zzmkVar = zznaVar.zzTi;
        Location location = zznaVar.zzzb;
        zzni zzniVar = zznaVar.zzTj;
        Bundle bundle = zznaVar.zzRF;
        JSONObject jSONObject = zznaVar.zzTk;
        try {
            HashMap map = new HashMap();
            map.put("extra_caps", zzgd.zzEe.get());
            if (zznaVar.zzRM.size() > 0) {
                map.put("eid", TextUtils.join(",", zznaVar.zzRM));
            }
            if (zzmkVar.zzRx != null) {
                map.put("ad_pos", zzmkVar.zzRx);
            }
            zza(map, zzmkVar.zzRy);
            if (zzmkVar.zzvr.zzzA != null) {
                boolean z = false;
                boolean z2 = false;
                for (zzeg zzegVar : zzmkVar.zzvr.zzzA) {
                    if (!zzegVar.zzzC && !z2) {
                        map.put("format", zzegVar.zzzy);
                        z2 = true;
                    }
                    if (zzegVar.zzzC && !z) {
                        map.put("fluid", "height");
                        z = true;
                    }
                    if (z2 && z) {
                        break;
                    }
                }
            } else {
                map.put("format", zzmkVar.zzvr.zzzy);
                if (zzmkVar.zzvr.zzzC) {
                    map.put("fluid", "height");
                }
            }
            if (zzmkVar.zzvr.width == -1) {
                map.put("smart_w", "full");
            }
            if (zzmkVar.zzvr.height == -2) {
                map.put("smart_h", "auto");
            }
            if (zzmkVar.zzvr.zzzA != null) {
                StringBuilder sb = new StringBuilder();
                boolean z3 = false;
                for (zzeg zzegVar2 : zzmkVar.zzvr.zzzA) {
                    if (zzegVar2.zzzC) {
                        z3 = true;
                    } else {
                        if (sb.length() != 0) {
                            sb.append("|");
                        }
                        sb.append(zzegVar2.width == -1 ? (int) (zzegVar2.widthPixels / zzniVar.zzxk) : zzegVar2.width);
                        sb.append("x");
                        sb.append(zzegVar2.height == -2 ? (int) (zzegVar2.heightPixels / zzniVar.zzxk) : zzegVar2.height);
                    }
                }
                if (z3) {
                    if (sb.length() != 0) {
                        sb.insert(0, "|");
                    }
                    sb.insert(0, "320x50");
                }
                map.put("sz", sb);
            }
            if (zzmkVar.zzRE != 0) {
                map.put("native_version", Integer.valueOf(zzmkVar.zzRE));
                map.put("native_templates", zzmkVar.zzvK);
                map.put("native_image_orientation", zzc(zzmkVar.zzvF));
                if (!zzmkVar.zzRN.isEmpty()) {
                    map.put("native_custom_templates", zzmkVar.zzRN);
                }
            }
            if (zzmkVar.zzvr.zzzD) {
                map.put("ene", true);
            }
            if (zzmkVar.zzvH != null) {
                map.put("is_icon_ad", true);
                map.put("icon_ad_expansion_behavior", Integer.valueOf(zzmkVar.zzvH.zzzZ));
            }
            map.put("slotname", zzmkVar.zzvl);
            map.put("pn", zzmkVar.applicationInfo.packageName);
            if (zzmkVar.zzRz != null) {
                map.put("vc", Integer.valueOf(zzmkVar.zzRz.versionCode));
            }
            map.put("ms", zznaVar.zzRA);
            map.put("seq_num", zzmkVar.zzRB);
            map.put("session_id", zzmkVar.zzRC);
            map.put("js", zzmkVar.zzvn.zzba);
            zza(map, zzniVar, zznaVar.zzTg, zzmkVar.zzSa, zznaVar.zzTf);
            zza(map, zznaVar, context);
            map.put("platform", Build.MANUFACTURER);
            map.put("submodel", Build.MODEL);
            if (location != null) {
                zza(map, location);
            } else if (zzmkVar.zzRy.versionCode >= 2 && zzmkVar.zzRy.zzzb != null) {
                zza(map, zzmkVar.zzRy.zzzb);
            }
            if (zzmkVar.versionCode >= 2) {
                map.put("quality_signals", zzmkVar.zzRD);
            }
            if (zzmkVar.versionCode >= 4 && zzmkVar.zzRG) {
                map.put("forceHttps", Boolean.valueOf(zzmkVar.zzRG));
            }
            if (bundle != null) {
                map.put("content_info", bundle);
            }
            if (zzmkVar.versionCode >= 5) {
                map.put("u_sd", Float.valueOf(zzmkVar.zzxk));
                map.put("sh", Integer.valueOf(zzmkVar.zzRI));
                map.put("sw", Integer.valueOf(zzmkVar.zzRH));
            } else {
                map.put("u_sd", Float.valueOf(zzniVar.zzxk));
                map.put("sh", Integer.valueOf(zzniVar.zzRI));
                map.put("sw", Integer.valueOf(zzniVar.zzRH));
            }
            if (zzmkVar.versionCode >= 6) {
                if (!TextUtils.isEmpty(zzmkVar.zzRJ)) {
                    try {
                        map.put("view_hierarchy", new JSONObject(zzmkVar.zzRJ));
                    } catch (JSONException e) {
                        zzpk.zzc("Problem serializing view hierarchy to JSON", e);
                    }
                }
                map.put("correlation_id", Long.valueOf(zzmkVar.zzRK));
            }
            if (zzmkVar.versionCode >= 7) {
                map.put("request_id", zzmkVar.zzRL);
            }
            if (zzmkVar.versionCode >= 11 && zzmkVar.zzRP != null) {
                map.put("capability", zzmkVar.zzRP.toBundle());
            }
            if (zzmkVar.versionCode >= 12 && !TextUtils.isEmpty(zzmkVar.zzRQ)) {
                map.put("anchor", zzmkVar.zzRQ);
            }
            if (zzmkVar.versionCode >= 13) {
                map.put("android_app_volume", Float.valueOf(zzmkVar.zzRR));
            }
            if (zzmkVar.versionCode >= 18) {
                map.put("android_app_muted", Boolean.valueOf(zzmkVar.zzRX));
            }
            if (zzmkVar.versionCode >= 14 && zzmkVar.zzRS > 0) {
                map.put("target_api", Integer.valueOf(zzmkVar.zzRS));
            }
            if (zzmkVar.versionCode >= 15) {
                map.put("scroll_index", Integer.valueOf(zzmkVar.zzRT == -1 ? -1 : zzmkVar.zzRT));
            }
            if (zzmkVar.versionCode >= 16) {
                map.put("_activity_context", Boolean.valueOf(zzmkVar.zzRU));
            }
            if (zzmkVar.versionCode >= 18) {
                if (!TextUtils.isEmpty(zzmkVar.zzRY)) {
                    try {
                        map.put("app_settings", new JSONObject(zzmkVar.zzRY));
                    } catch (JSONException e2) {
                        zzpk.zzc("Problem creating json from app settings", e2);
                    }
                }
                map.put("render_in_browser", Boolean.valueOf(zzmkVar.zzKJ));
            }
            if (zzmkVar.versionCode >= 18) {
                map.put("android_num_video_cache_tasks", Integer.valueOf(zzmkVar.zzRZ));
            }
            zza(context, map, zzmkVar.zzvn);
            map.put("cache_state", jSONObject);
            if (zzmkVar.versionCode >= 19) {
                map.put("gct", zzmkVar.zzSb);
            }
            if (zzmkVar.versionCode >= 21 && zzmkVar.zzSc) {
                map.put("de", "1");
            }
            if (((Boolean) zzgd.zzDc.get()).booleanValue()) {
                zza(map, zzmkVar);
            }
            if (zzmkVar.versionCode >= 22 && com.google.android.gms.ads.internal.zzw.zzdl().zzjQ()) {
                map.put("gmp_app_id", zzmkVar.zzSe);
                map.put("fbs_aiid", zzmkVar.zzSf);
                map.put("fbs_aeid", zzmkVar.zzSg);
            }
            if (zzpk.zzak(2)) {
                String strValueOf = String.valueOf(com.google.android.gms.ads.internal.zzw.zzcM().zzQ(map).toString(2));
                zzpk.v(strValueOf.length() != 0 ? "Ad Request JSON: ".concat(strValueOf) : new String("Ad Request JSON: "));
            }
            return com.google.android.gms.ads.internal.zzw.zzcM().zzQ(map);
        } catch (JSONException e3) {
            String strValueOf2 = String.valueOf(e3.getMessage());
            zzpk.zzbh(strValueOf2.length() != 0 ? "Problem serializing ad request to JSON: ".concat(strValueOf2) : new String("Problem serializing ad request to JSON: "));
            return null;
        }
    }

    private static void zza(Context context, HashMap map, zzqh zzqhVar) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("cl", "154081933");
        bundle2.putString("rapid_rc", "dev");
        bundle2.putString("rapid_rollup", "HEAD");
        bundle.putBundle("build_meta", bundle2);
        bundle.putString("mf", Boolean.toString(((Boolean) zzgd.zzEg.get()).booleanValue()));
        bundle.putBoolean("instant_app", zzadg.zzbi(context).zzzx());
        bundle.putBoolean("lite", zzqhVar.zzYZ);
        map.put("sdk_env", bundle);
    }

    private static void zza(HashMap map, Location location) {
        HashMap map2 = new HashMap();
        Float fValueOf = Float.valueOf(location.getAccuracy() * 1000.0f);
        Long lValueOf = Long.valueOf(location.getTime() * 1000);
        Long lValueOf2 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
        Long lValueOf3 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
        map2.put("radius", fValueOf);
        map2.put("lat", lValueOf2);
        map2.put("long", lValueOf3);
        map2.put("time", lValueOf);
        map.put("uule", map2);
    }

    private static void zza(HashMap map, zzec zzecVar) {
        String strZzkF = zzpi.zzkF();
        if (strZzkF != null) {
            map.put("abf", strZzkF);
        }
        if (zzecVar.zzyT != -1) {
            map.put("cust_age", zzTJ.format(new Date(zzecVar.zzyT)));
        }
        if (zzecVar.extras != null) {
            map.put("extras", zzecVar.extras);
        }
        if (zzecVar.zzyU != -1) {
            map.put("cust_gender", Integer.valueOf(zzecVar.zzyU));
        }
        if (zzecVar.zzyV != null) {
            map.put("kw", zzecVar.zzyV);
        }
        if (zzecVar.zzyX != -1) {
            map.put("tag_for_child_directed_treatment", Integer.valueOf(zzecVar.zzyX));
        }
        if (zzecVar.zzyW) {
            map.put("adtest", "on");
        }
        if (zzecVar.versionCode >= 2) {
            if (zzecVar.zzyY) {
                map.put("d_imp_hdr", 1);
            }
            if (!TextUtils.isEmpty(zzecVar.zzyZ)) {
                map.put("ppid", zzecVar.zzyZ);
            }
            if (zzecVar.zzza != null) {
                zza(map, zzecVar.zzza);
            }
        }
        if (zzecVar.versionCode >= 3 && zzecVar.zzzc != null) {
            map.put("url", zzecVar.zzzc);
        }
        if (zzecVar.versionCode >= 5) {
            if (zzecVar.zzze != null) {
                map.put("custom_targeting", zzecVar.zzze);
            }
            if (zzecVar.zzzf != null) {
                map.put("category_exclusions", zzecVar.zzzf);
            }
            if (zzecVar.zzzg != null) {
                map.put("request_agent", zzecVar.zzzg);
            }
        }
        if (zzecVar.versionCode >= 6 && zzecVar.zzzh != null) {
            map.put("request_pkg", zzecVar.zzzh);
        }
        if (zzecVar.versionCode >= 7) {
            map.put("is_designed_for_families", Boolean.valueOf(zzecVar.zzzi));
        }
    }

    private static void zza(HashMap map, zzfp zzfpVar) {
        String str;
        String str2 = null;
        if (Color.alpha(zzfpVar.zzAH) != 0) {
            map.put("acolor", zzab(zzfpVar.zzAH));
        }
        if (Color.alpha(zzfpVar.backgroundColor) != 0) {
            map.put("bgcolor", zzab(zzfpVar.backgroundColor));
        }
        if (Color.alpha(zzfpVar.zzAI) != 0 && Color.alpha(zzfpVar.zzAJ) != 0) {
            map.put("gradientto", zzab(zzfpVar.zzAI));
            map.put("gradientfrom", zzab(zzfpVar.zzAJ));
        }
        if (Color.alpha(zzfpVar.zzAK) != 0) {
            map.put("bcolor", zzab(zzfpVar.zzAK));
        }
        map.put("bthick", Integer.toString(zzfpVar.zzAL));
        switch (zzfpVar.zzAM) {
            case 0:
                str = "none";
                break;
            case 1:
                str = "dashed";
                break;
            case 2:
                str = "dotted";
                break;
            case 3:
                str = "solid";
                break;
            default:
                str = null;
                break;
        }
        if (str != null) {
            map.put("btype", str);
        }
        switch (zzfpVar.zzAN) {
            case 0:
                str2 = "light";
                break;
            case 1:
                str2 = "medium";
                break;
            case 2:
                str2 = "dark";
                break;
        }
        if (str2 != null) {
            map.put("callbuttoncolor", str2);
        }
        if (zzfpVar.zzAO != null) {
            map.put("channel", zzfpVar.zzAO);
        }
        if (Color.alpha(zzfpVar.zzAP) != 0) {
            map.put("dcolor", zzab(zzfpVar.zzAP));
        }
        if (zzfpVar.zzAQ != null) {
            map.put("font", zzfpVar.zzAQ);
        }
        if (Color.alpha(zzfpVar.zzAR) != 0) {
            map.put("hcolor", zzab(zzfpVar.zzAR));
        }
        map.put("headersize", Integer.toString(zzfpVar.zzAS));
        if (zzfpVar.zzAT != null) {
            map.put("q", zzfpVar.zzAT);
        }
    }

    private static void zza(HashMap map, zzmk zzmkVar) {
        String str = zzmkVar.zzvr.zzzy;
        boolean z = str.equals("interstitial_mb") || str.equals("reward_mb");
        Bundle bundle = zzmkVar.zzSd;
        boolean z2 = bundle != null;
        if (z && z2) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("interstitial_pool", bundle);
            map.put("counters", bundle2);
        }
    }

    private static void zza(HashMap map, zzna zznaVar, Context context) {
        Bundle bundle = new Bundle();
        bundle.putString("doritos", zznaVar.zzTh);
        if (((Boolean) zzgd.zzCS.get()).booleanValue()) {
            String id = null;
            boolean zIsLimitAdTrackingEnabled = false;
            if (zznaVar.zzpR != null) {
                id = zznaVar.zzpR.getId();
                zIsLimitAdTrackingEnabled = zznaVar.zzpR.isLimitAdTrackingEnabled();
            }
            if (TextUtils.isEmpty(id)) {
                bundle.putString("pdid", zzel.zzeT().zzae(context));
                bundle.putString("pdidtype", "ssaid");
            } else {
                bundle.putString("rdid", id);
                bundle.putBoolean("is_lat", zIsLimitAdTrackingEnabled);
                bundle.putString("idtype", "adid");
            }
        }
        map.put("pii", bundle);
    }

    private static void zza(HashMap map, zzni zzniVar, zznm.zza zzaVar, Bundle bundle, Bundle bundle2) {
        map.put("am", Integer.valueOf(zzniVar.zzUE));
        map.put("cog", zzB(zzniVar.zzUF));
        map.put("coh", zzB(zzniVar.zzUG));
        if (!TextUtils.isEmpty(zzniVar.zzUH)) {
            map.put("carrier", zzniVar.zzUH);
        }
        map.put("gl", zzniVar.zzUI);
        if (zzniVar.zzUJ) {
            map.put("simulator", 1);
        }
        if (zzniVar.zzUK) {
            map.put("is_sidewinder", 1);
        }
        map.put("ma", zzB(zzniVar.zzUL));
        map.put("sp", zzB(zzniVar.zzUM));
        map.put("hl", zzniVar.zzUN);
        if (!TextUtils.isEmpty(zzniVar.zzUO)) {
            map.put("mv", zzniVar.zzUO);
        }
        map.put("muv", Integer.valueOf(zzniVar.zzUP));
        if (zzniVar.zzUQ != -2) {
            map.put("cnt", Integer.valueOf(zzniVar.zzUQ));
        }
        map.put("gnt", Integer.valueOf(zzniVar.zzUR));
        map.put("pt", Integer.valueOf(zzniVar.zzUS));
        map.put("rm", Integer.valueOf(zzniVar.zzUT));
        map.put("riv", Integer.valueOf(zzniVar.zzUU));
        Bundle bundle3 = new Bundle();
        bundle3.putString("build", zzniVar.zzUZ);
        Bundle bundle4 = new Bundle();
        bundle4.putBoolean("is_charging", zzniVar.zzUW);
        bundle4.putDouble("battery_level", zzniVar.zzUV);
        bundle3.putBundle("battery", bundle4);
        Bundle bundle5 = new Bundle();
        bundle5.putInt("active_network_state", zzniVar.zzUY);
        bundle5.putBoolean("active_network_metered", zzniVar.zzUX);
        if (zzaVar != null) {
            Bundle bundle6 = new Bundle();
            bundle6.putInt("predicted_latency_micros", zzaVar.zzVf);
            bundle6.putLong("predicted_down_throughput_bps", zzaVar.zzVg);
            bundle6.putLong("predicted_up_throughput_bps", zzaVar.zzVh);
            bundle5.putBundle("predictions", bundle6);
        }
        bundle3.putBundle("network", bundle5);
        Bundle bundle7 = new Bundle();
        bundle7.putBoolean("is_browser_custom_tabs_capable", zzniVar.zzVa);
        bundle3.putBundle("browser", bundle7);
        if (bundle != null) {
            bundle3.putBundle("android_mem_info", zzg(bundle));
        }
        Bundle bundle8 = new Bundle();
        bundle8.putBundle("parental_controls", bundle2);
        bundle3.putBundle("play_store", bundle8);
        map.put("device", bundle3);
    }

    private static String zzab(int i) {
        return String.format(Locale.US, "#%06x", Integer.valueOf(16777215 & i));
    }

    public static JSONObject zzb(zzmn zzmnVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (zzmnVar.zzNJ != null) {
            jSONObject.put("ad_base_url", zzmnVar.zzNJ);
        }
        if (zzmnVar.zzSq != null) {
            jSONObject.put("ad_size", zzmnVar.zzSq);
        }
        jSONObject.put("native", zzmnVar.zzzB);
        if (zzmnVar.zzzB) {
            jSONObject.put("ad_json", zzmnVar.body);
        } else {
            jSONObject.put("ad_html", zzmnVar.body);
        }
        if (zzmnVar.zzSs != null) {
            jSONObject.put("debug_dialog", zzmnVar.zzSs);
        }
        if (zzmnVar.zzSJ != null) {
            jSONObject.put("debug_signals", zzmnVar.zzSJ);
        }
        if (zzmnVar.zzSm != -1) {
            jSONObject.put("interstitial_timeout", zzmnVar.zzSm / 1000.0d);
        }
        if (zzmnVar.orientation == com.google.android.gms.ads.internal.zzw.zzcO().zzkR()) {
            jSONObject.put("orientation", "portrait");
        } else if (zzmnVar.orientation == com.google.android.gms.ads.internal.zzw.zzcO().zzkQ()) {
            jSONObject.put("orientation", "landscape");
        }
        if (zzmnVar.zzKF != null) {
            jSONObject.put("click_urls", zzl(zzmnVar.zzKF));
        }
        if (zzmnVar.zzKG != null) {
            jSONObject.put("impression_urls", zzl(zzmnVar.zzKG));
        }
        if (zzmnVar.zzSp != null) {
            jSONObject.put("manual_impression_urls", zzl(zzmnVar.zzSp));
        }
        if (zzmnVar.zzSv != null) {
            jSONObject.put("active_view", zzmnVar.zzSv);
        }
        jSONObject.put("ad_is_javascript", zzmnVar.zzSt);
        if (zzmnVar.zzSu != null) {
            jSONObject.put("ad_passback_url", zzmnVar.zzSu);
        }
        jSONObject.put("mediation", zzmnVar.zzSn);
        jSONObject.put("custom_render_allowed", zzmnVar.zzSw);
        jSONObject.put("content_url_opted_out", zzmnVar.zzSx);
        jSONObject.put("content_vertical_opted_out", zzmnVar.zzSK);
        jSONObject.put("prefetch", zzmnVar.zzSy);
        if (zzmnVar.zzKL != -1) {
            jSONObject.put("refresh_interval_milliseconds", zzmnVar.zzKL);
        }
        if (zzmnVar.zzSo != -1) {
            jSONObject.put("mediation_config_cache_time_milliseconds", zzmnVar.zzSo);
        }
        if (!TextUtils.isEmpty(zzmnVar.zzSB)) {
            jSONObject.put("gws_query_id", zzmnVar.zzSB);
        }
        jSONObject.put("fluid", zzmnVar.zzzC ? "height" : "");
        jSONObject.put("native_express", zzmnVar.zzzD);
        if (zzmnVar.zzSD != null) {
            jSONObject.put("video_start_urls", zzl(zzmnVar.zzSD));
        }
        if (zzmnVar.zzSE != null) {
            jSONObject.put("video_complete_urls", zzl(zzmnVar.zzSE));
        }
        if (zzmnVar.zzSC != null) {
            jSONObject.put("rewards", zzmnVar.zzSC.zzjP());
        }
        jSONObject.put("use_displayed_impression", zzmnVar.zzSF);
        jSONObject.put("auto_protection_configuration", zzmnVar.zzSG);
        jSONObject.put("render_in_browser", zzmnVar.zzKJ);
        return jSONObject;
    }

    private static String zzc(zzhc zzhcVar) {
        switch (zzhcVar != null ? zzhcVar.zzHb : 0) {
            case 1:
                return "portrait";
            case 2:
                return "landscape";
            default:
                return "any";
        }
    }

    private static Bundle zzg(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("runtime_free", Long.toString(bundle.getLong("runtime_free_memory", -1L)));
        bundle2.putString("runtime_max", Long.toString(bundle.getLong("runtime_max_memory", -1L)));
        bundle2.putString("runtime_total", Long.toString(bundle.getLong("runtime_total_memory", -1L)));
        bundle2.putString("web_view_count", Integer.toString(bundle.getInt("web_view_count", 0)));
        Debug.MemoryInfo memoryInfo = (Debug.MemoryInfo) bundle.getParcelable("debug_memory_info");
        if (memoryInfo != null) {
            bundle2.putString("debug_info_dalvik_private_dirty", Integer.toString(memoryInfo.dalvikPrivateDirty));
            bundle2.putString("debug_info_dalvik_pss", Integer.toString(memoryInfo.dalvikPss));
            bundle2.putString("debug_info_dalvik_shared_dirty", Integer.toString(memoryInfo.dalvikSharedDirty));
            bundle2.putString("debug_info_native_private_dirty", Integer.toString(memoryInfo.nativePrivateDirty));
            bundle2.putString("debug_info_native_pss", Integer.toString(memoryInfo.nativePss));
            bundle2.putString("debug_info_native_shared_dirty", Integer.toString(memoryInfo.nativeSharedDirty));
            bundle2.putString("debug_info_other_private_dirty", Integer.toString(memoryInfo.otherPrivateDirty));
            bundle2.putString("debug_info_other_pss", Integer.toString(memoryInfo.otherPss));
            bundle2.putString("debug_info_other_shared_dirty", Integer.toString(memoryInfo.otherSharedDirty));
        }
        return bundle2;
    }

    @Nullable
    static JSONArray zzl(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray;
    }
}
