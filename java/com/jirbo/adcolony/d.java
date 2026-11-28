package com.jirbo.adcolony;

import android.content.Intent;
import android.util.Log;
import com.jirbo.adcolony.ADCData;
import com.jirbo.adcolony.aa;
import com.jirbo.adcolony.n;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

class d {
    volatile boolean j;
    boolean k;
    boolean l;
    ExecutorService m;
    Runnable n;
    c a = new c(this);
    b b = new b(this);
    o c = new o(this);
    t d = new t(this);
    u e = new u(this);
    ADCStorage f = new ADCStorage(this);
    ag g = new ag(this);
    ArrayList h = new ArrayList();
    ArrayList i = new ArrayList();
    aa.a o = new aa.a();

    d() {
    }

    void a(j jVar) {
        if (this.n == null) {
            this.n = new 1();
        }
        if (this.m == null || this.m.isShutdown()) {
            this.m = Executors.newSingleThreadExecutor();
        }
        synchronized (this.h) {
            if (a.d()) {
                this.h.add(jVar);
                if (!this.j && !this.m.isShutdown()) {
                    try {
                        this.m.submit(this.n);
                    } catch (RejectedExecutionException e) {
                        l.d.b((Object) "ExecutorService threw RejectedExecutionException. Disabling AdColony");
                        l.a.b((Object) ("RejectedExecutionException from ADCController: " + Log.getStackTraceString(e)));
                        a(this.m);
                        AdColony.disable();
                    }
                }
            }
        }
    }

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            d.this.g();
        }
    }

    void a() {
        if (!this.k && a.d()) {
            while (true) {
                try {
                    if (this.k && (this.j || this.h.size() <= 0)) {
                        break;
                    }
                    this.k = true;
                    this.i.addAll(this.h);
                    this.h.clear();
                    for (int i = 0; i < this.i.size(); i++) {
                        if (this.i.get(i) != null) {
                            ((j) this.i.get(i)).a();
                        }
                    }
                    this.i.clear();
                } catch (RuntimeException e) {
                    this.k = false;
                    this.i.clear();
                    this.h.clear();
                    a.a(e);
                    return;
                }
            }
            this.k = false;
        }
    }

    void b() {
        this.j = true;
        new 2(this);
    }

    class 2 extends j {
        2(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            this.q.e.c();
        }
    }

    void c() {
        this.j = false;
        new 3(this);
    }

    class 3 extends j {
        3(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            this.q.e.d();
        }
    }

    class 4 extends j {
        4(d dVar) {
            super(dVar);
        }

        @Override
        void a() {
            this.q.e.e();
        }
    }

    void d() {
        new 4(this);
    }

    synchronized void a(AdColonyAd adColonyAd) {
        this.a.p = 0.0d;
        l.a.b((Object) "Tracking ad event - start");
        adColonyAd.i.r.d++;
        if (!adColonyAd.b()) {
            adColonyAd.i.m();
        }
        new 5(this, adColonyAd);
    }

    class 5 extends j {
        final AdColonyAd a;

        5(d dVar, AdColonyAd adColonyAd) {
            super(dVar);
            this.a = adColonyAd;
        }

        @Override
        void a() {
            if (AdColony.isZoneV4VC(this.a.h) || this.a.j.A == null || !this.a.j.A.a || (this.a.j.A.a && this.a.u && this.a.l.equals("fullscreen"))) {
                d.this.a("start", "{\"ad_slot\":" + (a.l.e.j + 1) + ", \"replay\":" + this.a.u + "}", this.a);
                this.a.j.q = true;
                this.a.j.r = true;
                a.h();
                if (this.a.i.j == null) {
                    this.a.i.j = new ADCData.c();
                }
                this.a.i.j.a(this.a.j.a);
            }
        }
    }

    class 6 extends j {
        final AdColonyAd a;
        final double b;

        6(d dVar, AdColonyAd adColonyAd, double d) {
            super(dVar);
            this.a = adColonyAd;
            this.b = d;
        }

        @Override
        void a() {
            if (!a.o && this.a != null && this.a.j != null && this.a.j.w != null && this.a.j.w.a && this.b > 0.9d) {
                l.c.b((Object) "V4VC validated.");
                a.o = true;
            }
            this.q.d.a(this.b, this.a);
        }
    }

    void a(double d, AdColonyAd adColonyAd) {
        new 6(this, adColonyAd, d);
    }

    synchronized void a(boolean z, String str, int i) {
        a.ac.a(z, str, i);
    }

    synchronized void a(boolean z, AdColonyAd adColonyAd) {
        synchronized (this) {
            if (adColonyAd != null) {
                a(1.0d, adColonyAd);
                if (!z && adColonyAd.b()) {
                    adColonyAd.i.m();
                    adColonyAd.i.s++;
                    AdColonyV4VCAd adColonyV4VCAd = (AdColonyV4VCAd) a.Y;
                    String rewardName = adColonyV4VCAd.getRewardName();
                    int rewardAmount = adColonyV4VCAd.getRewardAmount();
                    if (adColonyAd.i.b()) {
                        if (adColonyV4VCAd.i.n.e && a.o) {
                            a(true, rewardName, rewardAmount);
                        }
                        new 7(this, rewardName, rewardAmount, adColonyAd);
                    }
                }
            }
        }
    }

    class 7 extends j {
        final String a;
        final int b;
        final AdColonyAd c;

        7(d dVar, String str, int i, AdColonyAd adColonyAd) {
            super(dVar);
            this.a = str;
            this.b = i;
            this.c = adColonyAd;
        }

        @Override
        void a() {
            ADCData.g gVar = new ADCData.g();
            gVar.b("v4vc_name", this.a);
            gVar.b("v4vc_amount", this.b);
            this.q.d.a("reward_v4vc", gVar, this.c);
        }
    }

    class 8 extends j {
        final String a;
        final String b;

        8(d dVar, String str, String str2) {
            super(dVar);
            this.a = str;
            this.b = str2;
        }

        @Override
        void a() {
            this.q.d.a(this.a, k.b(this.b));
        }
    }

    void a(String str, String str2) {
        new 8(this, str, str2);
    }

    class 9 extends j {
        final String a;
        final String b;
        final AdColonyAd c;

        9(d dVar, String str, String str2, AdColonyAd adColonyAd) {
            super(dVar);
            this.a = str;
            this.b = str2;
            this.c = adColonyAd;
        }

        @Override
        void a() {
            this.q.d.a(this.a, k.b(this.b), this.c);
        }
    }

    void a(String str, String str2, AdColonyAd adColonyAd) {
        new 9(this, str, str2, adColonyAd);
    }

    synchronized double a(String str) {
        double dF;
        try {
            dF = this.a.j.f(str);
        } catch (RuntimeException e) {
            a.a(e);
            dF = 0.0d;
        }
        return dF;
    }

    synchronized int b(String str) {
        int iG;
        try {
            iG = this.a.j.g(str);
        } catch (RuntimeException e) {
            a.a(e);
            iG = 0;
        }
        return iG;
    }

    synchronized boolean c(String str) {
        boolean zH;
        try {
            zH = this.a.j.h(str);
        } catch (RuntimeException e) {
            a.a(e);
            zH = false;
        }
        return zH;
    }

    synchronized String d(String str) {
        String strE;
        try {
            strE = this.a.j.e(str);
        } catch (RuntimeException e) {
            a.a(e);
            strE = null;
        }
        return strE;
    }

    synchronized String e() {
        return this.b.c();
    }

    synchronized String f() {
        return this.b.d();
    }

    synchronized boolean e(String str) {
        return a(str, false, true);
    }

    synchronized boolean a(String str, boolean z, boolean z2) {
        boolean zB = false;
        synchronized (this) {
            try {
                if (a.d() && this.b.b(str, z)) {
                    zB = this.b.i.o.a(str).b(z2);
                }
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
        return zB;
    }

    synchronized boolean f(String str) {
        return b(str, false, true);
    }

    synchronized boolean b(String str, boolean z, boolean z2) {
        boolean zC = false;
        synchronized (this) {
            try {
                if (a.d() && this.b.b(str, z)) {
                    zC = this.b.i.o.a(str).c(z2);
                }
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
        return zC;
    }

    synchronized void a(AdColonyVideoAd adColonyVideoAd) {
        this.a.b(adColonyVideoAd.h);
    }

    synchronized void a(AdColonyInterstitialAd adColonyInterstitialAd) {
        this.a.b(adColonyInterstitialAd.h);
    }

    synchronized boolean b(AdColonyVideoAd adColonyVideoAd) {
        boolean zB = false;
        synchronized (this) {
            try {
                a.Y = adColonyVideoAd;
                String str = adColonyVideoAd.h;
                if (e(str)) {
                    l.a.a("Showing ad for zone ").b((Object) str);
                    a(adColonyVideoAd);
                    zB = b((AdColonyAd) adColonyVideoAd);
                }
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
        return zB;
    }

    synchronized boolean b(AdColonyInterstitialAd adColonyInterstitialAd) {
        boolean zB = false;
        synchronized (this) {
            try {
                a.Y = adColonyInterstitialAd;
                String str = adColonyInterstitialAd.h;
                if (e(str)) {
                    l.a.a("Showing ad for zone ").b((Object) str);
                    a(adColonyInterstitialAd);
                    zB = b((AdColonyAd) adColonyInterstitialAd);
                }
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
        return zB;
    }

    synchronized n.ad g(String str) {
        return this.b.i.o.a(str);
    }

    synchronized void a(AdColonyV4VCAd adColonyV4VCAd) {
        this.a.c(adColonyV4VCAd.h);
    }

    synchronized boolean b(AdColonyV4VCAd adColonyV4VCAd) {
        boolean zB = false;
        synchronized (this) {
            try {
                a.Y = adColonyV4VCAd;
                String str = adColonyV4VCAd.h;
                if (f(str)) {
                    l.a.a("Showing v4vc for zone ").b((Object) str);
                    a(adColonyV4VCAd);
                    zB = b((AdColonyAd) adColonyV4VCAd);
                }
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
        return zB;
    }

    synchronized boolean b(AdColonyAd adColonyAd) {
        boolean z;
        if (this.a.n.d()) {
            a.Y.f = 3;
            z = false;
        } else {
            ADCVideo.a();
            if (a.m) {
                l.a.b((Object) "Launching AdColonyOverlay");
                if (a.b() != null) {
                    a.b().startActivity(new Intent(a.b(), (Class<?>) AdColonyOverlay.class));
                }
            } else {
                l.a.b((Object) "Launching AdColonyFullscreen");
                if (a.b() != null) {
                    a.b().startActivity(new Intent(a.b(), (Class<?>) AdColonyFullscreen.class));
                }
            }
            z = true;
        }
        return z;
    }

    synchronized void a(String str, String str2, String[] strArr) {
        try {
            a(a.n);
            l.c.a("==== Adapter version ").a(this.a.c).b((Object) " ====");
            l.c.a("==== Configuring AdColony ").a(this.a.b).b((Object) " with app/zone ids: ====");
            l.c.b((Object) str2);
            for (String str3 : strArr) {
                l.c.b((Object) str3);
            }
            l.a.a("package name: ").b((Object) aa.f());
            this.a.l = str2;
            this.a.m = strArr;
            this.a.a(str);
            this.o.a();
        } catch (RuntimeException e) {
            a.a(e);
        }
    }

    synchronized void g() {
        if (!a.c()) {
            try {
                a();
                if (!a.x) {
                    if (g.n() != null || this.o.b() > 5.0d) {
                        this.a.a();
                        a.x = true;
                    }
                    a.z = true;
                    this.b.f();
                }
                this.c.e();
                this.e.b();
                this.d.d();
                this.g.d();
            } catch (RuntimeException e) {
                a.a(e);
            }
        }
    }

    void a(int i) {
        a.a(i);
    }

    void a(ExecutorService executorService) {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(1L, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
                if (!executorService.awaitTermination(1L, TimeUnit.SECONDS)) {
                    System.err.println(getClass().getSimpleName() + ": ScheduledExecutorService did not terminate");
                }
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
