package com.fyber.cache;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.fyber.cache.internal.c;
import com.fyber.cache.internal.e;
import com.fyber.cache.internal.f;
import com.fyber.mediation.d;
import com.fyber.utils.FyberLogger;

public class CacheManager {
    private static CacheManager a = new CacheManager();
    private com.fyber.cache.internal.a c;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private f b = f.a;
    private e d = e.a;

    static e a(CacheManager cacheManager, e eVar) {
        cacheManager.d = eVar;
        return eVar;
    }

    static f a(CacheManager cacheManager) {
        return cacheManager.b;
    }

    static f a(CacheManager cacheManager, f fVar) {
        cacheManager.b = fVar;
        return fVar;
    }

    private CacheManager() {
    }

    public static CacheManager a() {
        return a;
    }

    public final void a(Context context) {
        new Thread(new a(this, context.getApplicationContext())).start();
    }

    public final com.fyber.cache.internal.a b() {
        return this.c;
    }

    public final f c() {
        return this.b;
    }

    public final e d() {
        return this.d;
    }

    public final void a(com.fyber.cache.internal.a aVar) {
        this.c = aVar;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final Uri a(String str, Context context) {
        Uri uriBuild;
        FyberLogger.i("FybCacheManager", "Getting URI for URL - " + str);
        c cVarA = a.b.a(str);
        if (cVarA != null && cVarA.c() == 2 && cVarA.a().exists()) {
            uriBuild = Uri.fromFile(cVarA.a());
        } else {
            this.g = true;
            c(context);
            uriBuild = Uri.parse(str);
            if (uriBuild.isRelative() || (Build.VERSION.SDK_INT == 10 && uriBuild.getScheme().equals("https"))) {
                uriBuild = uriBuild.buildUpon().scheme("http").build();
            }
        }
        FyberLogger.i("FybCacheManager", "URI = " + uriBuild);
        return uriBuild;
    }

    public static void startPrecaching(Context context) {
        resumeDownloads(context);
        d.a.a();
    }

    public static void resumeDownloads(Context context) {
        a.f = false;
        a.d(context);
    }

    public static void pauseDownloads(Context context) {
        a.f = true;
        a.c(context);
    }

    public final boolean e() {
        return this.f || this.g;
    }

    public final void b(Context context) {
        this.g = false;
        d(context);
    }

    private void c(Context context) {
        if (this.e) {
            Context applicationContext = context.getApplicationContext();
            FyberLogger.i("FybCacheManager", "The download service is running, let's cancel current downloads");
            Intent intent = new Intent(applicationContext, (Class<?>) CacheVideoDownloadService.class);
            intent.putExtra("action.to.perform", 10);
            applicationContext.startService(intent);
        }
    }

    private void d(Context context) {
        if (this.e) {
            Context applicationContext = context.getApplicationContext();
            Intent intent = new Intent(applicationContext, (Class<?>) CacheVideoDownloadService.class);
            intent.putExtra("action.to.perform", 20);
            applicationContext.startService(intent);
        }
    }
}
