package com.google.android.gms.internal;

import android.os.Binder;
import android.support.annotation.BinderThread;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.internal.zzatt;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class zzauf extends zzatt.zza {
    private final zzaue zzbqc;
    private Boolean zzbuJ;

    @Nullable
    private String zzbuK;

    class 1 implements Runnable {
        final zzatd zzbuL;

        1(zzatd zzatdVar) {
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzd(this.zzbuL);
        }
    }

    class 10 implements Runnable {
        final zzatd zzbuL;
        final zzatq zzbuQ;

        10(zzatq zzatqVar, zzatd zzatdVar) {
            this.zzbuQ = zzatqVar;
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzb(this.zzbuQ, this.zzbuL);
        }
    }

    class 11 implements Runnable {
        final String zzbkW;
        final zzatq zzbuQ;

        11(zzatq zzatqVar, String str) {
            this.zzbuQ = zzatqVar;
            this.zzbkW = str;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzb(this.zzbuQ, this.zzbkW);
        }
    }

    class 12 implements Callable<byte[]> {
        final String zzbkW;
        final zzatq zzbuQ;

        12(zzatq zzatqVar, String str) {
            this.zzbuQ = zzatqVar;
            this.zzbkW = str;
        }

        @Override
        public byte[] call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zza(this.zzbuQ, this.zzbkW);
        }
    }

    class 13 implements Runnable {
        final zzatd zzbuL;
        final zzauq zzbuR;

        13(zzauq zzauqVar, zzatd zzatdVar) {
            this.zzbuR = zzauqVar;
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzc(this.zzbuR, this.zzbuL);
        }
    }

    class 14 implements Runnable {
        final zzatd zzbuL;
        final zzauq zzbuR;

        14(zzauq zzauqVar, zzatd zzatdVar) {
            this.zzbuR = zzauqVar;
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzb(this.zzbuR, this.zzbuL);
        }
    }

    class 15 implements Callable<List<zzaus>> {
        final zzatd zzbuL;

        15(zzatd zzatdVar) {
            this.zzbuL = zzatdVar;
        }

        @Override
        public List call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zzKg().zzft(this.zzbuL.packageName);
        }
    }

    class 16 implements Runnable {
        final zzatd zzbuL;

        16(zzatd zzatdVar) {
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zze(this.zzbuL);
        }
    }

    class 17 implements Runnable {
        final String zzbkW;
        final String zzbuS;
        final String zzbuT;
        final long zzbuU;

        17(String str, String str2, String str3, long j) {
            this.zzbuS = str;
            this.zzbkW = str2;
            this.zzbuT = str3;
            this.zzbuU = j;
        }

        @Override
        public void run() {
            if (this.zzbuS == null) {
                zzauf.zza(zzauf.this).zzKe().zza(this.zzbkW, (AppMeasurement.zzf) null);
                return;
            }
            AppMeasurement.zzf zzfVar = new AppMeasurement.zzf();
            zzfVar.zzbqf = this.zzbuT;
            zzfVar.zzbqg = this.zzbuS;
            zzfVar.zzbqh = this.zzbuU;
            zzauf.zza(zzauf.this).zzKe().zza(this.zzbkW, zzfVar);
        }
    }

    class 2 implements Runnable {
        final zzatd zzbuL;
        final zzatg zzbuN;

        2(zzatg zzatgVar, zzatd zzatdVar) {
            this.zzbuN = zzatgVar;
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzc(this.zzbuN, this.zzbuL);
        }
    }

    class 3 implements Runnable {
        final zzatd zzbuL;
        final zzatg zzbuN;

        3(zzatg zzatgVar, zzatd zzatdVar) {
            this.zzbuN = zzatgVar;
            this.zzbuL = zzatdVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzb(this.zzbuN, this.zzbuL);
        }
    }

    class 4 implements Runnable {
        final zzatg zzbuN;

        4(zzatg zzatgVar) {
            this.zzbuN = zzatgVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zze(this.zzbuN);
        }
    }

    class 5 implements Runnable {
        final zzatg zzbuN;

        5(zzatg zzatgVar) {
            this.zzbuN = zzatgVar;
        }

        @Override
        public void run() {
            zzauf.zza(zzauf.this).zzML();
            zzauf.zza(zzauf.this).zzd(this.zzbuN);
        }
    }

    class 6 implements Callable<List<zzaus>> {
        final zzatd zzbuL;
        final String zzbuO;
        final String zzbuP;

        6(zzatd zzatdVar, String str, String str2) {
            this.zzbuL = zzatdVar;
            this.zzbuO = str;
            this.zzbuP = str2;
        }

        @Override
        public List call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zzKg().zzk(this.zzbuL.packageName, this.zzbuO, this.zzbuP);
        }
    }

    class 7 implements Callable<List<zzaus>> {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;

        7(String str, String str2, String str3) {
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
        }

        @Override
        public List call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zzKg().zzk(this.zzbkW, this.zzbuO, this.zzbuP);
        }
    }

    class 8 implements Callable<List<zzatg>> {
        final zzatd zzbuL;
        final String zzbuO;
        final String zzbuP;

        8(zzatd zzatdVar, String str, String str2) {
            this.zzbuL = zzatdVar;
            this.zzbuO = str;
            this.zzbuP = str2;
        }

        @Override
        public List call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zzKg().zzl(this.zzbuL.packageName, this.zzbuO, this.zzbuP);
        }
    }

    class 9 implements Callable<List<zzatg>> {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;

        9(String str, String str2, String str3) {
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
        }

        @Override
        public List call() throws Exception {
            zzauf.zza(zzauf.this).zzML();
            return zzauf.zza(zzauf.this).zzKg().zzl(this.zzbkW, this.zzbuO, this.zzbuP);
        }
    }

    public zzauf(zzaue zzaueVar) {
        this(zzaueVar, null);
    }

    public zzauf(zzaue zzaueVar, @Nullable String str) {
        com.google.android.gms.common.internal.zzac.zzw(zzaueVar);
        this.zzbqc = zzaueVar;
        this.zzbuK = str;
    }

    static zzaue zza(zzauf zzaufVar) {
        return zzaufVar.zzbqc;
    }

    @BinderThread
    private void zzb(zzatd zzatdVar, boolean z) {
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        zzm(zzatdVar.packageName, z);
        this.zzbqc.zzKh().zzga(zzatdVar.zzbqL);
    }

    @BinderThread
    private void zzm(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.zzbqc.zzKl().zzLY().log("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        try {
            zzn(str, z);
        } catch (SecurityException e) {
            this.zzbqc.zzKl().zzLY().zzj("Measurement Service called with invalid calling package. appId", zzatx.zzfE(str));
            throw e;
        }
    }

    @Override
    @BinderThread
    public List zza(zzatd zzatdVar, boolean z) {
        zzb(zzatdVar, false);
        try {
            List<zzaus> list = (List) this.zzbqc.zzKk().zzd(new 15(zzatdVar)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzaus zzausVar : list) {
                if (z || !zzaut.zzgd(zzausVar.mName)) {
                    arrayList.add(new zzauq(zzausVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zze("Failed to get user attributes. appId", zzatx.zzfE(zzatdVar.packageName), e);
            return null;
        }
    }

    @Override
    @BinderThread
    public List zza(String str, String str2, zzatd zzatdVar) {
        zzb(zzatdVar, false);
        try {
            return (List) this.zzbqc.zzKk().zzd(new 8(zzatdVar, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zzj("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override
    @BinderThread
    public List zza(String str, String str2, String str3, boolean z) {
        zzm(str, true);
        try {
            List<zzaus> list = (List) this.zzbqc.zzKk().zzd(new 7(str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzaus zzausVar : list) {
                if (z || !zzaut.zzgd(zzausVar.mName)) {
                    arrayList.add(new zzauq(zzausVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zze("Failed to get user attributes. appId", zzatx.zzfE(str), e);
            return Collections.emptyList();
        }
    }

    @Override
    @BinderThread
    public List zza(String str, String str2, boolean z, zzatd zzatdVar) {
        zzb(zzatdVar, false);
        try {
            List<zzaus> list = (List) this.zzbqc.zzKk().zzd(new 6(zzatdVar, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzaus zzausVar : list) {
                if (z || !zzaut.zzgd(zzausVar.mName)) {
                    arrayList.add(new zzauq(zzausVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zze("Failed to get user attributes. appId", zzatx.zzfE(zzatdVar.packageName), e);
            return Collections.emptyList();
        }
    }

    @Override
    @BinderThread
    public void zza(long j, String str, String str2, String str3) {
        this.zzbqc.zzKk().zzm(new 17(str2, str3, str, j));
    }

    @Override
    @BinderThread
    public void zza(zzatd zzatdVar) {
        zzb(zzatdVar, false);
        this.zzbqc.zzKk().zzm(new 16(zzatdVar));
    }

    @Override
    @BinderThread
    public void zza(zzatg zzatgVar, zzatd zzatdVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar.zzbqW);
        zzb(zzatdVar, false);
        zzatg zzatgVar2 = new zzatg(zzatgVar);
        zzatgVar2.packageName = zzatdVar.packageName;
        if (zzatgVar.zzbqW.getValue() == null) {
            this.zzbqc.zzKk().zzm(new 2(zzatgVar2, zzatdVar));
        } else {
            this.zzbqc.zzKk().zzm(new 3(zzatgVar2, zzatdVar));
        }
    }

    @Override
    @BinderThread
    public void zza(zzatq zzatqVar, zzatd zzatdVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatqVar);
        zzb(zzatdVar, false);
        this.zzbqc.zzKk().zzm(new 10(zzatqVar, zzatdVar));
    }

    @Override
    @BinderThread
    public void zza(zzatq zzatqVar, String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzw(zzatqVar);
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzm(str, true);
        this.zzbqc.zzKk().zzm(new 11(zzatqVar, str));
    }

    @Override
    @BinderThread
    public void zza(zzauq zzauqVar, zzatd zzatdVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzauqVar);
        zzb(zzatdVar, false);
        if (zzauqVar.getValue() == null) {
            this.zzbqc.zzKk().zzm(new 13(zzauqVar, zzatdVar));
        } else {
            this.zzbqc.zzKk().zzm(new 14(zzauqVar, zzatdVar));
        }
    }

    @Override
    @BinderThread
    public byte[] zza(zzatq zzatqVar, String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzatqVar);
        zzm(str, true);
        this.zzbqc.zzKl().zzMd().zzj("Log and bundle. event", zzatqVar.name);
        long jNanoTime = this.zzbqc.zznR().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.zzbqc.zzKk().zze(new 12(zzatqVar, str)).get();
            if (bArr == null) {
                this.zzbqc.zzKl().zzLY().zzj("Log and bundle returned null. appId", zzatx.zzfE(str));
                bArr = new byte[0];
            }
            this.zzbqc.zzKl().zzMd().zzd("Log and bundle processed. event, size, time_ms", zzatqVar.name, Integer.valueOf(bArr.length), Long.valueOf((this.zzbqc.zznR().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zzd("Failed to log and bundle. appId, event, error", zzatx.zzfE(str), zzatqVar.name, e);
            return null;
        }
    }

    @Override
    @BinderThread
    public void zzb(zzatd zzatdVar) {
        zzb(zzatdVar, false);
        this.zzbqc.zzKk().zzm(new 1(zzatdVar));
    }

    @Override
    @BinderThread
    public void zzb(zzatg zzatgVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar.zzbqW);
        zzm(zzatgVar.packageName, true);
        zzatg zzatgVar2 = new zzatg(zzatgVar);
        if (zzatgVar.zzbqW.getValue() == null) {
            this.zzbqc.zzKk().zzm(new 4(zzatgVar2));
        } else {
            this.zzbqc.zzKk().zzm(new 5(zzatgVar2));
        }
    }

    @Override
    @BinderThread
    public String zzc(zzatd zzatdVar) {
        zzb(zzatdVar, false);
        return this.zzbqc.zzfP(zzatdVar.packageName);
    }

    @Override
    @BinderThread
    public List zzn(String str, String str2, String str3) {
        zzm(str, true);
        try {
            return (List) this.zzbqc.zzKk().zzd(new 9(str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zzbqc.zzKl().zzLY().zzj("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    protected void zzn(String str, boolean z) throws SecurityException {
        if (z) {
            if (this.zzbuJ == null) {
                this.zzbuJ = Boolean.valueOf("com.google.android.gms".equals(this.zzbuK) || com.google.android.gms.common.util.zzy.zzf(this.zzbqc.getContext(), Binder.getCallingUid()) || com.google.android.gms.common.zzh.zzaN(this.zzbqc.getContext()).zza(this.zzbqc.getContext().getPackageManager(), Binder.getCallingUid()));
            }
            if (this.zzbuJ.booleanValue()) {
                return;
            }
        }
        if (this.zzbuK == null && com.google.android.gms.common.zzg.zzc(this.zzbqc.getContext(), Binder.getCallingUid(), str)) {
            this.zzbuK = str;
        }
        if (!str.equals(this.zzbuK)) {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }
}
