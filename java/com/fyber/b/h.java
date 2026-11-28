package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public final class h extends c<com.fyber.ads.banners.a.b> {
    @Override
    protected final Object a(IOException iOException) {
        return null;
    }

    public static Future a(com.fyber.utils.u uVar, String str) {
        return Fyber.getConfigs().a((Callable) new h(uVar, str));
    }

    private h(com.fyber.utils.u uVar, String str) {
        super(uVar, str);
        this.c = false;
    }

    @Override
    protected final String e() {
        return "BannerRequesterNetworkOperation";
    }

    @Override
    @NonNull
    protected final com.fyber.ads.a.c a(String str, String str2) {
        return new com.fyber.ads.banners.a.b(str, str2, this.b);
    }
}
