package com.immersion.hapticmediasdk.controllers;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import com.immersion.hapticmediasdk.utils.FileManager;
import com.immersion.hapticmediasdk.utils.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class HapticDownloadThread extends Thread {
    private static final String a = "HapticDownloadThread";
    private static final int b = 4096;
    public static final boolean bЕЕ04150415ЕЕ;
    private static final int c = 60000;
    private String d;
    private Handler e;
    private boolean f;
    private Thread g;
    private FileManager h;
    private volatile boolean i;
    private volatile boolean j;

    static {
        bЕЕ04150415ЕЕ = !HapticDownloadThread.class.desiredAssertionStatus();
    }

    public HapticDownloadThread(String str, Handler handler, boolean z, FileManager fileManager) {
        super(a);
        this.i = false;
        this.j = false;
        this.d = str;
        this.e = handler;
        this.f = z;
        this.h = fileManager;
        this.g = this.e.getLooper().getThread();
    }

    @Override
    public void run() {
        Process.setThreadPriority(10);
        try {
            URL url = new URL(this.d);
            if (!bЕЕ04150415ЕЕ && url == null) {
                throw new AssertionError();
            }
            try {
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(c);
                try {
                    writeToFile(uRLConnectionOpenConnection.getInputStream(), uRLConnectionOpenConnection.getContentLength());
                } catch (Exception e) {
                    e.printStackTrace();
                    Message messageObtainMessage = this.e.obtainMessage(8);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("haptic_download_exception", e);
                    messageObtainMessage.setData(bundle);
                    if (this.g.isAlive() && !this.j) {
                        this.e.sendMessage(messageObtainMessage);
                    }
                    Log.e(a, "Fail to download haptic file.");
                } finally {
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                Log.e(a, "Failed to open connection");
            }
        } catch (MalformedURLException e3) {
            e3.printStackTrace();
            Log.e(a, "Malformed Haptic Uri: " + this.d);
        }
    }

    public void terminate() {
        this.j = true;
    }

    public boolean writeToFile(InputStream inputStream, int i) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        int i2;
        int i3 = 0;
        byte[] bArr = new byte[b];
        if (inputStream == null || i <= 0) {
            if (!this.i) {
                Message messageObtainMessage = this.e.obtainMessage(8);
                Bundle bundle = new Bundle();
                bundle.putSerializable("haptic_download_exception", new FileNotFoundException("downloaded an empty file"));
                messageObtainMessage.setData(bundle);
                if (this.g.isAlive() && !this.j) {
                    this.e.sendMessage(messageObtainMessage);
                }
                Log.e(a, "downloaded an empty file");
            }
            this.h.closeCloseable(null);
            this.h.closeCloseable(null);
            return false;
        }
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                String str = this.h.getUniqueFileName(this.d) + "dat.hapt";
                BufferedOutputStream bufferedOutputStreamMakeOutputStreamForStreaming = this.f ? this.h.makeOutputStreamForStreaming(str) : this.h.makeOutputStream(str, bufferedInputStream2);
                if (bufferedOutputStreamMakeOutputStreamForStreaming == null) {
                    if (!this.i) {
                        Message messageObtainMessage2 = this.e.obtainMessage(8);
                        Bundle bundle2 = new Bundle();
                        bundle2.putSerializable("haptic_download_exception", new FileNotFoundException("downloaded an empty file"));
                        messageObtainMessage2.setData(bundle2);
                        if (this.g.isAlive() && !this.j) {
                            this.e.sendMessage(messageObtainMessage2);
                        }
                        Log.e(a, "downloaded an empty file");
                    }
                    this.h.closeCloseable(bufferedInputStream2);
                    this.h.closeCloseable(bufferedOutputStreamMakeOutputStreamForStreaming);
                    return false;
                }
                try {
                    if (this.f) {
                        while (!isInterrupted() && !this.j && (i2 = bufferedInputStream2.read(bArr, 0, b)) >= 0) {
                            bufferedOutputStreamMakeOutputStreamForStreaming.write(bArr, 0, i2);
                            i3 += i2;
                            if (this.g.isAlive()) {
                                if (!this.i) {
                                    this.i = true;
                                }
                                bufferedOutputStreamMakeOutputStreamForStreaming.flush();
                                this.e.sendMessage(this.e.obtainMessage(3, i3, 0));
                            }
                        }
                    } else {
                        this.i = true;
                        if (this.j) {
                            if (!this.i) {
                                Message messageObtainMessage3 = this.e.obtainMessage(8);
                                Bundle bundle3 = new Bundle();
                                bundle3.putSerializable("haptic_download_exception", new FileNotFoundException("downloaded an empty file"));
                                messageObtainMessage3.setData(bundle3);
                                if (this.g.isAlive() && !this.j) {
                                    this.e.sendMessage(messageObtainMessage3);
                                }
                                Log.e(a, "downloaded an empty file");
                            }
                            this.h.closeCloseable(bufferedInputStream2);
                            this.h.closeCloseable(bufferedOutputStreamMakeOutputStreamForStreaming);
                            return true;
                        }
                        this.e.sendMessage(this.e.obtainMessage(3, i, 0));
                    }
                    Log.i(a, "file download completed");
                    if (!this.i) {
                        Message messageObtainMessage4 = this.e.obtainMessage(8);
                        Bundle bundle4 = new Bundle();
                        bundle4.putSerializable("haptic_download_exception", new FileNotFoundException("downloaded an empty file"));
                        messageObtainMessage4.setData(bundle4);
                        if (this.g.isAlive() && !this.j) {
                            this.e.sendMessage(messageObtainMessage4);
                        }
                        Log.e(a, "downloaded an empty file");
                    }
                    this.h.closeCloseable(bufferedInputStream2);
                    this.h.closeCloseable(bufferedOutputStreamMakeOutputStreamForStreaming);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStreamMakeOutputStreamForStreaming;
                    bufferedInputStream = bufferedInputStream2;
                    if (!this.i) {
                        Message messageObtainMessage5 = this.e.obtainMessage(8);
                        Bundle bundle5 = new Bundle();
                        bundle5.putSerializable("haptic_download_exception", new FileNotFoundException("downloaded an empty file"));
                        messageObtainMessage5.setData(bundle5);
                        if (this.g.isAlive() && !this.j) {
                            this.e.sendMessage(messageObtainMessage5);
                        }
                        Log.e(a, "downloaded an empty file");
                    }
                    this.h.closeCloseable(bufferedInputStream);
                    this.h.closeCloseable(bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
            bufferedInputStream = null;
        }
    }
}
