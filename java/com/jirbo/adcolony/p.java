package com.jirbo.adcolony;

import android.os.Handler;
import android.os.Message;
import com.jirbo.adcolony.ADCData;
import com.jirbo.adcolony.n;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.concurrent.Executors;

class p implements Runnable {
    public static final int a = 5;
    public static final int b = 10;
    static String c = "MONITOR_MUTEX";
    static volatile p d;
    static volatile long e;
    Runnable f;
    long g;
    long h = System.currentTimeMillis();

    p() {
    }

    static void a() {
        synchronized (c) {
            e = System.currentTimeMillis();
            if (d == null) {
                com.jirbo.adcolony.a.b("Creating ADC Monitor singleton.");
                d = new p();
                new Thread(d).start();
            }
        }
    }

    @Override
    public void run() {
        long j;
        boolean z;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        com.jirbo.adcolony.a.a(com.jirbo.adcolony.a.n);
        l.a.b((Object) "ADC Monitor Started.");
        com.jirbo.adcolony.a.l.b();
        boolean z2 = false;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        while (com.jirbo.adcolony.a.T != null && !AdColony.activity().isFinishing()) {
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            com.jirbo.adcolony.a.z = false;
            if (com.jirbo.adcolony.a.z) {
                j = 50;
            } else {
                j = z2 ? 2000 : 250;
            }
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            int i = (int) ((jCurrentTimeMillis5 - e) / 1000);
            if (this.f == null) {
                this.f = new 1();
            }
            if (com.jirbo.adcolony.a.l.m == null || com.jirbo.adcolony.a.l.m.isShutdown()) {
                com.jirbo.adcolony.a.l.m = Executors.newSingleThreadExecutor();
            }
            com.jirbo.adcolony.a.l.m.submit(this.f);
            if (z2) {
                if (i >= 10) {
                    break;
                }
                if (i < 5) {
                    com.jirbo.adcolony.a.l.b();
                    com.jirbo.adcolony.a.b("AdColony is active.");
                    z = false;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis3 > 3000) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (!q.c()) {
                        if (com.jirbo.adcolony.a.M) {
                            com.jirbo.adcolony.a.h();
                        }
                        com.jirbo.adcolony.a.M = false;
                    } else {
                        if (!com.jirbo.adcolony.a.M) {
                            com.jirbo.adcolony.a.h();
                        }
                        com.jirbo.adcolony.a.M = true;
                    }
                } else {
                    jCurrentTimeMillis = jCurrentTimeMillis3;
                }
                if (com.jirbo.adcolony.a.l.b.i != null && com.jirbo.adcolony.a.l.b.i.o != null) {
                    com.jirbo.adcolony.a.l.b.i.o.a();
                }
                if (com.jirbo.adcolony.a.l.b.i != null) {
                    if (jCurrentTimeMillis5 - this.h > com.jirbo.adcolony.a.l.b.i.k * 1000) {
                        this.h = System.currentTimeMillis();
                        com.jirbo.adcolony.a.l.d.a(com.jirbo.adcolony.a.l.d.g);
                        com.jirbo.adcolony.a.l.d.g = new ADCData.c();
                    }
                }
                a(j);
                jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - jCurrentTimeMillis4 > 3000 && jCurrentTimeMillis2 - jCurrentTimeMillis4 > 0) {
                    u uVar = com.jirbo.adcolony.a.l.e;
                    uVar.i = ((jCurrentTimeMillis2 - jCurrentTimeMillis4) / 1000.0d) + uVar.i;
                    if (com.jirbo.adcolony.a.T != null && jCurrentTimeMillis5 - this.g > 1000) {
                        this.g = System.currentTimeMillis();
                        try {
                            Iterator it = com.jirbo.adcolony.a.l.b.i.o.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    n.ad adVar = (n.ad) it.next();
                                    if ((adVar.a() && adVar.q != 0 && System.currentTimeMillis() - adVar.q > adVar.p) || (adVar.q != 0 && System.currentTimeMillis() - adVar.q > adVar.o)) {
                                        if (com.jirbo.adcolony.a.T != null && !com.jirbo.adcolony.a.p) {
                                            com.jirbo.adcolony.a.l.b.a(com.jirbo.adcolony.a.T);
                                            com.jirbo.adcolony.a.p = true;
                                        }
                                    }
                                }
                            }
                        } catch (ConcurrentModificationException e2) {
                            l.d.b((Object) "Issue refreshing zones, disabling AdColony.");
                            AdColony.disable();
                            return;
                        }
                    }
                }
                jCurrentTimeMillis3 = jCurrentTimeMillis;
                z2 = z;
            } else if (i >= 5) {
                com.jirbo.adcolony.a.b("AdColony is idle.");
                z2 = true;
                com.jirbo.adcolony.a.l.c();
            }
            z = z2;
            if (System.currentTimeMillis() - jCurrentTimeMillis3 > 3000) {
                jCurrentTimeMillis = System.currentTimeMillis();
                if (!q.c()) {
                    if (com.jirbo.adcolony.a.M) {
                        com.jirbo.adcolony.a.h();
                    }
                    com.jirbo.adcolony.a.M = false;
                } else {
                    if (!com.jirbo.adcolony.a.M) {
                        com.jirbo.adcolony.a.h();
                    }
                    com.jirbo.adcolony.a.M = true;
                }
            } else {
                jCurrentTimeMillis = jCurrentTimeMillis3;
            }
            if (com.jirbo.adcolony.a.l.b.i != null) {
                com.jirbo.adcolony.a.l.b.i.o.a();
            }
            if (com.jirbo.adcolony.a.l.b.i != null) {
                if (jCurrentTimeMillis5 - this.h > com.jirbo.adcolony.a.l.b.i.k * 1000) {
                    this.h = System.currentTimeMillis();
                    com.jirbo.adcolony.a.l.d.a(com.jirbo.adcolony.a.l.d.g);
                    com.jirbo.adcolony.a.l.d.g = new ADCData.c();
                }
            }
            a(j);
            jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - jCurrentTimeMillis4 > 3000) {
            }
            jCurrentTimeMillis3 = jCurrentTimeMillis;
            z2 = z;
        }
        synchronized (c) {
            d = null;
        }
        if (!z2) {
            com.jirbo.adcolony.a.l.c();
        }
        if (com.jirbo.adcolony.a.T != null && AdColony.activity().isFinishing()) {
            com.jirbo.adcolony.a.A = true;
            a(5000L);
            if (com.jirbo.adcolony.a.A) {
                l.c.b((Object) "ADC.finishing, controller on_stop");
                com.jirbo.adcolony.a.l.d();
                z.a();
            }
            a(5000L);
            if (com.jirbo.adcolony.a.A) {
                l.c.b((Object) "Releasing Activity reference");
                if (com.jirbo.adcolony.a.l.m != null) {
                    com.jirbo.adcolony.a.l.a(com.jirbo.adcolony.a.l.m);
                }
                com.jirbo.adcolony.a.T = null;
                com.jirbo.adcolony.a.h();
            }
        }
        System.out.println("Exiting monitor");
    }

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            com.jirbo.adcolony.a.l.g();
        }
    }

    void a(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e2) {
        }
    }

    static class a extends Handler {
        a() {
            com.jirbo.adcolony.a.s = true;
            sendMessageDelayed(obtainMessage(), 1000L);
        }

        @Override
        public void handleMessage(Message m) {
            if (com.jirbo.adcolony.a.b() == null || com.jirbo.adcolony.a.b().isFinishing()) {
                com.jirbo.adcolony.a.b("Monitor pinger exiting.");
                com.jirbo.adcolony.a.s = false;
            } else {
                if (!com.jirbo.adcolony.a.r) {
                    p.a();
                }
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        }
    }
}
