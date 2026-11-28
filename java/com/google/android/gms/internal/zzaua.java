package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;

class zzaua extends zzauh {
    static final Pair zzbsX = new Pair("", 0L);
    private SharedPreferences zzagD;
    public final zzc zzbsY;
    public final zzb zzbsZ;
    public final zzb zzbta;
    public final zzb zzbtb;
    public final zzb zzbtc;
    public final zzb zzbtd;
    private String zzbte;
    private boolean zzbtf;
    private long zzbtg;
    private String zzbth;
    private long zzbti;
    private final Object zzbtj;
    private SecureRandom zzbtk;
    public final zzb zzbtl;
    public final zzb zzbtm;
    public final zza zzbtn;
    public final zzb zzbto;
    public final zzb zzbtp;
    public boolean zzbtq;

    public final class zza {
        private final String zzAX;
        private boolean zzayS;
        private final boolean zzbtr;
        private boolean zzbts;

        public zza(String str, boolean z) {
            com.google.android.gms.common.internal.zzac.zzdr(str);
            this.zzAX = str;
            this.zzbtr = z;
        }

        @WorkerThread
        private void zzMp() {
            if (this.zzbts) {
                return;
            }
            this.zzbts = true;
            this.zzayS = zzaua.zza(zzaua.this).getBoolean(this.zzAX, this.zzbtr);
        }

        @WorkerThread
        public boolean get() {
            zzMp();
            return this.zzayS;
        }

        @WorkerThread
        public void set(boolean z) {
            SharedPreferences.Editor editorEdit = zzaua.zza(zzaua.this).edit();
            editorEdit.putBoolean(this.zzAX, z);
            editorEdit.apply();
            this.zzayS = z;
        }
    }

    public final class zzb {
        private final String zzAX;
        private long zzadd;
        private boolean zzbts;
        private final long zzbtu;

        public zzb(String str, long j) {
            com.google.android.gms.common.internal.zzac.zzdr(str);
            this.zzAX = str;
            this.zzbtu = j;
        }

        @WorkerThread
        private void zzMp() {
            if (this.zzbts) {
                return;
            }
            this.zzbts = true;
            this.zzadd = zzaua.zza(zzaua.this).getLong(this.zzAX, this.zzbtu);
        }

        @WorkerThread
        public long get() {
            zzMp();
            return this.zzadd;
        }

        @WorkerThread
        public void set(long j) {
            SharedPreferences.Editor editorEdit = zzaua.zza(zzaua.this).edit();
            editorEdit.putLong(this.zzAX, j);
            editorEdit.apply();
            this.zzadd = j;
        }
    }

    public final class zzc {
        private final long zzagH;
        final String zzbtv;
        private final String zzbtw;
        private final String zzbtx;

        private zzc(String str, long j) {
            com.google.android.gms.common.internal.zzac.zzdr(str);
            com.google.android.gms.common.internal.zzac.zzax(j > 0);
            this.zzbtv = String.valueOf(str).concat(":start");
            this.zzbtw = String.valueOf(str).concat(":count");
            this.zzbtx = String.valueOf(str).concat(":value");
            this.zzagH = j;
        }

        zzc(zzaua zzauaVar, String str, long j, 1 r6) {
            this(str, j);
        }

        @WorkerThread
        private void zzqk() {
            zzaua.this.zzmR();
            long jCurrentTimeMillis = zzaua.this.zznR().currentTimeMillis();
            SharedPreferences.Editor editorEdit = zzaua.zza(zzaua.this).edit();
            editorEdit.remove(this.zzbtw);
            editorEdit.remove(this.zzbtx);
            editorEdit.putLong(this.zzbtv, jCurrentTimeMillis);
            editorEdit.apply();
        }

        @WorkerThread
        private long zzql() {
            zzaua.this.zzmR();
            long jZzqn = zzqn();
            if (jZzqn != 0) {
                return Math.abs(jZzqn - zzaua.this.zznR().currentTimeMillis());
            }
            zzqk();
            return 0L;
        }

