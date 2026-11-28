package com.google.android.gms.analytics;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzrk;
import com.google.android.gms.internal.zzrx;
import com.google.android.gms.internal.zzry;
import com.google.android.gms.internal.zzsa;
import com.google.android.gms.internal.zzsb;
import com.google.android.gms.internal.zzsc;
import com.google.android.gms.internal.zzse;
import com.google.android.gms.internal.zzsh;
import com.google.android.gms.internal.zzss;
import com.google.android.gms.internal.zzsz;
import com.google.android.gms.internal.zztb;
import com.google.android.gms.internal.zztd;
import com.google.android.gms.internal.zztl;
import com.google.android.gms.internal.zztm;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class Tracker extends zzsa {
    private final Map zzFP;
    private boolean zzacs;
    private final Map zzact;
    private final zztb zzacu;
    private final zza zzacv;
    private ExceptionReporter zzacw;
    private zztl zzacx;

    class 1 implements Runnable {
        final String zzacA;
        final long zzacB;
        final boolean zzacC;
        final boolean zzacD;
        final String zzacE;
        final Map zzacy;
        final boolean zzacz;

        1(Map map, boolean z, String str, long j, boolean z2, boolean z3, String str2) {
            this.zzacy = map;
            this.zzacz = z;
            this.zzacA = str;
            this.zzacB = j;
            this.zzacC = z2;
            this.zzacD = z3;
            this.zzacE = str2;
        }

        @Override
        public void run() {
            if (Tracker.zza(Tracker.this).zzmV()) {
                this.zzacy.put("sc", "start");
            }
            zztm.zzd(this.zzacy, "cid", Tracker.this.zzmu().zzmy());
            String str = (String) this.zzacy.get("sf");
            if (str != null) {
                double dZza = zztm.zza(str, 100.0d);
                if (zztm.zza(dZza, (String) this.zzacy.get("cid"))) {
                    Tracker.this.zzb("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(dZza));
                    return;
                }
            }
            zzrx zzrxVarZzb = Tracker.zzb(Tracker.this);
            if (this.zzacz) {
                zztm.zzb(this.zzacy, "ate", zzrxVarZzb.zznw());
                zztm.zzc(this.zzacy, "adid", zzrxVarZzb.zznG());
            } else {
                this.zzacy.remove("ate");
                this.zzacy.remove("adid");
            }
            zzrk zzrkVarZzoy = Tracker.zzc(Tracker.this).zzoy();
            zztm.zzc(this.zzacy, "an", zzrkVarZzoy.zzmY());
            zztm.zzc(this.zzacy, "av", zzrkVarZzoy.zzmZ());
            zztm.zzc(this.zzacy, "aid", zzrkVarZzoy.zzke());
            zztm.zzc(this.zzacy, "aiid", zzrkVarZzoy.zzna());
            this.zzacy.put("v", "1");
            this.zzacy.put("_v", zzsb.zzadQ);
            zztm.zzc(this.zzacy, "ul", Tracker.zzd(Tracker.this).zzpB().getLanguage());
            zztm.zzc(this.zzacy, "sr", Tracker.zze(Tracker.this).zzpC());
            if (!(this.zzacA.equals("transaction") || this.zzacA.equals("item")) && !Tracker.zzf(Tracker.this).zzpV()) {
                Tracker.zzg(Tracker.this).zzg(this.zzacy, "Too many hits sent too quickly, rate limiting invoked");
                return;
            }
            long jZzcf = zztm.zzcf((String) this.zzacy.get("ht"));
            if (jZzcf == 0) {
                jZzcf = this.zzacB;
            }
            if (this.zzacC) {
                Tracker.zzh(Tracker.this).zzc("Dry run enabled. Would have sent hit", new zzsz(Tracker.this, this.zzacy, jZzcf, this.zzacD));
                return;
            }
            String str2 = (String) this.zzacy.get("cid");
            HashMap map = new HashMap();
            zztm.zza(map, "uid", this.zzacy);
            zztm.zza(map, "an", this.zzacy);
            zztm.zza(map, "aid", this.zzacy);
            zztm.zza(map, "av", this.zzacy);
            zztm.zza(map, "aiid", this.zzacy);
            this.zzacy.put("_s", String.valueOf(Tracker.zzi(Tracker.this).zza(new zzse(0L, str2, this.zzacE, TextUtils.isEmpty((CharSequence) this.zzacy.get("adid")) ? false : true, 0L, map))));
            Tracker.zzj(Tracker.this).zza(new zzsz(Tracker.this, this.zzacy, jZzcf, this.zzacD));
        }
    }

    private class zza extends zzsa implements GoogleAnalytics.zza {
        private boolean zzacG;
        private int zzacH;
        private long zzacI;
        private boolean zzacJ;
        private long zzacK;

        protected zza(zzsc zzscVar) {
            super(zzscVar);
            this.zzacI = -1L;
        }

        private void zzmW() {
            if (this.zzacI >= 0 || this.zzacG) {
                zzmu().zza(Tracker.zza(Tracker.this));
            } else {
                zzmu().zzb(Tracker.zza(Tracker.this));
            }
        }

        public void enableAutoActivityTracking(boolean z) {
            this.zzacG = z;
            zzmW();
        }

        public void setSessionTimeout(long j) {
            this.zzacI = j;
            zzmW();
        }

        @Override
        protected void zzmS() {
        }

        public synchronized boolean zzmV() {
            boolean z;
            z = this.zzacJ;
            this.zzacJ = false;
            return z;
        }

        boolean zzmX() {
            return zznR().elapsedRealtime() >= this.zzacK + Math.max(1000L, this.zzacI);
        }

        @Override
        public void zzo(Activity activity) {
            if (this.zzacH == 0 && zzmX()) {
                this.zzacJ = true;
            }
            this.zzacH++;
            if (this.zzacG) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Tracker.this.setCampaignParamsOnNextHit(intent.getData());
                }
                HashMap map = new HashMap();
                map.put("&t", "screenview");
                Tracker.this.set("&cd", Tracker.zzk(Tracker.this) != null ? Tracker.zzk(Tracker.this).zzr(activity) : activity.getClass().getCanonicalName());
                if (TextUtils.isEmpty((CharSequence) map.get("&dr"))) {
                    String strZzq = Tracker.zzq(activity);
                    if (!TextUtils.isEmpty(strZzq)) {
                        map.put("&dr", strZzq);
                    }
                }
                Tracker.this.send(map);
            }
        }

        @Override
        public void zzp(Activity activity) {
            this.zzacH--;
            this.zzacH = Math.max(0, this.zzacH);
            if (this.zzacH == 0) {
                this.zzacK = zznR().elapsedRealtime();
            }
        }
    }

    Tracker(zzsc zzscVar, String str, zztb zztbVar) {
        super(zzscVar);
        this.zzFP = new HashMap();
        this.zzact = new HashMap();
        if (str != null) {
            this.zzFP.put("&tid", str);
        }
        this.zzFP.put("useSecure", "1");
        this.zzFP.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        if (zztbVar == null) {
            this.zzacu = new zztb("tracking", zznR());
        } else {
            this.zzacu = zztbVar;
        }
        this.zzacv = new zza(zzscVar);
    }

    static zza zza(Tracker tracker) {
        return tracker.zzacv;
    }

    private static boolean zza(Map.Entry entry) {
        String str = (String) entry.getKey();
        entry.getValue();
        return str.startsWith("&") && str.length() >= 2;
    }

    static zzrx zzb(Tracker tracker) {
        return tracker.zznY();
    }

    private static String zzb(Map.Entry entry) {
        if (zza(entry)) {
            return ((String) entry.getKey()).substring(1);
        }
        return null;
    }

    private static void zzb(Map map, Map map2) {
        zzac.zzw(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String strZzb = zzb(entry);
            if (strZzb != null) {
                map2.put(strZzb, (String) entry.getValue());
            }
        }
    }

    static zzsh zzc(Tracker tracker) {
        return tracker.zznZ();
    }

    private static void zzc(Map map, Map map2) {
        zzac.zzw(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String strZzb = zzb(entry);
            if (strZzb != null && !map2.containsKey(strZzb)) {
                map2.put(strZzb, (String) entry.getValue());
            }
        }
    }

    static zzss zzd(Tracker tracker) {
        return tracker.zzoa();
    }

    static zzss zze(Tracker tracker) {
        return tracker.zzoa();
    }

    static zztb zzf(Tracker tracker) {
        return tracker.zzacu;
    }

    static zztd zzg(Tracker tracker) {
        return tracker.zznS();
    }

    static zztd zzh(Tracker tracker) {
        return tracker.zznS();
    }

    static zzry zzi(Tracker tracker) {
        return tracker.zzmA();
    }

    static zzry zzj(Tracker tracker) {
        return tracker.zzmA();
    }

    static zztl zzk(Tracker tracker) {
        return tracker.zzacx;
    }

    private boolean zzmT() {
        return this.zzacw != null;
    }

    static String zzq(Activity activity) {
        zzac.zzw(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return stringExtra;
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.zzacs = z;
    }

    public void enableAutoActivityTracking(boolean z) {
        this.zzacv.enableAutoActivityTracking(z);
    }

    public void enableExceptionReporting(boolean z) {
        synchronized (this) {
            if (zzmT() == z) {
                return;
            }
            if (z) {
                this.zzacw = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), getContext());
                Thread.setDefaultUncaughtExceptionHandler(this.zzacw);
                zzbP("Uncaught exceptions will be reported to Google Analytics");
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this.zzacw.zzmv());
                zzbP("Uncaught exceptions will not be reported to Google Analytics");
            }
        }
    }

    public String get(String str) {
        zzob();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.zzFP.containsKey(str)) {
            return (String) this.zzFP.get(str);
        }
        if (str.equals("&ul")) {
            return zztm.zza(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zznX().zzoQ();
        }
        if (str.equals("&sr")) {
            return zzoa().zzpC();
        }
        if (str.equals("&aid")) {
            return zznZ().zzoy().zzke();
        }
        if (str.equals("&an")) {
            return zznZ().zzoy().zzmY();
        }
        if (str.equals("&av")) {
            return zznZ().zzoy().zzmZ();
        }
        if (str.equals("&aiid")) {
            return zznZ().zzoy().zzna();
        }
        return null;
    }

    public void send(Map map) {
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        if (zzmu().getAppOptOut()) {
            zzbQ("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean zIsDryRunEnabled = zzmu().isDryRunEnabled();
        HashMap map2 = new HashMap();
        zzb(this.zzFP, map2);
        zzb(map, map2);
        boolean zZzg = zztm.zzg((String) this.zzFP.get("useSecure"), true);
        zzc(this.zzact, map2);
        this.zzact.clear();
        String str = (String) map2.get("t");
        if (TextUtils.isEmpty(str)) {
            zznS().zzg(map2, "Missing hit type parameter");
            return;
        }
        String str2 = (String) map2.get("tid");
        if (TextUtils.isEmpty(str2)) {
            zznS().zzg(map2, "Missing tracking id parameter");
            return;
        }
        boolean zZzmU = zzmU();
        synchronized (this) {
            if ("screenview".equalsIgnoreCase(str) || "pageview".equalsIgnoreCase(str) || "appview".equalsIgnoreCase(str) || TextUtils.isEmpty(str)) {
                int i = Integer.parseInt((String) this.zzFP.get("&a")) + 1;
                if (i >= Integer.MAX_VALUE) {
                    i = 1;
                }
                this.zzFP.put("&a", Integer.toString(i));
            }
        }
        zznU().zzg(new 1(map2, zZzmU, str, jCurrentTimeMillis, zIsDryRunEnabled, zZzg, str2));
    }

    public void set(String str, String str2) {
        zzac.zzb(str, "Key should be non-null");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zzFP.put(str, str2);
    }

    public void setAnonymizeIp(boolean z) {
        set("&aip", zztm.zzX(z));
    }

    public void setAppId(String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(String str) {
        set("&aiid", str);
    }

    public void setAppName(String str) {
        set("&an", str);
    }

    public void setAppVersion(String str) {
        set("&av", str);
    }

    public void setCampaignParamsOnNextHit(Uri uri) {
        if (uri == null || uri.isOpaque()) {
            return;
        }
        String queryParameter = uri.getQueryParameter("referrer");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        String strValueOf = String.valueOf(queryParameter);
        Uri uri2 = Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?"));
        String queryParameter2 = uri2.getQueryParameter("utm_id");
        if (queryParameter2 != null) {
            this.zzact.put("&ci", queryParameter2);
        }
        String queryParameter3 = uri2.getQueryParameter("anid");
        if (queryParameter3 != null) {
            this.zzact.put("&anid", queryParameter3);
        }
        String queryParameter4 = uri2.getQueryParameter("utm_campaign");
        if (queryParameter4 != null) {
            this.zzact.put("&cn", queryParameter4);
        }
        String queryParameter5 = uri2.getQueryParameter("utm_content");
        if (queryParameter5 != null) {
            this.zzact.put("&cc", queryParameter5);
        }
        String queryParameter6 = uri2.getQueryParameter("utm_medium");
        if (queryParameter6 != null) {
            this.zzact.put("&cm", queryParameter6);
        }
        String queryParameter7 = uri2.getQueryParameter("utm_source");
        if (queryParameter7 != null) {
            this.zzact.put("&cs", queryParameter7);
        }
        String queryParameter8 = uri2.getQueryParameter("utm_term");
        if (queryParameter8 != null) {
            this.zzact.put("&ck", queryParameter8);
        }
        String queryParameter9 = uri2.getQueryParameter("dclid");
        if (queryParameter9 != null) {
            this.zzact.put("&dclid", queryParameter9);
        }
        String queryParameter10 = uri2.getQueryParameter("gclid");
        if (queryParameter10 != null) {
            this.zzact.put("&gclid", queryParameter10);
        }
        String queryParameter11 = uri2.getQueryParameter("aclid");
        if (queryParameter11 != null) {
            this.zzact.put("&aclid", queryParameter11);
        }
    }

    public void setClientId(String str) {
        set("&cid", str);
    }

    public void setEncoding(String str) {
        set("&de", str);
    }

    public void setHostname(String str) {
        set("&dh", str);
    }

    public void setLanguage(String str) {
        set("&ul", str);
    }

    public void setLocation(String str) {
        set("&dl", str);
    }

    public void setPage(String str) {
        set("&dp", str);
    }

    public void setReferrer(String str) {
        set("&dr", str);
    }

    public void setSampleRate(double d) {
        set("&sf", Double.toString(d));
    }

    public void setScreenColors(String str) {
        set("&sd", str);
    }

    public void setScreenName(String str) {
        set("&cd", str);
    }

    public void setScreenResolution(int i, int i2) {
        if (i >= 0 || i2 >= 0) {
            set("&sr", new StringBuilder(23).append(i).append("x").append(i2).toString());
        } else {
            zzbS("Invalid width or height. The values should be non-negative.");
        }
    }

    public void setSessionTimeout(long j) {
        this.zzacv.setSessionTimeout(1000 * j);
    }

    public void setTitle(String str) {
        set("&dt", str);
    }

    public void setUseSecure(boolean z) {
        set("useSecure", zztm.zzX(z));
    }

    public void setViewportSize(String str) {
        set("&vp", str);
    }

    void zza(zztl zztlVar) {
        zzbP("Loading Tracker config values");
        this.zzacx = zztlVar;
        if (this.zzacx.zzqs()) {
            String trackingId = this.zzacx.getTrackingId();
            set("&tid", trackingId);
            zza("trackingId loaded", trackingId);
        }
        if (this.zzacx.zzqt()) {
            String string = Double.toString(this.zzacx.zzqu());
            set("&sf", string);
            zza("Sample frequency loaded", string);
        }
        if (this.zzacx.zzqv()) {
            int sessionTimeout = this.zzacx.getSessionTimeout();
            setSessionTimeout(sessionTimeout);
            zza("Session timeout loaded", Integer.valueOf(sessionTimeout));
        }
        if (this.zzacx.zzqw()) {
            boolean zZzqx = this.zzacx.zzqx();
            enableAutoActivityTracking(zZzqx);
            zza("Auto activity tracking loaded", Boolean.valueOf(zZzqx));
        }
        if (this.zzacx.zzqy()) {
            boolean zZzqz = this.zzacx.zzqz();
            if (zZzqz) {
                set("&aip", "1");
            }
            zza("Anonymize ip loaded", Boolean.valueOf(zZzqz));
        }
        enableExceptionReporting(this.zzacx.zzqA());
    }

    @Override
    protected void zzmS() {
        this.zzacv.initialize();
        String strZzmY = zzmB().zzmY();
        if (strZzmY != null) {
            set("&an", strZzmY);
        }
        String strZzmZ = zzmB().zzmZ();
        if (strZzmZ != null) {
            set("&av", strZzmZ);
        }
    }

    boolean zzmU() {
        return this.zzacs;
    }
}
