package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzzz;
import java.util.ArrayList;

public class zzb extends Exception {
    private final ArrayMap zzayL;

    public zzb(ArrayMap arrayMap) {
        this.zzayL = arrayMap;
    }

    @Override
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (zzzz zzzzVar : this.zzayL.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) this.zzayL.get(zzzzVar);
            if (connectionResult.isSuccess()) {
                z = false;
            }
            String strValueOf = String.valueOf(zzzzVar.zzvw());
            String strValueOf2 = String.valueOf(connectionResult);
            arrayList.add(new StringBuilder(String.valueOf(strValueOf).length() + 2 + String.valueOf(strValueOf2).length()).append(strValueOf).append(": ").append(strValueOf2).toString());
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }

    public ConnectionResult zza(zzc zzcVar) {
        zzzz apiKey = zzcVar.getApiKey();
        zzac.zzb(this.zzayL.get(apiKey) != null, "The given API was not part of the availability request.");
        return (ConnectionResult) this.zzayL.get(apiKey);
    }

    public ArrayMap zzvj() {
        return this.zzayL;
    }
}
