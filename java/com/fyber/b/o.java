package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.utils.FyberLogger;
import java.io.IOException;
import java.util.concurrent.Callable;

public abstract class o<V> implements Runnable, Callable<V> {
    protected boolean c = true;
    protected com.fyber.utils.u d;

    protected abstract Object a(com.fyber.utils.k kVar) throws IOException;

    protected abstract Object a(IOException iOException);

    protected abstract String e();

    protected o(@NonNull com.fyber.utils.u uVar) {
        this.d = uVar;
    }

    @Override
    public void run() {
        try {
            b();
        } catch (IOException e) {
            FyberLogger.e(e(), "An error occurred", e);
            a(e);
        }
    }

    @Override
    public Object call() throws Exception {
        if (this.c) {
            try {
                return b();
            } catch (IOException e) {
                FyberLogger.e(e(), "An error occurred", e);
                return a(e);
            }
        }
        return b();
    }

    private Object b() throws IOException {
        if (!a()) {
            return null;
        }
        String strF = this.d.f();
        FyberLogger.d(e(), "sending request to " + strF);
        return a((com.fyber.utils.k) com.fyber.utils.k.b(strF).a());
    }

    protected boolean a() {
        return true;
    }
}
