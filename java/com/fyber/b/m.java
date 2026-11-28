package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public final class m extends c<com.fyber.ads.interstitials.a> {
    @Override
    protected final Object a(IOException iOException) {
        return null;
    }

    public static Future a(com.fyber.utils.u uVar, String str) {
        return Fyber.getConfigs().a((Callable) new m(uVar, str));
    }

    private m(com.fyber.utils.u uVar, String str) {
        super(uVar, str);
        this.a = true;
        this.c = false;
    }

    @Override
    protected final String e() {
        return "InterstitialRequesterNetworkOperation";
    }

    @Override
    @NonNull
    protected final com.fyber.ads.a.c a(String str, String str2) {
        return new com.fyber.ads.interstitials.a(str, str2, this.b);
    }
}
