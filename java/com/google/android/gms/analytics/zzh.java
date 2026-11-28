package com.google.android.gms.analytics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzrk;
import com.google.android.gms.internal.zzrp;
import com.google.android.gms.internal.zztm;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class zzh {
    private static volatile zzh zzach;
    private final Context mContext;
    private final List zzaci;
    private final zzd zzacj;
    private final zza zzack;
    private volatile zzrk zzacl;
    private Thread.UncaughtExceptionHandler zzacm;

    class 1 implements Runnable {
        final zze zzacn;

        1(zze zzeVar) {
            this.zzacn = zzeVar;
        }

        @Override
        public void run() {
            this.zzacn.zzmJ().zza(this.zzacn);
            Iterator it = zzh.zza(zzh.this).iterator();
            while (it.hasNext()) {
                it.next();
            }
            zzh.zza(zzh.this, this.zzacn);
        }
    }

    private class zza extends ThreadPoolExecutor {

        class 1<T> extends FutureTask<T> {
            1(Runnable runnable, Object obj) {
                super(runnable, obj);
            }

            @Override
            protected void setException(Throwable th) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandlerZzb = zzh.zzb(zzh.this);
                if (uncaughtExceptionHandlerZzb != null) {
                    uncaughtExceptionHandlerZzb.uncaughtException(Thread.currentThread(), th);
                } else if (Log.isLoggable("GAv4", 6)) {
                    String strValueOf = String.valueOf(th);
                    Log.e("GAv4", new StringBuilder(String.valueOf(strValueOf).length() + 37).append("MeasurementExecutor: job failed with ").append(strValueOf).toString());
                }
                super.setException(th);
            }
        }

        public zza() {
            super(1, 1, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
            setThreadFactory(new zzb(null));
            allowCoreThreadTimeOut(true);
        }

        @Override
        protected <T> RunnableFuture newTaskFor(Runnable runnable, Object obj) {
            return new 1(runnable, obj);
        }
    }

    private static class zzb implements ThreadFactory {
        private static final AtomicInteger zzacq = new AtomicInteger();

        private zzb() {
        }

        zzb(1 r1) {
            this();
        }

        @Override
        public Thread newThread(Runnable runnable) {
            return new zzc(runnable, new StringBuilder(23).append("measurement-").append(zzacq.incrementAndGet()).toString());
        }
    }

    private static class zzc extends Thread {
        zzc(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    zzh(Context context) {
        Context applicationContext = context.getApplicationContext();
        zzac.zzw(applicationContext);
        this.mContext = applicationContext;
        this.zzack = new zza();
        this.zzaci = new CopyOnWriteArrayList();
        this.zzacj = new zzd();
    }

    static List zza(zzh zzhVar) {
        return zzhVar.zzaci;
    }

    static void zza(zzh zzhVar, zze zzeVar) {
        zzhVar.zzb(zzeVar);
    }

    public static zzh zzam(Context context) {
        zzac.zzw(context);
        if (zzach == null) {
            synchronized (zzh.class) {
                if (zzach == null) {
                    zzach = new zzh(context);
                }
            }
        }
        return zzach;
    }

    static Thread.UncaughtExceptionHandler zzb(zzh zzhVar) {
        return zzhVar.zzacm;
    }

    private void zzb(zze zzeVar) {
        zzac.zzdk("deliver should be called from worker thread");
        zzac.zzb(zzeVar.zzmH(), "Measurement must be submitted");
        List<zzi> listZzmE = zzeVar.zzmE();
        if (listZzmE.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (zzi zziVar : listZzmE) {
            Uri uriZzmr = zziVar.zzmr();
            if (!hashSet.contains(uriZzmr)) {
                hashSet.add(uriZzmr);
                zziVar.zzb(zzeVar);
            }
        }
    }

    public static void zzmR() {
        if (!(Thread.currentThread() instanceof zzc)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public void zza(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.zzacm = uncaughtExceptionHandler;
    }

    public <V> Future zzc(Callable callable) {
        zzac.zzw(callable);
        if (!(Thread.currentThread() instanceof zzc)) {
            return this.zzack.submit(callable);
        }
        FutureTask futureTask = new FutureTask(callable);
        futureTask.run();
        return futureTask;
    }

    void zze(zze zzeVar) {
        if (zzeVar.zzmL()) {
            throw new IllegalStateException("Measurement prototype can't be submitted");
        }
        if (zzeVar.zzmH()) {
            throw new IllegalStateException("Measurement can only be submitted once");
        }
        zze zzeVarZzmC = zzeVar.zzmC();
        zzeVarZzmC.zzmI();
        this.zzack.execute(new 1(zzeVarZzmC));
    }

    public void zzg(Runnable runnable) {
        zzac.zzw(runnable);
        this.zzack.submit(runnable);
    }

    public zzrk zzmP() {
        if (this.zzacl == null) {
            synchronized (this) {
                if (this.zzacl == null) {
                    zzrk zzrkVar = new zzrk();
                    PackageManager packageManager = this.mContext.getPackageManager();
                    String packageName = this.mContext.getPackageName();
                    zzrkVar.setAppId(packageName);
                    zzrkVar.setAppInstallerId(packageManager.getInstallerPackageName(packageName));
                    String str = null;
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(this.mContext.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                packageName = applicationLabel.toString();
                            }
                            str = packageInfo.versionName;
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        String strValueOf = String.valueOf(packageName);
                        Log.e("GAv4", strValueOf.length() != 0 ? "Error retrieving package info: appName set to ".concat(strValueOf) : new String("Error retrieving package info: appName set to "));
                    }
                    zzrkVar.setAppName(packageName);
                    zzrkVar.setAppVersion(str);
                    this.zzacl = zzrkVar;
                }
            }
        }
        return this.zzacl;
    }

    public zzrp zzmQ() {
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        zzrp zzrpVar = new zzrp();
        zzrpVar.setLanguage(zztm.zza(Locale.getDefault()));
        zzrpVar.zzaB(displayMetrics.widthPixels);
        zzrpVar.zzaC(displayMetrics.heightPixels);
        return zzrpVar;
    }
}
