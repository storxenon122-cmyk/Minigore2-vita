package com.immersion.hapticmediasdk.controllers;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.immersion.content.EndpointWarp;
import com.immersion.hapticmediasdk.models.NotEnoughHapticBytesAvailableException;
import com.immersion.hapticmediasdk.utils.FileManager;
import com.immersion.hapticmediasdk.utils.Log;
import com.immersion.hapticmediasdk.utils.Profiler;
import com.immersion.hapticmediasdk.utils.RuntimeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import rrrrrr.ccrcrr;
import rrrrrr.crcrrr;
import rrrrrr.rccrrr;
import rrrrrr.rrcrrr;

public class HapticPlaybackThread extends Thread {
    private static final long D = 100;
    private static final int E = 5;
    public static final int HAPTIC_BYTES_AVAILABLE_TO_DOWNLOAD = 3;
    public static final int HAPTIC_DOWNLOAD_ERROR = 8;
    public static final String HAPTIC_DOWNLOAD_EXCEPTION_KEY = "haptic_download_exception";
    public static final int HAPTIC_PAUSE_PLAYBACK = 5;
    public static final int HAPTIC_PLAYBACK_FOR_TIME_CODE = 2;
    public static final int HAPTIC_PLAYBACK_IS_READY = 6;
    public static final int HAPTIC_QUIT_PLAYBACK = 9;
    public static final int HAPTIC_SET_BUFFERING_POSITION = 1;
    public static final int HAPTIC_STOP_PLAYBACK = 4;
    public static final int PAUSE_AV_FOR_HAPTIC_BUFFERING = 7;
    private static final String a = "HapticPlaybackThread";
    private static final int b = Integer.MIN_VALUE;
    private static final String c = "playback_timecode";
    private static final String d = "playback_uptime";
    private RuntimeInfo A;
    private boolean B;
    private FileManager C;
    private final Runnable F;
    private final Runnable G;
    public volatile boolean b0415ЕЕ0415Е0415;
    public volatile boolean bЕ0415Е0415Е0415;
    public Context bЕЕЕ0415Е0415;
    private int e;
    private final String f;
    private Handler g;
    private final Handler h;
    private HapticDownloadThread i;
    private Looper j;
    private IHapticFileReader k;
    private EndpointWarp l;
    private final Profiler m;
    private Object n;
    private Object o;
    private int p;
    private int q;
    private int r;
    private long s;
    private int t;
    private int u;
    private int v;
    private long w;
    private boolean x;
    private boolean y;
    private ArrayList z;

    public HapticPlaybackThread(Context context, String str, Handler handler, boolean z, RuntimeInfo runtimeInfo) {
        super(a);
        this.e = 0;
        this.m = new Profiler();
        this.n = new Object();
        this.o = new Object();
        this.x = false;
        this.y = false;
        this.b0415ЕЕ0415Е0415 = false;
        this.bЕ0415Е0415Е0415 = false;
        this.B = false;
        this.F = new rrcrrr(this);
        this.G = new crcrrr(this);
        this.f = str;
        this.h = handler;
        this.bЕЕЕ0415Е0415 = context;
        this.B = z;
        this.C = new FileManager(context);
        this.A = runtimeInfo;
        this.z = new ArrayList();
    }

    private void a() {
        while (this.i.isAlive()) {
            this.i.terminate();
            this.i.interrupt();
            Thread.currentThread();
            Thread.yield();
        }
    }

    private void a(int i, long j) {
        if (!this.y) {
            try {
                if (this.k == null) {
                    return;
                }
                if (this.l == null) {
                    byte[] encryptedHapticHeader = this.k.getEncryptedHapticHeader();
                    if (encryptedHapticHeader == null) {
                        Log.e(a, "corrupted hapt file or unsupported format");
                        return;
                    }
                    this.l = new EndpointWarp(this.bЕЕЕ0415Е0415, encryptedHapticHeader, encryptedHapticHeader.length);
                    if (this.l == null) {
                        Log.d(a, "Error creating endpointwarp");
                        return;
                    }
                }
                this.l.start();
            } catch (Error e) {
                Log.e(a, e.getMessage());
                return;
            }
        }
        this.bЕ0415Е0415Е0415 = false;
        this.y = true;
        this.v = 0;
        synchronized (this.n) {
            this.u = i;
            this.t = this.u;
            if (this.w != 0) {
                this.w = SystemClock.uptimeMillis();
            }
        }
        this.s = j;
        h();
    }

