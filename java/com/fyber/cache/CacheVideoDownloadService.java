package com.fyber.cache;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.util.SparseArray;
import com.fyber.Fyber;
import com.fyber.cache.internal.ConfigurationBroadcastReceiver;
import com.fyber.cache.internal.a;
import com.fyber.cache.internal.f;
import com.fyber.cache.internal.g;
import com.fyber.cache.internal.h;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.k;
import com.fyber.utils.l;
import com.fyber.utils.u;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

public class CacheVideoDownloadService extends Service {
    private static ConfigurationBroadcastReceiver a;
    private b b;
    private c c;
    private a d;
    private boolean e = false;
    private volatile int f = d.a;
    private volatile boolean g = false;
    private BroadcastReceiver h = new com.fyber.cache.b(this);

    private static final class d {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final int[] d = {a, b, c};
    }

    static int a(CacheVideoDownloadService cacheVideoDownloadService, int i) {
        cacheVideoDownloadService.f = i;
        return i;
    }

    static c a(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.c;
    }

    static boolean a(CacheVideoDownloadService cacheVideoDownloadService, boolean z) {
        cacheVideoDownloadService.g = z;
        return z;
    }

    static boolean b(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.e;
    }

    static a d(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.d;
    }

    static int e(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.f;
    }

    static b f(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.b;
    }

