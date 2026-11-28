package com.tapjoy;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.moat.analytics.mobile.tjy.MoatAdEvent;
import com.moat.analytics.mobile.tjy.MoatAdEventType;
import com.moat.analytics.mobile.tjy.MoatFactory;
import com.moat.analytics.mobile.tjy.ReactiveVideoTracker;
import com.moat.analytics.mobile.tjy.ReactiveVideoTrackerPlugin;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.ct;
import com.tapjoy.mraid.view.MraidView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"SetJavaScriptEnabled"})
public class TJAdUnitJSBridge {
    private TJWebViewJSInterface a;
    public boolean allowRedirect;
    private TJAdUnitJSBridge b;
    private Context c;
    public boolean closeRequested;
    public boolean customClose;
    private TJAdUnitActivity d;
    public boolean didLaunchOtherActivity;
    private TJAdUnit e;
    private WebView f;
    private ProgressDialog g;
    private LocationManager h;
    private LocationListener i;
    private View j;
    private boolean k;
    private ReactiveVideoTracker l;
    private HashMap m;
    private Handler n;
    public String otherActivityCallbackID;

    public interface AdUnitAsyncTaskListner {
        void onComplete(boolean z);
    }

    static View a(TJAdUnitJSBridge tJAdUnitJSBridge, View view) {
        tJAdUnitJSBridge.j = view;
        return view;
    }

    static boolean a(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.k;
    }

    static TJAdUnitJSBridge b(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.b;
    }

    static View c(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.j;
    }

    static Context d(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.c;
    }

    static WebView e(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.f;
    }

    static LocationManager f(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.h;
    }

    static LocationListener g(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.i;
    }

    static TJAdUnitActivity h(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.d;
    }

    static ReactiveVideoTracker i(TJAdUnitJSBridge tJAdUnitJSBridge) {
        return tJAdUnitJSBridge.l;
    }

    public TJAdUnitJSBridge(Context c, TJAdUnit tjAdUnit) {
        this(c, tjAdUnit.getWebView());
        this.e = tjAdUnit;
    }

