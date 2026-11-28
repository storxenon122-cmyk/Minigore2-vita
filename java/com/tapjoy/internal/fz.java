package com.tapjoy.internal;

import android.content.Context;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import com.tapjoy.internal.dy;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;

public final class fz {
    private static final fz q;
    private static fz r;
    private static Handler w;
    private static File x;
    public gi b;
    public Context e;
    public gc f;
    public fy g;
    public gm h;
    public fx i;
    public String j;
    public boolean k;
    public String l;
    public String m;
    public String o;
    private String u;
    private String v;
    public boolean c = false;
    private boolean s = false;
    public String d = null;
    private boolean t = false;
    public boolean n = false;
    public ga p = ga.a((fo) null);
    public final gh a = new gh(this);

    static Context a(fz fzVar) {
        return fzVar.e;
    }

    static {
        fz fzVar = new fz();
        q = fzVar;
        r = fzVar;
    }

    public static fz a() {
        return r;
    }

    private fz() {
    }

    final synchronized void b(Context context) {
        if (this.e == null) {
            Context applicationContext = context.getApplicationContext();
            this.e = applicationContext;
            ez.a().a(applicationContext);
            this.f = gc.a(applicationContext);
            File file = new File(c(applicationContext), "events2");
            if (this.i == null) {
                this.i = new fx(file);
            }
            this.g = new fy(this.f, this.i);
            this.h = new gm(this.g);
            this.b = new gi(applicationContext);
            ff.a(new fh(new File(c(applicationContext), "usages"), this.g));
            gt gtVar = gt.a;
            gtVar.b = applicationContext.getApplicationContext();
            gtVar.c = applicationContext.getSharedPreferences("tapjoyCacheDataMMF2E", 0);
            gtVar.d = applicationContext.getSharedPreferences("tapjoyCacheDataMMF2U", 0);
            gtVar.a();
        }
    }

    public final ee a(boolean z) {
        if (z) {
            this.f.a();
        }
        return this.f.b();
    }

    public final synchronized void b() {
        if (this.k) {
            gb.b(this.e).e(this.d);
            a((String) null);
        }
    }

    public final synchronized void a(String str) {
        if (this.k) {
            if (str == null && this.o != null) {
                str = this.o;
            }
            this.o = null;
            if (str != null) {
                ee eeVarB = this.f.b();
                fw.a("GCM registration id of device {} updated for sender {}: {}", eeVarB.d.h, this.d, str);
                new hl(eeVarB, str).a(new 1(str), cf.a);
            }
        } else if (str != null) {
            this.o = str;
        }
    }

    final class 1 implements ck {
        final String a;

        1(String str) {
            this.a = str;
        }

        @Override
        public final void a(cf cfVar) {
        }

        @Override
        public final void a(cf cfVar, Object obj) {
            gb gbVarB = gb.b(fz.a(fz.this));
            String str = this.a;
            long jCurrentTimeMillis = 0 != 0 ? System.currentTimeMillis() + 0 : 0L;
            if (!str.equals(gbVarB.b.b(gbVarB.a))) {
                new Object[1][0] = str;
                return;
            }
            gbVarB.b.b(gbVarB.a, true);
            if (jCurrentTimeMillis != 0) {
                new Object[1][0] = new Timestamp(jCurrentTimeMillis);
            }
            gbVarB.b.a(gbVarB.a, jCurrentTimeMillis);
        }
    }

    public static void a(GLSurfaceView gLSurfaceView) {
        if (fw.a(gLSurfaceView, "setGLSurfaceView: The given GLSurfaceView was null")) {
            fr.a(gLSurfaceView);
        }
    }

    public final Set c() {
        return !c("getUserTags") ? new HashSet() : this.f.e();
    }

