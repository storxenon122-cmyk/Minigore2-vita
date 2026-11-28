package com.google.android.gms.internal;

import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@zzme
public final class zzpn {
    private static final ThreadPoolExecutor zzXu = new ThreadPoolExecutor(10, 10, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), zzaW("Default"));
    private static final ThreadPoolExecutor zzXv = new ThreadPoolExecutor(5, 5, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), zzaW("Loader"));

    final class 1 implements Callable<Void> {
        final Runnable zzXw;

        1(Runnable runnable) {
            this.zzXw = runnable;
        }

        @Override
        public Void call() {
            this.zzXw.run();
            return null;
        }
    }

    final class 2 implements Callable<Void> {
        final Runnable zzXw;

        2(Runnable runnable) {
            this.zzXw = runnable;
        }

        @Override
        public Void call() {
            this.zzXw.run();
            return null;
        }
    }

    final class 3 implements Runnable {
        final zzqj zzXx;
        final Callable zzXy;

        3(zzqj zzqjVar, Callable callable) {
            this.zzXx = zzqjVar;
            this.zzXy = callable;
        }

        @Override
        public void run() {
            try {
                Process.setThreadPriority(10);
                this.zzXx.zzh(this.zzXy.call());
            } catch (Exception e) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "AdThreadPool.submit");
                this.zzXx.zze(e);
            }
        }
    }

    final class 4 implements Runnable {
        final zzqj zzXx;
        final Future zzXz;

        4(zzqj zzqjVar, Future future) {
            this.zzXx = zzqjVar;
            this.zzXz = future;
        }

        @Override
        public void run() {
            if (this.zzXx.isCancelled()) {
                this.zzXz.cancel(true);
            }
        }
    }

    final class 5 implements ThreadFactory {
        private final AtomicInteger zzXA = new AtomicInteger(1);
        final String zzXB;

        5(String str) {
            this.zzXB = str;
        }

        @Override
        public Thread newThread(Runnable runnable) {
            String str = this.zzXB;
            return new Thread(runnable, new StringBuilder(String.valueOf(str).length() + 23).append("AdWorker(").append(str).append(") #").append(this.zzXA.getAndIncrement()).toString());
        }
    }

    static {
        zzXu.allowCoreThreadTimeOut(true);
        zzXv.allowCoreThreadTimeOut(true);
    }

    public static zzqm zza(int i, Runnable runnable) {
        return i == 1 ? zza(zzXv, new 1(runnable)) : zza(zzXu, new 2(runnable));
    }

    public static zzqm zza(Runnable runnable) {
        return zza(0, runnable);
    }

    public static <T> zzqm zza(Callable callable) {
        return zza(zzXu, callable);
    }

    public static <T> zzqm zza(ExecutorService executorService, Callable callable) {
        zzqj zzqjVar = new zzqj();
        try {
            zzqjVar.zzd(new 4(zzqjVar, executorService.submit(new 3(zzqjVar, callable))));
        } catch (RejectedExecutionException e) {
            zzpk.zzc("Thread execution is rejected.", e);
            zzqjVar.cancel(true);
        }
        return zzqjVar;
    }

    private static ThreadFactory zzaW(String str) {
        return new 5(str);
    }
}
