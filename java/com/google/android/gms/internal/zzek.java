package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.widget.FrameLayout;
import com.google.android.gms.internal.zzew;

@zzme
public class zzek {
    private final Object zzrJ = new Object();
    private zzew zzzG;
    private final zzeb zzzH;
    private final zzea zzzI;
    private final zzfj zzzJ;
    private final zzht zzzK;
    private final zzny zzzL;
    private final zzlk zzzM;
    private final zzky zzzN;

    class 1 extends zza<zzet> {
        final String zztd;
        final Context zztf;
        final zzeg zzzO;
        final zzka zzzP;

        1(Context context, zzeg zzegVar, String str, zzka zzkaVar) {
            super();
            this.zztf = context;
            this.zzzO = zzegVar;
            this.zztd = str;
            this.zzzP = zzkaVar;
        }

        @Override
        public zzet zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createBannerAdManager(com.google.android.gms.dynamic.zzd.zzA(this.zztf), this.zzzO, this.zztd, this.zzzP, 10240000);
        }

        @Override
        public zzet zzeJ() {
            zzet zzetVarZza = zzek.zzb(zzek.this).zza(this.zztf, this.zzzO, this.zztd, this.zzzP, 1);
            if (zzetVarZza != null) {
                return zzetVarZza;
            }
            zzek.zza(zzek.this, this.zztf, "banner");
            return new zzfl();
        }
    }

    class 2 extends zza<zzet> {
        final String zztd;
        final Context zztf;
        final zzeg zzzO;

        2(Context context, zzeg zzegVar, String str) {
            super();
            this.zztf = context;
            this.zzzO = zzegVar;
            this.zztd = str;
        }

        @Override
        public zzet zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createSearchAdManager(com.google.android.gms.dynamic.zzd.zzA(this.zztf), this.zzzO, this.zztd, 10240000);
        }

        @Override
        public zzet zzeJ() {
            zzet zzetVarZza = zzek.zzb(zzek.this).zza(this.zztf, this.zzzO, this.zztd, null, 3);
            if (zzetVarZza != null) {
                return zzetVarZza;
            }
            zzek.zza(zzek.this, this.zztf, "search");
            return new zzfl();
        }
    }

    class 3 extends zza<zzet> {
        final String zztd;
        final Context zztf;
        final zzeg zzzO;
        final zzka zzzP;

        3(Context context, zzeg zzegVar, String str, zzka zzkaVar) {
            super();
            this.zztf = context;
            this.zzzO = zzegVar;
            this.zztd = str;
            this.zzzP = zzkaVar;
        }

        @Override
        public zzet zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createInterstitialAdManager(com.google.android.gms.dynamic.zzd.zzA(this.zztf), this.zzzO, this.zztd, this.zzzP, 10240000);
        }

        @Override
        public zzet zzeJ() {
            zzet zzetVarZza = zzek.zzb(zzek.this).zza(this.zztf, this.zzzO, this.zztd, this.zzzP, 2);
            if (zzetVarZza != null) {
                return zzetVarZza;
            }
            zzek.zza(zzek.this, this.zztf, "interstitial");
            return new zzfl();
        }
    }

    class 4 extends zza<zzer> {
        final String zztd;
        final Context zztf;
        final zzka zzzP;

        4(Context context, String str, zzka zzkaVar) {
            super();
            this.zztf = context;
            this.zztd = str;
            this.zzzP = zzkaVar;
        }

        @Override
        public zzer zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createAdLoaderBuilder(com.google.android.gms.dynamic.zzd.zzA(this.zztf), this.zztd, this.zzzP, 10240000);
        }

        @Override
        public zzer zzeJ() {
            zzer zzerVarZza = zzek.zzc(zzek.this).zza(this.zztf, this.zztd, this.zzzP);
            if (zzerVarZza != null) {
                return zzerVarZza;
            }
            zzek.zza(zzek.this, this.zztf, "native_ad");
            return new zzfk();
        }
    }

    class 5 extends zza<zzey> {
        final Context zztf;

        5(Context context) {
            super();
            this.zztf = context;
        }

        @Override
        public zzey zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.getMobileAdsSettingsManagerWithClientJarVersion(com.google.android.gms.dynamic.zzd.zzA(this.zztf), 10240000);
        }

        @Override
        public zzey zzeJ() {
            zzey zzeyVarZzm = zzek.zzd(zzek.this).zzm(this.zztf);
            if (zzeyVarZzm != null) {
                return zzeyVarZzm;
            }
            zzek.zza(zzek.this, this.zztf, "mobile_ads_settings");
            return new zzfm();
        }
    }

    class 6 extends zza<zzhh> {
        final Context zztf;
        final FrameLayout zzzR;
        final FrameLayout zzzS;

        6(FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
            super();
            this.zzzR = frameLayout;
            this.zzzS = frameLayout2;
            this.zztf = context;
        }

        @Override
        public zzhh zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createNativeAdViewDelegate(com.google.android.gms.dynamic.zzd.zzA(this.zzzR), com.google.android.gms.dynamic.zzd.zzA(this.zzzS));
        }

        @Override
        public zzhh zzeJ() {
            zzhh zzhhVarZzb = zzek.zze(zzek.this).zzb(this.zztf, this.zzzR, this.zzzS);
            if (zzhhVarZzb != null) {
                return zzhhVarZzb;
            }
            zzek.zza(zzek.this, this.zztf, "native_ad_view_delegate");
            return new zzfn();
        }
    }

    class 7 extends zza<zznu> {
        final Context zztf;
        final zzka zzzP;

        7(Context context, zzka zzkaVar) {
            super();
            this.zztf = context;
            this.zzzP = zzkaVar;
        }

        @Override
        public zznu zzeJ() {
            zznu zznuVarZzb = zzek.zzf(zzek.this).zzb(this.zztf, this.zzzP);
            if (zznuVarZzb != null) {
                return zznuVarZzb;
            }
            zzek.zza(zzek.this, this.zztf, "rewarded_video");
            return new zzfo();
        }

        @Override
        public zznu zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createRewardedVideoAd(com.google.android.gms.dynamic.zzd.zzA(this.zztf), this.zzzP, 10240000);
        }
    }

    class 8 extends zza<zzlf> {
        final Activity val$activity;

        8(Activity activity) {
            super();
            this.val$activity = activity;
        }

        @Override
        public zzlf zzeJ() {
            zzlf zzlfVarZzg = zzek.zzg(zzek.this).zzg(this.val$activity);
            if (zzlfVarZzg != null) {
                return zzlfVarZzg;
            }
            zzek.zza(zzek.this, this.val$activity, "iap");
            return null;
        }

        @Override
        public zzlf zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createInAppPurchaseManager(com.google.android.gms.dynamic.zzd.zzA(this.val$activity));
        }
    }

    class 9 extends zza<zzkz> {
        final Activity val$activity;

        9(Activity activity) {
            super();
            this.val$activity = activity;
        }

        @Override
        public zzkz zzeJ() {
            zzkz zzkzVarZzf = zzek.zzh(zzek.this).zzf(this.val$activity);
            if (zzkzVarZzf != null) {
                return zzkzVarZzf;
            }
            zzek.zza(zzek.this, this.val$activity, "ad_overlay");
            return null;
        }

        @Override
        public zzkz zzb(zzew zzewVar) throws RemoteException {
            return zzewVar.createAdOverlay(com.google.android.gms.dynamic.zzd.zzA(this.val$activity));
        }
    }

    @VisibleForTesting
    abstract class zza<T> {
        zza() {
        }

        @Nullable
        protected abstract Object zzb(zzew zzewVar) throws RemoteException;

        @Nullable
        protected abstract Object zzeJ() throws RemoteException;

        @Nullable
        protected final Object zzeQ() {
            zzew zzewVarZza = zzek.zza(zzek.this);
            if (zzewVarZza == null) {
                zzqf.zzbh("ClientApi class cannot be loaded.");
                return null;
            }
            try {
                return zzb(zzewVarZza);
            } catch (RemoteException e) {
                zzqf.zzc("Cannot invoke local loader using ClientApi class", e);
                return null;
            }
        }

        @Nullable
        protected final Object zzeR() {
            try {
                return zzeJ();
            } catch (RemoteException e) {
                zzqf.zzc("Cannot invoke remote loader", e);
                return null;
            }
        }
    }

    public zzek(zzeb zzebVar, zzea zzeaVar, zzfj zzfjVar, zzht zzhtVar, zzny zznyVar, zzlk zzlkVar, zzky zzkyVar) {
        this.zzzH = zzebVar;
        this.zzzI = zzeaVar;
        this.zzzJ = zzfjVar;
        this.zzzK = zzhtVar;
        this.zzzL = zznyVar;
        this.zzzM = zzlkVar;
        this.zzzN = zzkyVar;
    }

    static zzew zza(zzek zzekVar) {
        return zzekVar.zzeH();
    }

    static void zza(zzek zzekVar, Context context, String str) {
        zzekVar.zzc(context, str);
    }

    private static boolean zza(Activity activity, String str) {
        Intent intent = activity.getIntent();
        if (intent.hasExtra(str)) {
            return intent.getBooleanExtra(str, false);
        }
        zzqf.e("useClientJar flag not found in activity intent extras.");
        return false;
    }

    static zzeb zzb(zzek zzekVar) {
        return zzekVar.zzzH;
    }

    static zzea zzc(zzek zzekVar) {
        return zzekVar.zzzI;
    }

    private void zzc(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        zzel.zzeT().zza(context, (String) null, "gmob-apps", bundle, true);
    }

    static zzfj zzd(zzek zzekVar) {
        return zzekVar.zzzJ;
    }

    static zzht zze(zzek zzekVar) {
        return zzekVar.zzzK;
    }

    @Nullable
    private static zzew zzeG() {
        zzew zzewVarAsInterface;
        try {
            Object objNewInstance = zzek.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").newInstance();
            if (objNewInstance instanceof IBinder) {
                zzewVarAsInterface = zzew.zza.asInterface((IBinder) objNewInstance);
            } else {
                zzqf.zzbh("ClientApi class is not an instance of IBinder");
                zzewVarAsInterface = null;
            }
            return zzewVarAsInterface;
        } catch (Exception e) {
            zzqf.zzc("Failed to instantiate ClientApi class.", e);
            return null;
        }
    }

    @Nullable
    private zzew zzeH() {
        zzew zzewVar;
        synchronized (this.zzrJ) {
            if (this.zzzG == null) {
                this.zzzG = zzeG();
            }
            zzewVar = this.zzzG;
        }
        return zzewVar;
    }

    static zzny zzf(zzek zzekVar) {
        return zzekVar.zzzL;
    }

    static zzlk zzg(zzek zzekVar) {
        return zzekVar.zzzM;
    }

    static zzky zzh(zzek zzekVar) {
        return zzekVar.zzzN;
    }

    public zzet zza(Context context, zzeg zzegVar, String str) {
        return (zzet) zza(context, false, (zza) new 2(context, zzegVar, str));
    }

    public zzet zza(Context context, zzeg zzegVar, String str, zzka zzkaVar) {
        return (zzet) zza(context, false, (zza) new 1(context, zzegVar, str, zzkaVar));
    }

    public zzhh zza(Context context, FrameLayout frameLayout, FrameLayout frameLayout2) {
        return (zzhh) zza(context, false, (zza) new 6(frameLayout, frameLayout2, context));
    }

    public zznu zza(Context context, zzka zzkaVar) {
        return (zznu) zza(context, false, (zza) new 7(context, zzkaVar));
    }

    @VisibleForTesting
    <T> Object zza(Context context, boolean z, zza zzaVar) {
        if (!z && !zzel.zzeT().zzaf(context)) {
            zzqf.zzbf("Google Play Services is not available");
            z = true;
        }
        if (z) {
            Object objZzeQ = zzaVar.zzeQ();
            return objZzeQ == null ? zzaVar.zzeR() : objZzeQ;
        }
        Object objZzeR = zzaVar.zzeR();
        return objZzeR == null ? zzaVar.zzeQ() : objZzeR;
    }

    public zzer zzb(Context context, String str, zzka zzkaVar) {
        return (zzer) zza(context, false, (zza) new 4(context, str, zzkaVar));
    }

    public zzet zzb(Context context, zzeg zzegVar, String str, zzka zzkaVar) {
        return (zzet) zza(context, false, (zza) new 3(context, zzegVar, str, zzkaVar));
    }

    @Nullable
    public zzlf zzb(Activity activity) {
        return (zzlf) zza(activity, zza(activity, "com.google.android.gms.ads.internal.purchase.useClientJar"), new 8(activity));
    }

    @Nullable
    public zzkz zzc(Activity activity) {
        return (zzkz) zza(activity, zza(activity, "com.google.android.gms.ads.internal.overlay.useClientJar"), new 9(activity));
    }

    public zzey zzl(Context context) {
        return (zzey) zza(context, false, (zza) new 5(context));
    }
}
