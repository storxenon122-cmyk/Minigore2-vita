package com.google.android.gms.internal;

import java.util.AbstractMap;
import java.util.HashSet;
import org.json.JSONObject;

@zzme
public class zzjl implements zzjk {
    private final zzjj zzKl;
    private final HashSet zzKm = new HashSet();

    public zzjl(zzjj zzjjVar) {
        this.zzKl = zzjjVar;
    }

    @Override
    public void zza(String str, zzid zzidVar) {
        this.zzKl.zza(str, zzidVar);
        this.zzKm.add(new AbstractMap.SimpleEntry(str, zzidVar));
    }

    @Override
    public void zza(String str, JSONObject jSONObject) {
        this.zzKl.zza(str, jSONObject);
    }

    @Override
    public void zzb(String str, zzid zzidVar) {
        this.zzKl.zzb(str, zzidVar);
        this.zzKm.remove(new AbstractMap.SimpleEntry(str, zzidVar));
    }

    @Override
    public void zzb(String str, JSONObject jSONObject) {
        this.zzKl.zzb(str, jSONObject);
    }

    @Override
    public void zzgT() {
        for (AbstractMap.SimpleEntry simpleEntry : this.zzKm) {
            String strValueOf = String.valueOf(((zzid) simpleEntry.getValue()).toString());
            zzpk.v(strValueOf.length() != 0 ? "Unregistering eventhandler: ".concat(strValueOf) : new String("Unregistering eventhandler: "));
            this.zzKl.zzb((String) simpleEntry.getKey(), (zzid) simpleEntry.getValue());
        }
        this.zzKm.clear();
    }

    @Override
    public void zzj(String str, String str2) {
        this.zzKl.zzj(str, str2);
    }
}
