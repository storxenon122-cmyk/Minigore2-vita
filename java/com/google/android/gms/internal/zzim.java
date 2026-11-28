package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzim implements zzid {
    private final Object zzrJ = new Object();
    private final Map zzIt = new HashMap();

    public interface zza {
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get("fail");
        map.get("fail_reason");
        String str3 = (String) map.get("result");
        synchronized (this.zzrJ) {
            if (((zza) this.zzIt.remove(str)) == null) {
                String strValueOf = String.valueOf(str);
                zzpk.zzbh(strValueOf.length() != 0 ? "Received result for unexpected method invocation: ".concat(strValueOf) : new String("Received result for unexpected method invocation: "));
            } else if (TextUtils.isEmpty(str2)) {
                if (str3 == null) {
                    return;
                }
                try {
                    new JSONObject(str3);
                } catch (JSONException e) {
                    e.getMessage();
                }
            }
        }
    }
}
