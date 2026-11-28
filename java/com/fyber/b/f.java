package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;
import java.util.Map;

public final class f extends a {
    public static void a(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar) {
        if (Fyber.getConfigs().d()) {
            Fyber.getConfigs().a((Runnable) new f(cVar, aVar));
        } else {
            FyberLogger.d("BannerEventNetworkOperation", "It appears that Fyber SDK has not been started yet.");
        }
    }

    public static void a(@NonNull String str, @NonNull com.fyber.ads.a.a aVar) {
        if (Fyber.getConfigs().d()) {
            Fyber.getConfigs().a((Runnable) new f(str, aVar));
        } else {
            FyberLogger.d("BannerEventNetworkOperation", "It appears that Fyber SDK has not been started yet.");
        }
    }

    public static void a(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar, Map map) {
        if (Fyber.getConfigs().d()) {
            Fyber.getConfigs().a((Runnable) new f(cVar, aVar, map));
        } else {
            FyberLogger.d("BannerEventNetworkOperation", "It appears that Fyber SDK has not been started yet.");
        }
    }

    private f(com.fyber.ads.a.c cVar, com.fyber.ads.a.a aVar, Map map) {
        super(cVar, aVar);
        this.a = map;
    }

    private f(@NonNull String str, @NonNull com.fyber.ads.a.a aVar) {
        super(str, aVar);
    }

    private f(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar) {
        super(cVar, aVar);
    }

    @Override
    @NonNull
    protected final String b() {
        return "0";
    }

    @Override
    @NonNull
    protected final String c() {
        return "banner";
    }

    @Override
    protected final String d() {
        return com.fyber.utils.d.a("banner_tracking");
    }

    @Override
    protected final String e() {
        return "BannerEventNetworkOperation";
    }
}
