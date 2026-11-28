package com.chartboost.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.b;
import com.chartboost.sdk.impl.aa;
import com.chartboost.sdk.impl.af;
import com.chartboost.sdk.impl.ai;
import com.chartboost.sdk.impl.aj;
import com.chartboost.sdk.impl.ak;
import com.chartboost.sdk.impl.as;
import com.chartboost.sdk.impl.at;
import com.chartboost.sdk.impl.ay;
import com.chartboost.sdk.impl.y;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class Chartboost {
    private Chartboost() {
    }

    public enum CBFramework {
        CBFrameworkUnity("Unity"),
        CBFrameworkCorona("Corona"),
        CBFrameworkAir("AIR"),
        CBFrameworkGameSalad("GameSalad"),
        CBFrameworkCordova("Cordova"),
        CBFrameworkCocoonJS("CocoonJS"),
        CBFrameworkCocos2dx("Cocos2dx"),
        CBFrameworkPrime31Unreal("Prime31Unreal"),
        CBFrameworkWeeby("Weeby"),
        CBFrameworkOther("Other");

        private final String a;

        CBFramework(String s) {
            this.a = s;
        }

        @Override
        public String toString() {
            return this.a;
        }

        public boolean doesWrapperUseCustomShouldDisplayBehavior() {
            return this == CBFrameworkAir || this == CBFrameworkCocos2dx;
        }

        public boolean doesWrapperUseCustomBackgroundingBehavior() {
            return this == CBFrameworkAir;
        }
    }

    public enum CBMediation {
        CBMediationAdMarvel("AdMarvel"),
        CBMediationAdMob("AdMob"),
        CBMediationFuse("Fuse"),
        CBMediationFyber("Fyber"),
        CBMediationHeyZap("HeyZap"),
        CBMediationMoPub("MoPub"),
        CBMediationSupersonic("Supersonic"),
        CBMediationHyprMX("HyprMX"),
        CBMediationAerServ("AerServ"),
        CBMediationOther("Other");

        private final String a;

        CBMediation(String s) {
            this.a = s;
        }

        @Override
        public String toString() {
            return this.a;
        }
    }

    static class 1 implements Runnable {
        final Activity a;
        final String b;
        final String c;

        1(Activity activity, String str, String str2) {
            this.a = activity;
            this.b = str;
            this.c = str2;
        }

        @Override
        public void run() {
            JSONObject jSONObjectA;
            if (h.a() == null) {
                synchronized (h.class) {
                    if (h.a() == null) {
                        if (this.a == null) {
                            CBLogging.b("Chartboost", "Activity object is null. Please pass a valid activity object");
                            return;
                        }
                        if (!b.b(this.a)) {
                            CBLogging.b("Chartboost", "Permissions not set correctly");
                            return;
                        }
                        if (!b.c(this.a)) {
                            CBLogging.b("Chartboost", "CBImpression Activity not added in your manifest.xml");
                        }
                        if (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
                            CBLogging.b("Chartboost", "AppId or AppSignature is null. Please pass a valid id's");
                            return;
                        }
                        g gVarA = g.a();
                        af afVar = (af) gVarA.a(new at((as) gVarA.a(new as()), 4));
                        try {
                            aa.b();
                            afVar.a();
                            Context applicationContext = this.a.getApplicationContext();
                            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("cbPrefs", 0);
                            try {
                                jSONObjectA = com.chartboost.sdk.impl.g.a().a(sharedPreferences.getString("config", "{}"));
                            } catch (Exception e) {
                                CBLogging.b("Chartboost", "Unable to process config");
                                e.printStackTrace();
                                jSONObjectA = (JSONObject) gVarA.a(new JSONObject());
                            }
                            AtomicReference atomicReference = new AtomicReference(null);
                            if (!b.a(atomicReference, jSONObjectA, sharedPreferences)) {
                                atomicReference.set(new com.chartboost.sdk.Model.c((JSONObject) gVarA.a(new JSONObject())));
                            }
                            com.chartboost.sdk.Libraries.g.a(applicationContext, (com.chartboost.sdk.Model.c) atomicReference.get());
                            ai aiVar = (ai) gVarA.a(new ai());
                            ak akVar = (ak) gVarA.a(new ak(afVar, aiVar, (ay) gVarA.a(new ay(applicationContext, this.b)), atomicReference, sharedPreferences));
                            com.chartboost.sdk.Tracking.a aVar = akVar.f;
                            com.chartboost.sdk.impl.b bVar = (com.chartboost.sdk.impl.b) gVarA.a(new com.chartboost.sdk.impl.b(aa.a(), atomicReference, aVar));
                            com.chartboost.sdk.impl.d dVar = (com.chartboost.sdk.impl.d) gVarA.a(new com.chartboost.sdk.impl.d(bVar, afVar, akVar, atomicReference, aVar));
                            com.chartboost.sdk.impl.e eVar = (com.chartboost.sdk.impl.e) gVarA.a(new com.chartboost.sdk.impl.e(bVar, dVar, akVar, atomicReference));
                            h hVar = new h(this.a, this.b, this.c, bVar, dVar, afVar, eVar, aiVar, akVar, atomicReference, sharedPreferences, aVar);
                            h.a(hVar);
                            akVar.a.a();
                            dVar.c();
                            b.a(hVar, new 1(akVar, eVar, hVar), akVar, atomicReference, sharedPreferences);
                        } catch (Throwable th) {
                            CBLogging.b("Chartboost", "Unable to start threads", th);
                        }
                    }
                }
            }
        }

        class 1 implements b.a {
            final ak a;
            final com.chartboost.sdk.impl.e b;
            final h c;

            1(ak akVar, com.chartboost.sdk.impl.e eVar, h hVar) {
                this.a = akVar;
                this.b = eVar;
                this.c = hVar;
            }

            @Override
            public void a() {
                aj ajVar = new aj("api/install", this.a);
                ajVar.a(com.chartboost.sdk.Libraries.f.a("status", com.chartboost.sdk.Libraries.a.b));
                ajVar.j();
                this.b.a();
                this.c.l = false;
            }
        }
    }

    public static void startWithAppId(Activity activity, String appId, String appSignature) {
        h.a(new 1(activity, appId, appSignature));
    }

    public static void onCreate(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.a(activity);
        }
    }

    public static void onStart(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.c(activity);
        }
    }

    public static void onResume(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.e(activity);
        }
    }

    public static void onPause(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.f(activity);
        }
    }

    public static void onStop(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.g(activity);
        }
    }

    public static boolean onBackPressed() {
        h hVarA = h.a();
        if (hVarA == null) {
            return false;
        }
        return hVarA.e();
    }

    public static void onDestroy(Activity activity) {
        h hVarA = h.a();
        if (hVarA != null && !hVarA.o()) {
            hVarA.h(activity);
        }
    }

    public static boolean hasRewardedVideo(String location) {
        h hVarA = h.a();
        if (hVarA == null || !b.a()) {
            return false;
        }
        return hVarA.g.d(location);
    }

    public static void cacheRewardedVideo(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            12 r2 = new 12(location, hVarA.g);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.B) || (cVar.e && cVar.k)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadRewardedVideo(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 12 implements Runnable {
        final String a;
        final com.chartboost.sdk.impl.i b;

        12(String str, com.chartboost.sdk.impl.i iVar) {
            this.a = str;
            this.b = iVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "cacheRewardedVideo location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadRewardedVideo(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.b(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "cacheRewardedVideo Runnable.run", e);
            }
        }
    }

    public static void showRewardedVideo(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            16 r2 = new 16(location, hVarA.g);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.B) || (cVar.e && cVar.k)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadRewardedVideo(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 16 implements Runnable {
        final String a;
        final com.chartboost.sdk.impl.i b;

        16(String str, com.chartboost.sdk.impl.i iVar) {
            this.a = str;
            this.b = iVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "showRewardedVideo location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadRewardedVideo(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.a(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showRewardedVideo Runnable.run", e);
            }
        }
    }

    public static boolean hasInterstitial(String location) {
        h hVarA = h.a();
        if (hVarA == null || !b.a()) {
            return false;
        }
        return hVarA.c.d(location);
    }

    public static void cacheInterstitial(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            17 r2 = new 17(location, hVarA.c);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.w) || (cVar.e && cVar.g)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadInterstitial(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 17 implements Runnable {
        final String a;
        final com.chartboost.sdk.impl.h b;

        17(String str, com.chartboost.sdk.impl.h hVar) {
            this.a = str;
            this.b = hVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "cacheInterstitial location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadInterstitial(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.b(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "cacheInterstitial Runnable.run", e);
            }
        }
    }

    public static void showInterstitial(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            18 r2 = new 18(location, hVarA.c);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.w) || (cVar.e && cVar.g)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadInterstitial(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 18 implements Runnable {
        final String a;
        final com.chartboost.sdk.impl.h b;

        18(String str, com.chartboost.sdk.impl.h hVar) {
            this.a = str;
            this.b = hVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "showInterstitial location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadInterstitial(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.a(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showInterstitial Runnable.run", e);
            }
        }
    }

    @Deprecated
    public static void closeImpression() {
    }

    public static boolean hasMoreApps(String location) {
        h hVarA = h.a();
        if (hVarA == null || !b.a()) {
            return false;
        }
        return hVarA.d.d(location);
    }

    public static void cacheMoreApps(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            19 r2 = new 19(location, hVarA.d);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.z) || (cVar.e && cVar.i)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadMoreApps(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 19 implements Runnable {
        final String a;
        final y b;

        19(String str, y yVar) {
            this.a = str;
            this.b = yVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "cacheMoreApps location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadMoreApps(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.b(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "cacheMoreApps Runnable.run", e);
            }
        }
    }

    public static void showMoreApps(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            20 r2 = new 20(location, hVarA.d);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.z) || (cVar.e && cVar.i)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadMoreApps(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 20 implements Runnable {
        final String a;
        final y b;

        20(String str, y yVar) {
            this.a = str;
            this.b = yVar;
        }

        @Override
        public void run() {
            try {
                if (com.chartboost.sdk.impl.g.a().a((CharSequence) this.a)) {
                    CBLogging.b("Chartboost", "showMoreApps location cannot be empty");
                    if (i.c != null) {
                        i.c.didFailToLoadMoreApps(this.a, CBError.CBImpressionError.INVALID_LOCATION);
                    }
                } else {
                    this.b.a(this.a);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showMoreApps Runnable.run", e);
            }
        }
    }

    public static boolean isAnyViewVisible() {
        e eVarM;
        h hVarA = h.a();
        if (hVarA == null || (eVarM = hVarA.m()) == null) {
            return false;
        }
        return eVarM.c();
    }

    static class 21 implements Runnable {
        final CBMediation a;
        final String b;

        21(CBMediation cBMediation, String str) {
            this.a = cBMediation;
            this.b = str;
        }

        @Override
        public void run() {
            try {
                i.i = this.a;
                i.j = this.b;
                i.h = i.i + " " + i.j;
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "setMediation Runnable.run", e);
            }
        }
    }

    public static void setMediation(CBMediation mediation, String libraryVersion) {
        h.a(new 21(mediation, libraryVersion));
    }

    static class 22 implements Runnable {
        final CBFramework a;
        final String b;

        22(CBFramework cBFramework, String str) {
            this.a = cBFramework;
            this.b = str;
        }

        @Override
        public void run() {
            try {
                if (this.a == null) {
                    CBLogging.b("Chartboost", "Pass a valid CBFramework enum value");
                } else {
                    i.d = this.a;
                    i.e = this.b;
                    i.f = String.format("%s %s", this.a, this.b);
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "setFramework Runnable.run", e);
            }
        }
    }

    public static void setFramework(CBFramework framework, String version) {
        h.a(new 22(framework, version));
    }

    static class 2 implements Runnable {
        final String a;

        2(String str) {
            this.a = str;
        }

        @Override
        public void run() {
            try {
                b.a(this.a);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "setFrameworkVersion Runnable.run", e);
            }
        }
    }

    @Deprecated
    public static void setFrameworkVersion(String version) {
        h.a(new 2(version));
    }

    static class 3 implements Runnable {
        final String a;

        3(String str) {
            this.a = str;
        }

        @Override
        public void run() {
            try {
                b.a(this.a);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "setChartboostWrapperVersion Runnable.run", e);
            }
        }
    }

    public static void setChartboostWrapperVersion(String version) {
        h.a(new 3(version));
    }

    public static String getCustomId() {
        return !b.c() ? "" : i.a;
    }

    static class 4 implements Runnable {
        final String a;

        4(String str) {
            this.a = str;
        }

        @Override
        public void run() {
            i.a = this.a;
        }
    }

    public static void setCustomId(String customID) {
        h.a(new 4(customID));
    }

    static class 5 implements Runnable {
        final CBLogging.Level a;

        5(CBLogging.Level level) {
            this.a = level;
        }

        @Override
        public void run() {
            if (b.c()) {
                CBLogging.a = this.a;
            }
        }
    }

    public static void setLoggingLevel(CBLogging.Level lvl) {
        h.a(new 5(lvl));
    }

    public static CBLogging.Level getLoggingLevel() {
        b.c();
        return CBLogging.a;
    }

    public static a getDelegate() {
        return i.c;
    }

    static class 6 implements Runnable {
        final ChartboostDelegate a;

        6(ChartboostDelegate chartboostDelegate) {
            this.a = chartboostDelegate;
        }

        @Override
        public void run() {
            i.c = this.a;
        }
    }

    public static void setDelegate(ChartboostDelegate delegate) {
        h.a(new 6(delegate));
    }

    public static boolean getAutoCacheAds() {
        return i.s;
    }

    public static void setAutoCacheAds(boolean autoCacheAds) {
        if (h.a() != null) {
            h.a(new 7(autoCacheAds));
        }
    }

    static class 7 implements Runnable {
        final boolean a;

        7(boolean z) {
            this.a = z;
        }

        @Override
        public void run() {
            i.s = this.a;
        }
    }

    static class 8 implements Runnable {
        final boolean a;

        8(boolean z) {
            this.a = z;
        }

        @Override
        public void run() {
            i.t = this.a;
        }
    }

    public static void setShouldRequestInterstitialsInFirstSession(boolean shouldRequest) {
        if (b.c()) {
            h.a(new 8(shouldRequest));
        }
    }

    public static void setShouldDisplayLoadingViewForMoreApps(boolean shouldDisplay) {
        if (b.c()) {
            h.a(new 9(shouldDisplay));
        }
    }

    static class 9 implements Runnable {
        final boolean a;

        9(boolean z) {
            this.a = z;
        }

        @Override
        public void run() {
            i.u = this.a;
        }
    }

    public static void setShouldPrefetchVideoContent(boolean shouldPrefetch) {
        h hVarA = h.a();
        if (hVarA != null && b.a()) {
            h.a(new 10(shouldPrefetch, hVarA.e));
        }
    }

    static class 10 implements Runnable {
        final boolean a;
        final com.chartboost.sdk.impl.e b;

        10(boolean z, com.chartboost.sdk.impl.e eVar) {
            this.a = z;
            this.b = eVar;
        }

        @Override
        public void run() {
            try {
                i.v = this.a;
                if (this.a && h.n()) {
                    this.b.a();
                } else {
                    this.b.b();
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "setShouldPrefetchVideoContent Runnable.run", e);
            }
        }
    }

    public static String getSDKVersion() {
        return "6.6.3";
    }

    public static void setShouldHideSystemUI(Boolean hide) {
        i.g = hide.booleanValue();
    }

    public static boolean isWebViewEnabled() {
        h hVarA = h.a();
        return hVarA == null || ((com.chartboost.sdk.Model.c) hVarA.h.get()).u;
    }

    @TargetApi(14)
    public static void setActivityCallbacks(boolean enabled) {
        Activity activityJ;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        h hVarA = h.a();
        if (hVarA != null && (activityJ = hVarA.j()) != null && (activityLifecycleCallbacks = hVarA.n) != null) {
            if (!hVarA.m && enabled) {
                activityJ.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                hVarA.m = true;
            } else if (hVarA.m && !enabled) {
                activityJ.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                hVarA.m = false;
            }
        }
    }

    private static void showInterstitialAIR(String location, boolean show) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            11 r2 = new 11(hVarA.c, location, show);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.w) || (cVar.e && cVar.g)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadInterstitial(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 11 implements Runnable {
        final com.chartboost.sdk.impl.h a;
        final String b;
        final boolean c;

        11(com.chartboost.sdk.impl.h hVar, String str, boolean z) {
            this.a = hVar;
            this.b = str;
            this.c = z;
        }

        @Override
        public void run() {
            try {
                this.a.b(this.b, this.c);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showInterstitialAIR Runnable.run", e);
            }
        }
    }

    private static void showMoreAppsAIR(String location, boolean show) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            13 r2 = new 13(hVarA.d, location, show);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.z) || (cVar.e && cVar.i)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadMoreApps(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 13 implements Runnable {
        final y a;
        final String b;
        final boolean c;

        13(y yVar, String str, boolean z) {
            this.a = yVar;
            this.b = str;
            this.c = z;
        }

        @Override
        public void run() {
            try {
                this.a.b(this.b, this.c);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showMoreAppsAIR Runnable.run", e);
            }
        }
    }

    private static void showRewardedVideoAIR(String location, boolean show) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.n()) {
            14 r2 = new 14(hVarA.g, location, show);
            com.chartboost.sdk.Model.c cVar = (com.chartboost.sdk.Model.c) hVarA.h.get();
            if ((cVar.u && cVar.B) || (cVar.e && cVar.k)) {
                h.a(r2);
            } else {
                i.c.didFailToLoadRewardedVideo(location, CBError.CBImpressionError.END_POINT_DISABLED);
            }
        }
    }

    static class 14 implements Runnable {
        final com.chartboost.sdk.impl.i a;
        final String b;
        final boolean c;

        14(com.chartboost.sdk.impl.i iVar, String str, boolean z) {
            this.a = iVar;
            this.b = str;
            this.c = z;
        }

        @Override
        public void run() {
            try {
                this.a.b(this.b, this.c);
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "showRewardedVideoAIR", e);
            }
        }
    }

    private static void forwardTouchEventsAIR(boolean forward) {
        h hVarA = h.a();
        if (hVarA != null) {
            h.a(new 15(hVarA, forward));
        }
    }

    static class 15 implements Runnable {
        final h a;
        final boolean b;

        15(h hVar, boolean z) {
            this.a = hVar;
            this.b = z;
        }

        @Override
        public void run() {
            try {
                if (this.a.i != null) {
                    if (this.b) {
                        this.a.i.forwardTouchEvents(this.a.j());
                    } else {
                        this.a.i.forwardTouchEvents(null);
                    }
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(Chartboost.class, "forwardTouchEventsAIR", e);
            }
        }
    }
}
