package com.google.android.gms.internal;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.analytics.CampaignTrackingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class zzsi extends zzsa {
    private boolean mStarted;
    private final zzsg zzaeA;
    private final zztf zzaeB;
    private final zzte zzaeC;
    private final zzsf zzaeD;
    private long zzaeE;
    private final zzsr zzaeF;
    private final zzsr zzaeG;
    private final zztj zzaeH;
    private long zzaeI;
    private boolean zzaeJ;

    class 1 extends zzsr {
        1(zzsc zzscVar) {
            super(zzscVar);
        }

        @Override
        public void run() {
            zzsi.zza(zzsi.this);
        }
    }

    class 2 extends zzsr {
        2(zzsc zzscVar) {
            super(zzscVar);
        }

        @Override
        public void run() {
            zzsi.zzb(zzsi.this);
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            zzsi.this.zzoA();
        }
    }

    class 4 implements zzsu {
        4() {
        }

        @Override
        public void zzf(Throwable th) {
            zzsi.this.zzoH();
        }
    }

    protected zzsi(zzsc zzscVar, zzsd zzsdVar) {
        super(zzscVar);
        com.google.android.gms.common.internal.zzac.zzw(zzsdVar);
        this.zzaeE = Long.MIN_VALUE;
        this.zzaeC = zzsdVar.zzk(zzscVar);
        this.zzaeA = zzsdVar.zzm(zzscVar);
        this.zzaeB = zzsdVar.zzn(zzscVar);
        this.zzaeD = zzsdVar.zzo(zzscVar);
        this.zzaeH = new zztj(zznR());
        this.zzaeF = new 1(zzscVar);
        this.zzaeG = new 2(zzscVar);
    }

    private void zza(zzse zzseVar, zzrl zzrlVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzseVar);
        com.google.android.gms.common.internal.zzac.zzw(zzrlVar);
        com.google.android.gms.analytics.zza zzaVar = new com.google.android.gms.analytics.zza(zznQ());
        zzaVar.zzbo(zzseVar.zzok());
        zzaVar.enableAdvertisingIdCollection(zzseVar.zzol());
        com.google.android.gms.analytics.zze zzeVarZzmo = zzaVar.zzmo();
        zzrt zzrtVar = (zzrt) zzeVarZzmo.zzb(zzrt.class);
        zzrtVar.zzbE("data");
        zzrtVar.zzT(true);
        zzeVarZzmo.zza(zzrlVar);
        zzro zzroVar = (zzro) zzeVarZzmo.zzb(zzro.class);
        zzrk zzrkVar = (zzrk) zzeVarZzmo.zzb(zzrk.class);
        for (Map.Entry entry : zzseVar.zzfE().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ("an".equals(str)) {
                zzrkVar.setAppName(str2);
            } else if ("av".equals(str)) {
                zzrkVar.setAppVersion(str2);
            } else if ("aid".equals(str)) {
                zzrkVar.setAppId(str2);
            } else if ("aiid".equals(str)) {
                zzrkVar.setAppInstallerId(str2);
            } else if ("uid".equals(str)) {
                zzrtVar.setUserId(str2);
            } else {
                zzroVar.set(str, str2);
            }
        }
        zzb("Sending installation campaign to", zzseVar.zzok(), zzrlVar);
        zzeVarZzmo.zzq(zznW().zzqe());
        zzeVarZzmo.zzmG();
    }

    static void zza(zzsi zzsiVar) {
        zzsiVar.zzoB();
    }

    static void zzb(zzsi zzsiVar) {
        zzsiVar.zzoC();
    }

    private boolean zzbW(String str) {
        return zzadg.zzbi(getContext()).checkCallingOrSelfPermission(str) == 0;
    }

    private void zzoB() {
        zzb(new 4());
    }

    private void zzoC() {
        try {
            this.zzaeA.zzot();
            zzoH();
        } catch (SQLiteException e) {
            zzd("Failed to delete stale hits", e);
        }
        this.zzaeG.zzy(86400000L);
    }

    private boolean zzoI() {
        return !this.zzaeJ && zzoO() > 0;
    }

    private void zzoJ() {
        zzst zzstVarZznV = zznV();
        if (zzstVarZznV.zzpD() && !zzstVarZznV.zzcy()) {
            long jZzou = zzou();
            if (jZzou == 0 || Math.abs(zznR().currentTimeMillis() - jZzou) > zznT().zzpf()) {
                return;
            }
            zza("Dispatch alarm scheduled (ms)", Long.valueOf(zznT().zzpe()));
            zzstVarZznV.schedule();
        }
    }

    private void zzoK() {
        long jMin;
        zzoJ();
        long jZzoO = zzoO();
        long jZzqg = zznW().zzqg();
        if (jZzqg != 0) {
            jMin = jZzoO - Math.abs(zznR().currentTimeMillis() - jZzqg);
            if (jMin <= 0) {
                jMin = Math.min(zznT().zzpc(), jZzoO);
            }
        } else {
            jMin = Math.min(zznT().zzpc(), jZzoO);
        }
        zza("Dispatch scheduled (ms)", Long.valueOf(jMin));
        if (!this.zzaeF.zzcy()) {
            this.zzaeF.zzy(jMin);
        } else {
            this.zzaeF.zzz(Math.max(1L, jMin + this.zzaeF.zzpA()));
        }
    }

    private void zzoL() {
        zzoM();
        zzoN();
    }

    private void zzoM() {
        if (this.zzaeF.zzcy()) {
            zzbP("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzaeF.cancel();
    }

    private void zzoN() {
        zzst zzstVarZznV = zznV();
        if (zzstVarZznV.zzcy()) {
            zzstVarZznV.cancel();
        }
    }

    private void zzoz() {
        zzmR();
        Context context = zznQ().getContext();
        if (!zzth.zzak(context)) {
            zzbS("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzti.zzal(context)) {
            zzbT("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzak(context)) {
            zzbS("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        } else {
            if (CampaignTrackingService.zzal(context)) {
                return;
            }
            zzbS("CampaignTrackingService is not registered or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
    }

    protected void onServiceConnected() {
        zzmR();
        zzoE();
    }

    void start() {
        zzob();
        com.google.android.gms.common.internal.zzac.zza(!this.mStarted, "Analytics backend already started");
        this.mStarted = true;
        zznU().zzg(new 3());
    }

    public void zzW(boolean z) {
        zzoH();
    }

    public long zza(zzse zzseVar, boolean z) {
        com.google.android.gms.common.internal.zzac.zzw(zzseVar);
        zzob();
        zzmR();
        try {
            this.zzaeA.beginTransaction();
            this.zzaeA.zza(zzseVar.zzoj(), zzseVar.zzmy());
            long jZza = this.zzaeA.zza(zzseVar.zzoj(), zzseVar.zzmy(), zzseVar.zzok());
            if (z) {
                zzseVar.zzs(1 + jZza);
            } else {
                zzseVar.zzs(jZza);
            }
            this.zzaeA.zzb(zzseVar);
            this.zzaeA.setTransactionSuccessful();
            try {
                return jZza;
            } catch (SQLiteException e) {
                return jZza;
            }
        } catch (SQLiteException e2) {
            zze("Failed to update Analytics property", e2);
            return -1L;
        } finally {
            try {
                this.zzaeA.endTransaction();
            } catch (SQLiteException e3) {
                zze("Failed to end transaction", e3);
            }
        }
    }

    public void zza(zzsu zzsuVar, long j) {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        long jZzqg = zznW().zzqg();
        zzb("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(jZzqg != 0 ? Math.abs(zznR().currentTimeMillis() - jZzqg) : -1L));
        zzoD();
        try {
            zzoF();
            zznW().zzqh();
            zzoH();
            if (zzsuVar != null) {
                zzsuVar.zzf(null);
            }
            if (this.zzaeI != j) {
                this.zzaeC.zzpZ();
            }
        } catch (Throwable th) {
            zze("Local dispatch failed", th);
            zznW().zzqh();
            zzoH();
            if (zzsuVar != null) {
                zzsuVar.zzf(th);
            }
        }
    }

    public void zza(zzsz zzszVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        if (this.zzaeJ) {
            zzbQ("Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions");
        } else {
            zza("Delivering hit", zzszVar);
        }
        zzsz zzszVarZzf = zzf(zzszVar);
        zzoD();
        if (this.zzaeD.zzb(zzszVarZzf)) {
            zzbQ("Hit sent to the device AnalyticsService for delivery");
            return;
        }
        try {
            this.zzaeA.zzc(zzszVarZzf);
            zzoH();
        } catch (SQLiteException e) {
            zze("Delivery failed to save hit to a database", e);
            zznS().zza(zzszVarZzf, "deliver: failed to insert hit to database");
        }
    }

    public void zzb(zzsu zzsuVar) {
        zza(zzsuVar, this.zzaeI);
    }

    public void zzbX(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzrl zzrlVarZza = zztm.zza(zznS(), str);
        if (zzrlVarZza == null) {
            zzd("Parsing failed. Ignoring invalid campaign data", str);
            return;
        }
        String strZzqi = zznW().zzqi();
        if (str.equals(strZzqi)) {
            zzbS("Ignoring duplicate install campaign");
            return;
        }
        if (!TextUtils.isEmpty(strZzqi)) {
            zzd("Ignoring multiple install campaigns. original, new", strZzqi, str);
            return;
        }
        zznW().zzcb(str);
        if (zznW().zzqf().zzA(zznT().zzpy())) {
            zzd("Campaign received too late, ignoring", zzrlVarZza);
            return;
        }
        zzb("Received installation campaign", zzrlVarZza);
        Iterator it = this.zzaeA.zzw(0L).iterator();
        while (it.hasNext()) {
            zza((zzse) it.next(), zzrlVarZza);
        }
    }

    protected void zzc(zzse zzseVar) {
        zzmR();
        zzb("Sending first hit to property", zzseVar.zzok());
        if (zznW().zzqf().zzA(zznT().zzpy())) {
            return;
        }
        String strZzqi = zznW().zzqi();
        if (TextUtils.isEmpty(strZzqi)) {
            return;
        }
        zzrl zzrlVarZza = zztm.zza(zznS(), strZzqi);
        zzb("Found relevant installation campaign", zzrlVarZza);
        zza(zzseVar, zzrlVarZza);
    }

    zzsz zzf(zzsz zzszVar) {
        Pair pairZzqm;
        if (!TextUtils.isEmpty(zzszVar.zzpU()) || (pairZzqm = zznW().zzqj().zzqm()) == null) {
            return zzszVar;
        }
        Long l = (Long) pairZzqm.second;
        String str = (String) pairZzqm.first;
        String strValueOf = String.valueOf(l);
        String string = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length()).append(strValueOf).append(":").append(str).toString();
        HashMap map = new HashMap(zzszVar.zzfE());
        map.put("_m", string);
        return zzsz.zza(this, zzszVar, map);
    }

    @Override
    protected void zzmS() {
        this.zzaeA.initialize();
        this.zzaeB.initialize();
        this.zzaeD.initialize();
    }

    public void zznK() {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        zzbP("Delete all hits from local store");
        try {
            this.zzaeA.zzor();
            this.zzaeA.zzos();
            zzoH();
        } catch (SQLiteException e) {
            zzd("Failed to delete hits from store", e);
        }
        zzoD();
        if (this.zzaeD.zzon()) {
            zzbP("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    public void zznN() {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        zzbP("Service disconnected");
    }

    void zznP() {
        zzmR();
        this.zzaeI = zznR().currentTimeMillis();
    }

    protected void zzoA() {
        zzob();
        zzoz();
        zznW().zzqe();
        if (!zzbW("android.permission.ACCESS_NETWORK_STATE")) {
            zzbT("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzoP();
        }
        if (!zzbW("android.permission.INTERNET")) {
            zzbT("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzoP();
        }
        if (zzti.zzal(getContext())) {
            zzbP("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzbS("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzaeJ && !this.zzaeA.isEmpty()) {
            zzoD();
        }
        zzoH();
    }

    protected void zzoD() {
        if (this.zzaeJ || !zznT().zzoX() || this.zzaeD.isConnected()) {
            return;
        }
        if (this.zzaeH.zzA(zznT().zzps())) {
            this.zzaeH.start();
            zzbP("Connecting to service");
            if (this.zzaeD.connect()) {
                zzbP("Connected to service");
                this.zzaeH.clear();
                onServiceConnected();
            }
        }
    }

    public void zzoE() {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        if (!zznT().zzoX()) {
            zzbS("Service client disabled. Can't dispatch local hits to device AnalyticsService");
        }
        if (!this.zzaeD.isConnected()) {
            zzbP("Service not connected");
            return;
        }
        if (this.zzaeA.isEmpty()) {
            return;
        }
        zzbP("Dispatching local hits to device AnalyticsService");
        while (true) {
            try {
                List listZzu = this.zzaeA.zzu(zznT().zzpg());
                if (listZzu.isEmpty()) {
                    zzoH();
                    return;
                }
                while (!listZzu.isEmpty()) {
                    zzsz zzszVar = (zzsz) listZzu.get(0);
                    if (!this.zzaeD.zzb(zzszVar)) {
                        zzoH();
                        return;
                    }
                    listZzu.remove(zzszVar);
                    try {
                        this.zzaeA.zzv(zzszVar.zzpP());
                    } catch (SQLiteException e) {
                        zze("Failed to remove hit that was send for delivery", e);
                        zzoL();
                        return;
                    }
                }
            } catch (SQLiteException e2) {
                zze("Failed to read hits from store", e2);
                zzoL();
                return;
            }
        }
    }

    protected boolean zzoF() {
        long j;
        Iterator it;
        long jMax;
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        zzbP("Dispatching a batch of local hits");
        boolean z = !this.zzaeD.isConnected();
        boolean z2 = this.zzaeB.zzqa() ? false : true;
        if (z && z2) {
            zzbP("No network or service available. Will retry later");
        } else {
            long jMax2 = Math.max(zznT().zzpg(), zznT().zzph());
            ArrayList arrayList = new ArrayList();
            long jMax3 = 0;
            loop0: while (true) {
                try {
                    this.zzaeA.beginTransaction();
                    arrayList.clear();
                    try {
                        List listZzu = this.zzaeA.zzu(jMax2);
                        if (listZzu.isEmpty()) {
                            zzbP("Store is empty, nothing to dispatch");
                            zzoL();
                            try {
                                this.zzaeA.setTransactionSuccessful();
                                this.zzaeA.endTransaction();
                                break;
                            } catch (SQLiteException e) {
                                zze("Failed to commit local dispatch transaction", e);
                                zzoL();
                                break;
                            }
                        }
                        zza("Hits loaded from store. count", Integer.valueOf(listZzu.size()));
                        Iterator it2 = listZzu.iterator();
                        while (it2.hasNext()) {
                            if (((zzsz) it2.next()).zzpP() == jMax3) {
                                zzd("Database contains successfully uploaded hit", Long.valueOf(jMax3), Integer.valueOf(listZzu.size()));
                                zzoL();
                                try {
                                    this.zzaeA.setTransactionSuccessful();
                                    this.zzaeA.endTransaction();
                                    break loop0;
                                } catch (SQLiteException e2) {
                                    zze("Failed to commit local dispatch transaction", e2);
                                    zzoL();
                                    break loop0;
                                }
                            }
                        }
                        if (this.zzaeD.isConnected()) {
                            zzbP("Service connected, sending hits to the service");
                            while (true) {
                                if (listZzu.isEmpty()) {
                                    j = jMax3;
                                    break;
                                }
                                zzsz zzszVar = (zzsz) listZzu.get(0);
                                if (!this.zzaeD.zzb(zzszVar)) {
                                    j = jMax3;
                                    break;
                                }
                                jMax3 = Math.max(jMax3, zzszVar.zzpP());
                                listZzu.remove(zzszVar);
                                zzb("Hit sent do device AnalyticsService for delivery", zzszVar);
                                try {
                                    this.zzaeA.zzv(zzszVar.zzpP());
                                    arrayList.add(Long.valueOf(zzszVar.zzpP()));
                                } catch (SQLiteException e3) {
                                    zze("Failed to remove hit that was send for delivery", e3);
                                    zzoL();
                                    try {
                                        this.zzaeA.setTransactionSuccessful();
                                        this.zzaeA.endTransaction();
                                    } catch (SQLiteException e4) {
                                        zze("Failed to commit local dispatch transaction", e4);
                                        zzoL();
                                    }
                                }
                            }
                            if (this.zzaeB.zzqa()) {
                                List listZzt = this.zzaeB.zzt(listZzu);
                                it = listZzt.iterator();
                                jMax = j;
                                while (it.hasNext()) {
                                    jMax = Math.max(jMax, ((Long) it.next()).longValue());
                                }
                                try {
                                    this.zzaeA.zzr(listZzt);
                                    arrayList.addAll(listZzt);
                                    j = jMax;
                                    if (arrayList.isEmpty()) {
                                        try {
                                            this.zzaeA.setTransactionSuccessful();
                                            this.zzaeA.endTransaction();
                                            break;
                                        } catch (SQLiteException e5) {
                                            zze("Failed to commit local dispatch transaction", e5);
                                            zzoL();
                                        }
                                    } else {
                                        try {
                                            this.zzaeA.setTransactionSuccessful();
                                            this.zzaeA.endTransaction();
                                            jMax3 = j;
                                        } catch (SQLiteException e6) {
                                            zze("Failed to commit local dispatch transaction", e6);
                                            zzoL();
                                        }
                                    }
                                } catch (SQLiteException e7) {
                                    zze("Failed to remove successfully uploaded hits", e7);
                                    zzoL();
                                    try {
                                        this.zzaeA.setTransactionSuccessful();
                                        this.zzaeA.endTransaction();
                                    } catch (SQLiteException e8) {
                                        zze("Failed to commit local dispatch transaction", e8);
                                        zzoL();
                                    }
                                }
                            } else {
                                if (arrayList.isEmpty()) {
                                    this.zzaeA.setTransactionSuccessful();
                                    this.zzaeA.endTransaction();
                                    break;
                                }
                                this.zzaeA.setTransactionSuccessful();
                                this.zzaeA.endTransaction();
                                jMax3 = j;
                            }
                        } else {
                            j = jMax3;
                            if (this.zzaeB.zzqa()) {
                                List listZzt2 = this.zzaeB.zzt(listZzu);
                                it = listZzt2.iterator();
                                jMax = j;
                                while (it.hasNext()) {
                                    jMax = Math.max(jMax, ((Long) it.next()).longValue());
                                }
                                this.zzaeA.zzr(listZzt2);
                                arrayList.addAll(listZzt2);
                                j = jMax;
                                if (arrayList.isEmpty()) {
                                    this.zzaeA.setTransactionSuccessful();
                                    this.zzaeA.endTransaction();
                                    break;
                                }
                                this.zzaeA.setTransactionSuccessful();
                                this.zzaeA.endTransaction();
                                jMax3 = j;
                            } else {
                                if (arrayList.isEmpty()) {
                                    this.zzaeA.setTransactionSuccessful();
                                    this.zzaeA.endTransaction();
                                    break;
                                }
                                this.zzaeA.setTransactionSuccessful();
                                this.zzaeA.endTransaction();
                                jMax3 = j;
                            }
                        }
                    } catch (SQLiteException e9) {
                        zzd("Failed to read hits from persisted store", e9);
                        zzoL();
                        try {
                            this.zzaeA.setTransactionSuccessful();
                            this.zzaeA.endTransaction();
                        } catch (SQLiteException e10) {
                            zze("Failed to commit local dispatch transaction", e10);
                            zzoL();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        this.zzaeA.setTransactionSuccessful();
                        this.zzaeA.endTransaction();
                        throw th;
                    } catch (SQLiteException e11) {
                        zze("Failed to commit local dispatch transaction", e11);
                        zzoL();
                    }
                }
            }
        }
        return false;
    }

    public void zzoG() {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        zzbQ("Sync dispatching local hits");
        long j = this.zzaeI;
        zzoD();
        try {
            zzoF();
            zznW().zzqh();
            zzoH();
            if (this.zzaeI != j) {
                this.zzaeC.zzpZ();
            }
        } catch (Throwable th) {
            zze("Sync local dispatch failed", th);
            zzoH();
        }
    }

    public void zzoH() {
        boolean zIsConnected;
        zznQ().zzmR();
        zzob();
        if (!zzoI()) {
            this.zzaeC.unregister();
            zzoL();
            return;
        }
        if (this.zzaeA.isEmpty()) {
            this.zzaeC.unregister();
            zzoL();
            return;
        }
        if (((Boolean) zzsw.zzafS.get()).booleanValue()) {
            zIsConnected = true;
        } else {
            this.zzaeC.zzpX();
            zIsConnected = this.zzaeC.isConnected();
        }
        if (zIsConnected) {
            zzoK();
        } else {
            zzoL();
            zzoJ();
        }
    }

    public long zzoO() {
        if (this.zzaeE != Long.MIN_VALUE) {
            return this.zzaeE;
        }
        return zzmB().zzpK() ? ((long) zzmB().zzqB()) * 1000 : zznT().zzpd();
    }

    public void zzoP() {
        zzob();
        zzmR();
        this.zzaeJ = true;
        this.zzaeD.disconnect();
        zzoH();
    }

    public long zzou() {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        try {
            return this.zzaeA.zzou();
        } catch (SQLiteException e) {
            zze("Failed to get min/max hit times from local store", e);
            return 0L;
        }
    }

    public void zzx(long j) {
        com.google.android.gms.analytics.zzh.zzmR();
        zzob();
        if (j < 0) {
            j = 0;
        }
        this.zzaeE = j;
        zzoH();
    }
}
