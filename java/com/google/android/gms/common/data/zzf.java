package com.google.android.gms.common.data;

import java.util.ArrayList;

public abstract class zzf<T> extends AbstractDataBuffer<T> {
    private boolean zzaEc;
    private ArrayList zzaEd;

    protected zzf(DataHolder dataHolder) {
        super(dataHolder);
        this.zzaEc = false;
    }

    private void zzxo() {
        synchronized (this) {
            if (!this.zzaEc) {
                int count = this.zzaBi.getCount();
                this.zzaEd = new ArrayList();
                if (count > 0) {
                    this.zzaEd.add(0);
                    String strZzxn = zzxn();
                    String strZzd = this.zzaBi.zzd(strZzxn, 0, this.zzaBi.zzcI(0));
                    int i = 1;
                    while (i < count) {
                        int iZzcI = this.zzaBi.zzcI(i);
                        String strZzd2 = this.zzaBi.zzd(strZzxn, i, iZzcI);
                        if (strZzd2 == null) {
                            throw new NullPointerException(new StringBuilder(String.valueOf(strZzxn).length() + 78).append("Missing value for markerColumn: ").append(strZzxn).append(", at row: ").append(i).append(", for window: ").append(iZzcI).toString());
                        }
                        if (strZzd2.equals(strZzd)) {
                            strZzd2 = strZzd;
                        } else {
                            this.zzaEd.add(Integer.valueOf(i));
                        }
                        i++;
                        strZzd = strZzd2;
                    }
                }
                this.zzaEc = true;
            }
        }
    }

    @Override
    public final Object get(int i) {
        zzxo();
        return zzo(zzcM(i), zzcN(i));
    }

    @Override
    public int getCount() {
        zzxo();
        return this.zzaEd.size();
    }

    int zzcM(int i) {
        if (i < 0 || i >= this.zzaEd.size()) {
            throw new IllegalArgumentException(new StringBuilder(53).append("Position ").append(i).append(" is out of bounds for this buffer").toString());
        }
        return ((Integer) this.zzaEd.get(i)).intValue();
    }

    protected int zzcN(int i) {
        if (i < 0 || i == this.zzaEd.size()) {
            return 0;
        }
        int count = i == this.zzaEd.size() + (-1) ? this.zzaBi.getCount() - ((Integer) this.zzaEd.get(i)).intValue() : ((Integer) this.zzaEd.get(i + 1)).intValue() - ((Integer) this.zzaEd.get(i)).intValue();
        if (count != 1) {
            return count;
        }
        int iZzcM = zzcM(i);
        int iZzcI = this.zzaBi.zzcI(iZzcM);
        String strZzxp = zzxp();
        if (strZzxp == null || this.zzaBi.zzd(strZzxp, iZzcM, iZzcI) != null) {
            return count;
        }
        return 0;
    }

    protected abstract Object zzo(int i, int i2);

    protected abstract String zzxn();

    protected String zzxp() {
        return null;
    }
}
