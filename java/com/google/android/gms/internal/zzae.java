package com.google.android.gms.internal;

import java.io.IOException;

public interface zzae {

    public static final class zza extends zzbxn<zza> {
        public zzb zzaK;
        public zzc zzaL;

        public zza() {
            this.zzcuR = -1;
        }

        public static zza zzc(byte[] bArr) throws zzbxs {
            return (zza) zzbxt.zza(new zza(), bArr);
        }

        @Override
        public zza zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 10:
                        if (this.zzaK == null) {
                            this.zzaK = new zzb();
                        }
                        zzbxlVar.zza(this.zzaK);
                        break;
                    case 18:
                        if (this.zzaL == null) {
                            this.zzaL = new zzc();
                        }
                        zzbxlVar.zza(this.zzaL);
                        break;
                    default:
                        if (!super.zza(zzbxlVar, iZzaeo)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzaK != null) {
                zzbxmVar.zza(1, this.zzaK);
            }
            if (this.zzaL != null) {
                zzbxmVar.zza(2, this.zzaL);
            }
            super.zza(zzbxmVar);
        }

        @Override
        protected int zzu() {
            int iZzu = super.zzu();
            if (this.zzaK != null) {
                iZzu += zzbxm.zzc(1, this.zzaK);
            }
            return this.zzaL != null ? iZzu + zzbxm.zzc(2, this.zzaL) : iZzu;
        }
    }

    public static final class zzb extends zzbxn<zzb> {
        public Integer zzaM = null;

        public zzb() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzaM != null) {
                zzbxmVar.zzJ(27, this.zzaM.intValue());
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zzb zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 216:
                        int iZzaes = zzbxlVar.zzaes();
                        switch (iZzaes) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                this.zzaM = Integer.valueOf(iZzaes);
                                break;
                        }
                        break;
                    default:
                        if (!super.zza(zzbxlVar, iZzaeo)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override
        protected int zzu() {
            int iZzu = super.zzu();
            return this.zzaM != null ? iZzu + zzbxm.zzL(27, this.zzaM.intValue()) : iZzu;
        }
    }

    public static final class zzc extends zzbxn<zzc> {
        public String zzaN = null;
        public String zzaO = null;
        public String zzaP = null;
        public String zzaQ = null;
        public String zzaR = null;

        public zzc() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzaN != null) {
                zzbxmVar.zzq(1, this.zzaN);
            }
            if (this.zzaO != null) {
                zzbxmVar.zzq(2, this.zzaO);
            }
            if (this.zzaP != null) {
                zzbxmVar.zzq(3, this.zzaP);
            }
            if (this.zzaQ != null) {
                zzbxmVar.zzq(4, this.zzaQ);
            }
            if (this.zzaR != null) {
                zzbxmVar.zzq(5, this.zzaR);
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zzc zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 10:
                        this.zzaN = zzbxlVar.readString();
                        break;
                    case 18:
                        this.zzaO = zzbxlVar.readString();
                        break;
                    case 26:
                        this.zzaP = zzbxlVar.readString();
                        break;
                    case 34:
                        this.zzaQ = zzbxlVar.readString();
                        break;
                    case 42:
                        this.zzaR = zzbxlVar.readString();
                        break;
                    default:
                        if (!super.zza(zzbxlVar, iZzaeo)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override
        protected int zzu() {
            int iZzu = super.zzu();
            if (this.zzaN != null) {
                iZzu += zzbxm.zzr(1, this.zzaN);
            }
            if (this.zzaO != null) {
                iZzu += zzbxm.zzr(2, this.zzaO);
            }
            if (this.zzaP != null) {
                iZzu += zzbxm.zzr(3, this.zzaP);
            }
            if (this.zzaQ != null) {
                iZzu += zzbxm.zzr(4, this.zzaQ);
            }
            return this.zzaR != null ? iZzu + zzbxm.zzr(5, this.zzaR) : iZzu;
        }
    }
}
