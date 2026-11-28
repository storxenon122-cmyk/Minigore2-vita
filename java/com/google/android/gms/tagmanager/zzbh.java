package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import com.google.android.gms.internal.zzbjf;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class zzbh {
    private static zzak.zza zzK(Object obj) throws JSONException {
        return zzdl.zzR(zzL(obj));
    }

    static Object zzL(Object obj) throws JSONException {
        if (obj instanceof JSONArray) {
            throw new RuntimeException("JSONArrays are not supported");
        }
        if (JSONObject.NULL.equals(obj)) {
            throw new RuntimeException("JSON nulls are not supported");
        }
        if (!(obj instanceof JSONObject)) {
            return obj;
        }
        JSONObject jSONObject = (JSONObject) obj;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, zzL(jSONObject.get(next)));
        }
        return map;
    }

    public static zzbjf.zzc zzhl(String str) throws JSONException {
        zzak.zza zzaVarZzK = zzK(new JSONObject(str));
        zzbjf.zzd zzdVarZzTy = zzbjf.zzc.zzTy();
        for (int i = 0; i < zzaVarZzK.zzlv.length; i++) {
            zzdVarZzTy.zzc(zzbjf.zza.zzTw().zzb(com.google.android.gms.internal.zzai.INSTANCE_NAME.toString(), zzaVarZzK.zzlv[i]).zzb(com.google.android.gms.internal.zzai.FUNCTION.toString(), zzdl.zzhw(zzn.zzQd())).zzb(zzn.zzQe(), zzaVarZzK.zzlw[i]).zzTx());
        }
        return zzdVarZzTy.zzTA();
    }
}
