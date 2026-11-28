package com.chartboost.sdk.impl;

import android.os.Handler;
import com.chartboost.sdk.Model.CBError;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

class f implements Runnable {
    final com.chartboost.sdk.Model.a a;
    final JSONObject b;
    private final File d;
    private final Map e;
    private final Handler f;
    private String g = null;
    CBError.CBImpressionError c = null;

    f(com.chartboost.sdk.Model.a aVar, JSONObject jSONObject, File file, Map map, Handler handler) {
        this.a = aVar;
        this.b = jSONObject;
        this.d = file;
        this.e = map;
        this.f = handler;
    }

    @Override
    public void run() throws Throwable {
        FileReader fileReader;
        Throwable th;
        Throwable th2;
        Throwable th3;
        BufferedReader bufferedReader;
        Throwable th4;
        Throwable th5;
        Throwable th6;
        if (this.c != null) {
            try {
                this.a.q().a(this.a, this.c);
                return;
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(getClass(), "run[post error]", e);
                return;
            }
        }
        if (this.g != null) {
            try {
                this.a.q().a(this.a, this.g);
                return;
            } catch (Exception e2) {
                com.chartboost.sdk.Tracking.a.a(getClass(), "run[post success]", e2);
                return;
            }
        }
        try {
            fileReader = new FileReader(this.d);
            th = null;
            try {
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    th4 = null;
                } catch (Throwable th7) {
                    th3 = th7;
                    th2 = null;
                    if (fileReader != null) {
                        throw th3;
                    }
                    if (th2 == null) {
                        fileReader.close();
                        throw th3;
                    }
                    try {
                        fileReader.close();
                        throw th3;
                    } catch (Throwable th8) {
                        th2.addSuppressed(th8);
                        throw th3;
                    }
                    if (this.g == null) {
                        this.c = CBError.CBImpressionError.ERROR_LOADING_WEB_VIEW;
                    }
                    this.f.post(this);
                }
            } catch (Throwable th9) {
                try {
                    throw th9;
                } catch (Throwable th10) {
                    th2 = th9;
                    th3 = th10;
                    if (fileReader != null) {
                        throw th3;
                    }
                    if (th2 == null) {
                        fileReader.close();
                        throw th3;
                    }
                    fileReader.close();
                    throw th3;
                    if (this.g == null) {
                        this.c = CBError.CBImpressionError.ERROR_LOADING_WEB_VIEW;
                    }
                    this.f.post(this);
                }
            }
        } catch (Exception e3) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "run[format html]", e3);
        } catch (OutOfMemoryError e4) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "run[oom]", new Exception(e4));
        }
        try {
            Set<Map.Entry> setEntrySet = this.e.entrySet();
            Iterator it = setEntrySet.iterator();
            int length = 0;
            while (it.hasNext()) {
                length = (((String) ((Map.Entry) it.next()).getValue()).length() * 3) + length;
            }
            StringBuilder sb = new StringBuilder(((int) this.d.length()) + length);
            StringBuilder sb2 = new StringBuilder(2048);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                int iIndexOf = line.indexOf("{{");
                int iIndexOf2 = line.indexOf("{%");
                int iMax = (iIndexOf == -1 || iIndexOf2 == -1) ? Math.max(iIndexOf, iIndexOf2) : Math.min(iIndexOf, iIndexOf2);
                if (iMax == -1) {
                    sb.append(line);
                } else {
                    sb2.setLength(0);
                    sb2.append(line);
                    for (Map.Entry entry : setEntrySet) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        int length2 = str.length();
                        while (true) {
                            iMax = sb2.indexOf(str, iMax);
                            if (-1 != iMax) {
                                sb2.replace(iMax, iMax + length2, str2);
                                iMax += str2.length();
                            }
                        }
                    }
                    sb.append((CharSequence) sb2);
                }
                sb.append("\n");
            }
            this.g = sb.toString();
            if (bufferedReader != null) {
                if (0 != 0) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th11) {
                        th4.addSuppressed(th11);
                    }
                } else {
                    bufferedReader.close();
                }
            }
            if (fileReader != null) {
                if (0 != 0) {
                    try {
                        fileReader.close();
                    } catch (Throwable th12) {
                        th.addSuppressed(th12);
                    }
                } else {
                    fileReader.close();
                }
            }
            if (this.g == null) {
                this.c = CBError.CBImpressionError.ERROR_LOADING_WEB_VIEW;
            }
            this.f.post(this);
        } catch (Throwable th13) {
            try {
                throw th13;
            } catch (Throwable th14) {
                th5 = th13;
                th6 = th14;
                if (bufferedReader != null) {
                    throw th6;
                }
                if (th5 == null) {
                    bufferedReader.close();
                    throw th6;
                }
                bufferedReader.close();
                throw th6;
            }
        }
    }
}
