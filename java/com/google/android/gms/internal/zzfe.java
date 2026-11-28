package com.google.android.gms.internal;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.admob.AdMobExtras;
import com.google.android.gms.ads.search.SearchAdRequest;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@zzme
public final class zzfe {
    private final Bundle zzAa;
    private final Map zzAb;
    private final SearchAdRequest zzAc;
    private final Set zzAd;
    private final Set zzAe;
    private final Date zzcR;
    private final Set zzcT;
    private final Location zzcV;
    private final boolean zzsS;
    private final int zzzk;
    private final int zzzn;
    private final String zzzo;
    private final String zzzq;
    private final Bundle zzzs;
    private final String zzzu;
    private final boolean zzzw;

    public static final class zza {
        private Date zzcR;
        private Location zzcV;
        private String zzzo;
        private String zzzq;
        private String zzzu;
        private boolean zzzw;
        private final HashSet zzAf = new HashSet();
        private final Bundle zzAa = new Bundle();
        private final HashMap zzAg = new HashMap();
        private final HashSet zzAh = new HashSet();
        private final Bundle zzzs = new Bundle();
        private final HashSet zzAi = new HashSet();
        private int zzzk = -1;
        private boolean zzsS = false;
        private int zzzn = -1;

        static Date zza(zza zzaVar) {
            return zzaVar.zzcR;
        }

        static String zzb(zza zzaVar) {
            return zzaVar.zzzq;
        }

        static int zzc(zza zzaVar) {
            return zzaVar.zzzk;
        }

        static HashSet zzd(zza zzaVar) {
            return zzaVar.zzAf;
        }

        static Location zze(zza zzaVar) {
            return zzaVar.zzcV;
        }

        static boolean zzf(zza zzaVar) {
            return zzaVar.zzsS;
        }

        static Bundle zzg(zza zzaVar) {
            return zzaVar.zzAa;
        }

        static HashMap zzh(zza zzaVar) {
            return zzaVar.zzAg;
        }

        static String zzi(zza zzaVar) {
            return zzaVar.zzzo;
        }

        static String zzj(zza zzaVar) {
            return zzaVar.zzzu;
        }

        static int zzk(zza zzaVar) {
            return zzaVar.zzzn;
        }

        static HashSet zzl(zza zzaVar) {
            return zzaVar.zzAh;
        }

        static Bundle zzm(zza zzaVar) {
            return zzaVar.zzzs;
        }

        static HashSet zzn(zza zzaVar) {
            return zzaVar.zzAi;
        }

        static boolean zzo(zza zzaVar) {
            return zzaVar.zzzw;
        }

        public void setManualImpressionsEnabled(boolean z) {
            this.zzsS = z;
        }

        public void zzL(String str) {
            this.zzAf.add(str);
        }

        public void zzM(String str) {
            this.zzAh.add(str);
        }

        public void zzN(String str) {
            this.zzAh.remove(str);
        }

        public void zzO(String str) {
            this.zzzq = str;
        }

        public void zzP(String str) {
            this.zzzo = str;
        }

        public void zzQ(String str) {
            this.zzzu = str;
        }

        public void zzR(String str) {
            this.zzAi.add(str);
        }

        @Deprecated
        public void zza(NetworkExtras networkExtras) {
            if (networkExtras instanceof AdMobExtras) {
                zza(AdMobAdapter.class, ((AdMobExtras) networkExtras).getExtras());
            } else {
                this.zzAg.put(networkExtras.getClass(), networkExtras);
            }
        }

        public void zza(Class cls, Bundle bundle) {
            this.zzAa.putBundle(cls.getName(), bundle);
        }

        public void zza(Date date) {
            this.zzcR = date;
        }

        public void zzb(Location location) {
            this.zzcV = location;
        }

        public void zzb(Class cls, Bundle bundle) {
            if (this.zzAa.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") == null) {
                this.zzAa.putBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter", new Bundle());
            }
            this.zzAa.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter").putBundle(cls.getName(), bundle);
        }

        public void zzf(String str, String str2) {
            this.zzzs.putString(str, str2);
        }

        public void zzo(boolean z) {
            this.zzzn = z ? 1 : 0;
        }

        public void zzp(boolean z) {
            this.zzzw = z;
        }

        public void zzy(int i) {
            this.zzzk = i;
        }
    }

    public zzfe(zza zzaVar) {
        this(zzaVar, null);
    }

    public zzfe(zza zzaVar, SearchAdRequest searchAdRequest) {
        this.zzcR = zza.zza(zzaVar);
        this.zzzq = zza.zzb(zzaVar);
        this.zzzk = zza.zzc(zzaVar);
        this.zzcT = Collections.unmodifiableSet(zza.zzd(zzaVar));
        this.zzcV = zza.zze(zzaVar);
        this.zzsS = zza.zzf(zzaVar);
        this.zzAa = zza.zzg(zzaVar);
        this.zzAb = Collections.unmodifiableMap(zza.zzh(zzaVar));
        this.zzzo = zza.zzi(zzaVar);
        this.zzzu = zza.zzj(zzaVar);
        this.zzAc = searchAdRequest;
        this.zzzn = zza.zzk(zzaVar);
        this.zzAd = Collections.unmodifiableSet(zza.zzl(zzaVar));
        this.zzzs = zza.zzm(zzaVar);
        this.zzAe = Collections.unmodifiableSet(zza.zzn(zzaVar));
        this.zzzw = zza.zzo(zzaVar);
    }

    public Date getBirthday() {
        return this.zzcR;
    }

    public String getContentUrl() {
        return this.zzzq;
    }

    public Bundle getCustomEventExtrasBundle(Class cls) {
        Bundle bundle = this.zzAa.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        if (bundle != null) {
            return bundle.getBundle(cls.getName());
        }
        return null;
    }

    public Bundle getCustomTargeting() {
        return this.zzzs;
    }

    public int getGender() {
        return this.zzzk;
    }

    public Set getKeywords() {
        return this.zzcT;
    }

    public Location getLocation() {
        return this.zzcV;
    }

    public boolean getManualImpressionsEnabled() {
        return this.zzsS;
    }

    @Deprecated
    public <T extends NetworkExtras> NetworkExtras getNetworkExtras(Class cls) {
        return (NetworkExtras) this.zzAb.get(cls);
    }

    public Bundle getNetworkExtrasBundle(Class cls) {
        return this.zzAa.getBundle(cls.getName());
    }

    public String getPublisherProvidedId() {
        return this.zzzo;
    }

    public boolean isDesignedForFamilies() {
        return this.zzzw;
    }

    public boolean isTestDevice(Context context) {
        return this.zzAd.contains(zzel.zzeT().zzad(context));
    }

    public String zzfb() {
        return this.zzzu;
    }

    public SearchAdRequest zzfc() {
        return this.zzAc;
    }

    public Map zzfd() {
        return this.zzAb;
    }

    public Bundle zzfe() {
        return this.zzAa;
    }

    public int zzff() {
        return this.zzzn;
    }

    public Set zzfg() {
        return this.zzAe;
    }
}
