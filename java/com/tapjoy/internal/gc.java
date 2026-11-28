package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.tapjoy.internal.dx;
import com.tapjoy.internal.ed;
import com.tapjoy.internal.eh;
import com.tapjoy.internal.ek;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;

public final class gc {
    public static final String a = UUID.randomUUID().toString();
    private static gc d;
    final ek.a b;
    final gj c;
    private final ed.a e;
    private final dx.a f;
    private final Context g;

    static Context a(gc gcVar) {
        return gcVar.g;
    }

    static gj b(gc gcVar) {
        return gcVar.c;
    }

    static ek.a c(gc gcVar) {
        return gcVar.b;
    }

    public static synchronized gc a(Context context) {
        if (d == null) {
            d = new gc(context, gj.a(context));
        }
        return d;
    }

    private gc(Context context, gj gjVar) {
        gn.a();
        this.e = new ed.a();
        this.f = new dx.a();
        this.b = new ek.a();
        this.e.p = "11.10.1/Android";
        this.e.g = "Android";
        this.e.h = Build.VERSION.RELEASE;
        this.e.e = Build.MANUFACTURER;
        this.e.f = Build.MODEL;
        this.e.l = Locale.getDefault().toString();
        this.e.m = TimeZone.getDefault().getID();
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        String string = Settings.Secure.getString(applicationContext.getContentResolver(), "android_id");
        String strB = !"9774d56d682e549c".equals(string) ? ct.b(string) : null;
        if (strB == null) {
            File fileA = w.a(applicationContext);
            strB = aa.a(new File(fz.c(applicationContext), "deviceid"), fileA != null ? new File(fileA, ".io.5rocks") : null);
        }
        this.e.d = strB;
        String strA = ab.a(applicationContext);
        if (strA != null) {
            this.e.c = strA.replace(":", "").toLowerCase(Locale.US);
        }
        PackageManager packageManager = applicationContext.getPackageManager();
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
        if (telephonyManager != null) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (!ct.c(simCountryIso)) {
                this.e.q = simCountryIso.toUpperCase(Locale.US);
            }
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!ct.c(networkCountryIso)) {
                this.e.r = networkCountryIso.toUpperCase(Locale.US);
            }
            if (ez.b().b("analytics_gather_imei") && packageManager.checkPermission("android.permission.READ_PHONE_STATE", applicationContext.getPackageName()) == 0) {
                try {
                    String deviceId = telephonyManager.getDeviceId();
                    if (!ct.c(deviceId)) {
                        this.e.s = deviceId;
                    }
                } catch (SecurityException e) {
                } catch (RuntimeException e2) {
                }
            }
        }
        String packageName = applicationContext.getPackageName();
        this.e.n = packageName;
        ed.a aVar = this.e;
        Signature[] signatureArrE = ae.e(packageManager, packageName);
        aVar.o = ct.a((signatureArrE == null || signatureArrE.length <= 0) ? null : Base64.encodeToString(cm.a(signatureArrE[0].toByteArray()), 2));
        this.f.c = ae.a(packageManager, packageName);
        this.f.d = Integer.valueOf(ae.b(packageManager, packageName));
        String installerPackageName = packageManager.getInstallerPackageName(packageName);
        if (!ct.c(installerPackageName)) {
            this.f.f = installerPackageName;
        }
        String strA2 = a(packageManager, packageName);
        if (!ct.c(strA2)) {
            this.f.g = strA2;
        }
        a();
        this.c = gjVar;
        String strA3 = this.c.c.a();
        if (strA3 != null && strA3.length() > 0) {
            this.e.p = strA3 + " 11.10.1/Android";
        }
        String strB2 = this.c.b();
        if (strB2 != null) {
            this.b.d = strB2;
        }
        ek.a aVar2 = this.b;
        gj gjVar2 = this.c;
        long jC = gjVar2.b.getLong("it", 0L);
        if (jC == 0) {
            Context context2 = gjVar2.a;
            jC = ae.c(context2.getPackageManager(), context2.getPackageName());
            if (jC == 0) {
                jC = fz.d(gjVar2.a).lastModified();
                if (jC == 0) {
                    Context context3 = gjVar2.a;
                    jC = new File(ae.d(context3.getPackageManager(), context3.getPackageName())).lastModified();
                    if (jC == 0) {
                        jC = System.currentTimeMillis();
                    }
                }
            }
            gjVar2.b.edit().putLong("it", jC).commit();
        }
        aVar2.c = Long.valueOf(jC);
        int iB = this.c.f.b();
        this.b.e = Integer.valueOf(a(7, iB));
        this.b.f = Integer.valueOf(a(30, iB));
        int iB2 = this.c.h.b();
        if (iB2 > 0) {
            this.b.h = Integer.valueOf(iB2);
        }
        long jA = this.c.i.a();
        if (jA > 0) {
            this.b.i = Long.valueOf(jA);
        }
        long jA2 = this.c.j.a();
        if (jA2 > 0) {
            this.b.j = Long.valueOf(jA2);
        }
        long jA3 = this.c.k.a();
        if (jA3 > 0) {
            this.b.k = Long.valueOf(jA3);
        }
        String strA4 = this.c.l.a();
        if (strA4 != null) {
            this.b.l = strA4;
        }
        int iB3 = this.c.m.b();
        if (iB3 > 0) {
            this.b.m = Integer.valueOf(iB3);
        }
        double dA = this.c.n.a();
        if (dA != 0.0d) {
            this.b.n = Double.valueOf(dA);
        }
        long jA4 = this.c.o.a();
        if (jA4 > 0) {
            this.b.o = Long.valueOf(jA4);
        }
        double dA2 = this.c.p.a();
        if (dA2 != 0.0d) {
            this.b.p = Double.valueOf(dA2);
        }
        String strA5 = this.c.g.a();
        if (strA5 != null) {
            try {
                ei eiVar = (ei) ei.c.a(Base64.decode(strA5, 2));
                this.b.g.clear();
                this.b.g.addAll(eiVar.d);
            } catch (IOException e3) {
                this.c.g.c();
            } catch (IllegalArgumentException e4) {
                this.c.g.c();
            }
        }
        this.f.e = this.c.q.a();
        this.b.s = this.c.r.a();
        int iIntValue = this.c.s.a().intValue();
        this.b.t = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
        int iIntValue2 = this.c.t.a().intValue();
        this.b.u = iIntValue2 != -1 ? Integer.valueOf(iIntValue2) : null;
        this.b.v = this.c.u.a();
        this.b.w = this.c.v.a();
        this.b.x = this.c.w.a();
        this.b.y = this.c.x.a();
        this.b.z = this.c.y.a();
        String strA6 = this.c.z.a();
        if (strA6 != null) {
            try {
                ej ejVar = (ej) ej.c.a(Base64.decode(strA6, 2));
                this.b.A.clear();
                this.b.A.addAll(ejVar.d);
            } catch (IOException e5) {
                this.c.z.c();
            } catch (IllegalArgumentException e6) {
                this.c.z.c();
            }
        }
        String strA7 = this.c.A.a();
        boolean zBooleanValue = this.c.B.a().booleanValue();
        if (strA7 != null) {
            this.b.q = strA7;
            this.b.r = Boolean.valueOf(zBooleanValue);
        } else {
            this.b.q = null;
            this.b.r = null;
        }
        this.b.B = this.c.C.a();
        new Thread(new 1()).start();
    }

    private static String a(PackageManager packageManager, String str) {
        Object obj;
        try {
            Bundle bundle = packageManager.getApplicationInfo(str, 128).metaData;
            if (bundle != null && (obj = bundle.get("com.tapjoy.appstore")) != null) {
                return obj.toString().trim();
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return null;
    }

    final void a() {
        Window window;
        synchronized (this) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) this.g.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                Activity activityA = fr.a();
                if (activityA != null && (window = activityA.getWindow()) != null) {
                    int i = displayMetrics.heightPixels;
                    Rect rect = new Rect();
                    window.getDecorView().getWindowVisibleDisplayFrame(rect);
                    displayMetrics.heightPixels = i - rect.top;
                }
                this.e.i = Integer.valueOf(displayMetrics.densityDpi);
                this.e.j = Integer.valueOf(displayMetrics.widthPixels);
                this.e.k = Integer.valueOf(displayMetrics.heightPixels);
            } catch (Exception e) {
            }
        }
    }

    public final ee b() {
        ee eeVar;
        boolean z;
        synchronized (this) {
            this.e.l = Locale.getDefault().toString();
            this.e.m = TimeZone.getDefault().getID();
            boolean z2 = false;
            long jCurrentTimeMillis = System.currentTimeMillis() - 259200000;
            Iterator it = this.b.g.iterator();
            while (it.hasNext()) {
                if (((eh) it.next()).g.longValue() <= jCurrentTimeMillis) {
                    it.remove();
                    z = true;
                } else {
                    z = z2;
                }
                z2 = z;
            }
            if (z2) {
                g();
            }
            eeVar = new ee(this.e.b(), this.f.b(), this.b.b());
        }
        return eeVar;
    }

    final String c() {
        String strA;
        synchronized (this) {
            strA = this.c.d.a();
        }
        return strA;
    }

    public final ef d() {
        Calendar calendar;
        long timeInMillis;
        int i;
        int i2;
        int i3;
        ef efVar = null;
        int i4 = 1;
        synchronized (this) {
            Calendar calendar2 = Calendar.getInstance();
            int i5 = calendar2.get(5) + (calendar2.get(1) * 10000) + (calendar2.get(2) * 100) + 100;
            int iIntValue = this.c.e.a().intValue();
            if (iIntValue != i5) {
                if (iIntValue == 0) {
                    this.b.e = 1;
                    this.b.f = 1;
                    efVar = new ef("fq7_0_1", "fq30_0_1", null);
                } else {
                    int iIntValue2 = this.c.f.a().intValue();
                    int iA = a(7, iIntValue2);
                    int iA2 = a(30, iIntValue2);
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.set(iIntValue / 10000, ((iIntValue / 100) % 100) - 1, iIntValue % 100);
                    int iSignum = Integer.signum(calendar2.get(1) - calendar3.get(1));
                    switch (iSignum) {
                        case -1:
                            Calendar calendar4 = (Calendar) calendar3.clone();
                            calendar4.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
                            calendar = calendar4;
                            timeInMillis = calendar3.getTimeInMillis();
                            i = 0;
                            while (calendar.getTimeInMillis() < timeInMillis) {
                                calendar.add(5, 1);
                                i++;
                            }
                            i2 = iSignum > 0 ? -i : i;
                            break;
                        case 0:
                        default:
                            i2 = calendar2.get(6) - calendar3.get(6);
                            break;
                        case 1:
                            Calendar calendar5 = (Calendar) calendar2.clone();
                            calendar5.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
                            long timeInMillis2 = calendar2.getTimeInMillis();
                            calendar = calendar5;
                            timeInMillis = timeInMillis2;
                            i = 0;
                            while (calendar.getTimeInMillis() < timeInMillis) {
                                calendar.add(5, 1);
                                i++;
                            }
                            if (iSignum > 0) {
                            }
                            break;
                    }
                    if (Math.abs(i2) >= 30) {
                        i3 = 0;
                    } else if (i2 >= 0) {
                        i3 = iIntValue2 << i2;
                    } else {
                        i3 = iIntValue2 >> (-i2);
                    }
                    int i6 = i3 | 1;
                    int iA3 = a(7, i6);
                    int iA4 = a(30, i6);
                    this.b.e = Integer.valueOf(iA3);
                    this.b.f = Integer.valueOf(iA4);
                    efVar = new ef("fq7_" + iA + "_" + iA3, "fq30_" + iA2 + "_" + iA4, null);
                    i4 = i6;
                }
                this.c.e.a(i5);
                this.c.f.a(i4);
            }
        }
        return efVar;
    }

    private static int a(int i, int i2) {
        return Integer.bitCount(((1 << i) - 1) & i2);
    }

    final boolean a(String str, long j, boolean z) {
        synchronized (this) {
            int size = this.b.g.size();
            for (int i = 0; i < size; i++) {
                eh ehVar = (eh) this.b.g.get(i);
                if (ehVar.f.equals(str)) {
                    if (!z) {
                        return false;
                    }
                    eh.a aVarB = ehVar.b();
                    aVarB.d = Long.valueOf(j);
                    this.b.g.set(i, aVarB.b());
                    return true;
                }
            }
            this.b.g.add(new eh(str, Long.valueOf(j)));
            g();
            return true;
        }
    }

    private void g() {
        this.c.g.a(Base64.encodeToString(ei.c.b(new ei(this.b.g)), 2));
    }

    public final boolean a(String str) {
        boolean z;
        synchronized (this) {
            this.c.q.a(str);
            if (str != null) {
                z = cr.a(this.f.e, str) ? false : true;
                this.f.e = str;
            } else {
                z = this.f.e != null;
                this.f.e = null;
            }
        }
        return z;
    }

    public final boolean b(String str) {
        boolean z;
        synchronized (this) {
            this.c.r.a(str);
            z = !cr.a(this.b.s, str);
            if (z) {
                this.b.s = str;
            }
        }
        return z;
    }

    public final boolean a(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.s.a(num);
            z = !cr.a(this.b.t, num);
            if (z) {
                this.b.t = num;
            }
        }
        return z;
    }

    public final boolean b(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.t.a(num);
            z = !cr.a(this.b.u, num);
            if (z) {
                this.b.u = num;
            }
        }
        return z;
    }

    public final boolean a(int i, String str) {
        synchronized (this) {
            try {
                switch (i) {
                    case 1:
                        this.c.u.a(str);
                        z = cr.a(this.b.v, str) ? false : true;
                        if (z) {
                            this.b.v = str;
                        }
                        break;
                    case 2:
                        this.c.v.a(str);
                        z = cr.a(this.b.w, str) ? false : true;
                        if (z) {
                            this.b.w = str;
                        }
                        break;
                    case 3:
                        this.c.w.a(str);
                        z = cr.a(this.b.x, str) ? false : true;
                        if (z) {
                            this.b.x = str;
                        }
                        break;
                    case 4:
                        this.c.x.a(str);
                        z = cr.a(this.b.y, str) ? false : true;
                        if (z) {
                            this.b.y = str;
                        }
                        break;
                    case 5:
                        this.c.y.a(str);
                        z = cr.a(this.b.z, str) ? false : true;
                        if (z) {
                            this.b.z = str;
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Set e() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.b.A);
        }
        return hashSet;
    }

    public final boolean c(String str) {
        synchronized (this) {
            for (int size = this.b.g.size() - 1; size >= 0; size--) {
                eh ehVar = (eh) this.b.g.get(size);
                if (ehVar.f.equals(str)) {
                    eh.a aVarB = ehVar.b();
                    aVarB.e = Long.valueOf(System.currentTimeMillis());
                    this.b.g.set(size, aVarB.b());
                    g();
                    return true;
                }
            }
            return false;
        }
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            fd fdVar = new fd();
            boolean zA = fdVar.a(gc.a(gc.this));
            synchronized (gc.this) {
                try {
                    if (zA) {
                        String strA = ct.a(fdVar.a);
                        boolean z = fdVar.b;
                        String strA2 = gc.b(gc.this).A.a();
                        gc.c(gc.this).q = strA;
                        gc.c(gc.this).r = Boolean.valueOf(z);
                        gc.b(gc.this).A.a(strA);
                        gc.b(gc.this).B.a(z);
                        gn.a(strA, z);
                        if (!ct.c(strA2) && !strA.equals(strA2)) {
                            gc.b(gc.this).a(false);
                        }
                    } else {
                        gc.c(gc.this).q = null;
                        gc.c(gc.this).r = null;
                        gc.b(gc.this).A.a(null);
                        gc.b(gc.this).B.a(false);
                        gn.a(null, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean f() {
        return ((Boolean) cr.b(this.b.B, ek.r)).booleanValue();
    }

    public final boolean a(boolean z) {
        boolean z2;
        synchronized (this) {
            this.c.C.a(z);
            z2 = z != ((Boolean) cr.b(this.b.B, ek.r)).booleanValue();
            this.b.B = Boolean.valueOf(z);
        }
        return z2;
    }
}
