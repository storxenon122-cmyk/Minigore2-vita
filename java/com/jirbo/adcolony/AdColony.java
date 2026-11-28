package com.jirbo.adcolony;

import android.app.Activity;
import android.app.Application;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.jirbo.adcolony.ADCData;
import com.jirbo.adcolony.n;
import java.util.HashMap;

public class AdColony {
    static boolean b = true;
    static boolean c;
    boolean a = false;

    public static void disable() {
        com.jirbo.adcolony.a.y = true;
    }

    public static void configure(Activity activity, String client_options, String app_id, String... zone_ids) {
        if (Build.VERSION.SDK_INT < 14) {
            l.d.b((Object) "AdColony requires API version 14 or higher.");
            disable();
            return;
        }
        if (b) {
            activity.getApplication().registerActivityLifecycleCallbacks(new 1());
        }
        c = false;
        if (!b) {
            com.jirbo.adcolony.a.au.clear();
            com.jirbo.adcolony.a.av.clear();
            com.jirbo.adcolony.a.a(activity);
            return;
        }
        b = false;
        new a(activity).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        com.jirbo.adcolony.a.aw.clear();
        Handler handler = new Handler();
        2 r2 = new 2();
        if (!com.jirbo.adcolony.a.I || com.jirbo.adcolony.a.J) {
            if (!com.jirbo.adcolony.a.y) {
                if (app_id == null) {
                    com.jirbo.adcolony.a.a("Null App ID - disabling AdColony.");
                    return;
                }
                if (zone_ids == null) {
                    com.jirbo.adcolony.a.a("Null Zone IDs array - disabling AdColony.");
                    return;
                }
                if (zone_ids.length == 0) {
                    com.jirbo.adcolony.a.a("No Zone IDs provided - disabling AdColony.");
                    return;
                }
                com.jirbo.adcolony.a.b(activity);
                com.jirbo.adcolony.a.l.a(client_options, app_id, zone_ids);
                com.jirbo.adcolony.a.w = true;
                com.jirbo.adcolony.a.W = true;
                com.jirbo.adcolony.a.I = true;
                handler.postDelayed(r2, 120000L);
            } else {
                return;
            }
        }
        if (com.jirbo.adcolony.a.Z == null) {
            com.jirbo.adcolony.a.F = true;
        }
        com.jirbo.adcolony.a.au.clear();
        com.jirbo.adcolony.a.av.clear();
        com.jirbo.adcolony.a.ax = new HashMap();
        for (String str : zone_ids) {
            com.jirbo.adcolony.a.ax.put(str, false);
        }
    }

    static class 1 implements Application.ActivityLifecycleCallbacks {
        1() {
        }

        @Override
        public void onActivityResumed(Activity activity) {
            AdColony.a(activity);
        }

        @Override
        public void onActivityPaused(Activity activity) {
            AdColony.a();
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
        }

        @Override
        public void onActivityStarted(Activity activity) {
        }

        @Override
        public void onActivityStopped(Activity activity) {
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (com.jirbo.adcolony.a.T == null) {
                com.jirbo.adcolony.a.y = false;
            }
            com.jirbo.adcolony.a.a(activity);
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }

