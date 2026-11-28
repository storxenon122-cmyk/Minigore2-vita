package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzor extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzos();
    public final String zzVQ;
    public final String zzVR;
    public final boolean zzVS;
    public final boolean zzVT;
    public final List zzVU;

    public zzor(String str, String str2, boolean z, boolean z2, List list) {
        this.zzVQ = str;
        this.zzVR = str2;
        this.zzVS = z;
        this.zzVT = z2;
        this.zzVU = list;
    }

    @Nullable
    public static zzor zzh(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("click_string", "");
        String strOptString2 = jSONObject.optString("report_url", "");
        boolean zOptBoolean = jSONObject.optBoolean("rendered_ad_enabled", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("non_malicious_reporting_enabled", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allowed_headers");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString3 = jSONArrayOptJSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString3)) {
                arrayList.add(strOptString3.toLowerCase(Locale.ENGLISH));
            }
        }
        return new zzor(strOptString, strOptString2, zOptBoolean, zOptBoolean2, arrayList);
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzos.zza(this, parcel, i);
    }
}
