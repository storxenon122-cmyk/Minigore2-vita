package com.google.android.gms.internal;

import android.util.Base64OutputStream;
import com.google.android.gms.internal.zzdk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

@zzme
public class zzdh {
    private final int zzyo;
    private final zzdg zzyq = new zzdj();
    private final int zzyn = 6;
    private final int zzyp = 0;

    class 1 implements Comparator<zzdk.zza> {
        1(zzdh zzdhVar) {
        }

        @Override
        public int compare(zzdk.zza zzaVar, zzdk.zza zzaVar2) {
            int i = zzaVar.zzyv - zzaVar2.zzyv;
            return i != 0 ? i : (int) (zzaVar.value - zzaVar2.value);
        }
    }

    static class zza {
        ByteArrayOutputStream zzyr = new ByteArrayOutputStream(4096);
        Base64OutputStream zzys = new Base64OutputStream(this.zzyr, 10);

        public String toString() {
            String string;
            try {
                this.zzys.close();
            } catch (IOException e) {
                zzpk.zzb("HashManager: Unable to convert to Base64.", e);
            }
            try {
                this.zzyr.close();
                string = this.zzyr.toString();
            } catch (IOException e2) {
                zzpk.zzb("HashManager: Unable to convert to Base64.", e2);
                string = "";
            } finally {
                this.zzyr = null;
                this.zzys = null;
            }
            return string;
        }

        public void write(byte[] bArr) throws IOException {
            this.zzys.write(bArr);
        }
    }

    public zzdh(int i) {
        this.zzyo = i;
    }

    String zzG(String str) {
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        zza zzaVarZzeu = zzeu();
        PriorityQueue priorityQueue = new PriorityQueue(this.zzyo, new 1(this));
        for (String str2 : strArrSplit) {
            String[] strArrZzI = zzdi.zzI(str2);
            if (strArrZzI.length != 0) {
                zzdk.zza(strArrZzI, this.zzyo, this.zzyn, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                zzaVarZzeu.write(this.zzyq.zzF(((zzdk.zza) it.next()).zzyu));
            } catch (IOException e) {
                zzpk.zzb("Error while writing hash to byteStream", e);
            }
        }
        return zzaVarZzeu.toString();
    }

    public String zza(ArrayList arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((String) it.next()).toLowerCase(Locale.US));
            stringBuffer.append('\n');
        }
        return zzG(stringBuffer.toString());
    }

    zza zzeu() {
        return new zza();
    }
}
