package com.google.android.gms.internal;

import java.util.Arrays;

@zzme
class zzja {
    private final Object[] mParams;

    zzja(zzec zzecVar, String str, int i) {
        this.mParams = com.google.android.gms.ads.internal.zzd.zza((String) zzgd.zzDe.get(), zzecVar, str, i, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzja) {
            return Arrays.equals(this.mParams, ((zzja) obj).mParams);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.mParams);
    }

    public String toString() {
        String strValueOf = String.valueOf(Arrays.toString(this.mParams));
        return new StringBuilder(String.valueOf(strValueOf).length() + 24).append("[InterstitialAdPoolKey ").append(strValueOf).append("]").toString();
    }
}
