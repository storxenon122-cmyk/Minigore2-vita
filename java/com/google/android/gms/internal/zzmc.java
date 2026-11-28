package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.zzmd;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.WeakHashMap;

@zzme
public class zzmc implements zzmd {
    private final String zzRg;
    private final zzqh zzuc;
    private static final Object zztX = new Object();
    private static zzmd zzRe = null;
    private final Object zzRf = new Object();
    private final WeakHashMap zzRh = new WeakHashMap();

    class 1 implements Thread.UncaughtExceptionHandler {
        final Thread.UncaughtExceptionHandler zzRi;

        1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.zzRi = uncaughtExceptionHandler;
        }

        @Override
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                zzmc.this.zza(thread, th);
            } catch (Throwable th2) {
                zzpk.e("AdMob exception reporter failed reporting the exception.");
            } finally {
                if (this.zzRi != null) {
                    this.zzRi.uncaughtException(thread, th);
                }
            }
        }
    }

    class 2 implements Thread.UncaughtExceptionHandler {
        final Thread.UncaughtExceptionHandler zzRk;

        2(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.zzRk = uncaughtExceptionHandler;
        }

        @Override
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                zzmc.this.zza(thread, th);
            } catch (Throwable th2) {
                zzpk.e("AdMob exception reporter failed reporting the exception.");
            } finally {
                if (this.zzRk != null) {
                    this.zzRk.uncaughtException(thread, th);
                }
            }
        }
    }

    zzmc(String str, zzqh zzqhVar) {
        this.zzRg = str;
        this.zzuc = zzqhVar;
        zzjl();
        zzjk();
    }

    public static zzmd zzb(Context context, zzqh zzqhVar) {
        synchronized (zztX) {
            if (zzRe == null) {
                if (((Boolean) zzgd.zzBm.get()).booleanValue()) {
                    String packageName = "unknown";
                    try {
                        packageName = context.getApplicationContext().getPackageName();
                    } catch (Throwable th) {
                        zzpk.zzbh("Cannot obtain package name, proceeding.");
                    }
                    zzRe = new zzmc(packageName, zzqhVar);
                } else {
                    zzRe = new zzmd.zza();
                }
            }
        }
        return zzRe;
    }

    private Throwable zzd(Throwable th) {
        Throwable th2;
        if (((Boolean) zzgd.zzBn.get()).booleanValue()) {
            return th;
        }
        LinkedList linkedList = new LinkedList();
        while (th != null) {
            linkedList.push(th);
            th = th.getCause();
        }
        Throwable th3 = null;
        while (!linkedList.isEmpty()) {
            Throwable th4 = (Throwable) linkedList.pop();
            StackTraceElement[] stackTrace = th4.getStackTrace();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new StackTraceElement(th4.getClass().getName(), "<filtered>", "<filtered>", 1));
            boolean z = false;
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (zzaI(stackTraceElement.getClassName())) {
                    arrayList.add(stackTraceElement);
                    z = true;
                } else if (zzaJ(stackTraceElement.getClassName())) {
                    arrayList.add(stackTraceElement);
                } else {
                    arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                }
            }
            if (z) {
                th2 = th3 == null ? new Throwable(th4.getMessage()) : new Throwable(th4.getMessage(), th3);
                th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
            } else {
                th2 = th3;
            }
            th3 = th2;
        }
        return th3;
    }

    private void zzjk() {
        Thread.setDefaultUncaughtExceptionHandler(new 1(Thread.getDefaultUncaughtExceptionHandler()));
    }

    private void zzjl() {
        zza(Looper.getMainLooper().getThread());
    }

    String zza(Class cls, Throwable th, String str) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("device", com.google.android.gms.ads.internal.zzw.zzcM().zzkN()).appendQueryParameter("js", this.zzuc.zzba).appendQueryParameter("appid", this.zzRg).appendQueryParameter("exceptiontype", cls.getName()).appendQueryParameter("stacktrace", stringWriter.toString()).appendQueryParameter("eids", TextUtils.join(",", zzgd.zzfs())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "154081933").appendQueryParameter("rc", "dev").appendQueryParameter("session_id", com.google.android.gms.ads.internal.zzw.zzcQ().getSessionId()).toString();
    }

    public void zza(Thread thread) {
        if (thread == null) {
            return;
        }
        synchronized (this.zzRf) {
            this.zzRh.put(thread, true);
        }
        thread.setUncaughtExceptionHandler(new 2(thread.getUncaughtExceptionHandler()));
    }

    protected void zza(Thread thread, Throwable th) {
        if (zzb(th)) {
            zzc(th);
        }
    }

    @Override
    public void zza(Throwable th, String str) {
        Throwable thZzd = zzd(th);
        if (thZzd == null) {
            return;
        }
        Class<?> cls = th.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(zza(cls, thZzd, str));
        com.google.android.gms.ads.internal.zzw.zzcM().zza(arrayList, com.google.android.gms.ads.internal.zzw.zzcQ().zzkn());
    }

    protected boolean zzaI(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith((String) zzgd.zzBo.get())) {
            return true;
        }
        try {
            return Class.forName(str).isAnnotationPresent(zzme.class);
        } catch (Exception e) {
            String strValueOf = String.valueOf(str);
            zzpk.zza(strValueOf.length() != 0 ? "Fail to check class type for class ".concat(strValueOf) : new String("Fail to check class type for class "), e);
            return false;
        }
    }

    protected boolean zzaJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("android.") || str.startsWith("java.");
    }

    protected boolean zzb(Throwable th) {
        if (th == null) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        while (th != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (zzaI(stackTraceElement.getClassName())) {
                    z2 = true;
                }
                if (getClass().getName().equals(stackTraceElement.getClassName())) {
                    z = true;
                }
            }
            th = th.getCause();
        }
        return z2 && !z;
    }

    public void zzc(Throwable th) {
        zza(th, "");
    }
}