    static boolean g(CacheVideoDownloadService cacheVideoDownloadService) {
        return cacheVideoDownloadService.g;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        if (a == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(a());
            a = new ConfigurationBroadcastReceiver();
            getApplicationContext().registerReceiver(a, intentFilter);
        }
        HandlerThread handlerThread = new HandlerThread("ServiceDispatcherThread", 1);
        handlerThread.start();
        this.b = new b(handlerThread.getLooper());
        if (CacheManager.a().c().c()) {
            CacheManager.a().a(true);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        FyberLogger.i("CacheVideoDownloadService", "onStartCommand called on the service");
        if (intent != null) {
            int intExtra = intent.getIntExtra("action.to.perform", 0);
            if (!CacheManager.a().c().c() || (!this.e && intExtra != 0 && this.f == d.a)) {
                this.b.sendEmptyMessage(100);
                return 2;
            }
            switch (intExtra) {
                case 10:
                    this.f = d.b;
                    this.b.sendEmptyMessage(300);
                    break;
                case 20:
                    int i3 = this.f;
                    this.f = d.a;
                    if (CacheManager.a().e()) {
                        this.f = d.c;
                    } else if (i3 == d.c || !this.e) {
                        this.b.sendEmptyMessage(10);
                    } else {
                        this.d.sendEmptyMessage(200);
                    }
                    break;
                default:
                    if (Fyber.getConfigs().d()) {
                        if (CacheManager.a().e()) {
                            this.f = d.c;
                        } else {
                            this.b.sendEmptyMessage(10);
                        }
                    } else {
                        FyberLogger.i("CacheVideoDownloadService", "The SDK appears to not have been started yet...");
                        this.b.sendEmptyMessage(100);
                    }
                    break;
            }
            return 2;
        }
        FyberLogger.e("CacheVideoDownloadService", "Intent is null. Service is unable to start.");
        if (this.b != null) {
            this.b.sendEmptyMessage(100);
            return 2;
        }
        stopSelf();
        return 2;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        FyberLogger.i("CacheVideoDownloadService", "The service will shutdown");
        CacheManager.a().a(false);
        if (this.b != null) {
            this.b.getLooper().quit();
        }
        if (this.e) {
            this.d.getLooper().quit();
            this.c.getLooper().quit();
            getApplicationContext().unregisterReceiver(this.h);
        }
    }

    private final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 10:
                    CacheVideoDownloadService.a(CacheVideoDownloadService.this, d.c);
                    a();
                    if (!CacheVideoDownloadService.b(CacheVideoDownloadService.this)) {
                        CacheVideoDownloadService.c(CacheVideoDownloadService.this);
                    }
                    CacheVideoDownloadService.a(CacheVideoDownloadService.this).sendEmptyMessage(10);
                    break;
                case 100:
                    a();
                    CacheVideoDownloadService.this.stopSelf();
                    break;
                case 300:
                    a();
                    break;
            }
        }

        private void a() {
            if (CacheVideoDownloadService.a(CacheVideoDownloadService.this) != null) {
                CacheVideoDownloadService.a(CacheVideoDownloadService.this).a();
            }
        }
    }

    private final class c extends Handler {
        private l.a b;
        private boolean c;

        public c(Looper looper) {
            super(looper);
            this.c = false;
        }

        @Override
        public final void handleMessage(Message message) {
            String str;
            k kVar;
            int iB;
            switch (message.what) {
                case 10:
                    FyberLogger.i("CacheVideoDownloadService", "Download handler - Downloading config...");
                    try {
                        String strF = u.a(com.fyber.utils.d.a("precaching"), Fyber.getConfigs().e()).f();
                        FyberLogger.i("CacheVideoDownloadService", "Download handler - Config will be fetched from - " + strF);
                        kVar = (k) k.b(strF).a();
                        iB = kVar.b();
                    } catch (IOException | NullPointerException e) {
                        FyberLogger.e("CacheVideoDownloadService", "An error occurred", e);
                    }
                    if (iB < 200 || iB >= 300) {
                        str = null;
                    } else {
                        str = (String) kVar.c();
                    }
                    CacheVideoDownloadService.d(CacheVideoDownloadService.this).obtainMessage(1100, str).sendToTarget();
                    break;
                case 200:
                    CacheVideoDownloadService.a(CacheVideoDownloadService.this, true);
                    FyberLogger.i("CacheVideoDownloadService", "Download handler - Downloading video...");
                    com.fyber.cache.internal.c cVar = (com.fyber.cache.internal.c) message.obj;
                    int iA = a(cVar);
                    FyberLogger.i("CacheVideoDownloadService", "Download handler - Video state = " + iA);
                    CacheVideoDownloadService.a(CacheVideoDownloadService.this, false);
                    Message messageObtainMessage = CacheVideoDownloadService.d(CacheVideoDownloadService.this).obtainMessage(1160, message.arg1, iA, cVar.b());
                    if (this.c) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("canceled", true);
                        messageObtainMessage.setData(bundle);
                        this.c = false;
                    }
                    messageObtainMessage.sendToTarget();
                    break;
            }
        }

        private synchronized int a(com.fyber.cache.internal.c cVar) {
            int i;
            FyberLogger.i("CacheVideoDownloadService", "Downloading video from URL: " + cVar.b());
            File fileA = cVar.a();
            if (a(fileA)) {
                if (fileA.canWrite()) {
                    try {
                        this.b = (l.a) l.a(cVar.b(), fileA).a(cVar.c() == 1 || fileA.length() > 0).e().c();
                        try {
                            if (this.b.a()) {
                                this.b = null;
                                CacheManager.a().d().b();
                                i = 2;
                            }
                        } catch (l.a.a | l.a.b e) {
                            this.b = null;
                            i = 4;
                        }
                    } catch (IOException e2) {
                        FyberLogger.i("CacheVideoDownloadService", "Video downloading from URL: " + cVar.b() + " has been interrupted.");
                        FyberLogger.e("CacheVideoDownloadService", "An error occurred while downloading the videos: " + e2.getMessage());
                    }
                } else {
                    FyberLogger.i("CacheVideoDownloadService", "No permission granted to write to: " + fileA.getAbsolutePath());
                }
                this.b = null;
                i = 1;
            } else {
                i = 4;
            }
            return i;
        }

        private static boolean a(@NonNull File file) {
            if (!file.exists()) {
                try {
                    if (!file.createNewFile()) {
                        FyberLogger.i("CacheVideoDownloadService", "Cache File with path: " + file.getAbsolutePath() + " has not been created");
                        return false;
                    }
                } catch (IOException e) {
                    FyberLogger.i("CacheVideoDownloadService", "impossible to create cache File with path: " + file.getAbsolutePath());
                    FyberLogger.i("CacheVideoDownloadService", "error creating cache File: " + e.getMessage());
                    return false;
                }
            }
            return true;
        }

        public final void a() {
            removeMessages(200);
            removeMessages(10);
            if (this.b != null) {
                this.c = true;
                FyberLogger.i("CacheVideoDownloadService", "Download handler - canceling downloads");
                this.b.b();
                this.b = null;
            }
        }
    }

    private final class a extends Handler {
        private SparseArray b;
        private int c;

        public a(Looper looper) {
            super(looper);
            this.b = new SparseArray();
            this.c = 0;
        }

        @Override
        public final void handleMessage(Message message) {
            int iB;
            switch (message.what) {
                case 200:
                    if (CacheVideoDownloadService.e(CacheVideoDownloadService.this) == d.a) {
                        if (b()) {
                            FyberLogger.i("CacheVideoDownloadService", "No more videos to download \\m/");
                            CacheVideoDownloadService.f(CacheVideoDownloadService.this).sendEmptyMessage(100);
                        } else if (!CacheVideoDownloadService.g(CacheVideoDownloadService.this)) {
                            a();
                        }
                    }
                    break;
                case 1100:
                    Object obj = message.obj;
                    CacheVideoDownloadService.a(CacheVideoDownloadService.this, d.a);
                    this.c = 0;
                    this.b.clear();
                    if (obj != null) {
                        FyberLogger.i("CacheVideoDownloadService", "Cache config received, parsing...");
                        g gVarA = g.a(obj.toString());
                        com.fyber.cache.internal.b bVarA = gVarA.a();
                        if (bVarA != null) {
                            FyberLogger.i("CacheVideoDownloadService", "Creating cache configuration object");
                            com.fyber.cache.internal.a aVarA = bVarA.a();
                            CacheManager.a().a(aVarA);
                            ArrayList arrayListB = gVarA.b();
                            if (!arrayListB.isEmpty()) {
                                int iC = CacheManager.a().b().c();
                                Iterator it = arrayListB.iterator();
                                int i = 0;
                                while (it.hasNext()) {
                                    this.b.put(i, (h) it.next());
                                    int i2 = i + 1;
                                    if (i2 == iC) {
                                        FyberLogger.i("CacheVideoDownloadService", String.format(Locale.ENGLISH, "There are %d videos to download and the maximum cache slots size is %d", Integer.valueOf(arrayListB.size()), Integer.valueOf(iC)));
                                        FyberLogger.i("CacheVideoDownloadService", "Trimming the list of new videos to download to " + iC);
                                        c();
                                        CacheManager.a().c().a(aVarA.c());
                                        sendEmptyMessage(200);
                                    } else {
                                        i = i2;
                                    }
                                }
                                c();
                                CacheManager.a().c().a(aVarA.c());
                                sendEmptyMessage(200);
                            }
                        }
                    }
                    com.fyber.cache.internal.a aVarB = CacheManager.a().b();
                    if (aVarB == null) {
                        iB = 3600;
                    } else {
                        iB = aVarB.b();
                        FyberLogger.i("CacheVideoDownloadService", "Cache configuration exists, refresh interval is " + iB);
                    }
                    CacheVideoDownloadService.b(CacheVideoDownloadService.this, iB);
                    break;
                case 1160:
                    String string = message.obj.toString();
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    f fVarC = CacheManager.a().c();
                    com.fyber.cache.internal.c cVarA = fVarC.a(string);
                    if (cVarA != null) {
                        FyberLogger.i("CacheVideoDownloadService", "Updating entry " + cVarA.b() + " with state " + i4);
                        cVarA.a(i4);
                        fVarC.b();
                        if (i4 == 2) {
                            a(i3);
                            FyberLogger.i("CacheVideoDownloadService", "Reason - File fully downloaded");
                        } else if (i4 == 4) {
                            a(i3);
                            FyberLogger.i("CacheVideoDownloadService", "Reason - File not downloadable (file not found or no space left)");
                        } else if (cVarA.d() > 10) {
                            a(i3);
                            FyberLogger.i("CacheVideoDownloadService", "Reason - Maximum retry count reached");
                        }
                    } else {
                        FyberLogger.i("CacheVideoDownloadService", "There was no cache entry for the url: " + string);
                        a(i3);
                    }
                    if (!message.getData().getBoolean("canceled", false)) {
                        sendEmptyMessage(200);
                    }
                    break;
                case 1300:
                    CacheVideoDownloadService.f(CacheVideoDownloadService.this).sendEmptyMessage(300);
                    break;
                case 1310:
                    sendEmptyMessage(200);
                    break;
            }
        }

        private void a(int i) {
            FyberLogger.i("CacheVideoDownloadService", "Removing videos to cache, entry num " + i);
            this.b.put(i, null);
            this.c++;
        }

        private boolean a() {
            a.a aVarH = CacheVideoDownloadService.h(CacheVideoDownloadService.this);
            if (aVarH != null) {
                FyberLogger.i("CacheVideoDownloadService", "Queuing video for network " + aVarH.name());
                CacheManager cacheManagerA = CacheManager.a();
                com.fyber.cache.internal.a aVarB = cacheManagerA.b();
                int iC = aVarB.c();
                f fVarC = cacheManagerA.c();
                int iA = aVarB.a(aVarH).a();
                for (int i = 0; i < this.b.size() && i < iA; i++) {
                    h hVar = (h) this.b.get(i);
                    if (hVar != null) {
                        FyberLogger.i("CacheVideoDownloadService", "Queuing video entry for ad_id " + hVar.a() + " and URL " + hVar.b());
                        boolean z = fVarC.a(hVar.b()) == null;
                        com.fyber.cache.internal.c cVarA = fVarC.a(hVar);
                        int iC2 = cVarA.c();
                        if (iC2 == 0 || iC2 == 1) {
                            if (z) {
                                fVarC.b(fVarC.a().size() - iC);
                            }
                            cVarA.a(3);
                            Message messageObtainMessage = CacheVideoDownloadService.a(CacheVideoDownloadService.this).obtainMessage(200, cVarA);
                            messageObtainMessage.arg1 = i;
                            messageObtainMessage.sendToTarget();
                            return true;
                        }
                        if (iC2 == 4) {
                            FyberLogger.i("CacheVideoDownloadService", "The file is marked as NOT_DOWNLOADABLE. Removing it from the current download list.");
                            a(i);
                        } else {
                            FyberLogger.i("CacheVideoDownloadService", "This cache entry will not be queued for download. Current state: " + iC2);
                        }
                    }
                }
            }
            FyberLogger.i("CacheVideoDownloadService", "No videos to be queued for download at the moment");
            if (b()) {
                CacheVideoDownloadService.f(CacheVideoDownloadService.this).sendEmptyMessage(100);
            }
            return false;
        }

        private boolean b() {
            return this.c == this.b.size();
        }

        private void c() {
            FyberLogger.i("CacheVideoDownloadService", "Checking videos already available locally...");
            f fVarC = CacheManager.a().c();
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < this.b.size()) {
                    h hVar = (h) this.b.get(i2);
                    if (hVar != null) {
                        FyberLogger.i("CacheVideoDownloadService", "Video entry for ad_id " + hVar.a() + " and url " + hVar.b());
                        com.fyber.cache.internal.c cVarA = fVarC.a(hVar.b());
                        if (cVarA != null) {
                            FyberLogger.i("CacheVideoDownloadService", "A cache entry already exists for url - " + cVarA.b());
                            if (cVarA.a(hVar)) {
                                FyberLogger.i("CacheVideoDownloadService", "Video entry successfully added to cache entry");
                            } else {
                                FyberLogger.i("CacheVideoDownloadService", "The video entry was already part of this cache entry");
                            }
                            cVarA.e();
                            fVarC.b();
                            if (cVarA.c() == 2) {
                                FyberLogger.i("CacheVideoDownloadService", "Cache entry is already fully downloaded");
                                FyberLogger.i("CacheVideoDownloadService", "Removing URL " + cVarA.b() + " from the new downloads list");
                                this.b.put(i2, null);
                                this.c++;
                            }
                        }
                    }
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }
    }

    private String a() {
        return getPackageName() + ".cache.DONE_PRECACHING";
    }

    static void c(CacheVideoDownloadService cacheVideoDownloadService) {
        if (cacheVideoDownloadService.e) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("ServiceDownloadThread", 1);
        handlerThread.start();
        cacheVideoDownloadService.c = cacheVideoDownloadService.new c(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("ServiceDecisionThread", 1);
        handlerThread2.start();
        cacheVideoDownloadService.d = cacheVideoDownloadService.new a(handlerThread2.getLooper());
        cacheVideoDownloadService.getApplicationContext().registerReceiver(cacheVideoDownloadService.h, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        cacheVideoDownloadService.e = true;
    }

    static void b(CacheVideoDownloadService cacheVideoDownloadService, int i) {
        Intent intent = new Intent(cacheVideoDownloadService.a());
        intent.putExtra("refresh.interval", i);
        FyberLogger.i("CacheVideoDownloadService", "Creating broadcast receiver with refresh interval = " + i);
        cacheVideoDownloadService.sendBroadcast(intent);
    }

    static a.a h(CacheVideoDownloadService cacheVideoDownloadService) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) cacheVideoDownloadService.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            switch (activeNetworkInfo.getType()) {
                case 0:
                    return a.a.b;
                case 1:
                    return a.a.a;
            }
        }
        return null;
    }
}
