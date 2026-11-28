package com.google.android.gms.internal;

import java.io.IOException;

public interface zzag {

    public static final class zza extends zzbxn<zza> {
        public zzb zzbD;
        public zza zzbS;
        public zzb zzbU;
        public zze zzcb;
        public String zzbb = null;
        public String zzba = null;
        public Long zzbc = null;
        public Long zzbd = null;
        public Long zzbe = null;
        public Long zzbf = null;
        public Long zzbg = null;
        public Long zzbh = null;
        public Long zzbi = null;
        public Long zzbj = null;
        public Long zzbk = null;
        public Long zzbl = null;
        public String zzbm = null;
        public Long zzbn = null;
        public Long zzbo = null;
        public Long zzbp = null;
        public Long zzbq = null;
        public Long zzbr = null;
        public Long zzbs = null;
        public Long zzbt = null;
        public Long zzbu = null;
        public Long zzbv = null;
        public String zzaN = null;
        public String zzbw = null;
        public Long zzbx = null;
        public Long zzby = null;
        public Long zzbz = null;
        public String zzaP = null;
        public Long zzbA = null;
        public Long zzbB = null;
        public Long zzbC = null;
        public Long zzbE = null;
        public Long zzbF = null;
        public Long zzbG = null;
        public Long zzbH = null;
        public Long zzbI = null;
        public Long zzbJ = null;
        public String zzaQ = null;
        public String zzaR = null;
        public Integer zzbK = null;
        public Integer zzbL = null;
        public Long zzbM = null;
        public Long zzbN = null;
        public Long zzbO = null;
        public Long zzbP = null;
        public Long zzbQ = null;
        public Integer zzbR = null;
        public zza[] zzbT = zza.zzv();
        public Long zzbV = null;
        public String zzbW = null;
        public Integer zzbX = null;
        public Boolean zzbY = null;
        public String zzbZ = null;
        public Long zzca = null;

        public static final class zza extends zzbxn<zza> {
            private static volatile zza[] zzcc;
            public Long zzbn = null;
            public Long zzbo = null;
            public Long zzcd = null;
            public Long zzce = null;
            public Long zzcf = null;
            public Long zzcg = null;
            public Integer zzch = null;
            public Long zzci = null;
            public Long zzcj = null;
            public Long zzck = null;
            public Integer zzcl = null;
            public Long zzcm = null;

            public zza() {
                this.zzcuR = -1;
            }

            public static zza[] zzv() {
                if (zzcc == null) {
                    synchronized (zzbxr.zzcuQ) {
                        if (zzcc == null) {
                            zzcc = new zza[0];
                        }
                    }
                }
                return zzcc;
            }

            @Override
            public void zza(zzbxm zzbxmVar) throws IOException {
                if (this.zzbn != null) {
                    zzbxmVar.zzb(1, this.zzbn.longValue());
                }
                if (this.zzbo != null) {
                    zzbxmVar.zzb(2, this.zzbo.longValue());
                }
                if (this.zzcd != null) {
                    zzbxmVar.zzb(3, this.zzcd.longValue());
                }
                if (this.zzce != null) {
                    zzbxmVar.zzb(4, this.zzce.longValue());
                }
                if (this.zzcf != null) {
                    zzbxmVar.zzb(5, this.zzcf.longValue());
                }
                if (this.zzcg != null) {
                    zzbxmVar.zzb(6, this.zzcg.longValue());
                }
                if (this.zzch != null) {
                    zzbxmVar.zzJ(7, this.zzch.intValue());
                }
                if (this.zzci != null) {
                    zzbxmVar.zzb(8, this.zzci.longValue());
                }
                if (this.zzcj != null) {
                    zzbxmVar.zzb(9, this.zzcj.longValue());
                }
                if (this.zzck != null) {
                    zzbxmVar.zzb(10, this.zzck.longValue());
                }
                if (this.zzcl != null) {
                    zzbxmVar.zzJ(11, this.zzcl.intValue());
                }
                if (this.zzcm != null) {
                    zzbxmVar.zzb(12, this.zzcm.longValue());
                }
                super.zza(zzbxmVar);
            }