    public final void a(Set set) {
        if (c("setUserTags")) {
            if (set != null && !set.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str != null) {
                        String strTrim = str.trim();
                        if (!strTrim.isEmpty() && strTrim.length() <= 200) {
                            hashSet.add(strTrim);
                            if (hashSet.size() >= 200) {
                                break;
                            }
                        }
                    }
                }
                set = hashSet;
            }
            gc gcVar = this.f;
            synchronized (gcVar) {
                if (set == null) {
                    gcVar.c.z.c();
                    gcVar.b.A.clear();
                } else if (!set.isEmpty()) {
                    gcVar.c.z.a(Base64.encodeToString(ej.c.b(new ej(new ArrayList(set))), 2));
                    gcVar.b.A.clear();
                    gcVar.b.A.addAll(set);
                } else {
                    gcVar.c.z.c();
                    gcVar.b.A.clear();
                }
                throw th;
            }
        }
    }

    public final synchronized void a(Context context, String str, String str2, String str3, String str4, String str5) {
        boolean z;
        boolean z2;
        synchronized (this) {
            if (!this.k) {
                b(context);
                if (fw.a(this.e != null, "The given context was null")) {
                    if (str4 != null && str4.length() == 24 && str4.matches("[0-9a-f]{24}")) {
                        z = true;
                    } else {
                        fw.b("Invalid App ID: {}", str4);
                        z = false;
                    }
                    if (z) {
                        if (str5 != null && str5.length() == 20 && str5.matches("[0-9A-Za-z\\-_]{20}")) {
                            z2 = true;
                        } else {
                            fw.b("Invalid App Key: {}", str5);
                            z2 = false;
                        }
                        if (z2) {
                            this.l = str;
                            this.m = str2;
                            this.u = str4;
                            this.v = str5;
                            try {
                                cj cjVar = new cj("TapjoySDK " + str2 + " (" + Build.MODEL + "; Android " + Build.VERSION.RELEASE + "; " + Locale.getDefault() + ")", new URL(str3));
                                cf.b = cjVar;
                                cf.a = Executors.newCachedThreadPool();
                                fx fxVar = this.i;
                                fxVar.b = cjVar;
                                fxVar.a();
                                new Object[1][0] = str3;
                                this.k = true;
                                gd gdVar = new gd(d(this.e));
                                if (!(gdVar.b() != null) && gdVar.a()) {
                                    fy fyVar = this.g;
                                    fyVar.a(fyVar.a(eb.APP, "install"));
                                }
                                gc gcVar = this.f;
                                if (!ct.c(str4) && !str4.equals(gcVar.c.D.a())) {
                                    gcVar.c.D.a(str4);
                                    gcVar.c.a(false);
                                }
                                b();
                            } catch (MalformedURLException e) {
                                throw new IllegalArgumentException(e);
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean b(String str) {
        if ((this.k || this.j != null) && this.e != null) {
            return true;
        }
        if (fw.a) {
            fw.b(str + ": Should be called after initializing the SDK");
        }
        return false;
    }

    public final boolean c(String str) {
        if (this.e != null) {
            return true;
        }
        if (fw.a) {
            fw.b(str + ": Should be called after initializing the SDK");
        }
        return false;
    }

    public final boolean d() {
        return this.h != null && this.h.b.get();
    }

    public final boolean e() {
        boolean z;
        gm gmVar = this.h;
        if (gmVar.c != null) {
            gmVar.c.cancel(false);
            gmVar.c = null;
        }
        if (gmVar.b.compareAndSet(false, true)) {
            fw.a("New session started");
            fy fyVar = gmVar.a;
            ef efVarD = fyVar.a.d();
            gc gcVar = fyVar.a;
            synchronized (gcVar) {
                int iB = gcVar.c.h.b() + 1;
                gcVar.c.h.a(iB);
                gcVar.b.h = Integer.valueOf(iB);
            }
            dy.a aVarA = fyVar.a(eb.APP, "bootup");
            fyVar.c = SystemClock.elapsedRealtime();
            if (efVarD != null) {
                aVarA.s = efVarD;
            }
            fyVar.a(aVarA);
            et.c.notifyObservers();
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        gh ghVar = this.a;
        synchronized (ghVar) {
            ghVar.b = null;
        }
        gt.a.a();
        return true;
    }

    final void a(Map map) {
        fy fyVar = this.g;
        dy.a aVarA = fyVar.a(eb.CAMPAIGN, "impression");
        if (map != null) {
            aVarA.r = bm.a((Object) map);
        }
        fyVar.a(aVarA);
    }

    final void a(Map map, long j) {
        fy fyVar = this.g;
        dy.a aVarA = fyVar.a(eb.CAMPAIGN, "view");
        aVarA.i = Long.valueOf(j);
        if (map != null) {
            aVarA.r = bm.a((Object) map);
        }
        fyVar.a(aVarA);
    }

    final void a(Map map, String str) {
        fy fyVar = this.g;
        dy.a aVarA = fyVar.a(eb.CAMPAIGN, "click");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("region", str);
        aVarA.r = bm.a((Object) linkedHashMap);
        fyVar.a(aVarA);
    }

    public static synchronized void a(Runnable runnable) {
        if (w == null) {
            w = new Handler(Looper.getMainLooper());
        }
        w.post(runnable);
    }

    static synchronized File c(Context context) {
        if (x == null) {
            x = context.getDir("fiverocks", 0);
        }
        return x;
    }

    static File d(Context context) {
        return new File(c(context), "install");
    }

    public static String a(Context context, Intent intent) {
        String strA = f.a(intent);
        if (strA != null) {
            fz fzVar = r;
            fzVar.b(context);
            if (ct.c(fzVar.f.c()) || intent.getBooleanExtra("fiverocks:force", false)) {
                gc gcVar = fzVar.f;
                synchronized (gcVar) {
                    gcVar.c.d.a(strA);
                    gcVar.b.d = strA;
                }
                if (strA.length() > 0) {
                    fy fyVar = fzVar.g;
                    fyVar.a(fyVar.a(eb.APP, "referrer"));
                }
            }
        }
        return strA;
    }

    public static fz a(Context context) {
        fz fzVar = r;
        fzVar.b(context);
        return fzVar;
    }
}
