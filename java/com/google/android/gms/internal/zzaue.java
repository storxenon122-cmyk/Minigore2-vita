package com.google.android.gms.internal;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Size;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.zzatj;
import com.google.android.gms.internal.zzatx;
import com.google.android.gms.internal.zzaty;
import com.google.android.gms.internal.zzauv;
import com.google.android.gms.internal.zzauw;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class zzaue {
    private static volatile zzaue zzbtZ;
    private final Context mContext;
    private final boolean zzadP;
    private List zzbuA;
    private int zzbuB;
    private int zzbuC;
    private long zzbuD;
    protected long zzbuE;
    private final zzati zzbua;
    private final zzaua zzbub;
    private final zzatx zzbuc;
    private final zzaud zzbud;
    private final zzaun zzbue;
    private final zzauc zzbuf;
    private final AppMeasurement zzbug;
    private final FirebaseAnalytics zzbuh;
    private final zzaut zzbui;
    private final zzatj zzbuj;
    private final zzatv zzbuk;
    private final zzaty zzbul;
    private final zzauk zzbum;
    private final zzaul zzbun;
    private final zzatl zzbuo;
    private final zzauj zzbup;
    private final zzatu zzbuq;
    private final zzatz zzbur;
    private final zzaup zzbus;
    private final zzatf zzbut;
    private final zzatb zzbuu;
    private boolean zzbuv;
    private Boolean zzbuw;
    private long zzbux;
    private FileLock zzbuy;
    private FileChannel zzbuz;
    private final com.google.android.gms.common.util.zze zzuP;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzaue.this.start();
        }
    }

    class 2 implements Callable<String> {
        final String zzbkW;

        2(String str) {
            this.zzbkW = str;
        }

        @Override
        public String call() throws Exception {
            zzatc zzatcVarZzfu = zzaue.this.zzKg().zzfu(this.zzbkW);
            if (zzatcVarZzfu == null) {
                return null;
            }
            return zzatcVarZzfu.getAppInstanceId();
        }
    }

    class 3 implements zzaty.zza {
        3() {
        }

        @Override
        public void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
            zzaue.this.zza(i, th, bArr);
        }
    }

    class 4 implements zzaty.zza {
        4() {
        }

        @Override
        public void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
            zzaue.this.zzb(str, i, th, bArr, map);
        }
    }

    private class zza implements zzatj.zzb {
        zzauw.zze zzbuG;
        List zzbuH;
        long zzbuI;
        List zzth;

        private zza() {
        }

        zza(zzaue zzaueVar, 1 r2) {
            this();
        }

        private long zza(zzauw.zzb zzbVar) {
            return ((zzbVar.zzbwZ.longValue() / 1000) / 60) / 60;
        }

        boolean isEmpty() {
            return this.zzth == null || this.zzth.isEmpty();
        }

        @Override
        public boolean zza(long j, zzauw.zzb zzbVar) {
            com.google.android.gms.common.internal.zzac.zzw(zzbVar);
            if (this.zzth == null) {
                this.zzth = new ArrayList();
            }
            if (this.zzbuH == null) {
                this.zzbuH = new ArrayList();
            }
            if (this.zzth.size() > 0 && zza((zzauw.zzb) this.zzth.get(0)) != zza(zzbVar)) {
                return false;
            }
            long jZzaeT = this.zzbuI + ((long) zzbVar.zzaeT());
            if (jZzaeT >= zzaue.this.zzKn().zzLn()) {
                return false;
            }
            this.zzbuI = jZzaeT;
            this.zzth.add(zzbVar);
            this.zzbuH.add(Long.valueOf(j));
            return this.zzth.size() < zzaue.this.zzKn().zzLo();
        }

        @Override
        public void zzb(zzauw.zze zzeVar) {
            com.google.android.gms.common.internal.zzac.zzw(zzeVar);
            this.zzbuG = zzeVar;
        }
    }

    zzaue(zzaui zzauiVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzauiVar);
        this.mContext = zzauiVar.mContext;
        this.zzbuD = -1L;
        this.zzuP = zzauiVar.zzn(this);
        this.zzbua = zzauiVar.zza(this);
        zzaua zzauaVarZzb = zzauiVar.zzb(this);
        zzauaVarZzb.initialize();
        this.zzbub = zzauaVarZzb;
        zzatx zzatxVarZzc = zzauiVar.zzc(this);
        zzatxVarZzc.initialize();
        this.zzbuc = zzatxVarZzc;
        zzKl().zzMc().zzj("App measurement is starting up, version", Long.valueOf(zzKn().zzKv()));
        zzKn().zzLg();
        zzKl().zzMc().log("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        zzaut zzautVarZzj = zzauiVar.zzj(this);
        zzautVarZzj.initialize();
        this.zzbui = zzautVarZzj;
        zzatl zzatlVarZzq = zzauiVar.zzq(this);
        zzatlVarZzq.initialize();
        this.zzbuo = zzatlVarZzq;
        zzatu zzatuVarZzr = zzauiVar.zzr(this);
        zzatuVarZzr.initialize();
        this.zzbuq = zzatuVarZzr;
        zzKn().zzLg();
        String strZzke = zzatuVarZzr.zzke();
        if (zzKh().zzge(strZzke)) {
            zzKl().zzMc().log("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            zzatx.zza zzaVarZzMc = zzKl().zzMc();
            String strValueOf = String.valueOf(strZzke);
            zzaVarZzMc.log(strValueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(strValueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "));
        }
        zzKl().zzMd().log("Debug-level message logging enabled");
        zzatj zzatjVarZzk = zzauiVar.zzk(this);
        zzatjVarZzk.initialize();
        this.zzbuj = zzatjVarZzk;
        zzatv zzatvVarZzl = zzauiVar.zzl(this);
        zzatvVarZzl.initialize();
        this.zzbuk = zzatvVarZzl;
        zzatf zzatfVarZzu = zzauiVar.zzu(this);
        zzatfVarZzu.initialize();
        this.zzbut = zzatfVarZzu;
        this.zzbuu = zzauiVar.zzv(this);
        zzaty zzatyVarZzm = zzauiVar.zzm(this);
        zzatyVarZzm.initialize();
        this.zzbul = zzatyVarZzm;
        zzauk zzaukVarZzo = zzauiVar.zzo(this);
        zzaukVarZzo.initialize();
        this.zzbum = zzaukVarZzo;
        zzaul zzaulVarZzp = zzauiVar.zzp(this);
        zzaulVarZzp.initialize();
        this.zzbun = zzaulVarZzp;
        zzauj zzaujVarZzi = zzauiVar.zzi(this);
        zzaujVarZzi.initialize();
        this.zzbup = zzaujVarZzi;
        zzaup zzaupVarZzt = zzauiVar.zzt(this);
        zzaupVarZzt.initialize();
        this.zzbus = zzaupVarZzt;
        this.zzbur = zzauiVar.zzs(this);
        this.zzbug = zzauiVar.zzh(this);
        this.zzbuh = zzauiVar.zzg(this);
        zzaun zzaunVarZze = zzauiVar.zze(this);
        zzaunVarZze.initialize();
        this.zzbue = zzaunVarZze;
        zzauc zzaucVarZzf = zzauiVar.zzf(this);
        zzaucVarZzf.initialize();
        this.zzbuf = zzaucVarZzf;
        zzaud zzaudVarZzd = zzauiVar.zzd(this);
        zzaudVarZzd.initialize();
        this.zzbud = zzaudVarZzd;
        if (this.zzbuB != this.zzbuC) {
            zzKl().zzLY().zze("Not all components initialized", Integer.valueOf(this.zzbuB), Integer.valueOf(this.zzbuC));
        }
        this.zzadP = true;
        this.zzbua.zzLg();
        if (this.mContext.getApplicationContext() instanceof Application) {
            int i = Build.VERSION.SDK_INT;
            zzKa().zzMQ();
        } else {
            zzKl().zzMa().log("Application context is not an Application");
        }
        this.zzbud.zzm(new 1());
    }

    private boolean zzMH() {
        zzmR();
        zzob();
        return zzKg().zzLJ() || !TextUtils.isEmpty(zzKg().zzLD());
    }

    @WorkerThread
    private void zzMI() {
        zzmR();
        zzob();
        if (zzMM()) {
            if (this.zzbuE > 0) {
                long jAbs = 3600000 - Math.abs(zznR().elapsedRealtime() - this.zzbuE);
                if (jAbs > 0) {
                    zzKl().zzMe().zzj("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                    zzMz().unregister();
                    zzMA().cancel();
                    return;
                }
                this.zzbuE = 0L;
            }
            if (!zzMt() || !zzMH()) {
                zzMz().unregister();
                zzMA().cancel();
                return;
            }
            long jZzMJ = zzMJ();
            if (jZzMJ == 0) {
                zzMz().unregister();
                zzMA().cancel();
                return;
            }
            if (!zzMy().zzqa()) {
                zzMz().zzpX();
                zzMA().cancel();
                return;
            }
            long j = zzKm().zzbtb.get();
            long jZzLs = zzKn().zzLs();
            if (!zzKh().zzh(j, jZzLs)) {
                jZzMJ = Math.max(jZzMJ, j + jZzLs);
            }
            zzMz().unregister();
            long jCurrentTimeMillis = jZzMJ - zznR().currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = zzKn().zzLw();
                zzKm().zzbsZ.set(zznR().currentTimeMillis());
            }
            zzKl().zzMe().zzj("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis));
            zzMA().zzy(jCurrentTimeMillis);
        }
    }

    private long zzMJ() {
        long jZzLt;
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        long jZzLz = zzKn().zzLz();
        boolean z = zzKg().zzLK() || zzKg().zzLE();
        if (z) {
            String strZzLC = zzKn().zzLC();
            jZzLt = (TextUtils.isEmpty(strZzLC) || ".none.".equals(strZzLC)) ? zzKn().zzLu() : zzKn().zzLv();
        } else {
            jZzLt = zzKn().zzLt();
        }
        long j = zzKm().zzbsZ.get();
        long j2 = zzKm().zzbta.get();
        long jMax = Math.max(zzKg().zzLH(), zzKg().zzLI());
        if (jMax == 0) {
            return 0L;
        }
        long jAbs = jCurrentTimeMillis - Math.abs(jMax - jCurrentTimeMillis);
        long jAbs2 = jCurrentTimeMillis - Math.abs(j - jCurrentTimeMillis);
        long jAbs3 = jCurrentTimeMillis - Math.abs(j2 - jCurrentTimeMillis);
        long jMax2 = Math.max(jAbs2, jAbs3);
        long jZzLA = jAbs + jZzLz;
        if (z && jMax2 > 0) {
            jZzLA = Math.min(jAbs, jMax2) + jZzLt;
        }
        if (!zzKh().zzh(jMax2, jZzLt)) {
            jZzLA = jMax2 + jZzLt;
        }
        if (jAbs3 == 0 || jAbs3 < jAbs) {
            return jZzLA;
        }
        for (int i = 0; i < zzKn().zzLB(); i++) {
            jZzLA += ((long) (1 << i)) * zzKn().zzLA();
            if (jZzLA > jAbs3) {
                return jZzLA;
            }
        }
        return 0L;
    }

    private void zza(zzaug zzaugVar) {
        if (zzaugVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private void zza(zzauh zzauhVar) {
        if (zzauhVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!zzauhVar.isInitialized()) {
            throw new IllegalStateException("Component not initialized");
        }
    }

    private boolean zza(zzatm zzatmVar) {
        if (zzatmVar.zzbrz == null) {
            return false;
        }
        Iterator<String> it = zzatmVar.zzbrz.iterator();
        while (it.hasNext()) {
            if ("_r".equals(it.next())) {
                return true;
            }
        }
        return zzKi().zzab(zzatmVar.mAppId, zzatmVar.mName) && zzKg().zza(zzME(), zzatmVar.mAppId, false, false, false, false, false).zzbrr < ((long) zzKn().zzfl(zzatmVar.mAppId));
    }

    private zzauw.zza[] zza(String str, zzauw.zzg[] zzgVarArr, zzauw.zzb[] zzbVarArr) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        return zzJZ().zza(str, zzbVarArr, zzgVarArr);
    }

    public static zzaue zzbM(Context context) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        com.google.android.gms.common.internal.zzac.zzw(context.getApplicationContext());
        if (zzbtZ == null) {
            synchronized (zzaue.class) {
                if (zzbtZ == null) {
                    zzbtZ = new zzaui(context).zzMP();
                }
            }
        }
        return zzbtZ;
    }

    @WorkerThread
    private void zzf(zzatd zzatdVar) {
        boolean z = true;
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatdVar.packageName);
        zzatc zzatcVarZzfu = zzKg().zzfu(zzatdVar.packageName);
        String strZzfH = zzKm().zzfH(zzatdVar.packageName);
        boolean z2 = false;
        if (zzatcVarZzfu == null) {
            zzatc zzatcVar = new zzatc(this, zzatdVar.packageName);
            zzatcVar.zzfd(zzKm().zzMh());
            zzatcVar.zzff(strZzfH);
            zzatcVarZzfu = zzatcVar;
            z2 = true;
        } else if (!strZzfH.equals(zzatcVarZzfu.zzKp())) {
            zzatcVarZzfu.zzff(strZzfH);
            zzatcVarZzfu.zzfd(zzKm().zzMh());
            z2 = true;
        }
        if (!TextUtils.isEmpty(zzatdVar.zzbqL) && !zzatdVar.zzbqL.equals(zzatcVarZzfu.getGmpAppId())) {
            zzatcVarZzfu.zzfe(zzatdVar.zzbqL);
            z2 = true;
        }
        if (!TextUtils.isEmpty(zzatdVar.zzbqT) && !zzatdVar.zzbqT.equals(zzatcVarZzfu.zzKq())) {
            zzatcVarZzfu.zzfg(zzatdVar.zzbqT);
            z2 = true;
        }
        if (zzatdVar.zzbqN != 0 && zzatdVar.zzbqN != zzatcVarZzfu.zzKv()) {
            zzatcVarZzfu.zzab(zzatdVar.zzbqN);
            z2 = true;
        }
        if (!TextUtils.isEmpty(zzatdVar.zzbhN) && !zzatdVar.zzbhN.equals(zzatcVarZzfu.zzmZ())) {
            zzatcVarZzfu.setAppVersion(zzatdVar.zzbhN);
            z2 = true;
        }
        if (zzatdVar.zzbqS != zzatcVarZzfu.zzKt()) {
            zzatcVarZzfu.zzaa(zzatdVar.zzbqS);
            z2 = true;
        }
        if (zzatdVar.zzbqM != null && !zzatdVar.zzbqM.equals(zzatcVarZzfu.zzKu())) {
            zzatcVarZzfu.zzfh(zzatdVar.zzbqM);
            z2 = true;
        }
        if (zzatdVar.zzbqO != zzatcVarZzfu.zzKw()) {
            zzatcVarZzfu.zzac(zzatdVar.zzbqO);
            z2 = true;
        }
        if (zzatdVar.zzbqQ != zzatcVarZzfu.zzKx()) {
            zzatcVarZzfu.setMeasurementEnabled(zzatdVar.zzbqQ);
            z2 = true;
        }
        if (!TextUtils.isEmpty(zzatdVar.zzbqP) && !zzatdVar.zzbqP.equals(zzatcVarZzfu.zzKI())) {
            zzatcVarZzfu.zzfi(zzatdVar.zzbqP);
            z2 = true;
        }
        if (zzatdVar.zzbqU != zzatcVarZzfu.zzuW()) {
            zzatcVarZzfu.zzam(zzatdVar.zzbqU);
        } else {
            z = z2;
        }
        if (z) {
            zzKg().zza(zzatcVarZzfu);
        }
    }

    private boolean zzl(String str, long j) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        zzKg().beginTransaction();
        try {
            zza zzaVar = new zza(this, null);
            zzKg().zza(str, j, this.zzbuD, zzaVar);
            if (zzaVar.isEmpty()) {
                zzKg().setTransactionSuccessful();
                return false;
            }
            boolean z5 = false;
            zzauw.zze zzeVar = zzaVar.zzbuG;
            zzeVar.zzbxg = new zzauw.zzb[zzaVar.zzth.size()];
            int i3 = 0;
            int i4 = 0;
            while (i4 < zzaVar.zzth.size()) {
                if (zzKi().zzaa(zzaVar.zzbuG.zzaS, ((zzauw.zzb) zzaVar.zzth.get(i4)).name)) {
                    zzKl().zzMa().zze("Dropping blacklisted raw event. appId", zzatx.zzfE(zzaVar.zzbuG.zzaS), ((zzauw.zzb) zzaVar.zzth.get(i4)).name);
                    if ((zzKh().zzgg(zzaVar.zzbuG.zzaS) || zzKh().zzgh(zzaVar.zzbuG.zzaS)) || "_err".equals(((zzauw.zzb) zzaVar.zzth.get(i4)).name)) {
                        i2 = i3;
                        z4 = z5;
                    } else {
                        zzKh().zza(11, "_ev", ((zzauw.zzb) zzaVar.zzth.get(i4)).name, 0);
                        i2 = i3;
                        z4 = z5;
                    }
                } else {
                    boolean zZzab = zzKi().zzab(zzaVar.zzbuG.zzaS, ((zzauw.zzb) zzaVar.zzth.get(i4)).name);
                    if (zZzab || zzKh().zzgi(((zzauw.zzb) zzaVar.zzth.get(i4)).name)) {
                        boolean z6 = false;
                        boolean z7 = false;
                        if (((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY == null) {
                            ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY = new zzauw.zzc[0];
                        }
                        zzauw.zzc[] zzcVarArr = ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY;
                        int length = zzcVarArr.length;
                        int i5 = 0;
                        while (i5 < length) {
                            zzauw.zzc zzcVar = zzcVarArr[i5];
                            if ("_c".equals(zzcVar.name)) {
                                zzcVar.zzbxc = 1L;
                                z6 = true;
                                z3 = z7;
                            } else if ("_r".equals(zzcVar.name)) {
                                zzcVar.zzbxc = 1L;
                                z3 = true;
                            } else {
                                z3 = z7;
                            }
                            i5++;
                            z7 = z3;
                        }
                        if (!z6 && zZzab) {
                            zzKl().zzMe().zzj("Marking event as conversion", ((zzauw.zzb) zzaVar.zzth.get(i4)).name);
                            zzauw.zzc[] zzcVarArr2 = (zzauw.zzc[]) Arrays.copyOf(((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY, ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY.length + 1);
                            zzauw.zzc zzcVar2 = new zzauw.zzc();
                            zzcVar2.name = "_c";
                            zzcVar2.zzbxc = 1L;
                            zzcVarArr2[zzcVarArr2.length - 1] = zzcVar2;
                            ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY = zzcVarArr2;
                        }
                        if (!z7) {
                            zzKl().zzMe().zzj("Marking event as real-time", ((zzauw.zzb) zzaVar.zzth.get(i4)).name);
                            zzauw.zzc[] zzcVarArr3 = (zzauw.zzc[]) Arrays.copyOf(((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY, ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY.length + 1);
                            zzauw.zzc zzcVar3 = new zzauw.zzc();
                            zzcVar3.name = "_r";
                            zzcVar3.zzbxc = 1L;
                            zzcVarArr3[zzcVarArr3.length - 1] = zzcVar3;
                            ((zzauw.zzb) zzaVar.zzth.get(i4)).zzbwY = zzcVarArr3;
                        }
                        boolean z8 = true;
                        if (zzKg().zza(zzME(), zzaVar.zzbuG.zzaS, false, false, false, false, true).zzbrr > zzKn().zzfl(zzaVar.zzbuG.zzaS)) {
                            zzauw.zzb zzbVar = (zzauw.zzb) zzaVar.zzth.get(i4);
                            for (int i6 = 0; i6 < zzbVar.zzbwY.length; i6++) {
                                if ("_r".equals(zzbVar.zzbwY[i6].name)) {
                                    zzauw.zzc[] zzcVarArr4 = new zzauw.zzc[zzbVar.zzbwY.length - 1];
                                    if (i6 > 0) {
                                        System.arraycopy(zzbVar.zzbwY, 0, zzcVarArr4, 0, i6);
                                    }
                                    if (i6 < zzcVarArr4.length) {
                                        System.arraycopy(zzbVar.zzbwY, i6 + 1, zzcVarArr4, i6, zzcVarArr4.length - i6);
                                    }
                                    zzbVar.zzbwY = zzcVarArr4;
                                    break;
                                }
                            }
                            z8 = z5;
                        }
                        if (zzaut.zzfT(((zzauw.zzb) zzaVar.zzth.get(i4)).name) && zZzab && zzKg().zza(zzME(), zzaVar.zzbuG.zzaS, false, false, true, false, false).zzbrp > zzKn().zzfk(zzaVar.zzbuG.zzaS)) {
                            zzKl().zzMa().zzj("Too many conversions. Not logging as conversion. appId", zzatx.zzfE(zzaVar.zzbuG.zzaS));
                            zzauw.zzb zzbVar2 = (zzauw.zzb) zzaVar.zzth.get(i4);
                            boolean z9 = false;
                            zzauw.zzc zzcVar4 = null;
                            zzauw.zzc[] zzcVarArr5 = zzbVar2.zzbwY;
                            int length2 = zzcVarArr5.length;
                            int i7 = 0;
                            while (i7 < length2) {
                                zzauw.zzc zzcVar5 = zzcVarArr5[i7];
                                if ("_c".equals(zzcVar5.name)) {
                                    z2 = z9;
                                } else if ("_err".equals(zzcVar5.name)) {
                                    zzauw.zzc zzcVar6 = zzcVar4;
                                    z2 = true;
                                    zzcVar5 = zzcVar6;
                                } else {
                                    zzcVar5 = zzcVar4;
                                    z2 = z9;
                                }
                                i7++;
                                z9 = z2;
                                zzcVar4 = zzcVar5;
                            }
                            if (z9 && zzcVar4 != null) {
                                zzauw.zzc[] zzcVarArr6 = new zzauw.zzc[zzbVar2.zzbwY.length - 1];
                                int i8 = 0;
                                zzauw.zzc[] zzcVarArr7 = zzbVar2.zzbwY;
                                int length3 = zzcVarArr7.length;
                                int i9 = 0;
                                while (i9 < length3) {
                                    zzauw.zzc zzcVar7 = zzcVarArr7[i9];
                                    if (zzcVar7 != zzcVar4) {
                                        i = i8 + 1;
                                        zzcVarArr6[i8] = zzcVar7;
                                    } else {
                                        i = i8;
                                    }
                                    i9++;
                                    i8 = i;
                                }
                                zzbVar2.zzbwY = zzcVarArr6;
                                z = z8;
                            } else if (zzcVar4 != null) {
                                zzcVar4.name = "_err";
                                zzcVar4.zzbxc = 10L;
                                z = z8;
                            } else {
                                zzKl().zzLY().zzj("Did not find conversion parameter. appId", zzatx.zzfE(zzaVar.zzbuG.zzaS));
                                z = z8;
                            }
                        } else {
                            z = z8;
                        }
                    } else {
                        z = z5;
                    }
                    zzeVar.zzbxg[i3] = (zzauw.zzb) zzaVar.zzth.get(i4);
                    i2 = i3 + 1;
                    z4 = z;
                }
                i4++;
                i3 = i2;
                z5 = z4;
            }
            if (i3 < zzaVar.zzth.size()) {
                zzeVar.zzbxg = (zzauw.zzb[]) Arrays.copyOf(zzeVar.zzbxg, i3);
            }
            zzeVar.zzbxz = zza(zzaVar.zzbuG.zzaS, zzaVar.zzbuG.zzbxh, zzeVar.zzbxg);
            zzeVar.zzbxj = Long.MAX_VALUE;
            zzeVar.zzbxk = Long.MIN_VALUE;
            for (int i10 = 0; i10 < zzeVar.zzbxg.length; i10++) {
                zzauw.zzb zzbVar3 = zzeVar.zzbxg[i10];
                if (zzbVar3.zzbwZ.longValue() < zzeVar.zzbxj.longValue()) {
                    zzeVar.zzbxj = zzbVar3.zzbwZ;
                }
                if (zzbVar3.zzbwZ.longValue() > zzeVar.zzbxk.longValue()) {
                    zzeVar.zzbxk = zzbVar3.zzbwZ;
                }
            }
            String str2 = zzaVar.zzbuG.zzaS;
            zzatc zzatcVarZzfu = zzKg().zzfu(str2);
            if (zzatcVarZzfu == null) {
                zzKl().zzLY().zzj("Bundling raw events w/o app info. appId", zzatx.zzfE(zzaVar.zzbuG.zzaS));
            } else if (zzeVar.zzbxg.length > 0) {
                long jZzKs = zzatcVarZzfu.zzKs();
                zzeVar.zzbxm = jZzKs != 0 ? Long.valueOf(jZzKs) : null;
                long jZzKr = zzatcVarZzfu.zzKr();
                if (jZzKr != 0) {
                    jZzKs = jZzKr;
                }
                zzeVar.zzbxl = jZzKs != 0 ? Long.valueOf(jZzKs) : null;
                zzatcVarZzfu.zzKB();
                zzeVar.zzbxx = Integer.valueOf((int) zzatcVarZzfu.zzKy());
                zzatcVarZzfu.zzY(zzeVar.zzbxj.longValue());
                zzatcVarZzfu.zzZ(zzeVar.zzbxk.longValue());
                zzeVar.zzbqP = zzatcVarZzfu.zzKJ();
                zzKg().zza(zzatcVarZzfu);
            }
            if (zzeVar.zzbxg.length > 0) {
                zzKn().zzLg();
                zzauv.zzb zzbVarZzfL = zzKi().zzfL(zzaVar.zzbuG.zzaS);
                if (zzbVarZzfL != null && zzbVarZzfL.zzbwN != null) {
                    zzeVar.zzbxE = zzbVarZzfL.zzbwN;
                } else if (TextUtils.isEmpty(zzaVar.zzbuG.zzbqL)) {
                    zzeVar.zzbxE = -1L;
                } else {
                    zzKl().zzMa().zzj("Did not find measurement config or missing version info. appId", zzatx.zzfE(zzaVar.zzbuG.zzaS));
                }
                zzKg().zza(zzeVar, z5);
            }
            zzKg().zzJ(zzaVar.zzbuH);
            zzKg().zzfB(str2);
            zzKg().setTransactionSuccessful();
            return zzeVar.zzbxg.length > 0;
        } finally {
            zzKg().endTransaction();
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    @WorkerThread
    public boolean isEnabled() {
        boolean zBooleanValue = false;
        zzmR();
        zzob();
        if (zzKn().zzLh()) {
            return false;
        }
        Boolean boolZzLi = zzKn().zzLi();
        if (boolZzLi != null) {
            zBooleanValue = boolZzLi.booleanValue();
        } else if (!zzKn().zzwR()) {
            zBooleanValue = true;
        }
        return zzKm().zzaL(zBooleanValue);
    }

    @WorkerThread
    protected void start() {
        zzmR();
        zzKg().zzLF();
        if (zzKm().zzbsZ.get() == 0) {
            zzKm().zzbsZ.set(zznR().currentTimeMillis());
        }
        if (zzMt()) {
            zzKn().zzLg();
            if (!TextUtils.isEmpty(zzKb().getGmpAppId())) {
                String strZzMk = zzKm().zzMk();
                if (strZzMk == null) {
                    zzKm().zzfI(zzKb().getGmpAppId());
                } else if (!strZzMk.equals(zzKb().getGmpAppId())) {
                    zzKl().zzMc().log("Rechecking which service to use due to a GMP App Id change");
                    zzKm().zzMn();
                    this.zzbun.disconnect();
                    this.zzbun.zzoD();
                    zzKm().zzfI(zzKb().getGmpAppId());
                }
            }
            zzKn().zzLg();
            if (!TextUtils.isEmpty(zzKb().getGmpAppId())) {
                zzKa().zzMR();
            }
        } else if (isEnabled()) {
            if (!zzKh().zzbW("android.permission.INTERNET")) {
                zzKl().zzLY().log("App is missing INTERNET permission");
            }
            if (!zzKh().zzbW("android.permission.ACCESS_NETWORK_STATE")) {
                zzKl().zzLY().log("App is missing ACCESS_NETWORK_STATE permission");
            }
            zzKn().zzLg();
            if (!zzadg.zzbi(getContext()).zzzx()) {
                if (!zzaub.zzi(getContext(), false)) {
                    zzKl().zzLY().log("AppMeasurementReceiver not registered/enabled");
                }
                if (!zzaum.zzj(getContext(), false)) {
                    zzKl().zzLY().log("AppMeasurementService not registered/enabled");
                }
            }
            zzKl().zzLY().log("Uploading is not possible. App measurement disabled");
        }
        zzMI();
    }

    void zzJV() {
        zzKn().zzLg();
        throw new IllegalStateException("Unexpected call on client side");
    }

    void zzJW() {
        zzKn().zzLg();
    }

    public zzatb zzJY() {
        zza(this.zzbuu);
        return this.zzbuu;
    }

    public zzatf zzJZ() {
        zza((zzauh) this.zzbut);
        return this.zzbut;
    }

    protected void zzK(List list) {
        com.google.android.gms.common.internal.zzac.zzax(!list.isEmpty());
        if (this.zzbuA != null) {
            zzKl().zzLY().log("Set uploading progress before finishing the previous upload");
        } else {
            this.zzbuA = new ArrayList(list);
        }
    }

    public zzauj zzKa() {
        zza((zzauh) this.zzbup);
        return this.zzbup;
    }

    public zzatu zzKb() {
        zza((zzauh) this.zzbuq);
        return this.zzbuq;
    }

    public zzatl zzKc() {
        zza((zzauh) this.zzbuo);
        return this.zzbuo;
    }

    public zzaul zzKd() {
        zza((zzauh) this.zzbun);
        return this.zzbun;
    }

    public zzauk zzKe() {
        zza((zzauh) this.zzbum);
        return this.zzbum;
    }

    public zzatv zzKf() {
        zza((zzauh) this.zzbuk);
        return this.zzbuk;
    }

    public zzatj zzKg() {
        zza((zzauh) this.zzbuj);
        return this.zzbuj;
    }

    public zzaut zzKh() {
        zza((zzaug) this.zzbui);
        return this.zzbui;
    }

    public zzauc zzKi() {
        zza((zzauh) this.zzbuf);
        return this.zzbuf;
    }

    public zzaun zzKj() {
        zza((zzauh) this.zzbue);
        return this.zzbue;
    }

    public zzaud zzKk() {
        zza((zzauh) this.zzbud);
        return this.zzbud;
    }

    public zzatx zzKl() {
        zza((zzauh) this.zzbuc);
        return this.zzbuc;
    }

    public zzaua zzKm() {
        zza((zzaug) this.zzbub);
        return this.zzbub;
    }

    public zzati zzKn() {
        return this.zzbua;
    }

    public zzaup zzMA() {
        zza((zzauh) this.zzbus);
        return this.zzbus;
    }

    FileChannel zzMB() {
        return this.zzbuz;
    }

    @WorkerThread
    void zzMC() {
        zzmR();
        zzob();
        if (zzMM() && zzMD()) {
            zzy(zza(zzMB()), zzKb().zzLX());
        }
    }

    @WorkerThread
    boolean zzMD() {
        zzmR();
        try {
            this.zzbuz = new RandomAccessFile(new File(getContext().getFilesDir(), this.zzbuj.zzow()), "rw").getChannel();
            this.zzbuy = this.zzbuz.tryLock();
        } catch (FileNotFoundException e) {
            zzKl().zzLY().zzj("Failed to acquire storage lock", e);
        } catch (IOException e2) {
            zzKl().zzLY().zzj("Failed to access storage lock file", e2);
        }
        if (this.zzbuy != null) {
            zzKl().zzMe().log("Storage concurrent access okay");
            return true;
        }
        zzKl().zzLY().log("Storage concurrent data access panic");
        return false;
    }

    long zzME() {
        return ((((zznR().currentTimeMillis() + zzKm().zzMi()) / 1000) / 60) / 60) / 24;
    }

    @WorkerThread
    protected boolean zzMF() {
        zzmR();
        return this.zzbuA != null;
    }

    @WorkerThread
    public void zzMG() {
        zzatc zzatcVarZzfu;
        String str;
        List listSubList;
        zzmR();
        zzob();
        zzKn().zzLg();
        Boolean boolZzMm = zzKm().zzMm();
        if (boolZzMm == null) {
            zzKl().zzMa().log("Upload data called on the client side before use of service was decided");
            return;
        }
        if (boolZzMm.booleanValue()) {
            zzKl().zzLY().log("Upload called in the client side when service should be used");
            return;
        }
        if (this.zzbuE > 0) {
            zzMI();
            return;
        }
        if (zzMF()) {
            zzKl().zzMa().log("Uploading requested multiple times");
            return;
        }
        if (!zzMy().zzqa()) {
            zzKl().zzMa().log("Network not connected, ignoring upload request");
            zzMI();
            return;
        }
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        zzaq(jCurrentTimeMillis - zzKn().zzLr());
        long j = zzKm().zzbsZ.get();
        if (j != 0) {
            zzKl().zzMd().zzj("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - j)));
        }
        String strZzLD = zzKg().zzLD();
        if (TextUtils.isEmpty(strZzLD)) {
            this.zzbuD = -1L;
            String strZzao = zzKg().zzao(jCurrentTimeMillis - zzKn().zzLr());
            if (TextUtils.isEmpty(strZzao) || (zzatcVarZzfu = zzKg().zzfu(strZzao)) == null) {
                return;
            }
            zzb(zzatcVarZzfu);
            return;
        }
        if (this.zzbuD == -1) {
            this.zzbuD = zzKg().zzLL();
        }
        List listZzn = zzKg().zzn(strZzLD, zzKn().zzfq(strZzLD), zzKn().zzfr(strZzLD));
        if (listZzn.isEmpty()) {
            return;
        }
        Iterator it = listZzn.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            zzauw.zze zzeVar = (zzauw.zze) ((Pair) it.next()).first;
            if (!TextUtils.isEmpty(zzeVar.zzbxt)) {
                str = zzeVar.zzbxt;
                break;
            }
        }
        if (str == null) {
            listSubList = listZzn;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= listZzn.size()) {
                listSubList = listZzn;
                break;
            }
            zzauw.zze zzeVar2 = (zzauw.zze) ((Pair) listZzn.get(i)).first;
            if (!TextUtils.isEmpty(zzeVar2.zzbxt) && !zzeVar2.zzbxt.equals(str)) {
                listSubList = listZzn.subList(0, i);
                break;
            }
            i++;
        }
        zzauw.zzd zzdVar = new zzauw.zzd();
        zzdVar.zzbxd = new zzauw.zze[listSubList.size()];
        ArrayList arrayList = new ArrayList(listSubList.size());
        for (int i2 = 0; i2 < zzdVar.zzbxd.length; i2++) {
            zzdVar.zzbxd[i2] = (zzauw.zze) ((Pair) listSubList.get(i2)).first;
            arrayList.add((Long) ((Pair) listSubList.get(i2)).second);
            zzdVar.zzbxd[i2].zzbxs = Long.valueOf(zzKn().zzKv());
            zzdVar.zzbxd[i2].zzbxi = Long.valueOf(jCurrentTimeMillis);
            zzdVar.zzbxd[i2].zzbxy = Boolean.valueOf(zzKn().zzLg());
        }
        String strZzb = zzKl().zzak(2) ? zzaut.zzb(zzdVar) : null;
        byte[] bArrZza = zzKh().zza(zzdVar);
        String strZzLq = zzKn().zzLq();
        try {
            URL url = new URL(strZzLq);
            zzK(arrayList);
            zzKm().zzbta.set(jCurrentTimeMillis);
            zzKl().zzMe().zzd("Uploading data. app, uncompressed size, data", zzdVar.zzbxd.length > 0 ? zzdVar.zzbxd[0].zzaS : "?", Integer.valueOf(bArrZza.length), strZzb);
            zzMy().zza(strZzLD, url, bArrZza, null, new 3());
        } catch (MalformedURLException e) {
            zzKl().zzLY().zze("Failed to parse upload URL. Not uploading. appId", zzatx.zzfE(strZzLD), strZzLq);
        }
    }

    void zzMK() {
        this.zzbuC++;
    }

    @WorkerThread
    void zzML() {
        zzmR();
        zzob();
        if (!this.zzbuv) {
            zzKl().zzMc().log("This instance being marked as an uploader");
            zzMC();
        }
        this.zzbuv = true;
    }

    @WorkerThread
    boolean zzMM() {
        zzmR();
        zzob();
        return this.zzbuv;
    }

    @WorkerThread
    protected boolean zzMt() {
        boolean z = false;
        zzob();
        zzmR();
        if (this.zzbuw == null || this.zzbux == 0 || (this.zzbuw != null && !this.zzbuw.booleanValue() && Math.abs(zznR().elapsedRealtime() - this.zzbux) > 1000)) {
            this.zzbux = zznR().elapsedRealtime();
            zzKn().zzLg();
            if (zzKh().zzbW("android.permission.INTERNET") && zzKh().zzbW("android.permission.ACCESS_NETWORK_STATE") && (zzadg.zzbi(getContext()).zzzx() || (zzaub.zzi(getContext(), false) && zzaum.zzj(getContext(), false)))) {
                z = true;
            }
            this.zzbuw = Boolean.valueOf(z);
            if (this.zzbuw.booleanValue()) {
                this.zzbuw = Boolean.valueOf(zzKh().zzga(zzKb().getGmpAppId()));
            }
        }
        return this.zzbuw.booleanValue();
    }

    public zzatx zzMu() {
        if (this.zzbuc == null || !this.zzbuc.isInitialized()) {
            return null;
        }
        return this.zzbuc;
    }

    zzaud zzMv() {
        return this.zzbud;
    }

    public AppMeasurement zzMw() {
        return this.zzbug;
    }

    public FirebaseAnalytics zzMx() {
        return this.zzbuh;
    }

    public zzaty zzMy() {
        zza((zzauh) this.zzbul);
        return this.zzbul;
    }

    public zzatz zzMz() {
        if (this.zzbur == null) {
            throw new IllegalStateException("Network broadcast receiver not created");
        }
        return this.zzbur;
    }

    public void zzW(boolean z) {
        zzMI();
    }

    @WorkerThread
    int zza(FileChannel fileChannel) {
        int i = 0;
        zzmR();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzKl().zzLY().log("Bad chanel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 == 4) {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                } else if (i2 != -1) {
                    zzKl().zzMa().zzj("Unexpected data length. Bytes read", Integer.valueOf(i2));
                }
            } catch (IOException e) {
                zzKl().zzLY().zzj("Failed to read from channel", e);
            }
        }
        return i;
    }

    @WorkerThread
    protected void zza(int i, Throwable th, byte[] bArr) {
        zzmR();
        zzob();
        if (bArr == null) {
            bArr = new byte[0];
        }
        List list = this.zzbuA;
        this.zzbuA = null;
        if ((i != 200 && i != 204) || th != null) {
            zzKl().zzMe().zze("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            zzKm().zzbta.set(zznR().currentTimeMillis());
            if (i == 503 || i == 429) {
                zzKm().zzbtb.set(zznR().currentTimeMillis());
            }
            zzMI();
            return;
        }
        try {
            zzKm().zzbsZ.set(zznR().currentTimeMillis());
            zzKm().zzbta.set(0L);
            zzMI();
            zzKl().zzMe().zze("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
            zzKg().beginTransaction();
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzKg().zzan(((Long) it.next()).longValue());
                }
                zzKg().setTransactionSuccessful();
                zzKg().endTransaction();
                if (zzMy().zzqa() && zzMH()) {
                    zzMG();
                } else {
                    this.zzbuD = -1L;
                    zzMI();
                }
                this.zzbuE = 0L;
            } catch (Throwable th2) {
                zzKg().endTransaction();
                throw th2;
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zzj("Database error while trying to delete uploaded bundles", e);
            this.zzbuE = zznR().elapsedRealtime();
            zzKl().zzMe().zzj("Disable upload, time", Long.valueOf(this.zzbuE));
        }
    }

    @WorkerThread
    void zza(zzatd zzatdVar, long j) {
        zzatc zzatcVarZzfu = zzKg().zzfu(zzatdVar.packageName);
        if (zzatcVarZzfu != null && zzatcVarZzfu.getGmpAppId() != null && !zzatcVarZzfu.getGmpAppId().equals(zzatdVar.zzbqL)) {
            zzKl().zzMa().zzj("New GMP App Id passed in. Removing cached database data. appId", zzatx.zzfE(zzatcVarZzfu.zzke()));
            zzKg().zzfz(zzatcVarZzfu.zzke());
            zzatcVarZzfu = null;
        }
        if (zzatcVarZzfu == null || zzatcVarZzfu.zzmZ() == null || zzatcVarZzfu.zzmZ().equals(zzatdVar.zzbhN)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_pv", zzatcVarZzfu.zzmZ());
        zzb(new zzatq("_au", new zzato(bundle), "auto", j), zzatdVar);
    }

    void zza(zzatm zzatmVar, zzatd zzatdVar) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzatmVar);
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatmVar.mAppId);
        com.google.android.gms.common.internal.zzac.zzax(zzatmVar.mAppId.equals(zzatdVar.packageName));
        zzauw.zze zzeVar = new zzauw.zze();
        zzeVar.zzbxf = 1;
        zzeVar.zzbxn = "android";
        zzeVar.zzaS = zzatdVar.packageName;
        zzeVar.zzbqM = zzatdVar.zzbqM;
        zzeVar.zzbhN = zzatdVar.zzbhN;
        zzeVar.zzbxA = Integer.valueOf((int) zzatdVar.zzbqS);
        zzeVar.zzbxr = Long.valueOf(zzatdVar.zzbqN);
        zzeVar.zzbqL = zzatdVar.zzbqL;
        zzeVar.zzbxw = zzatdVar.zzbqO == 0 ? null : Long.valueOf(zzatdVar.zzbqO);
        Pair pairZzfG = zzKm().zzfG(zzatdVar.packageName);
        if (!TextUtils.isEmpty((CharSequence) pairZzfG.first)) {
            zzeVar.zzbxt = (String) pairZzfG.first;
            zzeVar.zzbxu = (Boolean) pairZzfG.second;
        } else if (!zzKc().zzbL(this.mContext)) {
            String string = Settings.Secure.getString(this.mContext.getContentResolver(), "android_id");
            if (string == null) {
                zzKl().zzMa().zzj("null secure ID. appId", zzatx.zzfE(zzeVar.zzaS));
                string = "null";
            } else if (string.isEmpty()) {
                zzKl().zzMa().zzj("empty secure ID. appId", zzatx.zzfE(zzeVar.zzaS));
            }
            zzeVar.zzbxD = string;
        }
        zzeVar.zzbxo = zzKc().zzkN();
        zzeVar.zzbb = zzKc().zzLS();
        zzeVar.zzbxq = Integer.valueOf((int) zzKc().zzLT());
        zzeVar.zzbxp = zzKc().zzLU();
        zzeVar.zzbxs = null;
        zzeVar.zzbxi = null;
        zzeVar.zzbxj = null;
        zzeVar.zzbxk = null;
        zzeVar.zzbxF = Long.valueOf(zzatdVar.zzbqU);
        zzatc zzatcVarZzfu = zzKg().zzfu(zzatdVar.packageName);
        if (zzatcVarZzfu == null) {
            zzatcVarZzfu = new zzatc(this, zzatdVar.packageName);
            zzatcVarZzfu.zzfd(zzKm().zzMh());
            zzatcVarZzfu.zzfg(zzatdVar.zzbqT);
            zzatcVarZzfu.zzfe(zzatdVar.zzbqL);
            zzatcVarZzfu.zzff(zzKm().zzfH(zzatdVar.packageName));
            zzatcVarZzfu.zzad(0L);
            zzatcVarZzfu.zzY(0L);
            zzatcVarZzfu.zzZ(0L);
            zzatcVarZzfu.setAppVersion(zzatdVar.zzbhN);
            zzatcVarZzfu.zzaa(zzatdVar.zzbqS);
            zzatcVarZzfu.zzfh(zzatdVar.zzbqM);
            zzatcVarZzfu.zzab(zzatdVar.zzbqN);
            zzatcVarZzfu.zzac(zzatdVar.zzbqO);
            zzatcVarZzfu.setMeasurementEnabled(zzatdVar.zzbqQ);
            zzatcVarZzfu.zzam(zzatdVar.zzbqU);
            zzKg().zza(zzatcVarZzfu);
        }
        zzeVar.zzbxv = zzatcVarZzfu.getAppInstanceId();
        zzeVar.zzbqT = zzatcVarZzfu.zzKq();
        List listZzft = zzKg().zzft(zzatdVar.packageName);
        zzeVar.zzbxh = new zzauw.zzg[listZzft.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= listZzft.size()) {
                try {
                    break;
                } catch (IOException e) {
                    zzKl().zzLY().zze("Data loss. Failed to insert raw event metadata. appId", zzatx.zzfE(zzeVar.zzaS), e);
                    return;
                }
            } else {
                zzauw.zzg zzgVar = new zzauw.zzg();
                zzeVar.zzbxh[i2] = zzgVar;
                zzgVar.name = ((zzaus) listZzft.get(i2)).mName;
                zzgVar.zzbxJ = Long.valueOf(((zzaus) listZzft.get(i2)).zzbwg);
                zzKh().zza(zzgVar, ((zzaus) listZzft.get(i2)).mValue);
                i = i2 + 1;
            }
        }
        if (zzKg().zza(zzatmVar, zzKg().zza(zzeVar), zza(zzatmVar))) {
            this.zzbuE = 0L;
        }
    }

    @WorkerThread
    boolean zza(int i, FileChannel fileChannel) {
        zzmR();
        if (fileChannel == null || !fileChannel.isOpen()) {
            zzKl().zzLY().log("Bad chanel to read from");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.flip();
        try {
            fileChannel.truncate(0L);
            fileChannel.write(byteBufferAllocate);
            fileChannel.force(true);
            if (fileChannel.size() == 4) {
                return true;
            }
            zzKl().zzLY().zzj("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            return true;
        } catch (IOException e) {
            zzKl().zzLY().zzj("Failed to write to channel", e);
            return false;
        }
    }

    @WorkerThread
    public byte[] zza(@NonNull zzatq zzatqVar, @Size(min = 1) String str) {
        long j;
        zzob();
        zzmR();
        zzJV();
        com.google.android.gms.common.internal.zzac.zzw(zzatqVar);
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzauw.zzd zzdVar = new zzauw.zzd();
        zzKg().beginTransaction();
        try {
            zzatc zzatcVarZzfu = zzKg().zzfu(str);
            if (zzatcVarZzfu == null) {
                zzKl().zzMd().zzj("Log and bundle not available. package_name", str);
                byte[] bArr = new byte[0];
                zzKg().endTransaction();
                return bArr;
            }
            if (!zzatcVarZzfu.zzKx()) {
                zzKl().zzMd().zzj("Log and bundle disabled. package_name", str);
                byte[] bArr2 = new byte[0];
                zzKg().endTransaction();
                return bArr2;
            }
            zzauw.zze zzeVar = new zzauw.zze();
            zzdVar.zzbxd = new zzauw.zze[]{zzeVar};
            zzeVar.zzbxf = 1;
            zzeVar.zzbxn = "android";
            zzeVar.zzaS = zzatcVarZzfu.zzke();
            zzeVar.zzbqM = zzatcVarZzfu.zzKu();
            zzeVar.zzbhN = zzatcVarZzfu.zzmZ();
            zzeVar.zzbxA = Integer.valueOf((int) zzatcVarZzfu.zzKt());
            zzeVar.zzbxr = Long.valueOf(zzatcVarZzfu.zzKv());
            zzeVar.zzbqL = zzatcVarZzfu.getGmpAppId();
            zzeVar.zzbxw = Long.valueOf(zzatcVarZzfu.zzKw());
            Pair pairZzfG = zzKm().zzfG(zzatcVarZzfu.zzke());
            if (!TextUtils.isEmpty((CharSequence) pairZzfG.first)) {
                zzeVar.zzbxt = (String) pairZzfG.first;
                zzeVar.zzbxu = (Boolean) pairZzfG.second;
            }
            zzeVar.zzbxo = zzKc().zzkN();
            zzeVar.zzbb = zzKc().zzLS();
            zzeVar.zzbxq = Integer.valueOf((int) zzKc().zzLT());
            zzeVar.zzbxp = zzKc().zzLU();
            zzeVar.zzbxv = zzatcVarZzfu.getAppInstanceId();
            zzeVar.zzbqT = zzatcVarZzfu.zzKq();
            List listZzft = zzKg().zzft(zzatcVarZzfu.zzke());
            zzeVar.zzbxh = new zzauw.zzg[listZzft.size()];
            for (int i = 0; i < listZzft.size(); i++) {
                zzauw.zzg zzgVar = new zzauw.zzg();
                zzeVar.zzbxh[i] = zzgVar;
                zzgVar.name = ((zzaus) listZzft.get(i)).mName;
                zzgVar.zzbxJ = Long.valueOf(((zzaus) listZzft.get(i)).zzbwg);
                zzKh().zza(zzgVar, ((zzaus) listZzft.get(i)).mValue);
            }
            Bundle bundleZzLW = zzatqVar.zzbrG.zzLW();
            if ("_iap".equals(zzatqVar.name)) {
                bundleZzLW.putLong("_c", 1L);
                zzKl().zzMd().log("Marking in-app purchase as real-time");
                bundleZzLW.putLong("_r", 1L);
            }
            bundleZzLW.putString("_o", zzatqVar.zzbqV);
            if (zzKh().zzge(zzeVar.zzaS)) {
                zzKh().zza(bundleZzLW, "_dbg", (Object) 1L);
                zzKh().zza(bundleZzLW, "_r", (Object) 1L);
            }
            zzatn zzatnVarZzQ = zzKg().zzQ(str, zzatqVar.name);
            if (zzatnVarZzQ == null) {
                zzKg().zza(new zzatn(str, zzatqVar.name, 1L, 0L, zzatqVar.zzbrH));
                j = 0;
            } else {
                j = zzatnVarZzQ.zzbrC;
                zzKg().zza(zzatnVarZzQ.zzap(zzatqVar.zzbrH).zzLV());
            }
            zzatm zzatmVar = new zzatm(this, zzatqVar.zzbqV, str, zzatqVar.name, zzatqVar.zzbrH, j, bundleZzLW);
            zzauw.zzb zzbVar = new zzauw.zzb();
            zzeVar.zzbxg = new zzauw.zzb[]{zzbVar};
            zzbVar.zzbwZ = Long.valueOf(zzatmVar.zzaxb);
            zzbVar.name = zzatmVar.mName;
            zzbVar.zzbxa = Long.valueOf(zzatmVar.zzbry);
            zzbVar.zzbwY = new zzauw.zzc[zzatmVar.zzbrz.size()];
            int i2 = 0;
            for (String str2 : zzatmVar.zzbrz) {
                zzauw.zzc zzcVar = new zzauw.zzc();
                zzbVar.zzbwY[i2] = zzcVar;
                zzcVar.name = str2;
                zzKh().zza(zzcVar, zzatmVar.zzbrz.get(str2));
                i2++;
            }
            zzeVar.zzbxz = zza(zzatcVarZzfu.zzke(), zzeVar.zzbxh, zzeVar.zzbxg);
            zzeVar.zzbxj = zzbVar.zzbwZ;
            zzeVar.zzbxk = zzbVar.zzbwZ;
            long jZzKs = zzatcVarZzfu.zzKs();
            zzeVar.zzbxm = jZzKs != 0 ? Long.valueOf(jZzKs) : null;
            long jZzKr = zzatcVarZzfu.zzKr();
            if (jZzKr != 0) {
                jZzKs = jZzKr;
            }
            zzeVar.zzbxl = jZzKs != 0 ? Long.valueOf(jZzKs) : null;
            zzatcVarZzfu.zzKB();
            zzeVar.zzbxx = Integer.valueOf((int) zzatcVarZzfu.zzKy());
            zzeVar.zzbxs = Long.valueOf(zzKn().zzKv());
            zzeVar.zzbxi = Long.valueOf(zznR().currentTimeMillis());
            zzeVar.zzbxy = Boolean.TRUE;
            zzatcVarZzfu.zzY(zzeVar.zzbxj.longValue());
            zzatcVarZzfu.zzZ(zzeVar.zzbxk.longValue());
            zzKg().zza(zzatcVarZzfu);
            zzKg().setTransactionSuccessful();
            zzKg().endTransaction();
            try {
                byte[] bArr3 = new byte[zzdVar.zzaeT()];
                zzbxm zzbxmVarZzag = zzbxm.zzag(bArr3);
                zzdVar.zza(zzbxmVarZzag);
                zzbxmVarZzag.zzaeG();
                return zzKh().zzk(bArr3);
            } catch (IOException e) {
                zzKl().zzLY().zze("Data loss. Failed to bundle and serialize. appId", zzatx.zzfE(str), e);
                return null;
            }
        } catch (Throwable th) {
            zzKg().endTransaction();
            throw th;
        }
    }

    boolean zzaq(long j) {
        return zzl(null, j);
    }

    void zzb(zzatc zzatcVar) {
        ArrayMap arrayMap = null;
        if (TextUtils.isEmpty(zzatcVar.getGmpAppId())) {
            zzb(zzatcVar.zzke(), 204, null, null, null);
            return;
        }
        String strZzP = zzKn().zzP(zzatcVar.getGmpAppId(), zzatcVar.getAppInstanceId());
        try {
            URL url = new URL(strZzP);
            zzKl().zzMe().zzj("Fetching remote configuration", zzatcVar.zzke());
            zzauv.zzb zzbVarZzfL = zzKi().zzfL(zzatcVar.zzke());
            String strZzfM = zzKi().zzfM(zzatcVar.zzke());
            if (zzbVarZzfL != null && !TextUtils.isEmpty(strZzfM)) {
                arrayMap = new ArrayMap();
                arrayMap.put("If-Modified-Since", strZzfM);
            }
            zzMy().zza(zzatcVar.zzke(), url, arrayMap, new 4());
        } catch (MalformedURLException e) {
            zzKl().zzLY().zze("Failed to parse config URL. Not fetching. appId", zzatx.zzfE(zzatcVar.zzke()), strZzP);
        }
    }

    @WorkerThread
    void zzb(zzatd zzatdVar, long j) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        zzmR();
        zzob();
        zzatc zzatcVarZzfu = zzKg().zzfu(zzatdVar.packageName);
        if (zzatcVarZzfu != null && TextUtils.isEmpty(zzatcVarZzfu.getGmpAppId()) && zzatdVar != null && !TextUtils.isEmpty(zzatdVar.zzbqL)) {
            zzatcVarZzfu.zzae(0L);
            zzKg().zza(zzatcVarZzfu);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_c", 1L);
        bundle.putLong("_r", 1L);
        bundle.putLong("_uwa", 0L);
        bundle.putLong("_pfo", 0L);
        bundle.putLong("_sys", 0L);
        bundle.putLong("_sysu", 0L);
        if (getContext().getPackageManager() == null) {
            zzKl().zzLY().zzj("PackageManager is null, first open report might be inaccurate. appId", zzatx.zzfE(zzatdVar.packageName));
        } else {
            try {
                packageInfo = zzadg.zzbi(getContext()).getPackageInfo(zzatdVar.packageName, 0);
            } catch (PackageManager.NameNotFoundException e) {
                zzKl().zzLY().zze("Package info is null, first open report might be inaccurate. appId", zzatx.zzfE(zzatdVar.packageName), e);
                packageInfo = null;
            }
            if (packageInfo != null && packageInfo.firstInstallTime != 0 && packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                bundle.putLong("_uwa", 1L);
            }
            try {
                applicationInfo = zzadg.zzbi(getContext()).getApplicationInfo(zzatdVar.packageName, 0);
            } catch (PackageManager.NameNotFoundException e2) {
                zzKl().zzLY().zze("Application info is null, first open report might be inaccurate. appId", zzatx.zzfE(zzatdVar.packageName), e2);
                applicationInfo = null;
            }
            if (applicationInfo != null) {
                if ((applicationInfo.flags & 1) != 0) {
                    bundle.putLong("_sys", 1L);
                }
                if ((applicationInfo.flags & 128) != 0) {
                    bundle.putLong("_sysu", 1L);
                }
            }
        }
        long jZzfA = zzKg().zzfA(zzatdVar.packageName);
        if (jZzfA >= 0) {
            bundle.putLong("_pfo", jZzfA);
        }
        zzb(new zzatq("_f", new zzato(bundle), "auto", j), zzatdVar);
    }

    @WorkerThread
    void zzb(zzatg zzatgVar, zzatd zzatdVar) {
        boolean z;
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatgVar.packageName);
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar.zzbqV);
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar.zzbqW);
        com.google.android.gms.common.internal.zzac.zzdr(zzatgVar.zzbqW.name);
        zzmR();
        zzob();
        if (TextUtils.isEmpty(zzatdVar.zzbqL)) {
            return;
        }
        if (!zzatdVar.zzbqQ) {
            zzf(zzatdVar);
            return;
        }
        zzatg zzatgVar2 = new zzatg(zzatgVar);
        zzKg().beginTransaction();
        try {
            zzatg zzatgVarZzT = zzKg().zzT(zzatgVar2.packageName, zzatgVar2.zzbqW.name);
            if (zzatgVarZzT != null && zzatgVarZzT.zzbqY) {
                zzatgVar2.zzbqV = zzatgVarZzT.zzbqV;
                zzatgVar2.zzbqX = zzatgVarZzT.zzbqX;
                zzatgVar2.zzbqZ = zzatgVarZzT.zzbqZ;
                zzatgVar2.zzbrc = zzatgVarZzT.zzbrc;
                z = false;
            } else if (TextUtils.isEmpty(zzatgVar2.zzbqZ)) {
                zzauq zzauqVar = zzatgVar2.zzbqW;
                zzatgVar2.zzbqW = new zzauq(zzauqVar.name, zzatgVar2.zzbqX, zzauqVar.getValue(), zzauqVar.zzbqV);
                zzatgVar2.zzbqY = true;
                z = true;
            } else {
                z = false;
            }
            if (zzatgVar2.zzbqY) {
                zzauq zzauqVar2 = zzatgVar2.zzbqW;
                zzaus zzausVar = new zzaus(zzatgVar2.packageName, zzatgVar2.zzbqV, zzauqVar2.name, zzauqVar2.zzbwc, zzauqVar2.getValue());
                if (zzKg().zza(zzausVar)) {
                    zzKl().zzMd().zzd("User property updated immediately", zzatgVar2.packageName, zzausVar.mName, zzausVar.mValue);
                } else {
                    zzKl().zzLY().zzd("(2)Too many active user properties, ignoring", zzatx.zzfE(zzatgVar2.packageName), zzausVar.mName, zzausVar.mValue);
                }
                if (z && zzatgVar2.zzbrc != null) {
                    zzc(new zzatq(zzatgVar2.zzbrc, zzatgVar2.zzbqX), zzatdVar);
                }
            }
            if (zzKg().zza(zzatgVar2)) {
                zzKl().zzMd().zzd("Conditional property added", zzatgVar2.packageName, zzatgVar2.zzbqW.name, zzatgVar2.zzbqW.getValue());
            } else {
                zzKl().zzLY().zzd("Too many conditional properties, ignoring", zzatx.zzfE(zzatgVar2.packageName), zzatgVar2.zzbqW.name, zzatgVar2.zzbqW.getValue());
            }
            zzKg().setTransactionSuccessful();
        } finally {
            zzKg().endTransaction();
        }
    }

    @WorkerThread
    void zzb(zzatq zzatqVar, zzatd zzatdVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatdVar.packageName);
        zzmR();
        zzob();
        String str = zzatdVar.packageName;
        long j = zzatqVar.zzbrH;
        if (zzKh().zzd(zzatqVar, zzatdVar)) {
            if (!zzatdVar.zzbqQ) {
                zzf(zzatdVar);
                return;
            }
            zzKg().beginTransaction();
            try {
                for (zzatg zzatgVar : zzKg().zzh(str, j)) {
                    if (zzatgVar != null) {
                        zzKl().zzMd().zzd("User property timed out", zzatgVar.packageName, zzatgVar.zzbqW.name, zzatgVar.zzbqW.getValue());
                        if (zzatgVar.zzbra != null) {
                            zzc(new zzatq(zzatgVar.zzbra, j), zzatdVar);
                        }
                        zzKg().zzU(str, zzatgVar.zzbqW.name);
                    }
                }
                List<zzatg> listZzi = zzKg().zzi(str, j);
                ArrayList arrayList = new ArrayList(listZzi.size());
                for (zzatg zzatgVar2 : listZzi) {
                    if (zzatgVar2 != null) {
                        zzKl().zzMd().zzd("User property expired", zzatgVar2.packageName, zzatgVar2.zzbqW.name, zzatgVar2.zzbqW.getValue());
                        zzKg().zzR(str, zzatgVar2.zzbqW.name);
                        if (zzatgVar2.zzbre != null) {
                            arrayList.add(zzatgVar2.zzbre);
                        }
                        zzKg().zzU(str, zzatgVar2.zzbqW.name);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzc(new zzatq((zzatq) it.next(), j), zzatdVar);
                }
                List<zzatg> listZzc = zzKg().zzc(str, zzatqVar.name, j);
                ArrayList arrayList2 = new ArrayList(listZzc.size());
                for (zzatg zzatgVar3 : listZzc) {
                    if (zzatgVar3 != null) {
                        zzauq zzauqVar = zzatgVar3.zzbqW;
                        zzaus zzausVar = new zzaus(zzatgVar3.packageName, zzatgVar3.zzbqV, zzauqVar.name, j, zzauqVar.getValue());
                        if (zzKg().zza(zzausVar)) {
                            zzKl().zzMd().zzd("User property triggered", zzatgVar3.packageName, zzausVar.mName, zzausVar.mValue);
                        } else {
                            zzKl().zzLY().zzd("Too many active user properties, ignoring", zzatx.zzfE(zzatgVar3.packageName), zzausVar.mName, zzausVar.mValue);
                        }
                        if (zzatgVar3.zzbrc != null) {
                            arrayList2.add(zzatgVar3.zzbrc);
                        }
                        zzatgVar3.zzbqW = new zzauq(zzausVar);
                        zzatgVar3.zzbqY = true;
                        zzKg().zza(zzatgVar3);
                    }
                }
                zzc(zzatqVar, zzatdVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzc(new zzatq((zzatq) it2.next(), j), zzatdVar);
                }
                zzKg().setTransactionSuccessful();
            } finally {
                zzKg().endTransaction();
            }
        }
    }

    @WorkerThread
    void zzb(zzatq zzatqVar, String str) {
        zzatc zzatcVarZzfu = zzKg().zzfu(str);
        if (zzatcVarZzfu == null || TextUtils.isEmpty(zzatcVarZzfu.zzmZ())) {
            zzKl().zzMd().zzj("No app data available; dropping event", str);
            return;
        }
        try {
            String str2 = zzadg.zzbi(getContext()).getPackageInfo(str, 0).versionName;
            if (zzatcVarZzfu.zzmZ() != null && !zzatcVarZzfu.zzmZ().equals(str2)) {
                zzKl().zzMa().zzj("App version does not match; dropping event. appId", zzatx.zzfE(str));
                return;
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (!"_ui".equals(zzatqVar.name)) {
                zzKl().zzMa().zzj("Could not find package. appId", zzatx.zzfE(str));
            }
        }
        zzb(zzatqVar, new zzatd(str, zzatcVarZzfu.getGmpAppId(), zzatcVarZzfu.zzmZ(), zzatcVarZzfu.zzKt(), zzatcVarZzfu.zzKu(), zzatcVarZzfu.zzKv(), zzatcVarZzfu.zzKw(), (String) null, zzatcVarZzfu.zzKx(), false, zzatcVarZzfu.zzKq(), zzatcVarZzfu.zzuW()));
    }

    void zzb(zzauh zzauhVar) {
        this.zzbuB++;
    }

    @WorkerThread
    void zzb(zzauq zzauqVar, zzatd zzatdVar) {
        zzmR();
        zzob();
        if (TextUtils.isEmpty(zzatdVar.zzbqL)) {
            return;
        }
        if (!zzatdVar.zzbqQ) {
            zzf(zzatdVar);
            return;
        }
        int iZzfX = zzKh().zzfX(zzauqVar.name);
        if (iZzfX != 0) {
            zzKh().zza(iZzfX, "_ev", zzKh().zza(zzauqVar.name, zzKn().zzKN(), true), zzauqVar.name != null ? zzauqVar.name.length() : 0);
            return;
        }
        int iZzm = zzKh().zzm(zzauqVar.name, zzauqVar.getValue());
        if (iZzm != 0) {
            String strZza = zzKh().zza(zzauqVar.name, zzKn().zzKN(), true);
            Object value = zzauqVar.getValue();
            if (value != null && ((value instanceof String) || (value instanceof CharSequence))) {
                length = String.valueOf(value).length();
            }
            zzKh().zza(iZzm, "_ev", strZza, length);
            return;
        }
        Object objZzn = zzKh().zzn(zzauqVar.name, zzauqVar.getValue());
        if (objZzn != null) {
            zzaus zzausVar = new zzaus(zzatdVar.packageName, zzauqVar.zzbqV, zzauqVar.name, zzauqVar.zzbwc, objZzn);
            zzKl().zzMd().zze("Setting user property", zzausVar.mName, objZzn);
            zzKg().beginTransaction();
            try {
                zzf(zzatdVar);
                boolean zZza = zzKg().zza(zzausVar);
                zzKg().setTransactionSuccessful();
                if (zZza) {
                    zzKl().zzMd().zze("User property set", zzausVar.mName, zzausVar.mValue);
                } else {
                    zzKl().zzLY().zze("Too many unique user properties are set. Ignoring user property", zzausVar.mName, zzausVar.mValue);
                    zzKh().zza(9, (String) null, (String) null, 0);
                }
            } finally {
                zzKg().endTransaction();
            }
        }
    }

    @WorkerThread
    void zzb(String str, int i, Throwable th, byte[] bArr, Map map) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        if (bArr == null) {
            bArr = new byte[0];
        }
        zzKg().beginTransaction();
        try {
            zzatc zzatcVarZzfu = zzKg().zzfu(str);
            boolean z = (i == 200 || i == 204 || i == 304) && th == null;
            if (zzatcVarZzfu == null) {
                zzKl().zzMa().zzj("App does not exist in onConfigFetched. appId", zzatx.zzfE(str));
            } else if (z || i == 404) {
                List list = map != null ? (List) map.get("Last-Modified") : null;
                String str2 = (list == null || list.size() <= 0) ? null : (String) list.get(0);
                if (i == 404 || i == 304) {
                    if (zzKi().zzfL(str) == null && !zzKi().zzb(str, null, null)) {
                        return;
                    }
                } else if (!zzKi().zzb(str, bArr, str2)) {
                    return;
                }
                zzatcVarZzfu.zzae(zznR().currentTimeMillis());
                zzKg().zza(zzatcVarZzfu);
                if (i == 404) {
                    zzKl().zzMb().zzj("Config not found. Using empty config. appId", str);
                } else {
                    zzKl().zzMe().zze("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                }
                if (zzMy().zzqa() && zzMH()) {
                    zzMG();
                } else {
                    zzMI();
                }
            } else {
                zzatcVarZzfu.zzaf(zznR().currentTimeMillis());
                zzKg().zza(zzatcVarZzfu);
                zzKl().zzMe().zze("Fetching config failed. code, error", Integer.valueOf(i), th);
                zzKi().zzfN(str);
                zzKm().zzbta.set(zznR().currentTimeMillis());
                if (i == 503 || i == 429) {
                    zzKm().zzbtb.set(zznR().currentTimeMillis());
                }
                zzMI();
            }
            zzKg().setTransactionSuccessful();
        } finally {
            zzKg().endTransaction();
        }
    }

    @WorkerThread
    void zzc(zzatd zzatdVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("_et", 1L);
        zzb(new zzatq("_e", new zzato(bundle), "auto", j), zzatdVar);
    }

    @WorkerThread
    void zzc(zzatg zzatgVar, zzatd zzatdVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatgVar.packageName);
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar.zzbqW);
        com.google.android.gms.common.internal.zzac.zzdr(zzatgVar.zzbqW.name);
        zzmR();
        zzob();
        if (TextUtils.isEmpty(zzatdVar.zzbqL)) {
            return;
        }
        if (!zzatdVar.zzbqQ) {
            zzf(zzatdVar);
            return;
        }
        zzKg().beginTransaction();
        try {
            zzf(zzatdVar);
            zzatg zzatgVarZzT = zzKg().zzT(zzatgVar.packageName, zzatgVar.zzbqW.name);
            if (zzatgVarZzT != null) {
                zzKl().zzMd().zze("Removing conditional user property", zzatgVar.packageName, zzatgVar.zzbqW.name);
                zzKg().zzU(zzatgVar.packageName, zzatgVar.zzbqW.name);
                if (zzatgVarZzT.zzbqY) {
                    zzKg().zzR(zzatgVar.packageName, zzatgVar.zzbqW.name);
                }
                if (zzatgVar.zzbre != null) {
                    zzc(zzKh().zza(zzatgVar.zzbre.name, zzatgVar.zzbre.zzbrG != null ? zzatgVar.zzbre.zzbrG.zzLW() : null, zzatgVarZzT.zzbqV, zzatgVar.zzbre.zzbrH, true, false), zzatdVar);
                }
            } else {
                zzKl().zzMa().zze("Conditional user property doesn't exist", zzatx.zzfE(zzatgVar.packageName), zzatgVar.zzbqW.name);
            }
            zzKg().setTransactionSuccessful();
        } finally {
            zzKg().endTransaction();
        }
    }

    @WorkerThread
    void zzc(zzatq zzatqVar, zzatd zzatdVar) {
        long jRound;
        zzaus zzausVar;
        zzatn zzatnVarZzap;
        zzatc zzatcVarZzfu;
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatdVar.packageName);
        long jNanoTime = System.nanoTime();
        zzmR();
        zzob();
        String str = zzatdVar.packageName;
        if (zzKh().zzd(zzatqVar, zzatdVar)) {
            if (!zzatdVar.zzbqQ) {
                zzf(zzatdVar);
                return;
            }
            if (zzKi().zzaa(str, zzatqVar.name)) {
                zzKl().zzMa().zze("Dropping blacklisted event. appId", zzatx.zzfE(str), zzatqVar.name);
                boolean z = zzKh().zzgg(str) || zzKh().zzgh(str);
                if (!z && !"_err".equals(zzatqVar.name)) {
                    zzKh().zza(11, "_ev", zzatqVar.name, 0);
                }
                if (!z || (zzatcVarZzfu = zzKg().zzfu(str)) == null) {
                    return;
                }
                if (Math.abs(zznR().currentTimeMillis() - Math.max(zzatcVarZzfu.zzKA(), zzatcVarZzfu.zzKz())) > zzKn().zzLl()) {
                    zzKl().zzMd().log("Fetching config for blacklisted app");
                    zzb(zzatcVarZzfu);
                    return;
                }
                return;
            }
            if (zzKl().zzak(2)) {
                zzKl().zzMe().zzj("Logging event", zzatqVar);
            }
            zzKg().beginTransaction();
            try {
                Bundle bundleZzLW = zzatqVar.zzbrG.zzLW();
                zzf(zzatdVar);
                if ("_iap".equals(zzatqVar.name) || "ecommerce_purchase".equals(zzatqVar.name)) {
                    String string = bundleZzLW.getString("currency");
                    if ("ecommerce_purchase".equals(zzatqVar.name)) {
                        double d = bundleZzLW.getDouble("value") * 1000000.0d;
                        if (d == 0.0d) {
                            d = bundleZzLW.getLong("value") * 1000000.0d;
                        }
                        if (d > 9.223372036854776E18d || d < -9.223372036854776E18d) {
                            zzKl().zzMa().zze("Data lost. Currency value is too big. appId", zzatx.zzfE(str), Double.valueOf(d));
                            zzKg().setTransactionSuccessful();
                            zzKg().endTransaction();
                            return;
                        }
                        jRound = Math.round(d);
                    } else {
                        jRound = bundleZzLW.getLong("value");
                    }
                    if (!TextUtils.isEmpty(string)) {
                        String upperCase = string.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            String strValueOf = String.valueOf("_ltv_");
                            String strValueOf2 = String.valueOf(upperCase);
                            String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                            zzaus zzausVarZzS = zzKg().zzS(str, strConcat);
                            if (zzausVarZzS == null || !(zzausVarZzS.mValue instanceof Long)) {
                                zzKg().zzz(str, zzKn().zzfn(str) - 1);
                                zzausVar = new zzaus(str, zzatqVar.zzbqV, strConcat, zznR().currentTimeMillis(), Long.valueOf(jRound));
                            } else {
                                zzausVar = new zzaus(str, zzatqVar.zzbqV, strConcat, zznR().currentTimeMillis(), Long.valueOf(jRound + ((Long) zzausVarZzS.mValue).longValue()));
                            }
                            if (!zzKg().zza(zzausVar)) {
                                zzKl().zzLY().zzd("Too many unique user properties are set. Ignoring user property. appId", zzatx.zzfE(str), zzausVar.mName, zzausVar.mValue);
                                zzKh().zza(9, (String) null, (String) null, 0);
                            }
                        }
                    }
                }
                boolean zZzfT = zzaut.zzfT(zzatqVar.name);
                boolean zEquals = "_err".equals(zzatqVar.name);
                zzatj.zza zzaVarZza = zzKg().zza(zzME(), str, true, zZzfT, false, zEquals, false);
                long jZzKU = zzaVarZza.zzbro - zzKn().zzKU();
                if (jZzKU > 0) {
                    if (jZzKU % 1000 == 1) {
                        zzKl().zzLY().zze("Data loss. Too many events logged. appId, count", zzatx.zzfE(str), Long.valueOf(zzaVarZza.zzbro));
                    }
                    zzKh().zza(16, "_ev", zzatqVar.name, 0);
                    zzKg().setTransactionSuccessful();
                    zzKg().endTransaction();
                    return;
                }
                if (zZzfT) {
                    long jZzKV = zzaVarZza.zzbrn - zzKn().zzKV();
                    if (jZzKV > 0) {
                        if (jZzKV % 1000 == 1) {
                            zzKl().zzLY().zze("Data loss. Too many public events logged. appId, count", zzatx.zzfE(str), Long.valueOf(zzaVarZza.zzbrn));
                        }
                        zzKh().zza(16, "_ev", zzatqVar.name, 0);
                        zzKg().setTransactionSuccessful();
                        zzKg().endTransaction();
                        return;
                    }
                }
                if (zEquals) {
                    long jZzfj = zzaVarZza.zzbrq - ((long) zzKn().zzfj(zzatdVar.packageName));
                    if (jZzfj > 0) {
                        if (jZzfj == 1) {
                            zzKl().zzLY().zze("Too many error events logged. appId, count", zzatx.zzfE(str), Long.valueOf(zzaVarZza.zzbrq));
                        }
                        zzKg().setTransactionSuccessful();
                        zzKg().endTransaction();
                        return;
                    }
                }
                zzKh().zza(bundleZzLW, "_o", zzatqVar.zzbqV);
                if (zzKh().zzge(str)) {
                    zzKh().zza(bundleZzLW, "_dbg", (Object) 1L);
                    zzKh().zza(bundleZzLW, "_r", (Object) 1L);
                }
                long jZzfv = zzKg().zzfv(str);
                if (jZzfv > 0) {
                    zzKl().zzMa().zze("Data lost. Too many events stored on disk, deleted. appId", zzatx.zzfE(str), Long.valueOf(jZzfv));
                }
                zzatm zzatmVar = new zzatm(this, zzatqVar.zzbqV, str, zzatqVar.name, zzatqVar.zzbrH, 0L, bundleZzLW);
                zzatn zzatnVarZzQ = zzKg().zzQ(str, zzatmVar.mName);
                if (zzatnVarZzQ == null) {
                    long jZzfC = zzKg().zzfC(str);
                    zzKn().zzKT();
                    if (jZzfC >= 500) {
                        zzKl().zzLY().zzd("Too many event names used, ignoring event. appId, name, supported count", zzatx.zzfE(str), zzatmVar.mName, Integer.valueOf(zzKn().zzKT()));
                        zzKh().zza(8, (String) null, (String) null, 0);
                        zzKg().endTransaction();
                        return;
                    }
                    zzatnVarZzap = new zzatn(str, zzatmVar.mName, 0L, 0L, zzatmVar.zzaxb);
                } else {
                    zzatmVar = zzatmVar.zza(this, zzatnVarZzQ.zzbrC);
                    zzatnVarZzap = zzatnVarZzQ.zzap(zzatmVar.zzaxb);
                }
                zzKg().zza(zzatnVarZzap);
                zza(zzatmVar, zzatdVar);
                zzKg().setTransactionSuccessful();
                if (zzKl().zzak(2)) {
                    zzKl().zzMe().zzj("Event recorded", zzatmVar);
                }
                zzKg().endTransaction();
                zzMI();
                zzKl().zzMe().zzj("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
            } catch (Throwable th) {
                zzKg().endTransaction();
                throw th;
            }
        }
    }

    @WorkerThread
    void zzc(zzauq zzauqVar, zzatd zzatdVar) {
        zzmR();
        zzob();
        if (TextUtils.isEmpty(zzatdVar.zzbqL)) {
            return;
        }
        if (!zzatdVar.zzbqQ) {
            zzf(zzatdVar);
            return;
        }
        zzKl().zzMd().zzj("Removing user property", zzauqVar.name);
        zzKg().beginTransaction();
        try {
            zzf(zzatdVar);
            zzKg().zzR(zzatdVar.packageName, zzauqVar.name);
            zzKg().setTransactionSuccessful();
            zzKl().zzMd().zzj("User property removed", zzauqVar.name);
        } finally {
            zzKg().endTransaction();
        }
    }

    void zzd(zzatd zzatdVar) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzdr(zzatdVar.packageName);
        zzf(zzatdVar);
    }

    @WorkerThread
    void zzd(zzatd zzatdVar, long j) {
        zzb(new zzatq("_cd", new zzato(new Bundle()), "auto", j), zzatdVar);
    }

    @WorkerThread
    void zzd(zzatg zzatgVar) {
        zzatd zzatdVarZzfO = zzfO(zzatgVar.packageName);
        if (zzatdVarZzfO != null) {
            zzb(zzatgVar, zzatdVarZzfO);
        }
    }

    @WorkerThread
    public void zze(zzatd zzatdVar) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzatdVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatdVar.packageName);
        if (TextUtils.isEmpty(zzatdVar.zzbqL)) {
            return;
        }
        if (!zzatdVar.zzbqQ) {
            zzf(zzatdVar);
            return;
        }
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        zzKg().beginTransaction();
        try {
            zza(zzatdVar, jCurrentTimeMillis);
            zzf(zzatdVar);
            if (zzKg().zzQ(zzatdVar.packageName, "_f") == null) {
                zzb(new zzauq("_fot", jCurrentTimeMillis, Long.valueOf((1 + (jCurrentTimeMillis / 3600000)) * 3600000), "auto"), zzatdVar);
                zzb(zzatdVar, jCurrentTimeMillis);
                zzc(zzatdVar, jCurrentTimeMillis);
            } else if (zzatdVar.zzbqR) {
                zzd(zzatdVar, jCurrentTimeMillis);
            }
            zzKg().setTransactionSuccessful();
        } finally {
            zzKg().endTransaction();
        }
    }

    @WorkerThread
    void zze(zzatg zzatgVar) {
        zzatd zzatdVarZzfO = zzfO(zzatgVar.packageName);
        if (zzatdVarZzfO != null) {
            zzc(zzatgVar, zzatdVarZzfO);
        }
    }

    @WorkerThread
    zzatd zzfO(String str) {
        zzatc zzatcVarZzfu = zzKg().zzfu(str);
        if (zzatcVarZzfu == null || TextUtils.isEmpty(zzatcVarZzfu.zzmZ())) {
            zzKl().zzMd().zzj("No app data available; dropping", str);
            return null;
        }
        try {
            String str2 = zzadg.zzbi(getContext()).getPackageInfo(str, 0).versionName;
            if (zzatcVarZzfu.zzmZ() != null && !zzatcVarZzfu.zzmZ().equals(str2)) {
                zzKl().zzMa().zzj("App version does not match; dropping. appId", zzatx.zzfE(str));
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return new zzatd(str, zzatcVarZzfu.getGmpAppId(), zzatcVarZzfu.zzmZ(), zzatcVarZzfu.zzKt(), zzatcVarZzfu.zzKu(), zzatcVarZzfu.zzKv(), zzatcVarZzfu.zzKw(), (String) null, zzatcVarZzfu.zzKx(), false, zzatcVarZzfu.zzKq(), zzatcVarZzfu.zzuW());
    }

    public String zzfP(String str) {
        try {
            return (String) zzKk().zzd(new 2(str)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzKl().zzLY().zze("Failed to get app instance id. appId", zzatx.zzfE(str), e);
            return null;
        }
    }

    @WorkerThread
    public void zzmR() {
        zzKk().zzmR();
    }

    public com.google.android.gms.common.util.zze zznR() {
        return this.zzuP;
    }

    void zzob() {
        if (!this.zzadP) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
    }

    @WorkerThread
    boolean zzy(int i, int i2) {
        zzmR();
        if (i > i2) {
            zzKl().zzLY().zze("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
            return false;
        }
        if (i < i2) {
            if (!zza(i2, zzMB())) {
                zzKl().zzLY().zze("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
                return false;
            }
            zzKl().zzMe().zze("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(i2));
        }
        return true;
    }
}
