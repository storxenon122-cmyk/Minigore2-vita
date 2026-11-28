package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.internal.zzlx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzlz implements zzlx.zza<zzgv> {
    private final boolean zzRc;
    private final boolean zzRd;

    public zzlz(boolean z, boolean z2) {
        this.zzRc = z;
        this.zzRd = z2;
    }

    @Override
    public zzgv zza(zzlx zzlxVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        List listZza = zzlxVar.zza(jSONObject, "images", true, this.zzRc, this.zzRd);
        zzqm zzqmVarZza = zzlxVar.zza(jSONObject, "app_icon", true, this.zzRc);
        zzqm zzqmVarZzc = zzlxVar.zzc(jSONObject, "video");
        zzqm zzqmVarZzd = zzlxVar.zzd(jSONObject);
        ArrayList arrayList = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add((zzgu) ((zzqm) it.next()).get());
        }
        zzqw zzqwVarZzb = zzlx.zzb(zzqmVarZzc);
        return new zzgv(jSONObject.getString("headline"), arrayList, jSONObject.getString("body"), (zzhf) zzqmVarZza.get(), jSONObject.getString("call_to_action"), jSONObject.optDouble("rating", -1.0d), jSONObject.optString("store"), jSONObject.optString("price"), (zzgs) zzqmVarZzd.get(), new Bundle(), zzqwVarZzb != null ? zzqwVarZzb.zzlG() : null, zzqwVarZzb != null ? zzqwVarZzb.getView() : null);
    }
}
