package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.internal.zzgr;
import com.google.android.gms.internal.zzqe;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzpo {
    public static final Handler zzXC = new zzpl(Looper.getMainLooper());
    private String zzIA;
    private zzji zzTy;
    private final Object zzrJ = new Object();
    private boolean zzXD = true;
    private boolean zzXE = false;

    class 1 implements zzgr.zza {
        final List zzXF;
        final zzgr zzXG;
        final Context zztf;

        1(zzpo zzpoVar, List list, zzgr zzgrVar, Context context) {
            this.zzXF = list;
            this.zzXG = zzgrVar;
            this.zztf = context;
        }

        @Override
        public void zzfJ() {
            for (String str : this.zzXF) {
                String strValueOf = String.valueOf(str);
                zzpk.zzbg(strValueOf.length() != 0 ? "Pinging url: ".concat(strValueOf) : new String("Pinging url: "));
                this.zzXG.mayLaunchUrl(Uri.parse(str), null, null);
            }
            this.zzXG.zzd((Activity) this.zztf);
        }

        @Override
        public void zzfK() {
        }
    }

    class 2 implements Runnable {
        final Context zztf;

        2(Context context) {
            this.zztf = context;
        }

        @Override
        public void run() {
            synchronized (zzpo.zza(zzpo.this)) {
                zzpo.zza(zzpo.this, zzpo.this.zzL(this.zztf));
                zzpo.zza(zzpo.this).notifyAll();
            }
        }
    }

    class 3 implements zzqe.zza {
        final String zzXI;
        final Context zztf;

        3(zzpo zzpoVar, Context context, String str) {
            this.zztf = context;
            this.zzXI = str;
        }

        @Override
        public void zzu(String str) {
            com.google.android.gms.ads.internal.zzw.zzcM().zzf(this.zztf, this.zzXI, str);
        }
    }

    private final class zza extends BroadcastReceiver {
        private zza() {
        }

        zza(zzpo zzpoVar, 1 r2) {
            this();
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                zzpo.zza(zzpo.this, true);
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                zzpo.zza(zzpo.this, false);
            }
        }
    }

    static Object zza(zzpo zzpoVar) {
        return zzpoVar.zzrJ;
    }

    static String zza(zzpo zzpoVar, String str) {
        zzpoVar.zzIA = str;
        return str;
    }

    private JSONArray zza(Collection collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zza(jSONArray, it.next());
        }
        return jSONArray;
    }

    private void zza(JSONArray jSONArray, Object obj) throws JSONException {
        if (obj instanceof Bundle) {
            jSONArray.put(zzi((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONArray.put(zzQ((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            jSONArray.put(zza((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONArray.put(zza((Object[]) obj));
        } else {
            jSONArray.put(obj);
        }
    }

    private void zza(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (obj instanceof Bundle) {
            jSONObject.put(str, zzi((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONObject.put(str, zzQ((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            if (str == null) {
                str = "null";
            }
            jSONObject.put(str, zza((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONObject.put(str, zza(Arrays.asList((Object[]) obj)));
        } else {
            jSONObject.put(str, obj);
        }
    }

    private boolean zza(KeyguardManager keyguardManager) {
        if (keyguardManager == null) {
            return false;
        }
        return keyguardManager.inKeyguardRestrictedInputMode();
    }

    private boolean zza(PowerManager powerManager) {
        return powerManager == null || powerManager.isScreenOn();
    }

    static boolean zza(zzpo zzpoVar, boolean z) {
        zzpoVar.zzXD = z;
        return z;
    }

    public static void zzb(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            runnable.run();
        } else {
            zzpn.zza(runnable);
        }
    }

    private JSONObject zzi(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            zza(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    private boolean zzi(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return false;
        }
        return powerManager.isScreenOn();
    }

    private Bitmap zzq(@NonNull View view) {
        Bitmap bitmapCreateBitmap;
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width == 0 || height == 0) {
                zzpk.zzbh("Width or height of view is zero");
                bitmapCreateBitmap = null;
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                view.layout(0, 0, width, height);
                view.draw(canvas);
            }
            return bitmapCreateBitmap;
        } catch (RuntimeException e) {
            zzpk.zzb("Fail to capture the webview", e);
            return null;
        }
    }

    private Bitmap zzr(@NonNull View view) {
        Bitmap bitmapCreateBitmap;
        RuntimeException e;
        boolean zIsDrawingCacheEnabled;
        try {
            zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
            view.setDrawingCacheEnabled(true);
            Bitmap drawingCache = view.getDrawingCache();
            bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
        } catch (RuntimeException e2) {
            bitmapCreateBitmap = null;
            e = e2;
        }
        try {
            view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        } catch (RuntimeException e3) {
            e = e3;
            zzpk.zzb("Fail to capture the web view", e);
        }
        return bitmapCreateBitmap;
    }

    public void runOnUiThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            zzXC.post(runnable);
        }
    }

    public boolean zzJ(Context context) {
        boolean z;
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null) {
            zzpk.zzbh("Could not find com.google.android.gms.ads.AdActivity, please make sure it is declared in AndroidManifest.xml.");
            return false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 16) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboard"));
            z = false;
        } else {
            z = true;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 32) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboardHidden"));
            z = false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 128) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "orientation"));
            z = false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 256) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenLayout"));
            z = false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 512) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "uiMode"));
            z = false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 1024) == 0) {
            zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenSize"));
            z = false;
        }
        if ((resolveInfoResolveActivity.activityInfo.configChanges & 2048) != 0) {
            return z;
        }
        zzpk.zzbh(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "smallestScreenSize"));
        return false;
    }

    public boolean zzK(Context context) {
        if (this.zzXE) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.getApplicationContext().registerReceiver(new zza(this, null), intentFilter);
        this.zzXE = true;
        return true;
    }

    protected String zzL(Context context) {
        try {
            return new WebView(context).getSettings().getUserAgentString();
        } catch (Exception e) {
            return zzkK();
        }
    }

    public AlertDialog.Builder zzM(Context context) {
        return new AlertDialog.Builder(context);
    }

    public zzfv zzN(Context context) {
        return new zzfv(context);
    }

    public String zzO(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return null;
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && runningTaskInfo.topActivity != null) {
                return runningTaskInfo.topActivity.getClassName();
            }
        } catch (Exception e) {
        }
        return null;
    }

    public boolean zzP(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null) {
                return false;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || !zzi(context)) {
                        break;
                        break;
                        break;
                    }
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public android.graphics.Bitmap zzQ(android.content.Context r4) {
        throw new UnsupportedOperationException("Method not generated: com.google.android.gms.internal.zzpo.zzQ(android.content.Context):android.graphics.Bitmap");
    }

    public JSONObject zzQ(Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                zza(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e) {
            String strValueOf = String.valueOf(e.getMessage());
            throw new JSONException(strValueOf.length() != 0 ? "Could not convert map to JSON: ".concat(strValueOf) : new String("Could not convert map to JSON: "));
        }
    }

    public AudioManager zzR(Context context) {
        return (AudioManager) context.getSystemService("audio");
    }

    public float zzS(Context context) {
        AudioManager audioManagerZzR = zzR(context);
        if (audioManagerZzR == null) {
            return 0.0f;
        }
        int streamMaxVolume = audioManagerZzR.getStreamMaxVolume(3);
        int streamVolume = audioManagerZzR.getStreamVolume(3);
        if (streamMaxVolume != 0) {
            return streamVolume / streamMaxVolume;
        }
        return 0.0f;
    }

    public int zzT(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return 0;
        }
        return applicationInfo.targetSdkVersion;
    }

    public boolean zzU(Context context) {
        try {
            context.getClassLoader().loadClass(ClientApi.class.getName());
            return false;
        } catch (ClassNotFoundException e) {
            return true;
        } catch (Throwable th) {
            zzpk.zzb("Error loading class.", th);
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "AdUtil.isLiteSdk");
            return false;
        }
    }

    public Bundle zzV(Context context) {
        zzde zzdeVarZzH = com.google.android.gms.ads.internal.zzw.zzcQ().zzH(context);
        if (zzdeVarZzH == null) {
            return null;
        }
        return zza(zzdeVarZzH);
    }

    public Uri zza(Uri uri, String str, String str2) throws UnsupportedOperationException {
        return zzc(uri.toString(), str, str2);
    }

    public Bundle zza(zzde zzdeVar) {
        String str;
        String strZzko;
        String strZzkp;
        if (zzdeVar == null) {
            return null;
        }
        if (!((Boolean) zzgd.zzCi.get()).booleanValue() && !((Boolean) zzgd.zzCk.get()).booleanValue()) {
            return null;
        }
        if (com.google.android.gms.ads.internal.zzw.zzcQ().zzkg() && com.google.android.gms.ads.internal.zzw.zzcQ().zzkh()) {
            return null;
        }
        if (zzdeVar.zzen()) {
            zzdeVar.wakeup();
        }
        zzdb zzdbVarZzel = zzdeVar.zzel();
        if (zzdbVarZzel != null) {
            String strZzea = zzdbVarZzel.zzea();
            String strZzeb = zzdbVarZzel.zzeb();
            String strZzec = zzdbVarZzel.zzec();
            if (strZzea != null) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zzaU(strZzea);
            }
            if (strZzec != null) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zzaV(strZzec);
                strZzko = strZzea;
                str = strZzeb;
                strZzkp = strZzec;
            } else {
                strZzko = strZzea;
                str = strZzeb;
                strZzkp = strZzec;
            }
        } else {
            str = null;
            strZzko = com.google.android.gms.ads.internal.zzw.zzcQ().zzko();
            strZzkp = com.google.android.gms.ads.internal.zzw.zzcQ().zzkp();
        }
        Bundle bundle = new Bundle(1);
        if (strZzkp != null && ((Boolean) zzgd.zzCk.get()).booleanValue() && !com.google.android.gms.ads.internal.zzw.zzcQ().zzkh()) {
            bundle.putString("v_fp_vertical", strZzkp);
        }
        if (strZzko != null && ((Boolean) zzgd.zzCi.get()).booleanValue() && !com.google.android.gms.ads.internal.zzw.zzcQ().zzkg()) {
            bundle.putString("fingerprint", strZzko);
            if (!strZzko.equals(str)) {
                bundle.putString("v_fp", str);
            }
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    public DisplayMetrics zza(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public PopupWindow zza(View view, int i, int i2, boolean z) {
        return new PopupWindow(view, i, i2, z);
    }

    public String zza(Context context, View view, zzeg zzegVar) {
        if (!((Boolean) zzgd.zzCz.get()).booleanValue()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", zzegVar.width);
            jSONObject2.put("height", zzegVar.height);
            jSONObject.put("size", jSONObject2);
            jSONObject.put("activity", zzO(context));
            if (!zzegVar.zzzz) {
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    Object parent = view.getParent();
                    if (parent != null) {
                        int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", parent.getClass().getName());
                        jSONObject3.put("index_of_child", iIndexOfChild);
                        jSONArray.put(jSONObject3);
                    }
                    view = (parent == null || !(parent instanceof View)) ? null : (View) parent;
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("parents", jSONArray);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            zzpk.zzc("Fail to get view hierarchy json", e);
            return null;
        }
    }

    public String zza(Context context, zzaw zzawVar, String str, View view) {
        if (zzawVar == null) {
            return str;
        }
        try {
            Uri uriZza = Uri.parse(str);
            if (zzawVar.zzd(uriZza)) {
                uriZza = zzawVar.zza(uriZza, context, view);
            }
            return uriZza.toString();
        } catch (Exception e) {
            return str;
        }
    }

    public String zza(zzqw zzqwVar, String str) {
        return zza(zzqwVar.getContext(), zzqwVar.zzlx(), str, zzqwVar.getView());
    }

    public String zza(InputStreamReader inputStreamReader) throws IOException {
        StringBuilder sb = new StringBuilder(8192);
        char[] cArr = new char[2048];
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (i == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i);
        }
    }

    public Map zza(View view, WindowManager windowManager) {
        DisplayMetrics displayMetricsZza = zza(windowManager);
        int i = displayMetricsZza.widthPixels;
        int i2 = displayMetricsZza.heightPixels;
        int[] iArr = new int[2];
        HashMap map = new HashMap();
        view.getLocationInWindow(iArr);
        map.put("xInPixels", Integer.valueOf(iArr[0]));
        map.put("yInPixels", Integer.valueOf(iArr[1]));
        map.put("windowWidthInPixels", Integer.valueOf(i));
        map.put("windowHeightInPixels", Integer.valueOf(i2));
        return map;
    }

    JSONArray zza(Object[] objArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            zza(jSONArray, obj);
        }
        return jSONArray;
    }

    public void zza(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public void zza(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
    }

    @TargetApi(18)
    public void zza(Context context, Uri uri) {
        try {
            Bundle bundle = new Bundle();
            if (((Boolean) zzgd.zzFj.get()).booleanValue() && com.google.android.gms.common.util.zzt.zzzk()) {
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            }
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(new Intent("android.intent.action.VIEW", uri).putExtras(bundle));
            String strValueOf = String.valueOf(uri.toString());
            zzpk.zzbf(new StringBuilder(String.valueOf(strValueOf).length() + 26).append("Opening ").append(strValueOf).append(" in a new browser.").toString());
        } catch (ActivityNotFoundException e) {
            zzpk.zzb("No browser is found.", e);
        }
    }

    public void zza(Context context, String str, WebSettings webSettings) {
        webSettings.setUserAgentString(zzu(context, str));
    }

    public void zza(Context context, @Nullable String str, String str2, Bundle bundle, boolean z) {
        if (z) {
            bundle.putString("device", com.google.android.gms.ads.internal.zzw.zzcM().zzkN());
            bundle.putString("eids", TextUtils.join(",", zzgd.zzfs()));
        }
        zzel.zzeT().zza(context, str, str2, bundle, z, new 3(this, context, str));
    }

    public void zza(Context context, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            new zzpy(context, str, (String) it.next()).zziP();
        }
    }

    public void zza(Context context, String str, boolean z, HttpURLConnection httpURLConnection) {
        zza(context, str, z, httpURLConnection, false);
    }

    public void zza(Context context, String str, boolean z, HttpURLConnection httpURLConnection, boolean z2) {
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setInstanceFollowRedirects(z);
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setRequestProperty("User-Agent", zzu(context, str));
        httpURLConnection.setUseCaches(z2);
    }

    public void zza(Context context, List list) {
        if ((context instanceof Activity) && !TextUtils.isEmpty(zzbya.zzcC((Activity) context))) {
            if (list == null) {
                zzpk.v("Cannot ping urls: empty list.");
            } else {
                if (!zzgr.zzo(context)) {
                    zzpk.v("Cannot ping url because custom tabs is not supported");
                    return;
                }
                zzgr zzgrVar = new zzgr();
                zzgrVar.zza(new 1(this, list, zzgrVar, context));
                zzgrVar.zze((Activity) context);
            }
        }
    }

    public void zza(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            new zzpy((String) it.next(), str).zziP();
        }
    }

    @TargetApi(24)
    public boolean zza(Activity activity, Configuration configuration) {
        zzqe zzqeVarZzeT = zzel.zzeT();
        int iZzb = zzqeVarZzeT.zzb(activity, configuration.screenHeightDp);
        int iZzb2 = zzqeVarZzeT.zzb(activity, configuration.screenWidthDp);
        DisplayMetrics displayMetricsZza = zza((WindowManager) activity.getApplicationContext().getSystemService("window"));
        int i = displayMetricsZza.heightPixels;
        int i2 = displayMetricsZza.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int iIntValue = ((Integer) zzgd.zzFs.get()).intValue() * ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d));
        return zzb(i, dimensionPixelSize + iZzb, iIntValue) && zzb(i2, iZzb2, iIntValue);
    }

    public boolean zza(View view, Context context) {
        KeyguardManager keyguardManager = null;
        Context applicationContext = context.getApplicationContext();
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return zza(view, powerManager, keyguardManager);
    }

    public boolean zza(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        return view.getVisibility() == 0 && view.isShown() && zza(powerManager) && (com.google.android.gms.ads.internal.zzw.zzcM().zzkJ() || !zza(keyguardManager)) && (!((Boolean) zzgd.zzDs.get()).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect()));
    }

    public boolean zza(ClassLoader classLoader, Class cls, String str) {
        try {
            return cls.isAssignableFrom(Class.forName(str, false, classLoader));
        } catch (Throwable th) {
            return false;
        }
    }

    public String zzaX(String str) {
        return Uri.parse(str).buildUpon().query(null).build().toString();
    }

    public int zzaY(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            String strValueOf = String.valueOf(e);
            zzpk.zzbh(new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Could not parse value:").append(strValueOf).toString());
            return 0;
        }
    }

    public boolean zzaZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)");
    }

    public String zzb(String str, Map map) {
        for (String str2 : map.keySet()) {
            str = str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", str2), String.format("$1%s$2", Uri.encode((String) map.get(str2))));
        }
        return str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "[^@]+"), String.format("$1%s$2", "")).replaceAll("@@", "@");
    }

    public void zzb(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
    }

    public void zzb(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (Throwable th) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public void zzb(Context context, String str, String str2, Bundle bundle, boolean z) {
        if (((Boolean) zzgd.zzDx.get()).booleanValue()) {
            zza(context, str, str2, bundle, z);
        }
    }

    boolean zzb(int i, int i2, int i3) {
        return Math.abs(i - i2) <= i3;
    }

    public Uri zzc(String str, String str2, String str3) throws UnsupportedOperationException {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        return iIndexOf != -1 ? Uri.parse(str.substring(0, iIndexOf + 1) + str2 + "=" + str3 + "&" + str.substring(iIndexOf + 1)) : Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
    }

    public float zzcq() {
        com.google.android.gms.ads.internal.zzq zzqVarZzcp = com.google.android.gms.ads.internal.zzw.zzdg().zzcp();
        if (zzqVarZzcp == null || !zzqVarZzcp.zzcr()) {
            return 1.0f;
        }
        return zzqVarZzcp.zzcq();
    }

    public boolean zzcs() {
        com.google.android.gms.ads.internal.zzq zzqVarZzcp = com.google.android.gms.ads.internal.zzw.zzdg().zzcp();
        if (zzqVarZzcp != null) {
            return zzqVarZzcp.zzcs();
        }
        return false;
    }

    public zzji zzd(Context context, zzqh zzqhVar) {
        zzji zzjiVar;
        synchronized (this.zzrJ) {
            if (this.zzTy == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.zzTy = new zzji(context, zzqhVar, (String) zzgd.zzBh.get());
            }
            zzjiVar = this.zzTy;
        }
        return zzjiVar;
    }

    public boolean zze(Context context, String str, String str2) {
        return zzadg.zzbi(context).checkPermission(str2, str) == 0;
    }

    public void zzf(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        zza(context, str, arrayList);
    }

    public Map zzg(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : com.google.android.gms.ads.internal.zzw.zzcO().zzh(uri)) {
            map.put(str, uri.getQueryParameter(str));
        }
        return map;
    }

    public void zzg(Context context, String str, String str2) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
            fileOutputStreamOpenFileOutput.write(str2.getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Exception e) {
            zzpk.zzb("Error writing to file in internal storage.", e);
        }
    }

    public int[] zzh(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(16908290)) == null) ? zzkO() : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    public int[] zzi(Activity activity) {
        int[] iArrZzh = zzh(activity);
        return new int[]{zzel.zzeT().zzc(activity, iArrZzh[0]), zzel.zzeT().zzc(activity, iArrZzh[1])};
    }

    public int[] zzj(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(16908290)) == null) ? zzkO() : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
    }

    public int[] zzk(Activity activity) {
        int[] iArrZzj = zzj(activity);
        return new int[]{zzel.zzeT().zzc(activity, iArrZzj[0]), zzel.zzeT().zzc(activity, iArrZzj[1])};
    }

    public boolean zzkJ() {
        return this.zzXD;
    }

    String zzkK() {
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("Mozilla/5.0 (Linux; U; Android");
        if (Build.VERSION.RELEASE != null) {
            stringBuffer.append(" ").append(Build.VERSION.RELEASE);
        }
        stringBuffer.append("; ").append(Locale.getDefault());
        if (Build.DEVICE != null) {
            stringBuffer.append("; ").append(Build.DEVICE);
            if (Build.DISPLAY != null) {
                stringBuffer.append(" Build/").append(Build.DISPLAY);
            }
        }
        stringBuffer.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return stringBuffer.toString();
    }

    public String zzkL() {
        return UUID.randomUUID().toString();
    }

    public String zzkM() {
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        String string = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                string = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException e) {
            }
        }
        return string;
    }

    public String zzkN() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        return str2.startsWith(str) ? str2 : new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length()).append(str).append(" ").append(str2).toString();
    }

    protected int[] zzkO() {
        return new int[]{0, 0};
    }

    public Bundle zzkP() {
        Bundle bundle = new Bundle();
        try {
            if (((Boolean) zzgd.zzBL.get()).booleanValue()) {
                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                Debug.getMemoryInfo(memoryInfo);
                bundle.putParcelable("debug_memory_info", memoryInfo);
            }
            if (((Boolean) zzgd.zzBM.get()).booleanValue()) {
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free_memory", runtime.freeMemory());
                bundle.putLong("runtime_max_memory", runtime.maxMemory());
                bundle.putLong("runtime_total_memory", runtime.totalMemory());
            }
            bundle.putInt("web_view_count", com.google.android.gms.ads.internal.zzw.zzcQ().zzkD());
        } catch (Exception e) {
            zzpk.zzc("Unable to gather memory stats", e);
        }
        return bundle;
    }

    public Bitmap zzp(View view) {
        view.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    public int zzs(@Nullable View view) {
        if (view == null) {
            return -1;
        }
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof AdapterView)) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return -1;
        }
        return ((AdapterView) parent).getPositionForView(view);
    }

    public String zzu(Context context, String str) {
        String strZzkK;
        synchronized (this.zzrJ) {
            if (this.zzIA != null) {
                strZzkK = this.zzIA;
            } else if (str == null) {
                strZzkK = zzkK();
            } else {
                try {
                    this.zzIA = com.google.android.gms.ads.internal.zzw.zzcO().getDefaultUserAgent(context);
                } catch (Exception e) {
                }
                if (TextUtils.isEmpty(this.zzIA)) {
                    if (zzel.zzeT().zzlj()) {
                        this.zzIA = zzL(context);
                    } else {
                        this.zzIA = null;
                        zzXC.post(new 2(context));
                        while (this.zzIA == null) {
                            try {
                                this.zzrJ.wait();
                            } catch (InterruptedException e2) {
                                this.zzIA = zzkK();
                                String strValueOf = String.valueOf(this.zzIA);
                                zzpk.zzbh(strValueOf.length() != 0 ? "Interrupted, use default user agent: ".concat(strValueOf) : new String("Interrupted, use default user agent: "));
                            }
                        }
                    }
                }
                String strValueOf2 = String.valueOf(this.zzIA);
                this.zzIA = new StringBuilder(String.valueOf(strValueOf2).length() + 11 + String.valueOf(str).length()).append(strValueOf2).append(" (Mobile; ").append(str).append(")").toString();
                strZzkK = this.zzIA;
            }
        }
        return strZzkK;
    }

    public String zzv(Context context, String str) {
        try {
            return new String(com.google.android.gms.common.util.zzp.zza((InputStream) context.openFileInput(str), true), "UTF-8");
        } catch (IOException e) {
            zzpk.zzb("Error reading from internal storage.", e);
            return "";
        }
    }
}