        @WorkerThread
        private long zzqn() {
            return zzaua.zzc(zzaua.this).getLong(this.zzbtv, 0L);
        }

        @WorkerThread
        public void zzcc(String str) {
            zzk(str, 1L);
        }

        @WorkerThread
        public void zzk(String str, long j) {
            zzaua.this.zzmR();
            if (zzqn() == 0) {
                zzqk();
            }
            if (str == null) {
                str = "";
            }
            long j2 = zzaua.zza(zzaua.this).getLong(this.zzbtw, 0L);
            if (j2 <= 0) {
                SharedPreferences.Editor editorEdit = zzaua.zza(zzaua.this).edit();
                editorEdit.putString(this.zzbtx, str);
                editorEdit.putLong(this.zzbtw, j);
                editorEdit.apply();
                return;
            }
            boolean z = (zzaua.zzb(zzaua.this).nextLong() & Long.MAX_VALUE) < (Long.MAX_VALUE / (j2 + j)) * j;
            SharedPreferences.Editor editorEdit2 = zzaua.zza(zzaua.this).edit();
            if (z) {
                editorEdit2.putString(this.zzbtx, str);
            }
            editorEdit2.putLong(this.zzbtw, j2 + j);
            editorEdit2.apply();
        }

        @WorkerThread
        public Pair zzqm() {
            zzaua.this.zzmR();
            long jZzql = zzql();
            if (jZzql < this.zzagH) {
                return null;
            }
            if (jZzql > this.zzagH * 2) {
                zzqk();
                return null;
            }
            String string = zzaua.zzc(zzaua.this).getString(this.zzbtx, null);
            long j = zzaua.zzc(zzaua.this).getLong(this.zzbtw, 0L);
            zzqk();
            return (string == null || j <= 0) ? zzaua.zzbsX : new Pair(string, Long.valueOf(j));
        }
    }

    zzaua(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbsY = new zzc(this, "health_monitor", zzKn().zzpz(), null);
        this.zzbsZ = new zzb("last_upload", 0L);
        this.zzbta = new zzb("last_upload_attempt", 0L);
        this.zzbtb = new zzb("backoff", 0L);
        this.zzbtc = new zzb("last_delete_stale", 0L);
        this.zzbtl = new zzb("time_before_start", 10000L);
        this.zzbtm = new zzb("session_timeout", 1800000L);
        this.zzbtn = new zza("start_new_session", true);
        this.zzbto = new zzb("last_pause_time", 0L);
        this.zzbtp = new zzb("time_active", 0L);
        this.zzbtd = new zzb("midnight_offset", 0L);
        this.zzbtj = new Object();
    }

    @WorkerThread
    private SecureRandom zzMg() {
        zzmR();
        if (this.zzbtk == null) {
            this.zzbtk = new SecureRandom();
        }
        return this.zzbtk;
    }

    @WorkerThread
    private SharedPreferences zzMj() {
        zzmR();
        zzob();
        return this.zzagD;
    }

    static SharedPreferences zza(zzaua zzauaVar) {
        return zzauaVar.zzagD;
    }

    static SecureRandom zzb(zzaua zzauaVar) {
        return zzauaVar.zzMg();
    }

    static SharedPreferences zzc(zzaua zzauaVar) {
        return zzauaVar.zzMj();
    }

