package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.ads.Ad;
import com.fyber.ads.a.c;
import com.fyber.utils.FyberLogger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class d<T, U extends Ad, V extends com.fyber.ads.a.c<V>> implements Callable<U> {
    protected WeakReference a;
    private List b;

    protected abstract Ad a(Object obj, com.fyber.ads.a.c cVar);

    protected abstract String a();

    protected abstract Future a(com.fyber.ads.a.c cVar);

    protected abstract void a(com.fyber.ads.a.c cVar, com.fyber.ads.a.a aVar);

    @NonNull
    protected abstract int b();

    protected d(List list) {
        this.b = list;
    }

    @Override
    public Ad call() throws Exception {
        Object obj;
        for (com.fyber.ads.a.c cVar : this.b) {
            FyberLogger.d(a(), "Processing ad from " + cVar.b());
            if (com.fyber.mediation.d.a.a(cVar.b(), b())) {
                FyberLogger.d(a(), cVar.b() + " is available, proceeding...");
                a(cVar, com.fyber.ads.a.a.ValidationRequest);
                Future futureA = a(cVar);
                if (futureA != null) {
                    try {
                        obj = futureA.get(5L, TimeUnit.SECONDS);
                    } catch (ExecutionException e) {
                        Throwable cause = e.getCause();
                        String message = cause != null ? cause.getMessage() : "";
                        FyberLogger.d(a(), "Error requesting ads - " + message);
                        a(cVar, "Error: no placement id".equals(message) ? com.fyber.ads.a.a.NotIntegrated : com.fyber.ads.a.a.ValidationError);
                        if (futureA != null) {
                        }
                    } catch (TimeoutException e2) {
                        e = e2;
                        e.printStackTrace();
                        a(cVar, com.fyber.ads.a.a.ValidationTimeout);
                        if (futureA != null) {
                        }
                    } catch (InterruptedException e3) {
                        e = e3;
                        e.printStackTrace();
                        a(cVar, com.fyber.ads.a.a.ValidationTimeout);
                        if (futureA != null) {
                        }
                    } finally {
                        if (futureA != null && !futureA.isDone() && !futureA.isCancelled()) {
                            futureA.cancel(true);
                        }
                    }
                } else {
                    obj = null;
                }
                if (obj != null) {
                    FyberLogger.d(a(), "Ad is available from " + cVar.b());
                    a(cVar, com.fyber.ads.a.a.ValidationFill);
                    Ad adA = a(obj, cVar);
                    if (futureA == null || futureA.isDone() || futureA.isCancelled()) {
                        return adA;
                    }
                    futureA.cancel(true);
                    return adA;
                }
                FyberLogger.d(a(), "No ad available from " + cVar.b());
                a(cVar, com.fyber.ads.a.a.ValidationNoFill);
                if (futureA != null && !futureA.isDone() && !futureA.isCancelled()) {
                    futureA.cancel(true);
                }
            } else {
                FyberLogger.d(a(), cVar.b() + " is not integrated");
                a(cVar, com.fyber.ads.a.a.NotIntegrated);
            }
        }
        FyberLogger.d(a(), "There are no ads available currently.");
        return null;
    }

    public final Future a(WeakReference weakReference) {
        this.a = weakReference;
        return Fyber.getConfigs().a(this);
    }
}