            @Override
            public zza zzb(zzbxl zzbxlVar) throws IOException {
                while (true) {
                    int iZzaeo = zzbxlVar.zzaeo();
                    switch (iZzaeo) {
                        case 0:
                            break;
                        case 8:
                            this.zzbn = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 16:
                            this.zzbo = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 24:
                            this.zzcd = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 32:
                            this.zzce = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 40:
                            this.zzcf = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 48:
                            this.zzcg = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 56:
                            int iZzaes = zzbxlVar.zzaes();
                            switch (iZzaes) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzch = Integer.valueOf(iZzaes);
                                    break;
                            }
                            break;
                        case 64:
                            this.zzci = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 72:
                            this.zzcj = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 80:
                            this.zzck = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 88:
                            int iZzaes2 = zzbxlVar.zzaes();
                            switch (iZzaes2) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzcl = Integer.valueOf(iZzaes2);
                                    break;
                            }
                            break;
                        case 96:
                            this.zzcm = Long.valueOf(zzbxlVar.zzaer());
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
                if (this.zzbn != null) {
                    iZzu += zzbxm.zzf(1, this.zzbn.longValue());
                }
                if (this.zzbo != null) {
                    iZzu += zzbxm.zzf(2, this.zzbo.longValue());
                }
                if (this.zzcd != null) {
                    iZzu += zzbxm.zzf(3, this.zzcd.longValue());
                }
                if (this.zzce != null) {
                    iZzu += zzbxm.zzf(4, this.zzce.longValue());
                }
                if (this.zzcf != null) {
                    iZzu += zzbxm.zzf(5, this.zzcf.longValue());
                }
                if (this.zzcg != null) {
                    iZzu += zzbxm.zzf(6, this.zzcg.longValue());
                }
                if (this.zzch != null) {
                    iZzu += zzbxm.zzL(7, this.zzch.intValue());
                }
                if (this.zzci != null) {
                    iZzu += zzbxm.zzf(8, this.zzci.longValue());
                }
                if (this.zzcj != null) {
                    iZzu += zzbxm.zzf(9, this.zzcj.longValue());
                }
                if (this.zzck != null) {
                    iZzu += zzbxm.zzf(10, this.zzck.longValue());
                }
                if (this.zzcl != null) {
                    iZzu += zzbxm.zzL(11, this.zzcl.intValue());
                }
                return this.zzcm != null ? iZzu + zzbxm.zzf(12, this.zzcm.longValue()) : iZzu;
            }
        }

        public static final class zzb extends zzbxn<zzb> {
            public Long zzbP = null;
            public Long zzbQ = null;
            public Long zzcn = null;

            public zzb() {
                this.zzcuR = -1;
            }

            @Override
            public void zza(zzbxm zzbxmVar) throws IOException {
                if (this.zzbP != null) {
                    zzbxmVar.zzb(1, this.zzbP.longValue());
                }
                if (this.zzbQ != null) {
                    zzbxmVar.zzb(2, this.zzbQ.longValue());
                }
                if (this.zzcn != null) {
                    zzbxmVar.zzb(3, this.zzcn.longValue());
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
                        case 8:
                            this.zzbP = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 16:
                            this.zzbQ = Long.valueOf(zzbxlVar.zzaer());
                            break;
                        case 24:
                            this.zzcn = Long.valueOf(zzbxlVar.zzaer());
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
                if (this.zzbP != null) {
                    iZzu += zzbxm.zzf(1, this.zzbP.longValue());
                }
                if (this.zzbQ != null) {
                    iZzu += zzbxm.zzf(2, this.zzbQ.longValue());
                }
                return this.zzcn != null ? iZzu + zzbxm.zzf(3, this.zzcn.longValue()) : iZzu;
            }
        }

        public zza() {
            this.zzcuR = -1;
        }