    private void a(Message message) {
        this.x = true;
        Message messageObtainMessage = this.h.obtainMessage(8);
        messageObtainMessage.setData(message.getData());
        this.h.sendMessage(messageObtainMessage);
    }

    private void b() {
        if (this.i != null) {
            a();
            this.i = null;
        }
        synchronized (this.o) {
            this.g.removeCallbacksAndMessages(null);
        }
        if (this.j != null) {
            this.j.quit();
            this.j = null;
        }
        if (this.k != null) {
            this.k.close();
            this.k = null;
        }
        if (this.l != null) {
            this.l.stop();
            this.l.dispose();
            this.l = null;
        }
        this.C.deleteHapticStorage();
    }

    public static void b04460446044604460446ц(HapticPlaybackThread hapticPlaybackThread, int i, long j) {
        hapticPlaybackThread.a(i, j);
    }

    public static EndpointWarp b0446044604460446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.l;
    }

    public static void b044604460446цц0446(HapticPlaybackThread hapticPlaybackThread) {
        hapticPlaybackThread.g();
    }

    public static int b04460446ц04460446ц(HapticPlaybackThread hapticPlaybackThread, int i) {
        hapticPlaybackThread.p = i;
        return i;
    }

    public static boolean b04460446ц0446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.y;
    }

    public static int b04460446цц04460446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.u;
    }

    public static FileManager b04460446ццц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.C;
    }

    public static int b0446ц044604460446ц(HapticPlaybackThread hapticPlaybackThread, int i) {
        hapticPlaybackThread.r = i;
        return i;
    }

    public static ArrayList b0446ц04460446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.z;
    }

    public static Runnable b0446ц0446ц04460446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.G;
    }

    public static int b0446ц0446цц0446(HapticPlaybackThread hapticPlaybackThread, int i) {
        hapticPlaybackThread.e = i;
        return i;
    }

    public static Runnable b0446цц04460446ц(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.F;
    }

    public static void b0446цц0446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        hapticPlaybackThread.e();
    }

    public static int b0446ццц04460446(HapticPlaybackThread hapticPlaybackThread, int i) {
        int i2 = hapticPlaybackThread.u + i;
        hapticPlaybackThread.u = i2;
        return i2;
    }

    public static IHapticFileReader b0446цццц0446(HapticPlaybackThread hapticPlaybackThread, IHapticFileReader iHapticFileReader) {
        hapticPlaybackThread.k = iHapticFileReader;
        return iHapticFileReader;
    }

    public static void bц0446044604460446ц(HapticPlaybackThread hapticPlaybackThread) {
        hapticPlaybackThread.d();
    }

    public static RuntimeInfo bц044604460446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.A;
    }

    public static void bц04460446цц0446(HapticPlaybackThread hapticPlaybackThread) {
        hapticPlaybackThread.f();
    }

    public static Handler bц0446ц04460446ц(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.g;
    }

    public static void bц0446ц0446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        hapticPlaybackThread.h();
    }

    public static int bц0446цц04460446(HapticPlaybackThread hapticPlaybackThread, int i) {
        hapticPlaybackThread.t = i;
        return i;
    }

    public static String bц0446ццц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.f;
    }

    public static int bцц044604460446ц(HapticPlaybackThread hapticPlaybackThread, int i) {
        hapticPlaybackThread.q = i;
        return i;
    }

    public static Object bцц04460446ц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.o;
    }

    public static long bцц0446ц04460446(HapticPlaybackThread hapticPlaybackThread, long j) {
        hapticPlaybackThread.w = j;
        return j;
    }

    public static int bцц0446цц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.e;
    }

    public static void bццц0446ц0446(HapticPlaybackThread hapticPlaybackThread, Message message) {
        hapticPlaybackThread.a(message);
    }

    public static Object bцццц04460446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.n;
    }

    public static IHapticFileReader bццццц0446(HapticPlaybackThread hapticPlaybackThread) {
        return hapticPlaybackThread.k;
    }

    private void c() {
        synchronized (this) {
            notifyAll();
        }
    }

    private void d() {
        if (this.x) {
            return;
        }
        int i = this.r;
        this.r = i + 1;
        if (i == 5) {
            this.h.sendMessage(this.h.obtainMessage(7, this.p, 0));
            this.g.postDelayed(this.F, D);
        } else if (this.k == null || !this.k.bufferAtPlaybackPosition(this.p)) {
            this.g.postDelayed(this.F, D);
        } else if (this.q != Integer.MIN_VALUE) {
            this.h.sendMessage(this.h.obtainMessage(6, this.p, this.q));
        }
    }

    private void e() {
        try {
            b();
        } catch (Exception e) {
            Log.e(a, "quit() : " + e.getMessage());
        } finally {
            this.b0415ЕЕ0415Е0415 = false;
            c();
        }
    }

    private void f() {
        this.y = false;
        if (this.l != null) {
            this.l.stop();
        }
        this.g.removeCallbacks(this.F);
        removePlaybackCallbacks();
        synchronized (this.n) {
            this.u = 0;
            this.t = 0;
            this.w = 0L;
        }
        this.v = 0;
        this.s = 0L;
        this.bЕ0415Е0415Е0415 = true;
    }

    private void g() {
        this.y = false;
        removePlaybackCallbacks();
    }

    private void h() {
        int i;
        int i2;
        if (this.y) {
            synchronized (this.n) {
                i = this.u;
                i2 = this.t;
            }
            try {
                byte[] bufferForPlaybackPosition = this.k.getBufferForPlaybackPosition(i);
                int hapticBlockIndex = this.k.getHapticBlockIndex(i);
                long blockOffset = this.k.getBlockOffset(i);
                if (bufferForPlaybackPosition == null) {
                    synchronized (this.n) {
                        this.u = 0;
                        this.t = 0;
                    }
                    this.v = 0;
                    this.s = 0L;
                    this.y = false;
                    return;
                }
                long j = ((long) this.v) + this.s;
                ccrcrr ccrcrrVar = new ccrcrr(this, i, i2, bufferForPlaybackPosition, hapticBlockIndex, blockOffset);
                synchronized (this.o) {
                    this.z.add(ccrcrrVar);
                }
                this.g.postAtTime(ccrcrrVar, ((long) this.e) + j);
                this.v += this.e;
                this.m.startTimingII();
            } catch (NotEnoughHapticBytesAvailableException e) {
                this.y = false;
                this.h.sendMessage(this.h.obtainMessage(7, i, 0));
            }
        }
    }

    public Handler getHandler() {
        return this.g;
    }

    public boolean isStarted() {
        return this.b0415ЕЕ0415Е0415;
    }

    public boolean isStopped() {
        return this.bЕ0415Е0415Е0415;
    }

    public void pauseHapticPlayback() {
        this.g.sendEmptyMessage(5);
    }

    public void playHapticForPlaybackPosition(int i, long j) {
        removePlaybackCallbacks();
        this.g.removeMessages(2);
        Bundle bundle = new Bundle();
        bundle.putInt(c, i);
        bundle.putLong(d, j);
        Message messageObtainMessage = this.g.obtainMessage(2);
        messageObtainMessage.setData(bundle);
        this.g.sendMessage(messageObtainMessage);
    }

    public void prepareHapticPlayback(int i, int i2) {
        this.g.removeMessages(1);
        this.g.sendMessage(this.g.obtainMessage(1, i, i2));
    }

    public void quitHapticPlayback() {
        if (this.g.sendEmptyMessage(9)) {
            return;
        }
        this.b0415ЕЕ0415Е0415 = false;
        c();
    }

    public void removePlaybackCallbacks() {
        synchronized (this.o) {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                this.g.removeCallbacks((ccrcrr) it.next());
            }
            this.z.clear();
        }
    }

    @Override
    public void run() {
        Process.setThreadPriority(-19);
        Looper.prepare();
        this.j = Looper.myLooper();
        this.g = new rccrrr(this, null);
        this.i = new HapticDownloadThread(this.f, this.g, this.B, this.C);
        this.i.start();
        this.b0415ЕЕ0415Е0415 = true;
        c();
        Looper.loop();
    }

    public void stopHapticPlayback() {
        this.g.sendEmptyMessage(4);
    }

    public void syncUpdate(int i, long j) {
        synchronized (this.n) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i2 = (int) (((long) i) + (jUptimeMillis - j));
            int i3 = i2 - (((int) (jUptimeMillis - this.w)) + this.u);
            if (50 < Math.abs(i3)) {
                this.u = i3 + this.u;
                this.t = this.u;
                this.g.sendMessage(this.g.obtainMessage(1, i2, Integer.MIN_VALUE));
            }
        }
    }
}
