package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public final class p implements Callable<String> {
    private String a;

    public static Future a(@NonNull String str) {
        if (Fyber.getConfigs().d()) {
            return Fyber.getConfigs().a(new p(str));
        }
        return null;
    }

    private p(@NonNull String str) {
        this.a = str;
    }

    @Override
    public String call() throws Exception {
        try {
            return (String) ((com.fyber.utils.k) com.fyber.utils.k.b(this.a).a()).c();
        } catch (IOException e) {
            FyberLogger.e("RemoteFileOperation", e.getMessage(), e);
            return null;
        }
    }
}
