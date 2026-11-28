package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;

public final class k extends a {
    public static void a(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar) {
        if (Fyber.getConfigs().d()) {
            Fyber.getConfigs().a((Runnable) new k(cVar, aVar));
        } else {
            FyberLogger.d("InterstitialEventNetworkOperation", "It appears that Fyber SDK has not been started yet.");
        }
    }

    public static void a(@NonNull String str, @NonNull com.fyber.ads.a.a aVar) {
        if (Fyber.getConfigs().d()) {
            Fyber.getConfigs().a((Runnable) new k(str, aVar));
        } else {
            FyberLogger.d("InterstitialEventNetworkOperation", "It appears that Fyber SDK has not been started yet.");
        }
    }

    private k(@NonNull String str, @NonNull com.fyber.ads.a.a aVar) {
        super(str, aVar);
    }

    private k(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar) {
        super(cVar, aVar);
    }

    @Override
    protected final String d() {
        return com.fyber.utils.d.a("tracker");
    }

    @Override
    protected final String e() {
        return "InterstitialEventNetworkOperation";
    }

    @Override
    @NonNull
    protected final String b() {
        return "0";
    }

    @Override
    @NonNull
    protected final String c() {
        return "interstitial";
    }
}
