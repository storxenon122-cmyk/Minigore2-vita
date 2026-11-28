package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class zzv {
    protected static final Comparator zzav = new 1();
    private List zzar = new LinkedList();
    private List zzas = new ArrayList(64);
    private int zzat = 0;
    private final int zzau;

    static class 1 implements Comparator<byte[]> {
        1() {
        }

        @Override
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public zzv(int i) {
        this.zzau = i;
    }

    private synchronized void zzt() {
        while (this.zzat > this.zzau) {
            byte[] bArr = (byte[]) this.zzar.remove(0);
            this.zzas.remove(bArr);
            this.zzat -= bArr.length;
        }
    }

    public synchronized void zza(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.zzau) {
                this.zzar.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.zzas, bArr, zzav);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.zzas.add(iBinarySearch, bArr);
                this.zzat += bArr.length;
                zzt();
            }
        }
    }

    public synchronized byte[] zzb(int i) {
        byte[] bArr;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= this.zzas.size()) {
                bArr = new byte[i];
                break;
            }
            bArr = (byte[]) this.zzas.get(i3);
            if (bArr.length >= i) {
                this.zzat -= bArr.length;
                this.zzas.remove(i3);
                this.zzar.remove(bArr);
                break;
            }
            i2 = i3 + 1;
        }
        return bArr;
    }
}
