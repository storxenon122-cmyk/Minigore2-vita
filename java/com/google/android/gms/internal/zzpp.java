package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;

@zzme
@TargetApi(8)
public class zzpp {

    @TargetApi(9)
    public static class zza extends zzpp {
        public zza() {
            super(null);
        }

        @Override
        public boolean zza(DownloadManager.Request request) {
            request.setShowRunningNotification(true);
            return true;
        }

        @Override
        public int zzkQ() {
            return 6;
        }

        @Override
        public int zzkR() {
            return 7;
        }
    }

    @TargetApi(11)
    public static class zzb extends zza {

        class 1 implements Callable<Boolean> {
            final WebSettings zzXJ;
            final Context zztf;

            1(zzb zzbVar, Context context, WebSettings webSettings) {
                this.zztf = context;
                this.zzXJ = webSettings;
            }

            @Override
            public Boolean call() {
                if (this.zztf.getCacheDir() != null) {
                    this.zzXJ.setAppCachePath(this.zztf.getCacheDir().getAbsolutePath());
                    this.zzXJ.setAppCacheMaxSize(0L);
                    this.zzXJ.setAppCacheEnabled(true);
                }
                this.zzXJ.setDatabasePath(this.zztf.getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath());
                this.zzXJ.setDatabaseEnabled(true);
                this.zzXJ.setDomStorageEnabled(true);
                this.zzXJ.setDisplayZoomControls(false);
                this.zzXJ.setBuiltInZoomControls(true);
                this.zzXJ.setSupportZoom(true);
                this.zzXJ.setAllowContentAccess(false);
                return true;
            }
        }

        @Override
        public boolean zza(DownloadManager.Request request) {
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            return true;
        }

        @Override
        public boolean zza(Context context, WebSettings webSettings) {
            super.zza(context, webSettings);
            return ((Boolean) zzqb.zzb(new 1(this, context, webSettings))).booleanValue();
        }

        @Override
        public boolean zza(Window window) {
            window.setFlags(16777216, 16777216);
            return true;
        }

        @Override
        public zzqx zzb(zzqw zzqwVar, boolean z) {
            return new zzre(zzqwVar, z);
        }

        @Override
        public Set zzh(Uri uri) {
            return uri.getQueryParameterNames();
        }

        @Override
        public WebChromeClient zzn(zzqw zzqwVar) {
            return new zzrd(zzqwVar);
        }

        @Override
        public boolean zzt(View view) {
            view.setLayerType(0, null);
            return true;
        }

        @Override
        public boolean zzu(View view) {
            view.setLayerType(1, null);
            return true;
        }
    }

    @TargetApi(14)
    public static class zzc extends zzb {
        @Override
        public String zza(SslError sslError) {
            return sslError.getUrl();
        }

        @Override
        public WebChromeClient zzn(zzqw zzqwVar) {
            return new zzrf(zzqwVar);
        }
    }

    @TargetApi(17)
    public static class zzd extends zzf {
        @Override
        public String getDefaultUserAgent(Context context) {
            return zzqc.zzld().zzac(context);
        }

        @Override
        public void zzW(Context context) {
            zzqc.zzld().zzab(context);
            com.google.android.gms.ads.internal.zzw.zzcQ().zzkB();
        }

        @Override
        public Drawable zza(Context context, Bitmap bitmap, boolean z, float f) {
            if (!z || f <= 0.0f || f > 25.0f) {
                return new BitmapDrawable(context.getResources(), bitmap);
            }
            try {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                RenderScript renderScriptCreate = RenderScript.create(context);
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                scriptIntrinsicBlurCreate.setRadius(f);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
            } catch (RuntimeException e) {
                return new BitmapDrawable(context.getResources(), bitmap);
            }
        }

        @Override
        public boolean zza(Context context, WebSettings webSettings) {
            super.zza(context, webSettings);
            webSettings.setMediaPlaybackRequiresUserGesture(false);
            return true;
        }
    }

    @TargetApi(18)
    public static class zze extends zzd {
        @Override
        public boolean isAttachedToWindow(View view) {
            return super.isAttachedToWindow(view) || view.getWindowId() != null;
        }

