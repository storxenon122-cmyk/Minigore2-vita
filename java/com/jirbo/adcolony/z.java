package com.jirbo.adcolony;

import java.util.ArrayList;
import java.util.Iterator;

class z {
    static String a = new String("mutex");
    static ArrayList b = new ArrayList();
    static ArrayList c = new ArrayList();
    static ArrayList d = new ArrayList();
    static ArrayList e = new ArrayList();
    static volatile boolean f;

    z() {
    }

    static void a() {
        c();
        synchronized (a) {
            d.clear();
        }
        b();
    }

    static void a(Runnable runnable) {
        synchronized (a) {
            if (f) {
                d.add(runnable);
            } else if (0 == 0) {
                try {
                    new Thread(runnable).start();
                } catch (OutOfMemoryError e2) {
                    l.d.b((Object) "Out of memory. Disabling AdColony.");
                    AdColony.disable();
                }
            }
        }
    }

    static void b() {
        synchronized (a) {
            f = false;
            e.clear();
            e.addAll(d);
            d.clear();
            c.clear();
        }
        Iterator it = e.iterator();
        while (it.hasNext()) {
            a((Runnable) it.next());
        }
    }

    static void c() {
        synchronized (a) {
            f = true;
            for (a aVar : b) {
                synchronized (aVar) {
                    aVar.notify();
                }
            }
            synchronized (a) {
                b.clear();
            }
        }
    }

    static class a extends Thread {
        Runnable a;

        a() {
        }

        @Override
        public void run() {
            while (true) {
                if (this.a != null) {
                    try {
                        this.a.run();
                    } catch (RuntimeException e) {
                        com.jirbo.adcolony.a.e("Exception caught in reusable thread.");
                        com.jirbo.adcolony.a.e(e + "");
                        e.printStackTrace();
                    }
                    this.a = null;
                }
                if (z.f) {
                    return;
                }
                synchronized (this) {
                    synchronized (z.a) {
                        z.b.add(this);
                    }
                    try {
                        wait();
                    } catch (InterruptedException e2) {
                    }
                }
            }
        }
    }
}