    static class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            com.jirbo.adcolony.a.I = false;
        }
    }

    public static void setCustomID(String new_custom_id) {
        if (!new_custom_id.equals(com.jirbo.adcolony.a.l.a.z) && com.jirbo.adcolony.a.l != null && com.jirbo.adcolony.a.l.b != null) {
            com.jirbo.adcolony.a.l.a.z = new_custom_id;
            if (com.jirbo.adcolony.a.x) {
                com.jirbo.adcolony.a.l.b.h();
            }
        }
    }

    public static String getCustomID() {
        return com.jirbo.adcolony.a.l.a.z;
    }

    public static boolean isConfigured() {
        return !b;
    }

    public static void setDeviceID(String new_device_id) {
        if (!new_device_id.equals(com.jirbo.adcolony.a.l.a.A)) {
            com.jirbo.adcolony.a.l.a.A = new_device_id;
            com.jirbo.adcolony.a.I = false;
            com.jirbo.adcolony.a.l.b.d = true;
            com.jirbo.adcolony.a.l.b.b = false;
            com.jirbo.adcolony.a.l.b.c = true;
        }
    }

    public static String getDeviceID() {
        return com.jirbo.adcolony.a.l.a.A;
    }

    public static boolean isTablet() {
        return g.i();
    }

    public static void resume(Activity activity) {
    }

    public static void pause() {
    }

    public static String getAppId() {
        if (!com.jirbo.adcolony.a.x) {
            l.d.b((Object) "AdColony.getAppId() called before configuring! Returning empty String.");
            return "";
        }
        if (com.jirbo.adcolony.a.l != null && com.jirbo.adcolony.a.l.a != null && com.jirbo.adcolony.a.l.a.l != null) {
            return com.jirbo.adcolony.a.l.a.l;
        }
        l.d.b((Object) "AdColony.getAppId() error! AdColony has not finished initializing. Try again later.");
        return "";
    }

    static void a(Activity activity) {
        l.c.b((Object) "[ADC] AdColony resume called.");
        com.jirbo.adcolony.a.B = false;
        com.jirbo.adcolony.a.r = false;
        com.jirbo.adcolony.a.a(activity);
        com.jirbo.adcolony.a.A = false;
        com.jirbo.adcolony.a.h();
        if (activity == null) {
            l.d.b((Object) "Activity reference is null. Disabling AdColony.");
            disable();
            return;
        }
        if (com.jirbo.adcolony.a.v != null && !(activity instanceof ADCVideo)) {
            com.jirbo.adcolony.a.ab.a(com.jirbo.adcolony.a.v);
            com.jirbo.adcolony.a.v = null;
        }
        new Thread(new 3(activity)).start();
        com.jirbo.adcolony.a.N = false;
    }

    static class 3 implements Runnable {
        final Activity a;

        3(Activity activity) {
            this.a = activity;
        }

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (com.jirbo.adcolony.a.E && com.jirbo.adcolony.a.Q != null && com.jirbo.adcolony.a.R != null) {
                    com.jirbo.adcolony.a.R.onAdClosed(com.jirbo.adcolony.a.Q);
                    com.jirbo.adcolony.a.E = false;
                }
                for (int i = 0; i < com.jirbo.adcolony.a.aw.size(); i++) {
                    AdColonyNativeAdView adColonyNativeAdView = (AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i);
                    if (com.jirbo.adcolony.a.b() != null && adColonyNativeAdView != null && com.jirbo.adcolony.a.b() == adColonyNativeAdView.d && !adColonyNativeAdView.u) {
                        adColonyNativeAdView.A = false;
                        adColonyNativeAdView.invalidate();
                        if (adColonyNativeAdView.T != null) {
                            adColonyNativeAdView.T.a = false;
                            adColonyNativeAdView.T.invalidate();
                        }
                    }
                }
            }
        }

        @Override
        public void run() {
            this.a.runOnUiThread(new 1());
        }
    }

    static void a() {
        l.c.b((Object) "[ADC] AdColony pause called.");
        com.jirbo.adcolony.a.r = true;
        com.jirbo.adcolony.a.B = true;
        for (int i = 0; i < com.jirbo.adcolony.a.aw.size(); i++) {
            if (com.jirbo.adcolony.a.aw.get(i) != null) {
                AdColonyNativeAdView adColonyNativeAdView = (AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i);
                adColonyNativeAdView.A = true;
                if (adColonyNativeAdView.ag != null && !adColonyNativeAdView.u && adColonyNativeAdView.ag.isPlaying()) {
                    if (com.jirbo.adcolony.a.F) {
                        adColonyNativeAdView.T.setVisibility(0);
                    }
                    adColonyNativeAdView.c();
                }
            }
        }
    }

    public static void onBackPressed() {
        if (com.jirbo.adcolony.a.X != null) {
            if ((com.jirbo.adcolony.a.X instanceof ab) || (com.jirbo.adcolony.a.X instanceof ac)) {
                ((ViewGroup) com.jirbo.adcolony.a.X.getParent()).removeView(com.jirbo.adcolony.a.X);
            }
        }
    }

    public static Activity activity() {
        return com.jirbo.adcolony.a.b();
    }

    public static boolean isZoneV4VC(String zone_id) {
        if (com.jirbo.adcolony.a.l == null || com.jirbo.adcolony.a.l.b == null || com.jirbo.adcolony.a.l.b.i == null || com.jirbo.adcolony.a.l.b.i.o == null) {
            return false;
        }
        return com.jirbo.adcolony.a.l.b.a(zone_id, false);
    }

    public static boolean isZoneNative(String zone_id) {
        if (com.jirbo.adcolony.a.l == null || com.jirbo.adcolony.a.l.b == null || com.jirbo.adcolony.a.l.b.i == null || com.jirbo.adcolony.a.l.b.i.o == null || com.jirbo.adcolony.a.l.b.i.o.a(zone_id) == null || com.jirbo.adcolony.a.l.b.i.o.a(zone_id).m == null || com.jirbo.adcolony.a.l.b.i.o.a(zone_id).m.a == null) {
            return false;
        }
        for (int i = 0; i < com.jirbo.adcolony.a.l.b.i.o.a(zone_id).m.a.size(); i++) {
            if (com.jirbo.adcolony.a.l.b.i.o.a(zone_id).m.a(i).A.a) {
                return true;
            }
        }
        return false;
    }

    public static void addV4VCListener(AdColonyV4VCListener listener) {
        if (!com.jirbo.adcolony.a.au.contains(listener)) {
            com.jirbo.adcolony.a.au.add(listener);
        }
    }

    public static void removeV4VCListener(AdColonyV4VCListener listener) {
        com.jirbo.adcolony.a.au.remove(listener);
    }

    public static void addAdAvailabilityListener(AdColonyAdAvailabilityListener listener) {
        if (!com.jirbo.adcolony.a.av.contains(listener)) {
            com.jirbo.adcolony.a.av.add(listener);
        }
    }

    public static void removeAdAvailabilityListener(AdColonyAdAvailabilityListener listener) {
        com.jirbo.adcolony.a.av.remove(listener);
    }

    public static void notifyIAPComplete(String product_id, String trans_id) {
        notifyIAPComplete(product_id, trans_id, null, 0.0d);
    }

    public static void notifyIAPComplete(String product_id, String trans_id, String currency_code, double price) {
        l.c.b((Object) "notifyIAPComplete() called.");
        ADCData.g gVar = new ADCData.g();
        gVar.b("product_id", product_id);
        if (price != 0.0d) {
            gVar.b("price", price);
        }
        gVar.b("trans_id", trans_id);
        gVar.b("quantity", 1);
        if (currency_code != null) {
            gVar.b("price_currency_code", currency_code);
        }
        if (com.jirbo.adcolony.a.P) {
            com.jirbo.adcolony.a.l.d.a("in_app_purchase", gVar);
        } else {
            com.jirbo.adcolony.a.ao.a(gVar);
        }
    }

    public static void cancelVideo() {
        if (com.jirbo.adcolony.a.Z != null) {
            com.jirbo.adcolony.a.Z.finish();
            com.jirbo.adcolony.a.ap = true;
            com.jirbo.adcolony.a.ab.b(null);
        }
    }

    public static String statusForZone(String zone_id) {
        if (com.jirbo.adcolony.a.l == null || com.jirbo.adcolony.a.l.b == null || com.jirbo.adcolony.a.l.b.i == null || com.jirbo.adcolony.a.l.b.i.o == null || com.jirbo.adcolony.a.y) {
            return "unknown";
        }
        n.ad adVarA = com.jirbo.adcolony.a.l.b.i.o.a(zone_id);
        return adVarA != null ? !adVarA.g ? "off" : (adVarA.h && com.jirbo.adcolony.a.l.b.c(zone_id, true)) ? "active" : "loading" : !com.jirbo.adcolony.a.x ? "unknown" : "invalid";
    }

    public static void get_images(String zone_id) {
        com.jirbo.adcolony.a.l.a.b(zone_id);
    }

    public static void disableDECOverride() {
        com.jirbo.adcolony.a.e = null;
    }

    public static void forceMobileCache() {
        if (!com.jirbo.adcolony.a.O) {
            com.jirbo.adcolony.a.O = true;
            com.jirbo.adcolony.a.I = false;
            com.jirbo.adcolony.a.l.b.d = true;
            com.jirbo.adcolony.a.l.b.b = false;
            com.jirbo.adcolony.a.l.b.c = true;
        }
    }

    public static String getAdId() {
        return g.a != null ? g.a : "";
    }

    public static String getAndroidId() {
        return g.a();
    }

    private static class a extends AsyncTask<Void, Void, Void> {
        Activity a;
        String b = "";
        boolean c;

        a(Activity activity) {
            this.a = activity;
        }

        @Override
        public Void doInBackground(Void... voidArr) {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                if (advertisingIdInfo != null) {
                    this.b = advertisingIdInfo.getId();
                    this.c = advertisingIdInfo.isLimitAdTrackingEnabled();
                }
            } catch (Exception e) {
                if (!Build.MANUFACTURER.equals("Amazon")) {
                    l.d.b((Object) "Advertising Id not available! Collecting Android Id instead of Advertising Id.");
                    e.printStackTrace();
                }
            } catch (NoClassDefFoundError e2) {
                l.d.b((Object) "Google Play Services SDK not installed! Collecting Android Id instead of Advertising Id.");
            } catch (NoSuchMethodError e3) {
                l.d.b((Object) "Google Play Services SDK is out of date! Collecting Android Id instead of Advertising Id.");
            }
            return null;
        }

        @Override
        public void onPostExecute(Void r2) {
            g.a = this.b;
            g.b = this.c;
            AdColony.c = true;
        }
    }
}
