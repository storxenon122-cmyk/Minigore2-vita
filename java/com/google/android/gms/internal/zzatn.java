package com.google.android.gms.internal;

class zzatn {
    final String mAppId;
    final String mName;
    final long zzbrA;
    final long zzbrB;
    final long zzbrC;

    zzatn(String str, String str2, long j, long j2, long j3) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        com.google.android.gms.common.internal.zzac.zzax(j >= 0);
        com.google.android.gms.common.internal.zzac.zzax(j2 >= 0);
        this.mAppId = str;
        this.mName = str2;
        this.zzbrA = j;
        this.zzbrB = j2;
        this.zzbrC = j3;
    }

    zzatn zzLV() {
        return new zzatn(this.mAppId, this.mName, this.zzbrA + 1, this.zzbrB + 1, this.zzbrC);
    }

    zzatn zzap(long j) {
        return new zzatn(this.mAppId, this.mName, this.zzbrA, this.zzbrB, j);
    }
}
