package com.google.android.gms.internal;

import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.internal.zzlx;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzmb implements zzlx.zza<zzgx> {
    private final boolean zzRc;

    public zzmb(boolean z) {
        this.zzRc = z;
    }

    private void zza(zzlx zzlxVar, JSONObject jSONObject, SimpleArrayMap simpleArrayMap) throws JSONException {
        simpleArrayMap.put(jSONObject.getString("name"), zzlxVar.zza(jSONObject, "image_value", this.zzRc));
    }

    private void zza(JSONObject jSONObject, SimpleArrayMap simpleArrayMap) throws JSONException {
        simpleArrayMap.put(jSONObject.getString("name"), jSONObject.getString("string_value"));
    }

    private <K, V> SimpleArrayMap zzc(SimpleArrayMap simpleArrayMap) throws ExecutionException, InterruptedException {
        SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= simpleArrayMap.size()) {
                return simpleArrayMap2;
            }
            simpleArrayMap2.put(simpleArrayMap.keyAt(i2), ((Future) simpleArrayMap.valueAt(i2)).get());
            i = i2 + 1;
        }
    }

    @Override
    public zzgx zza(zzlx zzlxVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
        zzqm zzqmVarZzd = zzlxVar.zzd(jSONObject);
        zzqm zzqmVarZzc = zzlxVar.zzc(jSONObject, "video");
        JSONArray jSONArray = jSONObject.getJSONArray("custom_assets");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string = jSONObject2.getString("type");
            if ("string".equals(string)) {
                zza(jSONObject2, simpleArrayMap2);
            } else if ("image".equals(string)) {
                zza(zzlxVar, jSONObject2, simpleArrayMap);
            } else {
                String strValueOf = String.valueOf(string);
                zzpk.zzbh(strValueOf.length() != 0 ? "Unknown custom asset type: ".concat(strValueOf) : new String("Unknown custom asset type: "));
            }
        }
        zzqw zzqwVarZzb = zzlx.zzb(zzqmVarZzc);
        return new zzgx(jSONObject.getString("custom_template_id"), zzc(simpleArrayMap), simpleArrayMap2, (zzgs) zzqmVarZzd.get(), zzqwVarZzb != null ? zzqwVarZzb.zzlG() : null, zzqwVarZzb != null ? zzqwVarZzb.getView() : null);
    }
}
