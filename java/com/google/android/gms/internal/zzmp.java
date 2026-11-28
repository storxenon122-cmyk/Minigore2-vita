package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public final class zzmp extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzmq();
    public final boolean zzSL;

    @Nullable
    public final List zzSM;

    public zzmp() {
        this(false, Collections.emptyList());
    }

    public zzmp(boolean z) {
        this(z, Collections.emptyList());
    }

    public zzmp(boolean z, List list) {
        this.zzSL = z;
        this.zzSM = list;
    }

    @Nullable
    public static zzmp zzf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new zzmp();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reporting_urls");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                } catch (JSONException e) {
                    zzpk.zzc("Error grabbing url from json.", e);
                }
            }
        }
        return new zzmp(jSONObject.optBoolean("enable_protection"), arrayList);
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzmq.zza(this, parcel, i);
    }
}
