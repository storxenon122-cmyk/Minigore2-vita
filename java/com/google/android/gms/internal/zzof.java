package com.google.android.gms.internal;

@zzme
public class zzof {
    public final int errorCode;
    public final String zzKq;
    public final long zzLn;
    public final String zzVB;

    public static final class zza {
        private String zzKW;
        private int zzPY;
        private String zzVC;
        private long zzVD;

        static String zza(zza zzaVar) {
            return zzaVar.zzKW;
        }

        static String zzb(zza zzaVar) {
            return zzaVar.zzVC;
        }

        static int zzc(zza zzaVar) {
            return zzaVar.zzPY;
        }

        static long zzd(zza zzaVar) {
            return zzaVar.zzVD;
        }

        public zza zzaP(String str) {
            this.zzKW = str;
            return this;
        }

        public zza zzaQ(String str) {
            this.zzVC = str;
            return this;
        }

        public zza zzae(int i) {
            this.zzPY = i;
            return this;
        }

        public zzof zzjK() {
            return new zzof(this, null);
        }

        public zza zzl(long j) {
            this.zzVD = j;
            return this;
        }
    }

    private zzof(zza zzaVar) {
        this.zzVB = zza.zza(zzaVar);
        this.zzKq = zza.zzb(zzaVar);
        this.errorCode = zza.zzc(zzaVar);
        this.zzLn = zza.zzd(zzaVar);
    }

    zzof(zza zzaVar, 1 r2) {
        this(zzaVar);
    }
}
