package com.google.android.gms.internal;

import android.os.SystemClock;
import com.google.android.gms.internal.zzb;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.impl.cookie.DateUtils;

public class zzu implements zzg {
    protected static final boolean DEBUG = zzt.DEBUG;
    private static int zzan = 3000;
    private static int zzao = 4096;
    protected final zzz zzap;
    protected final zzv zzaq;

    public zzu(zzz zzzVar) {
        this(zzzVar, new zzv(zzao));
    }

    public zzu(zzz zzzVar, zzv zzvVar) {
        this.zzap = zzzVar;
        this.zzaq = zzvVar;
    }

    protected static Map zza(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < headerArr.length; i++) {
            treeMap.put(headerArr[i].getName(), headerArr[i].getValue());
        }
        return treeMap;
    }

    private void zza(long j, zzl zzlVar, byte[] bArr, StatusLine statusLine) {
        if (DEBUG || j > zzan) {
            Object[] objArr = new Object[5];
            objArr[0] = zzlVar;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(statusLine.getStatusCode());
            objArr[4] = Integer.valueOf(zzlVar.zzq().zzd());
            zzt.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    private static void zza(String str, zzl zzlVar, zzs zzsVar) throws zzs {
        zzp zzpVarZzq = zzlVar.zzq();
        int iZzp = zzlVar.zzp();
        try {
            zzpVarZzq.zza(zzsVar);
            zzlVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzp)));
        } catch (zzs e) {
            zzlVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iZzp)));
            throw e;
        }
    }

    private void zza(Map map, zzb.zza zzaVar) {
        if (zzaVar == null) {
            return;
        }
        if (zzaVar.zza != null) {
            map.put("If-None-Match", zzaVar.zza);
        }
        if (zzaVar.zzc > 0) {
            map.put("If-Modified-Since", DateUtils.formatDate(new Date(zzaVar.zzc)));
        }
    }

    private byte[] zza(HttpEntity httpEntity) throws zzq, IOException {
        zzab zzabVar = new zzab(this.zzaq, (int) httpEntity.getContentLength());
        try {
            InputStream content = httpEntity.getContent();
            if (content == null) {
                throw new zzq();
            }
            byte[] bArrZzb = this.zzaq.zzb(1024);
            while (true) {
                int i = content.read(bArrZzb);
                if (i == -1) {
                    break;
                }
                zzabVar.write(bArrZzb, 0, i);
            }
            byte[] byteArray = zzabVar.toByteArray();
            try {
                httpEntity.consumeContent();
            } catch (IOException e) {
                zzt.zza("Error occured when calling consumingContent", new Object[0]);
            }
            this.zzaq.zza(bArrZzb);
            zzabVar.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                httpEntity.consumeContent();
            } catch (IOException e2) {
                zzt.zza("Error occured when calling consumingContent", new Object[0]);
            }
            this.zzaq.zza(null);
            zzabVar.close();
            throw th;
        }
    }

    @Override
    public zzj zza(zzl zzlVar) throws zzs {
        byte[] bArr;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            HttpResponse httpResponse = null;
            Map mapEmptyMap = Collections.emptyMap();
            try {
                try {
                    HashMap map = new HashMap();
                    zza(map, zzlVar.zzh());
                    HttpResponse httpResponseZza = this.zzap.zza(zzlVar, map);
                    try {
                        StatusLine statusLine = httpResponseZza.getStatusLine();
                        int statusCode = statusLine.getStatusCode();
                        mapEmptyMap = zza(httpResponseZza.getAllHeaders());
                        if (statusCode == 304) {
                            zzb.zza zzaVarZzh = zzlVar.zzh();
                            if (zzaVarZzh == null) {
                                return new zzj(304, null, mapEmptyMap, true, SystemClock.elapsedRealtime() - jElapsedRealtime);
                            }
                            zzaVarZzh.zzf.putAll(mapEmptyMap);
                            return new zzj(304, zzaVarZzh.data, zzaVarZzh.zzf, true, SystemClock.elapsedRealtime() - jElapsedRealtime);
                        }
                        byte[] bArrZza = httpResponseZza.getEntity() != null ? zza(httpResponseZza.getEntity()) : new byte[0];
                        try {
                            zza(SystemClock.elapsedRealtime() - jElapsedRealtime, zzlVar, bArrZza, statusLine);
                            if (statusCode < 200 || statusCode > 299) {
                                throw new IOException();
                            }
                            return new zzj(statusCode, bArrZza, mapEmptyMap, false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                        } catch (IOException e) {
                            e = e;
                            bArr = bArrZza;
                            httpResponse = httpResponseZza;
                            if (httpResponse == null) {
                                throw new zzk(e);
                            }
                            int statusCode2 = httpResponse.getStatusLine().getStatusCode();
                            zzt.zzc("Unexpected response code %d for %s", Integer.valueOf(statusCode2), zzlVar.getUrl());
                            if (bArr != null) {
                                zzj zzjVar = new zzj(statusCode2, bArr, mapEmptyMap, false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (statusCode2 != 401 && statusCode2 != 403) {
                                    if (statusCode2 >= 400 && statusCode2 <= 499) {
                                        throw new zzd(zzjVar);
                                    }
                                    if (statusCode2 < 500 || statusCode2 > 599) {
                                        throw new zzq(zzjVar);
                                    }
                                    throw new zzq(zzjVar);
                                }
                                zza("auth", zzlVar, new zza(zzjVar));
                            } else {
                                zza("network", zzlVar, new zzi());
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bArr = null;
                        httpResponse = httpResponseZza;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bArr = null;
                }
            } catch (MalformedURLException e4) {
                throw new RuntimeException("Bad URL " + zzlVar.getUrl(), e4);
            } catch (SocketTimeoutException e5) {
                zza("socket", zzlVar, new zzr());
            } catch (ConnectTimeoutException e6) {
                zza("connection", zzlVar, new zzr());
            }
        }
    }
}
