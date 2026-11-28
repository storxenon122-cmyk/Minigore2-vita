package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbxl {
    private final byte[] buffer;
    private int zzcuA;
    private int zzcuB;
    private int zzcuC;
    private int zzcuE;
    private int zzcuy;
    private int zzcuz;
    private int zzcuD = Integer.MAX_VALUE;
    private int zzcuF = 64;
    private int zzcuG = 67108864;

    private zzbxl(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzcuy = i;
        this.zzcuz = i + i2;
        this.zzcuB = i;
    }

    public static long zzaZ(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    private void zzaeB() {
        this.zzcuz += this.zzcuA;
        int i = this.zzcuz;
        if (i <= this.zzcuD) {
            this.zzcuA = 0;
        } else {
            this.zzcuA = i - this.zzcuD;
            this.zzcuz -= this.zzcuA;
        }
    }

    public static zzbxl zzaf(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public static zzbxl zzb(byte[] bArr, int i, int i2) {
        return new zzbxl(bArr, i, i2);
    }

    public static int zzqZ(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public int getPosition() {
        return this.zzcuB - this.zzcuy;
    }

    public byte[] readBytes() throws IOException {
        int iZzaex = zzaex();
        if (iZzaex < 0) {
            throw zzbxs.zzaeM();
        }
        if (iZzaex == 0) {
            return zzbxw.zzcvd;
        }
        if (iZzaex > this.zzcuz - this.zzcuB) {
            throw zzbxs.zzaeL();
        }
        byte[] bArr = new byte[iZzaex];
        System.arraycopy(this.buffer, this.zzcuB, bArr, 0, iZzaex);
        this.zzcuB = iZzaex + this.zzcuB;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(zzaeA());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(zzaez());
    }

    public String readString() throws IOException {
        int iZzaex = zzaex();
        if (iZzaex < 0) {
            throw zzbxs.zzaeM();
        }
        if (iZzaex > this.zzcuz - this.zzcuB) {
            throw zzbxs.zzaeL();
        }
        String str = new String(this.buffer, this.zzcuB, iZzaex, zzbxr.UTF_8);
        this.zzcuB = iZzaex + this.zzcuB;
        return str;
    }

    public byte[] zzI(int i, int i2) {
        if (i2 == 0) {
            return zzbxw.zzcvd;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzcuy + i, bArr, 0, i2);
        return bArr;
    }

    public void zza(zzbxt zzbxtVar) throws IOException {
        int iZzaex = zzaex();
        if (this.zzcuE >= this.zzcuF) {
            throw zzbxs.zzaeR();
        }
        int iZzra = zzra(iZzaex);
        this.zzcuE++;
        zzbxtVar.zzb(this);
        zzqX(0);
        this.zzcuE--;
        zzrb(iZzra);
    }

    public void zza(zzbxt zzbxtVar, int i) throws IOException {
        if (this.zzcuE >= this.zzcuF) {
            throw zzbxs.zzaeR();
        }
        this.zzcuE++;
        zzbxtVar.zzb(this);
        zzqX(zzbxw.zzO(i, 4));
        this.zzcuE--;
    }

    public long zzaeA() throws IOException {
        byte bZzaeE = zzaeE();
        return ((((long) zzaeE()) & 255) << 8) | (((long) bZzaeE) & 255) | ((((long) zzaeE()) & 255) << 16) | ((((long) zzaeE()) & 255) << 24) | ((((long) zzaeE()) & 255) << 32) | ((((long) zzaeE()) & 255) << 40) | ((((long) zzaeE()) & 255) << 48) | ((((long) zzaeE()) & 255) << 56);
    }

    public int zzaeC() {
        if (this.zzcuD == Integer.MAX_VALUE) {
            return -1;
        }
        return this.zzcuD - this.zzcuB;
    }

    public boolean zzaeD() {
        return this.zzcuB == this.zzcuz;
    }

    public byte zzaeE() throws IOException {
        if (this.zzcuB == this.zzcuz) {
            throw zzbxs.zzaeL();
        }
        byte[] bArr = this.buffer;
        int i = this.zzcuB;
        this.zzcuB = i + 1;
        return bArr[i];
    }

    public int zzaeo() throws IOException {
        if (zzaeD()) {
            this.zzcuC = 0;
            return 0;
        }
        this.zzcuC = zzaex();
        if (this.zzcuC == 0) {
            throw zzbxs.zzaeO();
        }
        return this.zzcuC;
    }

    public void zzaep() throws IOException {
        int iZzaeo;
        do {
            iZzaeo = zzaeo();
            if (iZzaeo == 0) {
                return;
            }
        } while (zzqY(iZzaeo));
    }

    public long zzaeq() throws IOException {
        return zzaey();
    }

    public long zzaer() throws IOException {
        return zzaey();
    }

    public int zzaes() throws IOException {
        return zzaex();
    }

    public long zzaet() throws IOException {
        return zzaeA();
    }

    public boolean zzaeu() throws IOException {
        return zzaex() != 0;
    }

    public int zzaev() throws IOException {
        return zzqZ(zzaex());
    }

    public long zzaew() throws IOException {
        return zzaZ(zzaey());
    }

    public int zzaex() throws IOException {
        byte bZzaeE = zzaeE();
        if (bZzaeE >= 0) {
            return bZzaeE;
        }
        int i = bZzaeE & 127;
        byte bZzaeE2 = zzaeE();
        if (bZzaeE2 >= 0) {
            return i | (bZzaeE2 << 7);
        }
        int i2 = i | ((bZzaeE2 & 127) << 7);
        byte bZzaeE3 = zzaeE();
        if (bZzaeE3 >= 0) {
            return i2 | (bZzaeE3 << 14);
        }
        int i3 = i2 | ((bZzaeE3 & 127) << 14);
        byte bZzaeE4 = zzaeE();
        if (bZzaeE4 >= 0) {
            return i3 | (bZzaeE4 << 21);
        }
        int i4 = i3 | ((bZzaeE4 & 127) << 21);
        byte bZzaeE5 = zzaeE();
        int i5 = i4 | (bZzaeE5 << 28);
        if (bZzaeE5 >= 0) {
            return i5;
        }
        for (int i6 = 0; i6 < 5; i6++) {
            if (zzaeE() >= 0) {
                return i5;
            }
        }
        throw zzbxs.zzaeN();
    }

    public long zzaey() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzaeE = zzaeE();
            j |= ((long) (bZzaeE & 127)) << i;
            if ((bZzaeE & 128) == 0) {
                return j;
            }
        }
        throw zzbxs.zzaeN();
    }

    public int zzaez() throws IOException {
        return (zzaeE() & 255) | ((zzaeE() & 255) << 8) | ((zzaeE() & 255) << 16) | ((zzaeE() & 255) << 24);
    }

    public void zzqX(int i) throws zzbxs {
        if (this.zzcuC != i) {
            throw zzbxs.zzaeP();
        }
    }

    public boolean zzqY(int i) throws IOException {
        switch (zzbxw.zzrr(i)) {
            case 0:
                zzaes();
                return true;
            case 1:
                zzaeA();
                return true;
            case 2:
                zzrd(zzaex());
                return true;
            case 3:
                zzaep();
                zzqX(zzbxw.zzO(zzbxw.zzrs(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                zzaez();
                return true;
            default:
                throw zzbxs.zzaeQ();
        }
    }

    public int zzra(int i) throws zzbxs {
        if (i < 0) {
            throw zzbxs.zzaeM();
        }
        int i2 = this.zzcuB + i;
        int i3 = this.zzcuD;
        if (i2 > i3) {
            throw zzbxs.zzaeL();
        }
        this.zzcuD = i2;
        zzaeB();
        return i3;
    }

    public void zzrb(int i) {
        this.zzcuD = i;
        zzaeB();
    }

    public void zzrc(int i) {
        if (i > this.zzcuB - this.zzcuy) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.zzcuB - this.zzcuy).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.zzcuB = this.zzcuy + i;
    }

    public void zzrd(int i) throws IOException {
        if (i < 0) {
            throw zzbxs.zzaeM();
        }
        if (this.zzcuB + i > this.zzcuD) {
            zzrd(this.zzcuD - this.zzcuB);
            throw zzbxs.zzaeL();
        }
        if (i > this.zzcuz - this.zzcuB) {
            throw zzbxs.zzaeL();
        }
        this.zzcuB += i;
    }
}
