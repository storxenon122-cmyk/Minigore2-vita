package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zzjq {
    public final String zzKA;

    @Nullable
    public final List zzKB;
    public final String zzKC;
    public final String zzKn;
    public final String zzKo;
    public final List zzKp;
    public final String zzKq;
    public final String zzKr;
    public final List zzKs;
    public final List zzKt;
    public final List zzKu;
    public final String zzKv;
    public final List zzKw;
    public final List zzKx;

    @Nullable
    public final String zzKy;

    @Nullable
    public final String zzKz;

    public zzjq(String str, String str2, List list, String str3, String str4, List list2, List list3, String str5, String str6, List list4, List list5, String str7, String str8, String str9, List list6, String str10, List list7) {
        this.zzKn = str;
        this.zzKo = str2;
        this.zzKp = list;
        this.zzKq = str3;
        this.zzKr = str4;
        this.zzKs = list2;
        this.zzKt = list3;
        this.zzKv = str5;
        this.zzKw = list4;
        this.zzKx = list5;
        this.zzKy = str7;
        this.zzKz = str8;
        this.zzKA = str9;
        this.zzKB = list6;
        this.zzKC = str10;
        this.zzKu = list7;
    }

    public zzjq(JSONObject jSONObject) throws JSONException {
        this.zzKo = jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        this.zzKp = Collections.unmodifiableList(arrayList);
        this.zzKq = jSONObject.optString("allocation_id", null);
        this.zzKs = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "clickurl");
        this.zzKt = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "imp_urls");
        this.zzKu = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "fill_urls");
        this.zzKw = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "video_start_urls");
        this.zzKx = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "video_complete_urls");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad");
        this.zzKn = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : null;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        this.zzKv = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.toString() : null;
        this.zzKr = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("class_name") : null;
        this.zzKy = jSONObject.optString("html_template", null);
        this.zzKz = jSONObject.optString("ad_base_url", null);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("assets");
        this.zzKA = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.toString() : null;
        this.zzKB = com.google.android.gms.ads.internal.zzw.zzdf().zza(jSONObject, "template_ids");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        this.zzKC = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.toString() : null;
    }
}
