package com.google.android.gms.internal;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.UUID;

public final class zzru extends com.google.android.gms.analytics.zzf<zzru> {
    private String zzado;
    private int zzadp;
    private int zzadq;
    private String zzadr;
    private String zzads;
    private boolean zzadt;
    private boolean zzadu;

    public zzru() {
        this(false);
    }

    public zzru(boolean z) {
        this(z, zznA());
    }

    public zzru(boolean z, int i) {
        com.google.android.gms.common.internal.zzac.zzcX(i);
        this.zzadp = i;
        this.zzadu = z;
    }

    static int zznA() {
        UUID uuidRandomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (uuidRandomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits != 0) {
            return leastSignificantBits;
        }
        int mostSignificantBits = (int) (uuidRandomUUID.getMostSignificantBits() & 2147483647L);
        if (mostSignificantBits != 0) {
            return mostSignificantBits;
        }
        Log.e("GAv4", "UUID.randomUUID() returned 0.");
        return Integer.MAX_VALUE;
    }

    public void setScreenName(String str) {
        this.zzado = str;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("screenName", this.zzado);
        map.put("interstitial", Boolean.valueOf(this.zzadt));
        map.put("automatic", Boolean.valueOf(this.zzadu));
        map.put("screenId", Integer.valueOf(this.zzadp));
        map.put("referrerScreenId", Integer.valueOf(this.zzadq));
        map.put("referrerScreenName", this.zzadr);
        map.put("referrerUri", this.zzads);
        return zzj(map);
    }

    public void zzU(boolean z) {
        this.zzadu = z;
    }

    public void zzV(boolean z) {
        this.zzadt = z;
    }

    @Override
    public void zzb(zzru zzruVar) {
        if (!TextUtils.isEmpty(this.zzado)) {
            zzruVar.setScreenName(this.zzado);
        }
        if (this.zzadp != 0) {
            zzruVar.zzaF(this.zzadp);
        }
        if (this.zzadq != 0) {
            zzruVar.zzaG(this.zzadq);
        }
        if (!TextUtils.isEmpty(this.zzadr)) {
            zzruVar.zzbH(this.zzadr);
        }
        if (!TextUtils.isEmpty(this.zzads)) {
            zzruVar.zzbI(this.zzads);
        }
        if (this.zzadt) {
            zzruVar.zzV(this.zzadt);
        }
        if (this.zzadu) {
            zzruVar.zzU(this.zzadu);
        }
    }

    public void zzaF(int i) {
        this.zzadp = i;
    }

    public void zzaG(int i) {
        this.zzadq = i;
    }

    public void zzbH(String str) {
        this.zzadr = str;
    }

    public void zzbI(String str) {
        if (TextUtils.isEmpty(str)) {
            this.zzads = null;
        } else {
            this.zzads = str;
        }
    }

    public String zznB() {
        return this.zzado;
    }

    public int zznC() {
        return this.zzadp;
    }

    public String zznD() {
        return this.zzads;
    }
}
