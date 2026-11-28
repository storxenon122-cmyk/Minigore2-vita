package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import java.lang.Thread;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class zzaud extends zzauh {
    private static final AtomicLong zzbtS = new AtomicLong(Long.MIN_VALUE);
    private ExecutorService zzbtI;
    private zzd zzbtJ;
    private zzd zzbtK;
    private final PriorityBlockingQueue zzbtL;
    private final BlockingQueue zzbtM;
    private final Thread.UncaughtExceptionHandler zzbtN;
    private final Thread.UncaughtExceptionHandler zzbtO;
    private final Object zzbtP;
    private final Semaphore zzbtQ;
    private volatile boolean zzbtR;

    static class zza extends RuntimeException {
    }

    private final class zzb implements Thread.UncaughtExceptionHandler {
        private final String zzbtT;

        public zzb(String str) {
            com.google.android.gms.common.internal.zzac.zzw(str);
            this.zzbtT = str;
        }

        @Override
        public synchronized void uncaughtException(Thread thread, Throwable th) {
            zzaud.this.zzKl().zzLY().zzj(this.zzbtT, th);
        }
    }

    private final class zzc<V> extends FutureTask<V> implements Comparable<zzc> {
        private final String zzbtT;
        private final long zzbtV;
        private final boolean zzbtW;

        zzc(Runnable runnable, boolean z, String str) {
            super(runnable, null);
            com.google.android.gms.common.internal.zzac.zzw(str);
            this.zzbtV = zzaud.zzMs().getAndIncrement();
            this.zzbtT = str;
            this.zzbtW = z;
            if (this.zzbtV == Long.MAX_VALUE) {
                zzaud.this.zzKl().zzLY().log("Tasks index overflow");
            }
        }

        zzc(Callable callable, boolean z, String str) {
            super(callable);
            com.google.android.gms.common.internal.zzac.zzw(str);
            this.zzbtV = zzaud.zzMs().getAndIncrement();
            this.zzbtT = str;
            this.zzbtW = z;
            if (this.zzbtV == Long.MAX_VALUE) {
                zzaud.this.zzKl().zzLY().log("Tasks index overflow");
            }
        }

        @Override
        protected void setException(Throwable th) {
            zzaud.this.zzKl().zzLY().zzj(this.zzbtT, th);
            if (th instanceof zza) {
                Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), th);
            }
            super.setException(th);
        }

        @Override
        public int compareTo(@NonNull zzc zzcVar) {
            if (this.zzbtW != zzcVar.zzbtW) {
                return this.zzbtW ? -1 : 1;
            }
            if (this.zzbtV < zzcVar.zzbtV) {
                return -1;
            }
            if (this.zzbtV > zzcVar.zzbtV) {
                return 1;
            }
            zzaud.this.zzKl().zzLZ().zzj("Two tasks share the same index. index", Long.valueOf(this.zzbtV));
            return 0;
        }
    }

    private final class zzd extends Thread {
        private final Object zzbtX;
        private final BlockingQueue zzbtY;

        public zzd(String str, BlockingQueue blockingQueue) {
            com.google.android.gms.common.internal.zzac.zzw(str);
            com.google.android.gms.common.internal.zzac.zzw(blockingQueue);
            this.zzbtX = new Object();
            this.zzbtY = blockingQueue;
            setName(str);
        }

        private void zza(InterruptedException interruptedException) {
            zzaud.this.zzKl().zzMa().zzj(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
        }

        @Override
        public void run() {
            boolean z = false;
            while (!z) {
                try {
                    zzaud.zza(zzaud.this).acquire();
                    z = true;
                } catch (InterruptedException e) {
                    zza(e);
                }
            }
            while (true) {
                try {
                    FutureTask futureTask = (FutureTask) this.zzbtY.poll();
                    if (futureTask == null) {
                        synchronized (this.zzbtX) {
                            if (this.zzbtY.peek() == null && !zzaud.zzb(zzaud.this)) {
                                try {
                                    this.zzbtX.wait(30000L);
                                } catch (InterruptedException e2) {
                                    zza(e2);
                                }
                            }
                        }
                        synchronized (zzaud.zzc(zzaud.this)) {
                            if (this.zzbtY.peek() == null) {
                                break;
                            }
                        }
                    } else {
                        futureTask.run();
                    }
                } catch (Throwable th) {
                    synchronized (zzaud.zzc(zzaud.this)) {
                        zzaud.zza(zzaud.this).release();
                        zzaud.zzc(zzaud.this).notifyAll();
                        if (this == zzaud.zzd(zzaud.this)) {
                            zzaud.zza(zzaud.this, null);
                        } else if (this == zzaud.zze(zzaud.this)) {
                            zzaud.zzb(zzaud.this, null);
                        } else {
                            zzaud.this.zzKl().zzLY().log("Current scheduler thread is neither worker nor network");
                        }
                        throw th;
                    }
                }
            }
            synchronized (zzaud.zzc(zzaud.this)) {
                zzaud.zza(zzaud.this).release();
                zzaud.zzc(zzaud.this).notifyAll();
                if (this == zzaud.zzd(zzaud.this)) {
                    zzaud.zza(zzaud.this, null);
                } else if (this == zzaud.zze(zzaud.this)) {
                    zzaud.zzb(zzaud.this, null);
                } else {
                    zzaud.this.zzKl().zzLY().log("Current scheduler thread is neither worker nor network");
                }
            }
        }

        public void zzhA() {
            synchronized (this.zzbtX) {
                this.zzbtX.notifyAll();
            }
        }
    }

    zzaud(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbtP = new Object();
        this.zzbtQ = new Semaphore(2);
        this.zzbtL = new PriorityBlockingQueue();
        this.zzbtM = new LinkedBlockingQueue();
        this.zzbtN = new zzb("Thread death: Uncaught exception on worker thread");
        this.zzbtO = new zzb("Thread death: Uncaught exception on network thread");
    }

    static AtomicLong zzMs() {
        return zzbtS;
    }

    static zzd zza(zzaud zzaudVar, zzd zzdVar) {
        zzaudVar.zzbtJ = zzdVar;
        return zzdVar;
    }

    static Semaphore zza(zzaud zzaudVar) {
        return zzaudVar.zzbtQ;
    }

    private void zza(zzc zzcVar) {
        synchronized (this.zzbtP) {
            this.zzbtL.add(zzcVar);
            if (this.zzbtJ == null) {
                this.zzbtJ = new zzd("Measurement Worker", this.zzbtL);
                this.zzbtJ.setUncaughtExceptionHandler(this.zzbtN);
                this.zzbtJ.start();
            } else {
                this.zzbtJ.zzhA();
            }
        }
    }

    private void zza(FutureTask futureTask) {
        synchronized (this.zzbtP) {
            this.zzbtM.add(futureTask);
            if (this.zzbtK == null) {
                this.zzbtK = new zzd("Measurement Network", this.zzbtM);
                this.zzbtK.setUncaughtExceptionHandler(this.zzbtO);
                this.zzbtK.start();
            } else {
                this.zzbtK.zzhA();
            }
        }
    }

    static zzd zzb(zzaud zzaudVar, zzd zzdVar) {
        zzaudVar.zzbtK = zzdVar;
        return zzdVar;
    }

    static boolean zzb(zzaud zzaudVar) {
        return zzaudVar.zzbtR;
    }

    static Object zzc(zzaud zzaudVar) {
        return zzaudVar.zzbtP;
    }

    static zzd zzd(zzaud zzaudVar) {
        return zzaudVar.zzbtJ;
    }

    static zzd zze(zzaud zzaudVar) {
        return zzaudVar.zzbtK;
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        if (Thread.currentThread() != this.zzbtK) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    public boolean zzMq() {
        return Thread.currentThread() == this.zzbtJ;
    }

    ExecutorService zzMr() {
        ExecutorService executorService;
        synchronized (this.zzbtP) {
            if (this.zzbtI == null) {
                this.zzbtI = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
            }
            executorService = this.zzbtI;
        }
        return executorService;
    }

    public boolean zzbc() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public <V> Future zzd(Callable callable) throws IllegalStateException {
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(callable);
        zzc zzcVar = new zzc(callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.zzbtJ) {
            zzcVar.run();
        } else {
            zza(zzcVar);
        }
        return zzcVar;
    }

    public <V> Future zze(Callable callable) throws IllegalStateException {
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(callable);
        zzc zzcVar = new zzc(callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.zzbtJ) {
            zzcVar.run();
        } else {
            zza(zzcVar);
        }
        return zzcVar;
    }

    public void zzm(Runnable runnable) throws IllegalStateException {
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(runnable);
        zza(new zzc(runnable, false, "Task exception on worker thread"));
    }

    @Override
    public void zzmR() {
        if (Thread.currentThread() != this.zzbtJ) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override
    protected void zzmS() {
    }

    public void zzn(Runnable runnable) throws IllegalStateException {
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(runnable);
        zza((FutureTask) new zzc(runnable, false, "Task exception on network thread"));
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
