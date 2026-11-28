package com.google.android.gms.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.annotation.WorkerThread;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class zzaty extends zzauh {

    @WorkerThread
    interface zza {
        void zza(String str, int i, Throwable th, byte[] bArr, Map map);
    }

    @WorkerThread
    private static class zzb implements Runnable {
        private final int zzJO;
        private final String zzRg;
        private final Throwable zzZa;
        private final zza zzbsP;
        private final byte[] zzbsQ;
        private final Map zzbsR;

        private zzb(String str, zza zzaVar, int i, Throwable th, byte[] bArr, Map map) {
            com.google.android.gms.common.internal.zzac.zzw(zzaVar);
            this.zzbsP = zzaVar;
            this.zzJO = i;
            this.zzZa = th;
            this.zzbsQ = bArr;
            this.zzRg = str;
            this.zzbsR = map;
        }

        zzb(String str, zza zzaVar, int i, Throwable th, byte[] bArr, Map map, 1 r7) {
            this(str, zzaVar, i, th, bArr, map);
        }

        @Override
        public void run() {
            this.zzbsP.zza(this.zzRg, this.zzJO, this.zzZa, this.zzbsQ, this.zzbsR);
        }
    }

    @WorkerThread
    private class zzc implements Runnable {
        private final URL zzIe;
        private final String zzRg;
        private final byte[] zzaIQ;
        private final zza zzbsS;
        private final Map zzbsT;

        public zzc(String str, URL url, byte[] bArr, Map map, zza zzaVar) {
            com.google.android.gms.common.internal.zzac.zzdr(str);
            com.google.android.gms.common.internal.zzac.zzw(url);
            com.google.android.gms.common.internal.zzac.zzw(zzaVar);
            this.zzIe = url;
            this.zzaIQ = bArr;
            this.zzbsS = zzaVar;
            this.zzRg = str;
            this.zzbsT = map;
        }

        @Override
        public void run() throws Throwable {
            Throwable th;
            Map<String, List<String>> headerFields;
            HttpURLConnection httpURLConnectionZzc;
            OutputStream outputStream;
            Map<String, List<String>> map;
            int i;
            HttpURLConnection httpURLConnection;
            zzaty.this.zzJX();
            int responseCode = 0;
            try {
                httpURLConnectionZzc = zzaty.this.zzc(this.zzIe);
                try {
                    if (this.zzbsT != null) {
                        for (Map.Entry entry : this.zzbsT.entrySet()) {
                            httpURLConnectionZzc.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    if (this.zzaIQ != null) {
                        byte[] bArrZzk = zzaty.this.zzKh().zzk(this.zzaIQ);
                        zzaty.this.zzKl().zzMe().zzj("Uploading data. size", Integer.valueOf(bArrZzk.length));
                        httpURLConnectionZzc.setDoOutput(true);
                        httpURLConnectionZzc.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnectionZzc.setFixedLengthStreamingMode(bArrZzk.length);
                        httpURLConnectionZzc.connect();
                        outputStream = httpURLConnectionZzc.getOutputStream();
                        try {
                            outputStream.write(bArrZzk);
                            outputStream.close();
                        } catch (IOException e) {
                            e = e;
                            map = null;
                            i = 0;
                            httpURLConnection = httpURLConnectionZzc;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    zzaty.this.zzKl().zzLY().zze("Error closing HTTP compressed POST connection output stream. appId", zzatx.zzfE(this.zzRg), e2);
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            zzaty.this.zzKk().zzm(new zzb(this.zzRg, this.zzbsS, i, e, null, map, null));
                        } catch (Throwable th2) {
                            th = th2;
                            headerFields = null;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e3) {
                                    zzaty.this.zzKl().zzLY().zze("Error closing HTTP compressed POST connection output stream. appId", zzatx.zzfE(this.zzRg), e3);
                                }
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            zzaty.this.zzKk().zzm(new zzb(this.zzRg, this.zzbsS, responseCode, null, null, headerFields, null));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnectionZzc.getResponseCode();
                    headerFields = httpURLConnectionZzc.getHeaderFields();
                } catch (IOException e4) {
                    e = e4;
                    map = null;
                    i = responseCode;
                    outputStream = null;
                    httpURLConnection = httpURLConnectionZzc;
                } catch (Throwable th3) {
                    th = th3;
                    headerFields = null;
                    outputStream = null;
                }
                try {
                    byte[] bArrZza = zzaty.zza(zzaty.this, httpURLConnectionZzc);
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    zzaty.this.zzKk().zzm(new zzb(this.zzRg, this.zzbsS, responseCode, null, bArrZza, headerFields, null));
                } catch (IOException e5) {
                    e = e5;
                    map = headerFields;
                    i = responseCode;
                    outputStream = null;
                    httpURLConnection = httpURLConnectionZzc;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    zzaty.this.zzKk().zzm(new zzb(this.zzRg, this.zzbsS, i, e, null, map, null));
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    zzaty.this.zzKk().zzm(new zzb(this.zzRg, this.zzbsS, responseCode, null, null, headerFields, null));
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
                map = null;
                i = 0;
                outputStream = null;
                httpURLConnection = null;
            } catch (Throwable th5) {
                th = th5;
                headerFields = null;
                httpURLConnectionZzc = null;
                outputStream = null;
            }
        }
    }

    public zzaty(zzaue zzaueVar) {
        super(zzaueVar);
    }

    static byte[] zza(zzaty zzatyVar, HttpURLConnection httpURLConnection) throws IOException {
        return zzatyVar.zzc(httpURLConnection);
    }

    @WorkerThread
    private byte[] zzc(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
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
        super.zzJX();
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

    @WorkerThread
    public void zza(String str, URL url, Map map, zza zzaVar) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(url);
        com.google.android.gms.common.internal.zzac.zzw(zzaVar);
        zzKk().zzn(new zzc(str, url, null, map, zzaVar));
    }

    @WorkerThread
    public void zza(String str, URL url, byte[] bArr, Map map, zza zzaVar) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(url);
        com.google.android.gms.common.internal.zzac.zzw(bArr);
        com.google.android.gms.common.internal.zzac.zzw(zzaVar);
        zzKk().zzn(new zzc(str, url, bArr, map, zzaVar));
    }

    @WorkerThread
    protected HttpURLConnection zzc(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain HTTP connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        zzKn().zzLd();
        httpURLConnection.setConnectTimeout(60000);
        zzKn().zzLe();
        httpURLConnection.setReadTimeout(61000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    public boolean zzqa() {
        NetworkInfo activeNetworkInfo;
        zzob();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            activeNetworkInfo = null;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
