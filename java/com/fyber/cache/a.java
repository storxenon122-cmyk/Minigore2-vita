package com.fyber.cache;

import android.content.Context;
import android.content.Intent;
import com.fyber.cache.internal.e;
import com.fyber.cache.internal.f;
import com.fyber.utils.FyberLogger;

final class a implements Runnable {
    final Context a;
    final CacheManager b;

    a(CacheManager cacheManager, Context context) {
        this.b = cacheManager;
        this.a = context;
    }

    @Override
    public final void run() {
        if (CacheManager.a(this.b).equals(f.a)) {
            CacheManager.a(this.b, new f(this.a));
            CacheManager.a(this.b, new e(this.a));
        }
        if (CacheManager.a(this.b).c()) {
            this.a.startService(new Intent(this.a, (Class<?>) CacheVideoDownloadService.class));
        } else {
            FyberLogger.i("FybCacheManager", "Cache is not enabled.");
        }
    }
}
