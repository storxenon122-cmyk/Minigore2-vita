package com.chartboost.sdk.impl;

import android.os.Handler;
import com.chartboost.sdk.impl.ac;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

class ar extends Thread {
    private final as a;
    private final PriorityBlockingQueue b;
    private final Handler c = g.a().a;
    private volatile boolean d = false;

    public ar(as asVar, PriorityBlockingQueue priorityBlockingQueue) {
        this.a = asVar;
        this.b = priorityBlockingQueue;
    }

    @Override
    public void run() throws Throwable {
        ah ahVarA;
        ae aeVarA;
        g.a().b(10);
        while (!this.d) {
            try {
                ac acVar = (ac) this.b.take();
                if (acVar.e.compareAndSet(0, 1)) {
                    acVar.g = System.nanoTime();
                    try {
                        ahVarA = a(acVar);
                        try {
                            try {
                                int iB = ahVarA.b();
                                if (iB >= 200 && iB < 300) {
                                    aeVarA = acVar.a(ahVarA);
                                    ahVarA = null;
                                } else if (iB == 401 || iB == 403) {
                                    aeVarA = ae.a((Exception) new ao());
                                } else {
                                    aeVarA = ae.a((Exception) new ax());
                                }
                                a(acVar, ahVarA, aeVarA);
                            } catch (Exception e) {
                                e = e;
                                a(acVar, ahVarA, ae.a(e));
                            }
                        } catch (Throwable th) {
                            th = th;
                            a(acVar, ahVarA, null);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        ahVarA = null;
                    } catch (Throwable th2) {
                        th = th2;
                        ahVarA = null;
                    }
                }
            } catch (InterruptedException e3) {
            }
        }
    }

    private ah a(ac acVar) throws IOException {
        int i = 10000;
        int i2 = 0;
        while (true) {
            try {
                return a(acVar, i);
            } catch (MalformedURLException e) {
                throw e;
            } catch (SocketTimeoutException e2) {
                if (i2 < 1) {
                    i *= 2;
                    i2++;
                } else {
                    throw e2;
                }
            } catch (IOException e3) {
                throw new av(e3);
            }
        }
    }

    private ah a(ac acVar, int i) throws IOException {
        byte[] bArrB;
        InputStream errorStream;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Throwable th5 = null;
        Object[] objArr = 0;
        aq aqVarA = acVar.a();
        Map map = aqVarA.a;
        HttpURLConnection httpURLConnectionA = this.a.a(acVar);
        httpURLConnectionA.setConnectTimeout(i);
        httpURLConnectionA.setReadTimeout(i);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setDoInput(true);
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnectionA.addRequestProperty(str, (String) map.get(str));
                }
            } catch (Throwable th6) {
                httpURLConnectionA.disconnect();
                throw th6;
            }
        }
        httpURLConnectionA.setRequestMethod(acVar.b.toString());
        if (acVar.b == ac.a.POST && aqVarA.b != null) {
            httpURLConnectionA.setDoOutput(true);
            if (aqVarA.c != null) {
                httpURLConnectionA.addRequestProperty("Content-Type", aqVarA.c);
            }
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionA.getOutputStream());
            Throwable th7 = null;
            try {
                dataOutputStream.write(aqVarA.b);
                if (dataOutputStream != null) {
                    if (0 != 0) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                    } else {
                        dataOutputStream.close();
                    }
                }
            } catch (Throwable th9) {
                try {
                    throw th9;
                } catch (Throwable th10) {
                    th3 = th9;
                    th4 = th10;
                    if (dataOutputStream != null) {
                        throw th4;
                    }
                    if (th3 == null) {
                        dataOutputStream.close();
                        throw th4;
                    }
                    dataOutputStream.close();
                    throw th4;
                }
            }
        }
        int responseCode = httpURLConnectionA.getResponseCode();
        if (responseCode == -1) {
            throw new av("Could not retrieve response code from HttpUrlConnection.");
        }
        if (a(responseCode)) {
            try {
                if (acVar.f != null) {
                    File file = new File(acVar.f.getParentFile(), acVar.f.getName() + ".tmp");
                    bArrB = new byte[0];
                    InputStream inputStream = httpURLConnectionA.getInputStream();
                    Throwable th11 = null;
                    try {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            Throwable th12 = null;
                            try {
                                br.a(inputStream, fileOutputStream);
                                if (fileOutputStream != null) {
                                    if (0 != 0) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th13) {
                                            th12.addSuppressed(th13);
                                        }
                                    } else {
                                        fileOutputStream.close();
                                    }
                                }
                                if (inputStream != null) {
                                    if (0 != 0) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th14) {
                                            th11.addSuppressed(th14);
                                        }
                                    } else {
                                        inputStream.close();
                                    }
                                }
                                if (!file.renameTo(acVar.f)) {
                                    if (file.delete()) {
                                        throw new IOException("Unable to move " + file.getAbsolutePath() + " to " + acVar.f.getAbsolutePath());
                                    }
                                    throw new IOException("Unable to delete " + file.getAbsolutePath() + " after failing to rename to " + acVar.f.getAbsolutePath());
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                th2 = null;
                                if (fileOutputStream != null) {
                                    if (th2 != null) {
                                        fileOutputStream.close();
                                    } else {
                                        fileOutputStream.close();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            if (inputStream != null) {
                                if (th5 != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th17) {
                                        th5.addSuppressed(th17);
                                    }
                                } else {
                                    inputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th18) {
                        try {
                            throw th18;
                        } catch (Throwable th19) {
                            th5 = th18;
                            th = th19;
                            if (inputStream != null) {
                                if (th5 != null) {
                                    inputStream.close();
                                } else {
                                    inputStream.close();
                                }
                            }
                            throw th;
                        }
                    }
                } else {
                    try {
                        errorStream = httpURLConnectionA.getInputStream();
                    } catch (IOException e) {
                        errorStream = httpURLConnectionA.getErrorStream();
                    }
                    bArrB = errorStream != null ? br.b(new BufferedInputStream(errorStream)) : new byte[0];
                    if (errorStream != null) {
                        errorStream.close();
                    }
                }
            } catch (Throwable th20) {
                if (0 != 0) {
                    (objArr == true ? 1 : 0).close();
                }
                throw th20;
            }
        } else {
            bArrB = new byte[0];
        }
        au auVar = new au(responseCode, bArrB);
        httpURLConnectionA.disconnect();
        return auVar;
    }

    private static boolean a(int i) {
        return ((100 <= i && i < 200) || i == 204 || i == 304) ? false : true;
    }

    private <T> void a(ac acVar, ah ahVar, ae aeVar) {
        a aVar = new a(acVar, ahVar, aeVar);
        switch (acVar.h) {
            case 0:
                this.c.post(aVar);
                break;
            case 1:
                aa.a().execute(aVar);
                break;
        }
    }

    private class a<T> implements Runnable {
        private final ac b;
        private final ah c;
        private final ae d;

        public a(ac acVar, ah ahVar, ae aeVar) {
            this.b = acVar;
            this.c = ahVar;
            this.d = aeVar;
        }

        @Override
        public void run() {
            try {
                if (this.d.a()) {
                    this.b.a(this.d.a);
                } else {
                    this.b.a(new ad(this.c, this.d.b));
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(a.class, "run", e);
            }
        }
    }
}
