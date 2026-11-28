package com.google.firebase.iid;

import android.support.annotation.Nullable;
import android.text.TextUtils;

public class zze {
    private static final Object zztX = new Object();
    private final zzh zzclv;

    zze(zzh zzhVar) {
        this.zzclv = zzhVar;
    }

    @Nullable
    String zzabS() {
        String str = null;
        synchronized (zztX) {
            String string = this.zzclv.zzabX().getString("topic_operaion_queue", null);
            if (string != null) {
                String[] strArrSplit = string.split(",");
                if (strArrSplit.length > 1 && !TextUtils.isEmpty(strArrSplit[1])) {
                    str = strArrSplit[1];
                }
            }
        }
        return str;
    }

    void zzjt(String str) {
        synchronized (zztX) {
            String string = this.zzclv.zzabX().getString("topic_operaion_queue", "");
            String strValueOf = String.valueOf(",");
            this.zzclv.zzabX().edit().putString("topic_operaion_queue", new StringBuilder(String.valueOf(string).length() + String.valueOf(strValueOf).length() + String.valueOf(str).length()).append(string).append(strValueOf).append(str).toString()).apply();
        }
    }

    boolean zzjx(String str) {
        boolean z;
        synchronized (zztX) {
            String string = this.zzclv.zzabX().getString("topic_operaion_queue", "");
            String strValueOf = String.valueOf(",");
            String strValueOf2 = String.valueOf(str);
            if (string.startsWith(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf))) {
                String strValueOf3 = String.valueOf(",");
                String strValueOf4 = String.valueOf(str);
                this.zzclv.zzabX().edit().putString("topic_operaion_queue", string.substring((strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).length())).apply();
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
