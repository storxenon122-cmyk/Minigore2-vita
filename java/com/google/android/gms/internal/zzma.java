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
public class zzma implements zzlx.zza<zzgw> {
    private final boolean zzRc;
    private final boolean zzRd;

    public zzma(boolean z, boolean z2) {
        this.zzRc = z;
        this.zzRd = z2;
    }

    @Override
    public zzgw zza(zzlx zzlxVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException {
        List listZza = zzlxVar.zza(jSONObject, "images", true, this.zzRc, this.zzRd);
        zzqm zzqmVarZza = zzlxVar.zza(jSONObject, "secondary_image", false, this.zzRc);
        zzqm zzqmVarZzd = zzlxVar.zzd(jSONObject);
        zzqm zzqmVarZzc = zzlxVar.zzc(jSONObject, "video");
        ArrayList arrayList = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add((zzgu) ((zzqm) it.next()).get());
        }
        zzqw zzqwVarZzb = zzlx.zzb(zzqmVarZzc);
        return new zzgw(jSONObject.getString("headline"), arrayList, jSONObject.getString("body"), (zzhf) zzqmVarZza.get(), jSONObject.getString("call_to_action"), jSONObject.getString("advertiser"), (zzgs) zzqmVarZzd.get(), new Bundle(), zzqwVarZzb != null ? zzqwVarZzb.zzlG() : null, zzqwVarZzb != null ? zzqwVarZzb.getView() : null);
    }
}