    public TJAdUnitJSBridge(Context c, WebView w) {
        this.j = null;
        this.didLaunchOtherActivity = false;
        this.allowRedirect = true;
        this.otherActivityCallbackID = null;
        this.customClose = false;
        this.closeRequested = false;
        TapjoyLog.i("TJAdUnitJSBridge", "creating AdUnit/JS Bridge");
        this.c = c;
        this.f = w;
        this.b = this;
        if (this.f == null) {
            TapjoyLog.e("TJAdUnitJSBridge", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Cannot create AdUnitJSBridge -- webview is NULL"));
            return;
        }
        this.a = new TJWebViewJSInterface(this.f, new 1());
        this.f.addJavascriptInterface(this.a, "AndroidJavascriptInterface");
        this.k = true;
    }

    final class 1 implements TJWebViewJSInterfaceListener {
        1() {
        }

        @Override
        public final void onDispatchMethod(String methodName, JSONObject json) throws JSONException {
            String string;
            if (TJAdUnitJSBridge.a(TJAdUnitJSBridge.this)) {
                try {
                    string = json.getString("callbackId");
                } catch (Exception e) {
                    string = null;
                }
                try {
                    JSONObject jSONObject = json.getJSONObject("data");
                    Method method = TJAdUnitJSBridge.class.getMethod(methodName, JSONObject.class, String.class);
                    TapjoyLog.d("TJAdUnitJSBridge", "Dispatching method with method name=" + method + ";data=" + jSONObject + ";callbackID=" + string);
                    method.invoke(TJAdUnitJSBridge.b(TJAdUnitJSBridge.this), jSONObject, string);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    TJAdUnitJSBridge.this.invokeJSCallback(string, Boolean.FALSE);
                }
            }
        }
    }

    public void alert(JSONObject json, String callbackID) throws JSONException {
        String string;
        Exception e;
        String str;
        JSONArray jSONArray;
        int i;
        TapjoyLog.d("TJAdUnitJSBridge", "alert_method: " + json);
        String string2 = "";
        try {
            string2 = json.getString("title");
            string = json.getString("message");
        } catch (Exception e2) {
            string = "";
            e = e2;
        }
        try {
            str = string;
            jSONArray = json.getJSONArray("buttons");
        } catch (Exception e3) {
            e = e3;
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
            str = string;
            jSONArray = null;
        }
        TJAdUnitActivity tJAdUnitActivity = this.d;
        if (tJAdUnitActivity != null) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(tJAdUnitActivity).setTitle(string2).setMessage(str).create();
            if (jSONArray == null || jSONArray.length() == 0) {
                invokeJSCallback(callbackID, Boolean.FALSE);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                switch (i2) {
                    case 0:
                        i = -2;
                        break;
                    case 1:
                        i = -3;
                        break;
                    default:
                        i = -1;
                        break;
                }
                try {
                    arrayList.add(jSONArray.getString(i2));
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                alertDialogCreate.setButton(i, (CharSequence) arrayList.get(i2), new 5(callbackID));
            }
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return;
        }
        TapjoyLog.d("TJAdUnitJSBridge", "Cannot alert -- TJAdUnitActivity is null");
    }

    final class 5 implements DialogInterface.OnClickListener {
        final String a;

        5(String str) {
            this.a = str;
        }

        @Override
        public final void onClick(DialogInterface dialog, int which) {
            int i = 0;
            switch (which) {
                case -3:
                    i = 1;
                    break;
                case -1:
                    i = 2;
                    break;
            }
            try {
                TJAdUnitJSBridge.this.invokeJSCallback(this.a, Integer.valueOf(i));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void checkAppInstalled(JSONObject json, String callbackID) throws JSONException {
        String string = "";
        try {
            string = json.getString("bundle");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (string != null && string.length() > 0) {
            Iterator<ApplicationInfo> it = this.c.getPackageManager().getInstalledApplications(0).iterator();
            while (it.hasNext()) {
                if (it.next().packageName.equals(string)) {
                    invokeJSCallback(callbackID, Boolean.TRUE);
                    return;
                }
            }
        }
        invokeJSCallback(callbackID, Boolean.FALSE);
    }

    public void getInstalledAppData(JSONObject json, String callbackID) {
        PackageManager packageManager = this.c.getPackageManager();
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
        JSONArray jSONArray = new JSONArray();
        for (ApplicationInfo applicationInfo : installedApplications) {
            if ((applicationInfo.flags & 1) != 1) {
                HashMap map = new HashMap();
                String str = applicationInfo.packageName;
                map.put("packageName", str);
                map.put("targetSdk", Integer.valueOf(applicationInfo.targetSdkVersion));
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 4096);
                    map.put("installTime", new Date(packageInfo.firstInstallTime));
                    map.put("updateTime", new Date(packageInfo.lastUpdateTime));
                    map.put("versionName", packageInfo.versionName);
                    map.put("versionCode", Integer.valueOf(packageInfo.versionCode));
                    jSONArray.put(new JSONObject(map));
                } catch (Exception e) {
                }
            }
        }
        invokeJSCallback(callbackID, jSONArray);
    }

    public void closeRequested(Boolean shouldForceClose) {
        this.closeRequested = true;
        HashMap map = new HashMap();
        map.put("forceClose", shouldForceClose);
        invokeJSAdunitMethod("closeRequested", map);
    }

    public void getVolume(JSONObject json, String callbackID) {
        HashMap volumeArgs = getVolumeArgs();
        if (volumeArgs != null) {
            invokeJSCallback(callbackID, volumeArgs);
        } else {
            invokeJSCallback(callbackID, false);
        }
    }

    public void onVolumeChanged() {
        invokeJSAdunitMethod("volumeChanged", getVolumeArgs());
    }

    public HashMap getVolumeArgs() {
        if (this.e == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "No ad unit provided");
            return null;
        }
        String volume = this.e.getVolume();
        boolean zIsMuted = this.e.isMuted();
        TapjoyLog.d("TJAdUnitJSBridge", "getVolumeArgs: volume=" + volume + "; isMuted=" + zIsMuted);
        HashMap map = new HashMap();
        map.put("currentVolume", volume);
        map.put("isMuted", Boolean.valueOf(zIsMuted));
        return map;
    }

    public void destroy() {
        if (this.i != null && this.h != null) {
            this.h.removeUpdates(this.i);
            this.h = null;
            this.i = null;
        }
    }

    public void dismiss(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.d;
        if (tJAdUnitActivity != null) {
            invokeJSCallback(callbackID, true);
            tJAdUnitActivity.finish();
        } else {
            TapjoyLog.d("TJAdUnitJSBridge", "Cannot dismiss -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, false);
        }
    }

    public void display() {
        invokeJSAdunitMethod("display", new Object[0]);
    }

    public void displayRichMedia(JSONObject json, String callbackID) throws JSONException {
        boolean z;
        String string;
        try {
            z = json.getBoolean("inline");
        } catch (Exception e) {
            z = false;
        }
        try {
            string = json.getString("html");
        } catch (Exception e2) {
            e2.printStackTrace();
            string = null;
        }
        if (string == null) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            return;
        }
        if (z) {
            ((Activity) this.c).runOnUiThread(new 6(json));
            return;
        }
        TJPlacementData tJPlacementData = new TJPlacementData(TapjoyConnectCore.getHostURL(), string, callbackID);
        TJAdUnitActivity tJAdUnitActivity = this.d;
        if (tJAdUnitActivity != null) {
            Intent intent = new Intent(tJAdUnitActivity, (Class<?>) TJAdUnitActivity.class);
            intent.putExtra("placement_data", tJPlacementData);
            tJAdUnitActivity.startActivityForResult(intent, 327);
        }
    }

    final class 6 implements Runnable {
        final JSONObject a;

        6(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override
        public final void run() {
            String string;
            try {
                string = this.a.getString("html");
            } catch (Exception e) {
                e.printStackTrace();
                string = null;
            }
            if (TJAdUnitJSBridge.c(TJAdUnitJSBridge.this) != null && TJAdUnitJSBridge.c(TJAdUnitJSBridge.this).getParent() != null) {
                ((ViewGroup) TJAdUnitJSBridge.c(TJAdUnitJSBridge.this).getParent()).removeView(TJAdUnitJSBridge.c(TJAdUnitJSBridge.this));
            }
            MraidView mraidView = new MraidView(TJAdUnitJSBridge.d(TJAdUnitJSBridge.this));
            TJAdUnitJSBridge.e(TJAdUnitJSBridge.this).getSettings().setJavaScriptEnabled(true);
            mraidView.setPlacementType(MraidView.PLACEMENT_TYPE.INLINE);
            mraidView.setLayoutParams(new ViewGroup.LayoutParams(640, 100));
            mraidView.setInitialScale(100);
            mraidView.setBackgroundColor(0);
            mraidView.loadDataWithBaseURL(null, string, "text/html", "utf-8", null);
            int width = ((WindowManager) ((Activity) TJAdUnitJSBridge.d(TJAdUnitJSBridge.this)).getSystemService("window")).getDefaultDisplay().getWidth();
            TJAdUnitJSBridge.a(TJAdUnitJSBridge.this, TapjoyUtil.scaleDisplayAd(mraidView, width));
            ((Activity) TJAdUnitJSBridge.d(TJAdUnitJSBridge.this)).addContentView(TJAdUnitJSBridge.c(TJAdUnitJSBridge.this), new ViewGroup.LayoutParams(width, (int) (100.0d * (((double) width) / 640.0d))));
        }
    }

    public void displayStoreURL(JSONObject json, String callbackID) {
        displayURL(json, callbackID);
    }

    public void displayURL(JSONObject json, String callbackID) {
        try {
            String string = json.getString("url");
            this.didLaunchOtherActivity = true;
            this.otherActivityCallbackID = callbackID;
            ((Activity) this.c).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.TRUE);
            e.printStackTrace();
        }
    }

    public void clearCache(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            TapjoyCache.getInstance().clearTapjoyCache();
            invokeJSCallback(callbackID, Boolean.TRUE);
        } else {
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void setPrerenderLimit(JSONObject json, String callbackID) {
        try {
            TJPlacementManager.setPreRenderedPlacementLimit(json.getInt("prerenderLimit"));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set Tapjoy placement pre-render limit. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void setEventPreloadLimit(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            try {
                TJPlacementManager.setCachedPlacementLimit(json.getInt("eventPreloadLimit"));
                invokeJSCallback(callbackID, Boolean.TRUE);
                return;
            } catch (Exception e) {
                TapjoyLog.w("TJAdUnitJSBridge", "Unable to set Tapjoy cache's event preload limit. Invalid parameters.");
                invokeJSCallback(callbackID, Boolean.FALSE);
                return;
            }
        }
        invokeJSCallback(callbackID, Boolean.FALSE);
    }

    public void removeAssetFromCache(JSONObject json, String callbackID) {
        try {
            String assetURL = json.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, Boolean.valueOf(TapjoyCache.getInstance().removeAssetFromCache(assetURL)));
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to cache video. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void cacheAsset(JSONObject json, String callbackID) {
        String string = "";
        Long lValueOf = 0L;
        try {
            String assetURL = json.getString("url");
            try {
                string = json.getString("offerId");
            } catch (Exception e) {
            }
            try {
                lValueOf = Long.valueOf(json.getLong("timeToLive"));
            } catch (Exception e2) {
            }
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, TapjoyCache.getInstance().cacheAssetFromURL(assetURL, string, lValueOf.longValue()));
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e3) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to cache video. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void cachePathForURL(JSONObject json, String callbackID) {
        try {
            String url = json.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, TapjoyCache.getInstance().getPathOfCachedURL(url));
            } else {
                invokeJSCallback(callbackID, "");
            }
        } catch (Exception e) {
            invokeJSCallback(callbackID, "");
        }
    }

    public void getCachedAssets(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            invokeJSCallback(callbackID, TapjoyCache.getInstance().cachedAssetsToJSON());
        } else {
            invokeJSCallback(callbackID, "");
        }
    }

    public void contentReady(JSONObject json, String callbackID) {
        if (this.e != null) {
            this.e.fireContentReady();
            invokeJSCallback(callbackID, true);
        } else {
            invokeJSCallback(callbackID, false);
        }
    }

    public void setOrientation(JSONObject json, String callbackID) {
        int i;
        if (this.e == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "No ad unit provided");
            invokeJSCallback(callbackID, false);
            return;
        }
        try {
            String string = json.getString("orientation");
            if (string.equals("landscape") || string.equals("landscapeLeft")) {
                i = 0;
            } else {
                i = string.equals("landscapeRight") ? 8 : 1;
            }
            this.e.setOrientation(i);
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            invokeJSCallback(callbackID, false);
        }
    }

    public void setBackgroundColor(JSONObject json, String callbackID) {
        try {
            String backgroundHexColor = json.getString("backgroundColor");
            if (this.e != null) {
                this.e.setBackgroundColor(backgroundHexColor, new 7(callbackID));
            } else {
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set background color. Invalid parameters.");
            invokeJSCallback(callbackID, false);
        }
    }

    final class 7 implements AdUnitAsyncTaskListner {
        final String a;

        7(String str) {
            this.a = str;
        }

        @Override
        public final void onComplete(boolean result) {
            TJAdUnitJSBridge.this.invokeJSCallback(this.a, Boolean.valueOf(result));
        }
    }

    public void setBackgroundWebViewContent(JSONObject json, String callbackID) {
        TapjoyLog.d("TJAdUnitJSBridge", "setBackgroundWebViewContent");
        try {
            String string = json.getString("backgroundContent");
            if (this.e != null) {
                this.e.setBackgroundContent(string, new 8(callbackID));
            } else {
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set background content. Invalid parameters.");
            invokeJSCallback(callbackID, false);
        }
    }

    final class 8 implements AdUnitAsyncTaskListner {
        final String a;

        8(String str) {
            this.a = str;
        }

        @Override
        public final void onComplete(boolean result) {
            TJAdUnitJSBridge.this.invokeJSCallback(this.a, Boolean.valueOf(result));
        }
    }

    public void displayVideo(JSONObject json, String callbackID) {
        try {
            String url = json.getString("url");
            if (url.length() > 0 && url != "") {
                this.e.loadVideoUrl(url, new 9(callbackID));
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    final class 9 implements AdUnitAsyncTaskListner {
        final String a;

        9(String str) {
            this.a = str;
        }

        @Override
        public final void onComplete(boolean result) {
            TJAdUnitJSBridge.this.invokeJSCallback(this.a, Boolean.valueOf(result));
        }
    }

    public void playVideo(JSONObject json, String callbackID) {
        if (this.e != null) {
            invokeJSCallback(callbackID, Boolean.valueOf(this.e.playVideo()));
        }
    }

    public void pauseVideo(JSONObject json, String callbackID) {
        if (this.e != null) {
            invokeJSCallback(callbackID, Boolean.valueOf(this.e.pauseVideo()));
        }
    }

    final class 10 implements AdUnitAsyncTaskListner {
        final String a;

        10(String str) {
            this.a = str;
        }

        @Override
        public final void onComplete(boolean result) {
            TJAdUnitJSBridge.this.invokeJSCallback(this.a, Boolean.valueOf(result));
        }
    }

    public void clearVideo(JSONObject json, String callbackID) {
        if (this.e != null) {
            this.e.clearVideo(new 10(callbackID));
        }
    }

    public void getLocation(JSONObject json, String callbackID) {
        boolean zBooleanValue;
        float fFloatValue = 100.0f;
        try {
            fFloatValue = Float.valueOf(json.getString("gpsAccuracy")).floatValue();
        } catch (Exception e) {
        }
        try {
            zBooleanValue = Boolean.valueOf(json.getString("enabled")).booleanValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            zBooleanValue = false;
        }
        this.h = (LocationManager) this.c.getSystemService("location");
        String bestProvider = this.h.getBestProvider(new Criteria(), false);
        if (this.i == null) {
            this.i = new 11();
        }
        if (zBooleanValue) {
            if (bestProvider != null) {
                this.h.requestLocationUpdates(bestProvider, 0L, fFloatValue, this.i);
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
                return;
            }
        } else if (this.h != null && this.i != null) {
            this.h.removeUpdates(this.i);
        }
        invokeJSCallback(callbackID, Boolean.TRUE);
    }

    final class 11 implements LocationListener {
        11() {
        }

        @Override
        public final void onLocationChanged(Location location) {
            if (TJAdUnitJSBridge.d(TJAdUnitJSBridge.this) == null || TJAdUnitJSBridge.e(TJAdUnitJSBridge.this) == null) {
                if (TJAdUnitJSBridge.f(TJAdUnitJSBridge.this) != null && TJAdUnitJSBridge.g(TJAdUnitJSBridge.this) != null) {
                    TapjoyLog.d("TJAdUnitJSBridge", "stopping updates");
                    TJAdUnitJSBridge.f(TJAdUnitJSBridge.this).removeUpdates(TJAdUnitJSBridge.g(TJAdUnitJSBridge.this));
                    return;
                }
                return;
            }
            if (location != null) {
                HashMap map = new HashMap();
                map.put("lat", Double.valueOf(location.getLatitude()));
                map.put("long", Double.valueOf(location.getLongitude()));
                map.put("altitude", Double.valueOf(location.getAltitude()));
                map.put("timestamp", Long.valueOf(location.getTime()));
                map.put("speed", Float.valueOf(location.getSpeed()));
                map.put("course", Float.valueOf(location.getBearing()));
                TJAdUnitJSBridge.this.invokeJSAdunitMethod("locationUpdated", map);
            }
        }

        @Override
        public final void onProviderEnabled(String p) {
        }

        @Override
        public final void onProviderDisabled(String p) {
        }

        @Override
        public final void onStatusChanged(String p, int status, Bundle extras) {
        }
    }

    public void log(JSONObject json, String callbackID) {
        try {
            TapjoyLog.d("TJAdUnitJSBridge", "Logging message=" + json.getString("message"));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void openApp(JSONObject json, String callbackID) {
        try {
            this.c.startActivity(this.c.getPackageManager().getLaunchIntentForPackage(json.getString("bundle")));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    final class 12 implements Runnable {
        final JSONObject a;
        final String b;

        12(JSONObject jSONObject, String str) {
            this.a = jSONObject;
            this.b = str;
        }

        @Override
        public final void run() {
            try {
                if (Build.VERSION.SDK_INT >= 19) {
                    TJAdUnitJSBridge.e(TJAdUnitJSBridge.this).evaluateJavascript(this.a.getString("command"), null);
                } else {
                    TJAdUnitJSBridge.e(TJAdUnitJSBridge.this).loadUrl("javascript:" + this.a.getString("command"));
                }
                TJAdUnitJSBridge.this.invokeJSCallback(this.b, Boolean.TRUE);
            } catch (Exception e) {
                TJAdUnitJSBridge.this.invokeJSCallback(this.b, Boolean.FALSE);
            }
        }
    }

    @TargetApi(19)
    public void nativeEval(JSONObject json, String callbackID) {
        TapjoyUtil.runOnMainThread(new 12(json, callbackID));
    }

    public void present(JSONObject json, String callbackID) {
        try {
            Boolean.valueOf(false);
            boolean zValueOf = false;
            Boolean boolValueOf = Boolean.valueOf(json.getString("visible"));
            try {
                zValueOf = Boolean.valueOf(json.getString("transparent"));
            } catch (Exception e) {
            }
            try {
                this.customClose = Boolean.valueOf(json.getString("customClose")).booleanValue();
            } catch (Exception e2) {
            }
            new a(this.f).execute(boolValueOf, zValueOf);
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e3) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e3.printStackTrace();
        }
    }

    public void triggerEvent(JSONObject json, String callbackID) {
        if (this.e != null) {
            try {
                String string = json.getString("eventName");
                if (string.equals("start")) {
                    this.e.fireOnVideoStart();
                } else if (string.equals("complete")) {
                    this.e.fireOnVideoComplete();
                } else if (string.equals("error")) {
                    this.e.fireOnVideoError("Error while trying to play video.");
                }
            } catch (Exception e) {
                TapjoyLog.w("TJAdUnitJSBridge", "Unable to triggerEvent. No event name.");
            }
        }
    }

    public void invokeJSAdunitMethod(String methodName, Object... args) {
        this.a.callback(new ArrayList(Arrays.asList(args)), methodName, (String) null);
    }

    public void invokeJSAdunitMethod(String methodName, Map map) {
        this.a.callback(map, methodName, (String) null);
    }

    public void invokeJSCallback(String callbackID, Object... argArray) {
        if (ct.c(callbackID)) {
            TapjoyLog.d("TJAdUnitJSBridge", "invokeJSCallback -- no callbackID provided");
        } else {
            this.a.callback(new ArrayList(Arrays.asList(argArray)), "", callbackID);
        }
    }

    public void invokeJSCallback(String callbackID, Map map) {
        this.a.callback(map, "", callbackID);
    }

    public void flushMessageQueue() {
        this.a.flushMessageQueue();
    }

    public void setAllowRedirect(JSONObject json, String callbackID) {
        boolean z;
        try {
            z = json.getBoolean("enabled");
        } catch (Exception e) {
            z = true;
        }
        this.allowRedirect = z;
        invokeJSCallback(callbackID, Boolean.TRUE);
    }

    public void setAdUnitActivity(TJAdUnitActivity activity) {
        this.d = activity;
    }

    public void setSpinnerVisible(JSONObject json, String callbackID) {
        try {
            boolean visible = json.getBoolean("visible");
            String title = json.optString("title");
            String message = json.optString("message");
            TJAdUnitActivity tJAdUnitActivity = this.d;
            if (tJAdUnitActivity != null) {
                if (visible) {
                    this.g = ProgressDialog.show(tJAdUnitActivity, title, message);
                } else if (this.g != null) {
                    this.g.dismiss();
                }
                invokeJSCallback(callbackID, Boolean.TRUE);
                return;
            }
            TapjoyLog.d("TJAdUnitJSBridge", "Cannot setSpinnerVisible -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, Boolean.FALSE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void setCloseButtonVisible(JSONObject json, String callbackID) {
        try {
            TapjoyUtil.runOnMainThread(new 2(json.getBoolean("visible")));
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    final class 2 implements Runnable {
        final boolean a;

        2(boolean z) {
            this.a = z;
        }

        @Override
        public final void run() {
            TJAdUnitActivity tJAdUnitActivityH = TJAdUnitJSBridge.h(TJAdUnitJSBridge.this);
            if (tJAdUnitActivityH != null) {
                tJAdUnitActivityH.setCloseButtonVisibility(this.a);
            } else {
                TapjoyLog.d("TJAdUnitJSBridge", "Cannot setCloseButtonVisible -- TJAdUnitActivity is null");
            }
        }
    }

    public void shouldClose(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.d;
        try {
            Boolean.valueOf(false);
            if (Boolean.valueOf(json.getString("close")).booleanValue() && tJAdUnitActivity != null) {
                tJAdUnitActivity.finish();
            }
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.finish();
            }
            e.printStackTrace();
        }
        this.closeRequested = false;
    }

    public void setLoggingLevel(JSONObject json, String callbackID) {
        try {
            TapjoyAppSettings.getInstance().saveLoggingLevel(String.valueOf(json.getString("loggingLevel")));
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "setLoggingLevel exception " + e.getLocalizedMessage());
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void clearLoggingLevel(JSONObject json, String callbackID) {
        TapjoyAppSettings.getInstance().clearLoggingLevel();
    }

    public void attachVolumeListener(JSONObject json, String callbackID) {
        try {
            boolean z = json.getBoolean("attach");
            int iOptInt = json.optInt("interval", 500);
            if (iOptInt > 0) {
                this.e.attachVolumeListener(z, iOptInt);
                invokeJSCallback(callbackID, true);
            } else {
                TapjoyLog.d("TJAdUnitJSBridge", "Invalid `interval` value passed to attachVolumeListener(): interval=" + iOptInt);
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "attachVolumeListener exception " + e.toString());
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void initMoatVideoTracker(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.d;
        if (tJAdUnitActivity == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "Error from initMoatVideoTracker -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, false);
            return;
        }
        try {
            this.l = (ReactiveVideoTracker) MoatFactory.create(tJAdUnitActivity).createCustomTracker(new ReactiveVideoTrackerPlugin(json.getString("partnerCode")));
            if (this.m == null) {
                TapjoyLog.d("TJAdUnitJSBridge", "Initializing MOAT tracking events map");
                this.m = new HashMap();
                this.m.put("firstQuartile", MoatAdEventType.AD_EVT_FIRST_QUARTILE);
                this.m.put("midpoint", MoatAdEventType.AD_EVT_MID_POINT);
                this.m.put("thirdQuartile", MoatAdEventType.AD_EVT_THIRD_QUARTILE);
                this.m.put("complete", MoatAdEventType.AD_EVT_COMPLETE);
                this.m.put("paused", MoatAdEventType.AD_EVT_PAUSED);
                this.m.put("playing", MoatAdEventType.AD_EVT_PLAYING);
                this.m.put("start", MoatAdEventType.AD_EVT_START);
                this.m.put("stopped", MoatAdEventType.AD_EVT_STOPPED);
                this.m.put("skipped", MoatAdEventType.AD_EVT_SKIPPED);
                this.m.put("volumeChanged", MoatAdEventType.AD_EVT_VOLUME_CHANGE);
                this.m.put("enterFullScreen", MoatAdEventType.AD_EVT_ENTER_FULLSCREEN);
                this.m.put("exitFullScreen", MoatAdEventType.AD_EVT_EXIT_FULLSCREEN);
            }
            this.n = new Handler(Looper.getMainLooper());
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "initMoatVideoTracker exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    public void startMoatVideoTracker(JSONObject json, String callbackID) {
        try {
            Integer numValueOf = Integer.valueOf(json.getInt("videoLength"));
            HashMap map = new HashMap();
            JSONObject jSONObject = json.getJSONObject("adIds");
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            }
            this.n.post(new 3(map, numValueOf, callbackID));
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "startMoatVideoTracker exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    final class 3 implements Runnable {
        final Map a;
        final Integer b;
        final String c;

        3(Map map, Integer num, String str) {
            this.a = map;
            this.b = num;
            this.c = str;
        }

        @Override
        public final void run() {
            TJAdUnitJSBridge.this.invokeJSCallback(this.c, Boolean.valueOf(TJAdUnitJSBridge.i(TJAdUnitJSBridge.this) != null ? TJAdUnitJSBridge.i(TJAdUnitJSBridge.this).trackVideoAd(this.a, this.b, TJAdUnitJSBridge.e(TJAdUnitJSBridge.this)) : false));
        }
    }

    public void triggerMoatVideoEvent(JSONObject json, String callbackID) {
        try {
            Integer numValueOf = Integer.valueOf(json.getInt("currentVideoTime"));
            String string = json.getString("eventName");
            MoatAdEventType moatAdEventType = null;
            if (this.m != null) {
                moatAdEventType = (MoatAdEventType) this.m.get(string);
            }
            if (moatAdEventType == null) {
                TapjoyLog.d("TJAdUnitJSBridge", "eventName:" + string + " has no matching MOAT event");
                invokeJSCallback(callbackID, false);
            } else {
                TapjoyLog.d("TJAdUnitJSBridge", "Sending MOAT event: " + moatAdEventType);
                this.n.post(new 4(new MoatAdEvent(moatAdEventType, numValueOf)));
                invokeJSCallback(callbackID, true);
            }
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "triggerMoatVideoEvent exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    final class 4 implements Runnable {
        final MoatAdEvent a;

        4(MoatAdEvent moatAdEvent) {
            this.a = moatAdEvent;
        }

        @Override
        public final void run() {
            if (TJAdUnitJSBridge.i(TJAdUnitJSBridge.this) != null) {
                TJAdUnitJSBridge.i(TJAdUnitJSBridge.this).dispatchEvent(this.a);
            }
        }
    }

    public void disable() {
        this.k = false;
    }

    @TargetApi(11)
    class a extends AsyncTask {
        WebView a;

        @Override
        protected final Object doInBackground(Object[] objArr) {
            return (Boolean[]) objArr;
        }

        @Override
        protected final void onPostExecute(Object obj) {
            Boolean[] boolArr = (Boolean[]) obj;
            boolean zBooleanValue = boolArr[0].booleanValue();
            boolean zBooleanValue2 = boolArr[1].booleanValue();
            if (TJAdUnitJSBridge.d(TJAdUnitJSBridge.this) instanceof Activity) {
                TapjoyUtil.runOnMainThread(new 1(zBooleanValue, zBooleanValue2));
            } else {
                TapjoyLog.e("TJAdUnitJSBridge", "Unable to present offerwall. No Activity context provided.");
            }
        }

        public a(WebView webView) {
            this.a = webView;
        }

        final class 1 implements Runnable {
            final boolean a;
            final boolean b;

            1(boolean z, boolean z2) {
                this.a = z;
                this.b = z2;
            }

            @Override
            public final void run() {
                if (this.a) {
                    a.this.a.setVisibility(0);
                    if (this.b) {
                        if (a.this.a.getParent() instanceof RelativeLayout) {
                            ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(0);
                            ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(0);
                        }
                        if (Build.VERSION.SDK_INT >= 11) {
                            a.this.a.setLayerType(1, null);
                            return;
                        }
                        return;
                    }
                    if (a.this.a.getParent() instanceof RelativeLayout) {
                        ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(255);
                        ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(-1);
                    }
                    if (Build.VERSION.SDK_INT >= 11) {
                        a.this.a.setLayerType(0, null);
                        return;
                    }
                    return;
                }
                a.this.a.setVisibility(4);
                if (a.this.a.getParent() instanceof RelativeLayout) {
                    ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(0);
                    ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(0);
                }
            }
        }
    }

    public void onVideoReady(int videoDuration, int videoWidth, int videoHeight) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoReady");
        map.put("videoDuration", Integer.valueOf(videoDuration));
        map.put("videoWidth", Integer.valueOf(videoWidth));
        map.put("videoHeight", Integer.valueOf(videoHeight));
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoStarted(int currentTime) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoStart");
        map.put("currentTime", Integer.valueOf(currentTime));
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoProgress(int currentTime) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoProgress");
        map.put("currentTime", Integer.valueOf(currentTime));
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoPaused(int currentTime) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoPause");
        map.put("currentTime", Integer.valueOf(currentTime));
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoCompletion() {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoComplete");
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoInfo(String infoMessage) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoInfo");
        map.put("info", infoMessage);
        invokeJSAdunitMethod("videoEvent", map);
    }

    public void onVideoError(String errorMessage) {
        HashMap map = new HashMap();
        map.put("videoEventName", "videoError");
        invokeJSAdunitMethod("videoEvent", map);
    }
}
