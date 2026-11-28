package com.fyber.b;

import android.content.Context;
import com.fyber.Fyber;
import com.fyber.ads.Ad;
import com.fyber.ads.a.c;
import com.fyber.requesters.Callback;
import com.fyber.requesters.RequestError;
import com.fyber.utils.FyberLogger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class b<V extends com.fyber.ads.a.c, U extends Ad> implements Runnable {
    protected final Callback a;
    protected final com.fyber.utils.u b;
    protected WeakReference c;

    protected abstract Future a(String str);

    protected abstract Future a(List list);

    protected abstract void a();

    protected abstract void a(Ad ad);

    protected abstract void a(com.fyber.ads.a.b bVar);

    protected abstract void a(String str, com.fyber.ads.a.a aVar);

    public b(a aVar) {
        this.a = aVar.b;
        this.b = aVar.a;
    }

    public final void a(Context context) {
        this.c = new WeakReference(context);
        Fyber.getConfigs().a(this);
    }

    @Override
    public void run() {
        String string = UUID.randomUUID().toString();
        this.b.a(string);
        Future futureA = a(string);
        try {
            try {
                Future future = null;
                try {
                    try {
                        Future futureA2 = a((List) futureA.get(10L, TimeUnit.SECONDS));
                        Ad ad = (Ad) futureA2.get(10L, TimeUnit.SECONDS);
                        if (ad != null) {
                            a(string, com.fyber.ads.a.a.ValidationFill);
                            a(com.fyber.ads.a.b.READY_TO_SHOW_OFFERS);
                            a(ad);
                        } else {
                            a(string, com.fyber.ads.a.a.ValidationNoFill);
                            a(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
                            a();
                        }
                        if (futureA2 != null && !futureA2.isDone() && !futureA2.isCancelled()) {
                            futureA2.cancel(true);
                        }
                    } catch (InterruptedException e) {
                        e = e;
                        a(string, e.getMessage());
                        if (0 != 0 && !future.isDone() && !future.isCancelled()) {
                            future.cancel(true);
                        }
                    } catch (ExecutionException e2) {
                        e = e2;
                        a(string, e.getMessage());
                        if (0 != 0) {
                            future.cancel(true);
                        }
                    } catch (TimeoutException e3) {
                        b(string);
                        if (0 != 0 && !future.isDone() && !future.isCancelled()) {
                            future.cancel(true);
                        }
                    }
                    if (futureA == null || futureA.isDone() || futureA.isCancelled()) {
                        return;
                    }
                    futureA.cancel(true);
                } catch (Throwable th) {
                    if (0 != 0 && !future.isDone() && !future.isCancelled()) {
                        future.cancel(true);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (futureA != null && !futureA.isDone() && !futureA.isCancelled()) {
                    futureA.cancel(true);
                }
                throw th2;
            }
        } catch (InterruptedException e4) {
            e = e4;
            a(string, e.getMessage());
            if (futureA != null || futureA.isDone() || futureA.isCancelled()) {
                return;
            }
            futureA.cancel(true);
        } catch (ExecutionException e5) {
            e = e5;
            a(string, e.getMessage());
            if (futureA != null) {
            }
        } catch (TimeoutException e6) {
            b(string);
            if (futureA == null || futureA.isDone() || futureA.isCancelled()) {
                return;
            }
            futureA.cancel(true);
        }
    }

    private void a(String str, String str2) {
        FyberLogger.d("InterstitialFetchOperation", "An error occurred while retrieving an ad " + str2);
        a(str, com.fyber.ads.a.a.ValidationError);
        this.a.onRequestError(RequestError.UNKNOWN_ERROR);
        a(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
    }

    private void b(String str) {
        FyberLogger.d("InterstitialFetchOperation", "A timeout occurred while retrieving an ad");
        a(str, com.fyber.ads.a.a.ValidationTimeout);
        this.a.onRequestError(RequestError.ERROR_REQUESTING_ADS);
        a(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
    }

    public static abstract class a<T extends b, U> {
        protected Callback b;
        protected String c;
        protected final com.fyber.utils.u a = com.fyber.utils.u.a(com.fyber.utils.d.a(b()), Fyber.getConfigs().e()).b(this.c).a().b();

        protected abstract Object a();

        protected abstract String b();

        public final Object a(Callback callback) {
            this.b = callback;
            return a();
        }

        public final Object a(Map map) {
            this.a.a(map);
            return a();
        }

        public final Object a(String str) {
            this.c = str;
            this.a.b(str);
            return a();
        }
    }
}
