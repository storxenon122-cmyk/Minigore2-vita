package com.google.android.gms.internal;

import com.google.android.gms.internal.zzso;

public class zztk extends zzso<zztl> {

    private static class zza extends zzrz implements zzso.zza<zztl> {
        private final zztl zzagN;

        public zza(zzsc zzscVar) {
            super(zzscVar);
            this.zzagN = new zztl();
        }

        @Override
        public void zzd(String str, int i) {
            if ("ga_sessionTimeout".equals(str)) {
                this.zzagN.zzagP = i;
            } else {
                zzd("int configuration name not recognized", str);
            }
        }

        @Override
        public void zze(String str, boolean z) {
            if ("ga_autoActivityTracking".equals(str)) {
                this.zzagN.zzagQ = z ? 1 : 0;
                return;
            }
            if ("ga_anonymizeIp".equals(str)) {
                this.zzagN.zzagR = z ? 1 : 0;
            } else if (!"ga_reportUncaughtExceptions".equals(str)) {
                zzd("bool configuration name not recognized", str);
            } else {
                this.zzagN.zzagS = z ? 1 : 0;
            }
        }

        @Override
        public void zzp(String str, String str2) {
            this.zzagN.zzagT.put(str, str2);
        }

        @Override
        public void zzq(String str, String str2) {
            if ("ga_trackingId".equals(str)) {
                this.zzagN.zzabs = str2;
                return;
            }
            if (!"ga_sampleFrequency".equals(str)) {
                zzd("string configuration name not recognized", str);
                return;
            }
            try {
                this.zzagN.zzagO = Double.parseDouble(str2);
            } catch (NumberFormatException e) {
                zzc("Error parsing ga_sampleFrequency value", str2, e);
            }
        }

        @Override
        public zztl zzoV() {
            return this.zzagN;
        }
    }

    public zztk(zzsc zzscVar) {
        super(zzscVar, new zza(zzscVar));
    }
}
