package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzjw {
    public List zza(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(jSONArrayOptJSONArray.getString(i));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void zza(Context context, String str, zzpb zzpbVar, String str2, boolean z, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str3 = z ? "1" : "0";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strReplaceAll = ((String) it.next()).replaceAll("@gw_adlocid@", str2).replaceAll("@gw_adnetrefresh@", str3).replaceAll("@gw_qdata@", zzpbVar.zzWc.zzKK).replaceAll("@gw_sdkver@", str).replaceAll("@gw_sessid@", com.google.android.gms.ads.internal.zzw.zzcQ().getSessionId()).replaceAll("@gw_seqnum@", zzpbVar.zzRB);
            if (!TextUtils.isEmpty(zzpbVar.zzWd)) {
                strReplaceAll = strReplaceAll.replaceAll("@gw_adnetstatus@", zzpbVar.zzWd);
            }
            if (zzpbVar.zzLi != null) {
                strReplaceAll = strReplaceAll.replaceAll("@gw_adnetid@", zzpbVar.zzLi.zzKo).replaceAll("@gw_allocid@", zzpbVar.zzLi.zzKq);
            }
            com.google.android.gms.ads.internal.zzw.zzcM().zzf(context, str, strReplaceAll);
        }
    }
}