        public static zza zzd(byte[] bArr) throws zzbxs {
            return (zza) zzbxt.zza(new zza(), bArr);
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzbb != null) {
                zzbxmVar.zzq(1, this.zzbb);
            }
            if (this.zzba != null) {
                zzbxmVar.zzq(2, this.zzba);
            }
            if (this.zzbc != null) {
                zzbxmVar.zzb(3, this.zzbc.longValue());
            }
            if (this.zzbd != null) {
                zzbxmVar.zzb(4, this.zzbd.longValue());
            }
            if (this.zzbe != null) {
                zzbxmVar.zzb(5, this.zzbe.longValue());
            }
            if (this.zzbf != null) {
                zzbxmVar.zzb(6, this.zzbf.longValue());
            }
            if (this.zzbg != null) {
                zzbxmVar.zzb(7, this.zzbg.longValue());
            }
            if (this.zzbh != null) {
                zzbxmVar.zzb(8, this.zzbh.longValue());
            }
            if (this.zzbi != null) {
                zzbxmVar.zzb(9, this.zzbi.longValue());
            }
            if (this.zzbj != null) {
                zzbxmVar.zzb(10, this.zzbj.longValue());
            }
            if (this.zzbk != null) {
                zzbxmVar.zzb(11, this.zzbk.longValue());
            }
            if (this.zzbl != null) {
                zzbxmVar.zzb(12, this.zzbl.longValue());
            }
            if (this.zzbm != null) {
                zzbxmVar.zzq(13, this.zzbm);
            }
            if (this.zzbn != null) {
                zzbxmVar.zzb(14, this.zzbn.longValue());
            }
            if (this.zzbo != null) {
                zzbxmVar.zzb(15, this.zzbo.longValue());
            }
            if (this.zzbp != null) {
                zzbxmVar.zzb(16, this.zzbp.longValue());
            }
            if (this.zzbq != null) {
                zzbxmVar.zzb(17, this.zzbq.longValue());
            }
            if (this.zzbr != null) {
                zzbxmVar.zzb(18, this.zzbr.longValue());
            }
            if (this.zzbs != null) {
                zzbxmVar.zzb(19, this.zzbs.longValue());
            }
            if (this.zzbt != null) {
                zzbxmVar.zzb(20, this.zzbt.longValue());
            }
            if (this.zzbV != null) {
                zzbxmVar.zzb(21, this.zzbV.longValue());
            }
            if (this.zzbu != null) {
                zzbxmVar.zzb(22, this.zzbu.longValue());
            }
            if (this.zzbv != null) {
                zzbxmVar.zzb(23, this.zzbv.longValue());
            }
            if (this.zzbW != null) {
                zzbxmVar.zzq(24, this.zzbW);
            }
            if (this.zzca != null) {
                zzbxmVar.zzb(25, this.zzca.longValue());
            }
            if (this.zzbX != null) {
                zzbxmVar.zzJ(26, this.zzbX.intValue());
            }
            if (this.zzaN != null) {
                zzbxmVar.zzq(27, this.zzaN);
            }
            if (this.zzbY != null) {
                zzbxmVar.zzg(28, this.zzbY.booleanValue());
            }
            if (this.zzbw != null) {
                zzbxmVar.zzq(29, this.zzbw);
            }
            if (this.zzbZ != null) {
                zzbxmVar.zzq(30, this.zzbZ);
            }
            if (this.zzbx != null) {
                zzbxmVar.zzb(31, this.zzbx.longValue());
            }
            if (this.zzby != null) {
                zzbxmVar.zzb(32, this.zzby.longValue());
            }
            if (this.zzbz != null) {
                zzbxmVar.zzb(33, this.zzbz.longValue());
            }
            if (this.zzaP != null) {
                zzbxmVar.zzq(34, this.zzaP);
            }
            if (this.zzbA != null) {
                zzbxmVar.zzb(35, this.zzbA.longValue());
            }
            if (this.zzbB != null) {
                zzbxmVar.zzb(36, this.zzbB.longValue());
            }
            if (this.zzbC != null) {
                zzbxmVar.zzb(37, this.zzbC.longValue());
            }
            if (this.zzbD != null) {
                zzbxmVar.zza(38, this.zzbD);
            }
            if (this.zzbE != null) {
                zzbxmVar.zzb(39, this.zzbE.longValue());
            }
            if (this.zzbF != null) {
                zzbxmVar.zzb(40, this.zzbF.longValue());
            }
            if (this.zzbG != null) {
                zzbxmVar.zzb(41, this.zzbG.longValue());
            }
            if (this.zzbH != null) {
                zzbxmVar.zzb(42, this.zzbH.longValue());
            }
            if (this.zzbT != null && this.zzbT.length > 0) {
                for (int i = 0; i < this.zzbT.length; i++) {
                    zza zzaVar = this.zzbT[i];
                    if (zzaVar != null) {
                        zzbxmVar.zza(43, zzaVar);
                    }
                }
            }
            if (this.zzbI != null) {
                zzbxmVar.zzb(44, this.zzbI.longValue());
            }
            if (this.zzbJ != null) {
                zzbxmVar.zzb(45, this.zzbJ.longValue());
            }
            if (this.zzaQ != null) {
                zzbxmVar.zzq(46, this.zzaQ);
            }
            if (this.zzaR != null) {
                zzbxmVar.zzq(47, this.zzaR);
            }
            if (this.zzbK != null) {
                zzbxmVar.zzJ(48, this.zzbK.intValue());
            }
            if (this.zzbL != null) {
                zzbxmVar.zzJ(49, this.zzbL.intValue());
            }
            if (this.zzbS != null) {
                zzbxmVar.zza(50, this.zzbS);
            }
            if (this.zzbM != null) {
                zzbxmVar.zzb(51, this.zzbM.longValue());
            }
            if (this.zzbN != null) {
                zzbxmVar.zzb(52, this.zzbN.longValue());
            }
            if (this.zzbO != null) {
                zzbxmVar.zzb(53, this.zzbO.longValue());
            }
            if (this.zzbP != null) {
                zzbxmVar.zzb(54, this.zzbP.longValue());
            }
            if (this.zzbQ != null) {
                zzbxmVar.zzb(55, this.zzbQ.longValue());
            }
            if (this.zzbR != null) {
                zzbxmVar.zzJ(56, this.zzbR.intValue());
            }
            if (this.zzbU != null) {
                zzbxmVar.zza(57, this.zzbU);
            }
            if (this.zzcb != null) {
                zzbxmVar.zza(201, this.zzcb);
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zza zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 10:
                        this.zzbb = zzbxlVar.readString();
                        break;
                    case 18:
                        this.zzba = zzbxlVar.readString();
                        break;
                    case 24:
                        this.zzbc = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 32:
                        this.zzbd = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 40:
                        this.zzbe = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 48:
                        this.zzbf = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 56:
                        this.zzbg = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 64:
                        this.zzbh = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 72:
                        this.zzbi = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 80:
                        this.zzbj = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 88:
                        this.zzbk = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 96:
                        this.zzbl = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 106:
                        this.zzbm = zzbxlVar.readString();
                        break;
                    case 112:
                        this.zzbn = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 120:
                        this.zzbo = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 128:
                        this.zzbp = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 136:
                        this.zzbq = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 144:
                        this.zzbr = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 152:
                        this.zzbs = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 160:
                        this.zzbt = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 168:
                        this.zzbV = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 176:
                        this.zzbu = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 184:
                        this.zzbv = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 194:
                        this.zzbW = zzbxlVar.readString();
                        break;
                    case 200:
                        this.zzca = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 208:
                        int iZzaes = zzbxlVar.zzaes();
                        switch (iZzaes) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.zzbX = Integer.valueOf(iZzaes);
                                break;
                        }
                        break;
                    case 218:
                        this.zzaN = zzbxlVar.readString();
                        break;
                    case 224:
                        this.zzbY = Boolean.valueOf(zzbxlVar.zzaeu());
                        break;
                    case 234:
                        this.zzbw = zzbxlVar.readString();
                        break;
                    case 242:
                        this.zzbZ = zzbxlVar.readString();
                        break;
                    case 248:
                        this.zzbx = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 256:
                        this.zzby = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 264:
                        this.zzbz = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 274:
                        this.zzaP = zzbxlVar.readString();
                        break;
                    case 280:
                        this.zzbA = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 288:
                        this.zzbB = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 296:
                        this.zzbC = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 306:
                        if (this.zzbD == null) {
                            this.zzbD = new zzb();
                        }
                        zzbxlVar.zza(this.zzbD);
                        break;
                    case 312:
                        this.zzbE = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 320:
                        this.zzbF = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 328:
                        this.zzbG = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 336:
                        this.zzbH = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 346:
                        int iZzb = zzbxw.zzb(zzbxlVar, 346);
                        int length = this.zzbT == null ? 0 : this.zzbT.length;
                        zza[] zzaVarArr = new zza[iZzb + length];
                        if (length != 0) {
                            System.arraycopy(this.zzbT, 0, zzaVarArr, 0, length);
                        }
                        while (length < zzaVarArr.length - 1) {
                            zzaVarArr[length] = new zza();
                            zzbxlVar.zza(zzaVarArr[length]);
                            zzbxlVar.zzaeo();
                            length++;
                        }
                        zzaVarArr[length] = new zza();
                        zzbxlVar.zza(zzaVarArr[length]);
                        this.zzbT = zzaVarArr;
                        break;
                    case 352:
                        this.zzbI = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 360:
                        this.zzbJ = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 370:
                        this.zzaQ = zzbxlVar.readString();
                        break;
                    case 378:
                        this.zzaR = zzbxlVar.readString();
                        break;
                    case 384:
                        int iZzaes2 = zzbxlVar.zzaes();
                        switch (iZzaes2) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbK = Integer.valueOf(iZzaes2);
                                break;
                        }
                        break;
                    case 392:
                        int iZzaes3 = zzbxlVar.zzaes();
                        switch (iZzaes3) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbL = Integer.valueOf(iZzaes3);
                                break;
                        }
                        break;
                    case 402:
                        if (this.zzbS == null) {
                            this.zzbS = new zza();
                        }
                        zzbxlVar.zza(this.zzbS);
                        break;
                    case 408:
                        this.zzbM = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 416:
                        this.zzbN = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 424:
                        this.zzbO = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 432:
                        this.zzbP = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 440:
                        this.zzbQ = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 448:
                        int iZzaes4 = zzbxlVar.zzaes();
                        switch (iZzaes4) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbR = Integer.valueOf(iZzaes4);
                                break;
                        }
                        break;
                    case 458:
                        if (this.zzbU == null) {
                            this.zzbU = new zzb();
                        }
                        zzbxlVar.zza(this.zzbU);
                        break;
                    case 1610:
                        if (this.zzcb == null) {
                            this.zzcb = new zze();
                        }
                        zzbxlVar.zza(this.zzcb);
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
            if (this.zzbb != null) {
                iZzu += zzbxm.zzr(1, this.zzbb);
            }
            if (this.zzba != null) {
                iZzu += zzbxm.zzr(2, this.zzba);
            }
            if (this.zzbc != null) {
                iZzu += zzbxm.zzf(3, this.zzbc.longValue());
            }
            if (this.zzbd != null) {
                iZzu += zzbxm.zzf(4, this.zzbd.longValue());
            }
            if (this.zzbe != null) {
                iZzu += zzbxm.zzf(5, this.zzbe.longValue());
            }
            if (this.zzbf != null) {
                iZzu += zzbxm.zzf(6, this.zzbf.longValue());
            }
            if (this.zzbg != null) {
                iZzu += zzbxm.zzf(7, this.zzbg.longValue());
            }
            if (this.zzbh != null) {
                iZzu += zzbxm.zzf(8, this.zzbh.longValue());
            }
            if (this.zzbi != null) {
                iZzu += zzbxm.zzf(9, this.zzbi.longValue());
            }
            if (this.zzbj != null) {
                iZzu += zzbxm.zzf(10, this.zzbj.longValue());
            }
            if (this.zzbk != null) {
                iZzu += zzbxm.zzf(11, this.zzbk.longValue());
            }
            if (this.zzbl != null) {
                iZzu += zzbxm.zzf(12, this.zzbl.longValue());
            }
            if (this.zzbm != null) {
                iZzu += zzbxm.zzr(13, this.zzbm);
            }
            if (this.zzbn != null) {
                iZzu += zzbxm.zzf(14, this.zzbn.longValue());
            }
            if (this.zzbo != null) {
                iZzu += zzbxm.zzf(15, this.zzbo.longValue());
            }
            if (this.zzbp != null) {
                iZzu += zzbxm.zzf(16, this.zzbp.longValue());
            }
            if (this.zzbq != null) {
                iZzu += zzbxm.zzf(17, this.zzbq.longValue());
            }
            if (this.zzbr != null) {
                iZzu += zzbxm.zzf(18, this.zzbr.longValue());
            }
            if (this.zzbs != null) {
                iZzu += zzbxm.zzf(19, this.zzbs.longValue());
            }
            if (this.zzbt != null) {
                iZzu += zzbxm.zzf(20, this.zzbt.longValue());
            }
            if (this.zzbV != null) {
                iZzu += zzbxm.zzf(21, this.zzbV.longValue());
            }
            if (this.zzbu != null) {
                iZzu += zzbxm.zzf(22, this.zzbu.longValue());
            }
            if (this.zzbv != null) {
                iZzu += zzbxm.zzf(23, this.zzbv.longValue());
            }
            if (this.zzbW != null) {
                iZzu += zzbxm.zzr(24, this.zzbW);
            }
            if (this.zzca != null) {
                iZzu += zzbxm.zzf(25, this.zzca.longValue());
            }
            if (this.zzbX != null) {
                iZzu += zzbxm.zzL(26, this.zzbX.intValue());
            }
            if (this.zzaN != null) {
                iZzu += zzbxm.zzr(27, this.zzaN);
            }
            if (this.zzbY != null) {
                iZzu += zzbxm.zzh(28, this.zzbY.booleanValue());
            }
            if (this.zzbw != null) {
                iZzu += zzbxm.zzr(29, this.zzbw);
            }
            if (this.zzbZ != null) {
                iZzu += zzbxm.zzr(30, this.zzbZ);
            }
            if (this.zzbx != null) {
                iZzu += zzbxm.zzf(31, this.zzbx.longValue());
            }
            if (this.zzby != null) {
                iZzu += zzbxm.zzf(32, this.zzby.longValue());
            }
            if (this.zzbz != null) {
                iZzu += zzbxm.zzf(33, this.zzbz.longValue());
            }
            if (this.zzaP != null) {
                iZzu += zzbxm.zzr(34, this.zzaP);
            }
            if (this.zzbA != null) {
                iZzu += zzbxm.zzf(35, this.zzbA.longValue());
            }
            if (this.zzbB != null) {
                iZzu += zzbxm.zzf(36, this.zzbB.longValue());
            }
            if (this.zzbC != null) {
                iZzu += zzbxm.zzf(37, this.zzbC.longValue());
            }
            if (this.zzbD != null) {
                iZzu += zzbxm.zzc(38, this.zzbD);
            }
            if (this.zzbE != null) {
                iZzu += zzbxm.zzf(39, this.zzbE.longValue());
            }
            if (this.zzbF != null) {
                iZzu += zzbxm.zzf(40, this.zzbF.longValue());
            }
            if (this.zzbG != null) {
                iZzu += zzbxm.zzf(41, this.zzbG.longValue());
            }
            if (this.zzbH != null) {
                iZzu += zzbxm.zzf(42, this.zzbH.longValue());
            }
            if (this.zzbT != null && this.zzbT.length > 0) {
                int iZzc = iZzu;
                for (int i = 0; i < this.zzbT.length; i++) {
                    zza zzaVar = this.zzbT[i];
                    if (zzaVar != null) {
                        iZzc += zzbxm.zzc(43, zzaVar);
                    }
                }
                iZzu = iZzc;
            }
            if (this.zzbI != null) {
                iZzu += zzbxm.zzf(44, this.zzbI.longValue());
            }
            if (this.zzbJ != null) {
                iZzu += zzbxm.zzf(45, this.zzbJ.longValue());
            }
            if (this.zzaQ != null) {
                iZzu += zzbxm.zzr(46, this.zzaQ);
            }
            if (this.zzaR != null) {
                iZzu += zzbxm.zzr(47, this.zzaR);
            }
            if (this.zzbK != null) {
                iZzu += zzbxm.zzL(48, this.zzbK.intValue());
            }
            if (this.zzbL != null) {
                iZzu += zzbxm.zzL(49, this.zzbL.intValue());
            }
            if (this.zzbS != null) {
                iZzu += zzbxm.zzc(50, this.zzbS);
            }
            if (this.zzbM != null) {
                iZzu += zzbxm.zzf(51, this.zzbM.longValue());
            }
            if (this.zzbN != null) {
                iZzu += zzbxm.zzf(52, this.zzbN.longValue());
            }
            if (this.zzbO != null) {
                iZzu += zzbxm.zzf(53, this.zzbO.longValue());
            }
            if (this.zzbP != null) {
                iZzu += zzbxm.zzf(54, this.zzbP.longValue());
            }
            if (this.zzbQ != null) {
                iZzu += zzbxm.zzf(55, this.zzbQ.longValue());
            }
            if (this.zzbR != null) {
                iZzu += zzbxm.zzL(56, this.zzbR.intValue());
            }
            if (this.zzbU != null) {
                iZzu += zzbxm.zzc(57, this.zzbU);
            }
            return this.zzcb != null ? iZzu + zzbxm.zzc(201, this.zzcb) : iZzu;
        }
    }

    public static final class zzb extends zzbxn<zzb> {
        public Long zzco = null;
        public Integer zzcp = null;
        public Boolean zzcq = null;
        public int[] zzcr = zzbxw.zzcuW;
        public Long zzcs = null;

        public zzb() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzco != null) {
                zzbxmVar.zzb(1, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                zzbxmVar.zzJ(2, this.zzcp.intValue());
            }
            if (this.zzcq != null) {
                zzbxmVar.zzg(3, this.zzcq.booleanValue());
            }
            if (this.zzcr != null && this.zzcr.length > 0) {
                for (int i = 0; i < this.zzcr.length; i++) {
                    zzbxmVar.zzJ(4, this.zzcr[i]);
                }
            }
            if (this.zzcs != null) {
                zzbxmVar.zza(5, this.zzcs.longValue());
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
                    case 8:
                        this.zzco = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 16:
                        this.zzcp = Integer.valueOf(zzbxlVar.zzaes());
                        break;
                    case 24:
                        this.zzcq = Boolean.valueOf(zzbxlVar.zzaeu());
                        break;
                    case 32:
                        int iZzb = zzbxw.zzb(zzbxlVar, 32);
                        int length = this.zzcr == null ? 0 : this.zzcr.length;
                        int[] iArr = new int[iZzb + length];
                        if (length != 0) {
                            System.arraycopy(this.zzcr, 0, iArr, 0, length);
                        }
                        while (length < iArr.length - 1) {
                            iArr[length] = zzbxlVar.zzaes();
                            zzbxlVar.zzaeo();
                            length++;
                        }
                        iArr[length] = zzbxlVar.zzaes();
                        this.zzcr = iArr;
                        break;
                    case 34:
                        int iZzra = zzbxlVar.zzra(zzbxlVar.zzaex());
                        int position = zzbxlVar.getPosition();
                        int i = 0;
                        while (zzbxlVar.zzaeC() > 0) {
                            zzbxlVar.zzaes();
                            i++;
                        }
                        zzbxlVar.zzrc(position);
                        int length2 = this.zzcr == null ? 0 : this.zzcr.length;
                        int[] iArr2 = new int[i + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzcr, 0, iArr2, 0, length2);
                        }
                        while (length2 < iArr2.length) {
                            iArr2[length2] = zzbxlVar.zzaes();
                            length2++;
                        }
                        this.zzcr = iArr2;
                        zzbxlVar.zzrb(iZzra);
                        break;
                    case 40:
                        this.zzcs = Long.valueOf(zzbxlVar.zzaeq());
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
            if (this.zzco != null) {
                iZzu += zzbxm.zzf(1, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                iZzu += zzbxm.zzL(2, this.zzcp.intValue());
            }
            if (this.zzcq != null) {
                iZzu += zzbxm.zzh(3, this.zzcq.booleanValue());
            }
            if (this.zzcr != null && this.zzcr.length > 0) {
                int iZzrg = 0;
                for (int i = 0; i < this.zzcr.length; i++) {
                    iZzrg += zzbxm.zzrg(this.zzcr[i]);
                }
                iZzu = iZzu + iZzrg + (this.zzcr.length * 1);
            }
            return this.zzcs != null ? iZzu + zzbxm.zze(5, this.zzcs.longValue()) : iZzu;
        }
    }

    public static final class zzc extends zzbxn<zzc> {
        public byte[] zzct = null;
        public byte[] zzcu = null;

        public zzc() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzct != null) {
                zzbxmVar.zzb(1, this.zzct);
            }
            if (this.zzcu != null) {
                zzbxmVar.zzb(2, this.zzcu);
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
                        this.zzct = zzbxlVar.readBytes();
                        break;
                    case 18:
                        this.zzcu = zzbxlVar.readBytes();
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
            if (this.zzct != null) {
                iZzu += zzbxm.zzc(1, this.zzct);
            }
            return this.zzcu != null ? iZzu + zzbxm.zzc(2, this.zzcu) : iZzu;
        }
    }

    public static final class zzd extends zzbxn<zzd> {
        public byte[] data = null;
        public byte[] zzcv = null;
        public byte[] zzcw = null;
        public byte[] zzcx = null;

        public zzd() {
            this.zzcuR = -1;
        }

        public static zzd zze(byte[] bArr) throws zzbxs {
            return (zzd) zzbxt.zza(new zzd(), bArr);
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.data != null) {
                zzbxmVar.zzb(1, this.data);
            }
            if (this.zzcv != null) {
                zzbxmVar.zzb(2, this.zzcv);
            }
            if (this.zzcw != null) {
                zzbxmVar.zzb(3, this.zzcw);
            }
            if (this.zzcx != null) {
                zzbxmVar.zzb(4, this.zzcx);
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zzd zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 10:
                        this.data = zzbxlVar.readBytes();
                        break;
                    case 18:
                        this.zzcv = zzbxlVar.readBytes();
                        break;
                    case 26:
                        this.zzcw = zzbxlVar.readBytes();
                        break;
                    case 34:
                        this.zzcx = zzbxlVar.readBytes();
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
            if (this.data != null) {
                iZzu += zzbxm.zzc(1, this.data);
            }
            if (this.zzcv != null) {
                iZzu += zzbxm.zzc(2, this.zzcv);
            }
            if (this.zzcw != null) {
                iZzu += zzbxm.zzc(3, this.zzcw);
            }
            return this.zzcx != null ? iZzu + zzbxm.zzc(4, this.zzcx) : iZzu;
        }
    }

    public static final class zze extends zzbxn<zze> {
        public Long zzco = null;
        public String zzcy = null;
        public byte[] zzcz = null;

        public zze() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzco != null) {
                zzbxmVar.zzb(1, this.zzco.longValue());
            }
            if (this.zzcy != null) {
                zzbxmVar.zzq(3, this.zzcy);
            }
            if (this.zzcz != null) {
                zzbxmVar.zzb(4, this.zzcz);
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zze zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 8:
                        this.zzco = Long.valueOf(zzbxlVar.zzaer());
                        break;
                    case 26:
                        this.zzcy = zzbxlVar.readString();
                        break;
                    case 34:
                        this.zzcz = zzbxlVar.readBytes();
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
            if (this.zzco != null) {
                iZzu += zzbxm.zzf(1, this.zzco.longValue());
            }
            if (this.zzcy != null) {
                iZzu += zzbxm.zzr(3, this.zzcy);
            }
            return this.zzcz != null ? iZzu + zzbxm.zzc(4, this.zzcz) : iZzu;
        }
    }

    public static final class zzf extends zzbxn<zzf> {
        public byte[][] zzcA = zzbxw.zzcvc;
        public byte[] zzcv = null;
        public Integer zzcB = null;
        public Integer zzcC = null;

        public zzf() {
            this.zzcuR = -1;
        }

        @Override
        public void zza(zzbxm zzbxmVar) throws IOException {
            if (this.zzcA != null && this.zzcA.length > 0) {
                for (int i = 0; i < this.zzcA.length; i++) {
                    byte[] bArr = this.zzcA[i];
                    if (bArr != null) {
                        zzbxmVar.zzb(1, bArr);
                    }
                }
            }
            if (this.zzcv != null) {
                zzbxmVar.zzb(2, this.zzcv);
            }
            if (this.zzcB != null) {
                zzbxmVar.zzJ(3, this.zzcB.intValue());
            }
            if (this.zzcC != null) {
                zzbxmVar.zzJ(4, this.zzcC.intValue());
            }
            super.zza(zzbxmVar);
        }

        @Override
        public zzf zzb(zzbxl zzbxlVar) throws IOException {
            while (true) {
                int iZzaeo = zzbxlVar.zzaeo();
                switch (iZzaeo) {
                    case 0:
                        break;
                    case 10:
                        int iZzb = zzbxw.zzb(zzbxlVar, 10);
                        int length = this.zzcA == null ? 0 : this.zzcA.length;
                        byte[][] bArr = new byte[iZzb + length][];
                        if (length != 0) {
                            System.arraycopy(this.zzcA, 0, bArr, 0, length);
                        }
                        while (length < bArr.length - 1) {
                            bArr[length] = zzbxlVar.readBytes();
                            zzbxlVar.zzaeo();
                            length++;
                        }
                        bArr[length] = zzbxlVar.readBytes();
                        this.zzcA = bArr;
                        break;
                    case 18:
                        this.zzcv = zzbxlVar.readBytes();
                        break;
                    case 24:
                        int iZzaes = zzbxlVar.zzaes();
                        switch (iZzaes) {
                            case 0:
                            case 1:
                                this.zzcB = Integer.valueOf(iZzaes);
                                break;
                        }
                        break;
                    case 32:
                        int iZzaes2 = zzbxlVar.zzaes();
                        switch (iZzaes2) {
                            case 0:
                            case 1:
                                this.zzcC = Integer.valueOf(iZzaes2);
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
            int iZzL;
            int iZzu = super.zzu();
            if (this.zzcA == null || this.zzcA.length <= 0) {
                iZzL = iZzu;
            } else {
                int iZzai = 0;
                int i = 0;
                for (int i2 = 0; i2 < this.zzcA.length; i2++) {
                    byte[] bArr = this.zzcA[i2];
                    if (bArr != null) {
                        i++;
                        iZzai += zzbxm.zzai(bArr);
                    }
                }
                iZzL = iZzu + iZzai + (i * 1);
            }
            if (this.zzcv != null) {
                iZzL += zzbxm.zzc(2, this.zzcv);
            }
            if (this.zzcB != null) {
                iZzL += zzbxm.zzL(3, this.zzcB.intValue());
            }
            return this.zzcC != null ? iZzL + zzbxm.zzL(4, this.zzcC.intValue()) : iZzL;
        }
    }
}
