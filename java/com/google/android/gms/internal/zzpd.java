package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzpd {
    private String mAppId;
    private String zzWB;
    private final long zzWy;
    private final List zzWz = new ArrayList();
    private final Map zzWA = new HashMap();
    private boolean zzWC = false;

    public zzpd(String str, long j) {
        this.zzWB = str;
        this.zzWy = j;
        zzaT(str);
    }

    private void zzaT(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("status", -1) != 1) {
                this.zzWC = false;
                zzpk.zzbh("App settings could not be fetched successfully.");
                return;
            }
            this.zzWC = true;
            this.mAppId = jSONObject.optString("app_id");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    zzi(jSONArrayOptJSONArray.getJSONObject(i));
                }
            }
        } catch (JSONException e) {
            zzpk.zzc("Exception occurred while processing app setting json", e);
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "AppSettings.parseAppSettingsJson");
        }
    }

    private void zzi(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = jSONObject.optString("format");
        String strOptString2 = jSONObject.optString("ad_unit_id");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return;
        }
        if ("interstitial".equalsIgnoreCase(strOptString)) {
            this.zzWz.add(strOptString2);
        } else {
            if (!"rewarded".equalsIgnoreCase(strOptString) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("mediation_config")) == null) {
                return;
            }
            this.zzWA.put(strOptString2, new zzjr(jSONObjectOptJSONObject));
        }
    }

    public long zzkb() {
        return this.zzWy;
    }

    public boolean zzkc() {
        return this.zzWC;
    }

    public String zzkd() {
        return this.zzWB;
    }

    public String zzke() {
        return this.mAppId;
    }

    public Map zzkf() {
        return this.zzWA;
    }
}