    @WorkerThread
    void setMeasurementEnabled(boolean z) {
        zzmR();
        zzKl().zzMe().zzj("Setting measurementEnabled", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = zzMj().edit();
        editorEdit.putBoolean("measurement_enabled", z);
        editorEdit.apply();
    }

    @WorkerThread
    String zzKq() {
        zzmR();
        try {
            return com.google.firebase.iid.zzc.zzabL().getId();
        } catch (IllegalStateException e) {
            zzKl().zzMa().log("Failed to retrieve Firebase Instance Id");
            return null;
        }
    }

    @WorkerThread
    String zzMh() {
        byte[] bArr = new byte[16];
        zzMg().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    @WorkerThread
    long zzMi() {
        zzob();
        zzmR();
        long j = this.zzbtd.get();
        if (j != 0) {
            return j;
        }
        long jNextInt = zzMg().nextInt(86400000) + 1;
        this.zzbtd.set(jNextInt);
        return jNextInt;
    }

    @WorkerThread
    String zzMk() {
        zzmR();
        return zzMj().getString("gmp_app_id", null);
    }

    String zzMl() {
        String str;
        synchronized (this.zzbtj) {
            str = Math.abs(zznR().elapsedRealtime() - this.zzbti) < 1000 ? this.zzbth : null;
        }
        return str;
    }

    @WorkerThread
    Boolean zzMm() {
        zzmR();
        if (zzMj().contains("use_service")) {
            return Boolean.valueOf(zzMj().getBoolean("use_service", false));
        }
        return null;
    }

    @WorkerThread
    void zzMn() {
        zzmR();
        zzKl().zzMe().log("Clearing collection preferences.");
        boolean zContains = zzMj().contains("measurement_enabled");
        boolean zZzaL = zContains ? zzaL(true) : true;
        SharedPreferences.Editor editorEdit = zzMj().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (zContains) {
            setMeasurementEnabled(zZzaL);
        }
    }

    @WorkerThread
    protected String zzMo() {
        zzmR();
        String string = zzMj().getString("previous_os_version", null);
        String strZzLS = zzKc().zzLS();
        if (!TextUtils.isEmpty(strZzLS) && !strZzLS.equals(string)) {
            SharedPreferences.Editor editorEdit = zzMj().edit();
            editorEdit.putString("previous_os_version", strZzLS);
            editorEdit.apply();
        }
        return string;
    }

    @WorkerThread
    void zzaK(boolean z) {
        zzmR();
        zzKl().zzMe().zzj("Setting useService", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = zzMj().edit();
        editorEdit.putBoolean("use_service", z);
        editorEdit.apply();
    }

    @WorkerThread
    boolean zzaL(boolean z) {
        zzmR();
        return zzMj().getBoolean("measurement_enabled", z);
    }

    @WorkerThread
    @NonNull
    Pair zzfG(String str) {
        zzmR();
        long jElapsedRealtime = zznR().elapsedRealtime();
        if (this.zzbte != null && jElapsedRealtime < this.zzbtg) {
            return new Pair(this.zzbte, Boolean.valueOf(this.zzbtf));
        }
        this.zzbtg = jElapsedRealtime + zzKn().zzfm(str);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(getContext());
            this.zzbte = advertisingIdInfo.getId();
            if (this.zzbte == null) {
                this.zzbte = "";
            }
            this.zzbtf = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Throwable th) {
            zzKl().zzMd().zzj("Unable to get advertising id", th);
            this.zzbte = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.zzbte, Boolean.valueOf(this.zzbtf));
    }

    @WorkerThread
    String zzfH(String str) {
        zzmR();
        String str2 = (String) zzfG(str).first;
        MessageDigest messageDigestZzch = zzaut.zzch("MD5");
        if (messageDigestZzch == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZzch.digest(str2.getBytes())));
    }

    @WorkerThread
    void zzfI(String str) {
        zzmR();
        SharedPreferences.Editor editorEdit = zzMj().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }

    void zzfJ(String str) {
        synchronized (this.zzbtj) {
            this.zzbth = str;
            this.zzbti = zznR().elapsedRealtime();
        }
    }

    @Override
    protected void zzmS() {
        this.zzagD = getContext().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzbtq = this.zzagD.getBoolean("has_been_opened", false);
        if (this.zzbtq) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.zzagD.edit();
        editorEdit.putBoolean("has_been_opened", true);
        editorEdit.apply();
    }
}