        @Override
        public int zzkS() {
            return 14;
        }
    }

    @TargetApi(16)
    public static class zzf extends zzc {
        @Override
        public void zza(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        @Override
        public void zza(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        @Override
        public boolean zza(Context context, WebSettings webSettings) {
            super.zza(context, webSettings);
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
            return true;
        }

        @Override
        public void zzb(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            Window window = activity.getWindow();
            if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
                return;
            }
            zza(window.getDecorView().getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    @TargetApi(19)
    public static class zzg extends zze {
        @Override
        public boolean isAttachedToWindow(View view) {
            return view.isAttachedToWindow();
        }

        @Override
        public ViewGroup.LayoutParams zzkT() {
            return new ViewGroup.LayoutParams(-1, -1);
        }
    }

    @TargetApi(21)
    public static class zzh extends zzg {
        @Override
        public CookieManager zzX(Context context) {
            try {
                return CookieManager.getInstance();
            } catch (Exception e) {
                zzpk.zzb("Failed to obtain CookieManager.", e);
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "ApiLevelUtil.getCookieManager");
                return null;
            }
        }

        @Override
        public zzqx zzb(zzqw zzqwVar, boolean z) {
            return new zzrh(zzqwVar, z);
        }
    }

    private zzpp() {
    }

    zzpp(1 r1) {
        this();
    }

    public static zzpp zzaj(int i) {
        return i >= 21 ? new zzh() : i >= 19 ? new zzg() : i >= 18 ? new zze() : i >= 17 ? new zzd() : i >= 16 ? new zzf() : i >= 14 ? new zzc() : i >= 11 ? new zzb() : i >= 9 ? new zza() : new zzpp();
    }

    public String getDefaultUserAgent(Context context) {
        return "";
    }

    public boolean isAttachedToWindow(View view) {
        return (view.getWindowToken() == null && view.getWindowVisibility() == 8) ? false : true;
    }

    public void zzW(Context context) {
        com.google.android.gms.ads.internal.zzw.zzcQ().zzkB();
    }

    public CookieManager zzX(Context context) {
        try {
            CookieSyncManager.createInstance(context);
            return CookieManager.getInstance();
        } catch (Exception e) {
            zzpk.zzb("Failed to obtain CookieManager.", e);
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }

    public Drawable zza(Context context, Bitmap bitmap, boolean z, float f) {
        return new BitmapDrawable(context.getResources(), bitmap);
    }

    public String zza(SslError sslError) {
        return "";
    }

    public void zza(View view, Drawable drawable) {
        view.setBackgroundDrawable(drawable);
    }

    public void zza(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
    }

    public boolean zza(DownloadManager.Request request) {
        return false;
    }

    public boolean zza(Context context, WebSettings webSettings) {
        return false;
    }

    public boolean zza(Window window) {
        return false;
    }

    public zzqx zzb(zzqw zzqwVar, boolean z) {
        return new zzqx(zzqwVar, z);
    }

    public void zzb(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        zza(window.getDecorView().getViewTreeObserver(), onGlobalLayoutListener);
    }

    public Set zzh(Uri uri) {
        String encodedQuery;
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            do {
                int iIndexOf = encodedQuery.indexOf(38, i);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
                i = iIndexOf + 1;
            } while (i < encodedQuery.length());
            return Collections.unmodifiableSet(linkedHashSet);
        }
        return Collections.emptySet();
    }

    public int zzkQ() {
        return 0;
    }

    public int zzkR() {
        return 1;
    }

    public int zzkS() {
        return 5;
    }

    public ViewGroup.LayoutParams zzkT() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    public boolean zzl(zzqw zzqwVar) {
        if (zzqwVar == null) {
            return false;
        }
        zzqwVar.onPause();
        return true;
    }

    public boolean zzm(zzqw zzqwVar) {
        if (zzqwVar == null) {
            return false;
        }
        zzqwVar.onResume();
        return true;
    }

    public WebChromeClient zzn(zzqw zzqwVar) {
        return null;
    }

    public boolean zzt(View view) {
        return false;
    }

    public boolean zzu(View view) {
        return false;
    }
}
