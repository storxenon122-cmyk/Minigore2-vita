package com.google.android.gms.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

class zztf extends zzsa {
    private static final byte[] zzagz = "\n".getBytes();
    private final String zzIA;
    private final zztj zzagy;

    private class zza {
        private int zzagA;
        private ByteArrayOutputStream zzagB = new ByteArrayOutputStream();

        public zza() {
        }

        public byte[] getPayload() {
            return this.zzagB.toByteArray();
        }

        public boolean zzj(zzsz zzszVar) {
            com.google.android.gms.common.internal.zzac.zzw(zzszVar);
            if (this.zzagA + 1 > zztf.this.zznT().zzph()) {
                return false;
            }
            String strZza = zztf.this.zza(zzszVar, false);
            if (strZza == null) {
                zztf.this.zznS().zza(zzszVar, "Error formatting hit");
                return true;
            }
            byte[] bytes = strZza.getBytes();
            int length = bytes.length;
            if (length > zztf.this.zznT().zzoZ()) {
                zztf.this.zznS().zza(zzszVar, "Hit size exceeds the maximum size limit");
                return true;
            }
            if (this.zzagB.size() > 0) {
                length++;
            }
            if (length + this.zzagB.size() > zztf.this.zznT().zzpb()) {
                return false;
            }
            try {
                if (this.zzagB.size() > 0) {
                    this.zzagB.write(zztf.zzqc());
                }
                this.zzagB.write(bytes);
                this.zzagA++;
                return true;
            } catch (IOException e) {
                zztf.this.zze("Failed to write payload when batching hits", e);
                return true;
            }
        }

        public int zzqd() {
            return this.zzagA;
        }
    }

    zztf(zzsc zzscVar) {
        super(zzscVar);
        this.zzIA = zza("GoogleAnalytics", zzsb.VERSION, Build.VERSION.RELEASE, zztm.zza(Locale.getDefault()), Build.MODEL, Build.ID);
        this.zzagy = new zztj(zzscVar.zznR());
    }

    private int zza(URL url, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnectionZzc;
        OutputStream outputStream = null;
        com.google.android.gms.common.internal.zzac.zzw(url);
        com.google.android.gms.common.internal.zzac.zzw(bArr);
        Integer numValueOf = Integer.valueOf(bArr.length);
        zzb("POST bytes, url", numValueOf, url);
        ?? r2 = numValueOf;
        if (zzkI()) {
            String str = new String(bArr);
            zza("Post payload\n", str);
            r2 = str;
        }
        try {
            try {
                getContext().getPackageName();
                httpURLConnectionZzc = zzc(url);
                try {
                    httpURLConnectionZzc.setDoOutput(true);
                    httpURLConnectionZzc.setFixedLengthStreamingMode(bArr.length);
                    httpURLConnectionZzc.connect();
                    outputStream = httpURLConnectionZzc.getOutputStream();
                    outputStream.write(bArr);
                    zzb(httpURLConnectionZzc);
                    int responseCode = httpURLConnectionZzc.getResponseCode();
                    if (responseCode == 200) {
                        zzmA().zznP();
                    }
                    zzb("POST status", Integer.valueOf(responseCode));
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e) {
                            zze("Error closing http post connection output stream", e);
                        }
                    }
                    if (httpURLConnectionZzc == null) {
                        return responseCode;
                    }
                    httpURLConnectionZzc.disconnect();
                    return responseCode;
                } catch (IOException e2) {
                    e = e2;
                    zzd("Network POST connection error", e);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e3) {
                            zze("Error closing http post connection output stream", e3);
                        }
                    }
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    return 0;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (IOException e4) {
                        zze("Error closing http post connection output stream", e4);
                    }
                }
                if (r2 != 0) {
                    r2.disconnect();
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnectionZzc = null;
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
            if (0 != 0) {
                outputStream.close();
            }
            if (r2 != 0) {
                r2.disconnect();
            }
            throw th;
        }
    }

    private static String zza(String str, String str2, String str3, String str4, String str5, String str6) {
        return String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", str, str2, str3, str4, str5, str6);
    }

    private void zza(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }

    private int zzb(URL url) {
        com.google.android.gms.common.internal.zzac.zzw(url);
        zzb("GET request", url);
        HttpURLConnection httpURLConnectionZzc = null;
        try {
            httpURLConnectionZzc = zzc(url);
            httpURLConnectionZzc.connect();
            zzb(httpURLConnectionZzc);
            int responseCode = httpURLConnectionZzc.getResponseCode();
            if (responseCode == 200) {
                zzmA().zznP();
            }
            zzb("GET status", Integer.valueOf(responseCode));
        } catch (IOException e) {
            zzd("Network GET connection error", e);
            return 0;
        } finally {
            if (httpURLConnectionZzc != null) {
                httpURLConnectionZzc.disconnect();
            }
        }
    }

    private int zzb(URL url, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnectionZzc;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2 = null;
        com.google.android.gms.common.internal.zzac.zzw(url);
        com.google.android.gms.common.internal.zzac.zzw(bArr);
        try {
            getContext().getPackageName();
            byte[] bArrZzk = zzk(bArr);
            zza("POST compressed size, ratio %, url", Integer.valueOf(bArrZzk.length), Long.valueOf((100 * ((long) bArrZzk.length)) / ((long) bArr.length)), url);
            if (bArrZzk.length > bArr.length) {
                zzc("Compressed payload is larger then uncompressed. compressed, uncompressed", Integer.valueOf(bArrZzk.length), Integer.valueOf(bArr.length));
            }
            if (zzkI()) {
                String strValueOf = String.valueOf(new String(bArr));
                zza("Post payload", strValueOf.length() != 0 ? "\n".concat(strValueOf) : new String("\n"));
            }
            httpURLConnectionZzc = zzc(url);
            try {
                httpURLConnectionZzc.setDoOutput(true);
                httpURLConnectionZzc.addRequestProperty("Content-Encoding", "gzip");
                httpURLConnectionZzc.setFixedLengthStreamingMode(bArrZzk.length);
                httpURLConnectionZzc.connect();
                outputStream = httpURLConnectionZzc.getOutputStream();
            } catch (IOException e) {
                e = e;
                httpURLConnection = httpURLConnectionZzc;
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStream.write(bArrZzk);
                outputStream.close();
                zzb(httpURLConnectionZzc);
                int responseCode = httpURLConnectionZzc.getResponseCode();
                if (responseCode == 200) {
                    zzmA().zznP();
                }
                zzb("POST status", Integer.valueOf(responseCode));
                if (httpURLConnectionZzc == null) {
                    return responseCode;
                }
                httpURLConnectionZzc.disconnect();
                return responseCode;
            } catch (IOException e2) {
                e = e2;
                outputStream2 = outputStream;
                httpURLConnection = httpURLConnectionZzc;
                try {
                    zzd("Network compressed POST connection error", e);
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (IOException e3) {
                            zze("Error closing http compressed post connection output stream", e3);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnectionZzc = httpURLConnection;
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (IOException e4) {
                            zze("Error closing http compressed post connection output stream", e4);
                        }
                    }
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream2 = outputStream;
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                if (httpURLConnectionZzc != null) {
                    httpURLConnectionZzc.disconnect();
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnectionZzc = null;
        }
    }

    private URL zzb(zzsz zzszVar, String str) {
        String string;
        if (zzszVar.zzpS()) {
            String strValueOf = String.valueOf(zznT().zzpj());
            String strValueOf2 = String.valueOf(zznT().zzpl());
            string = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length() + String.valueOf(str).length()).append(strValueOf).append(strValueOf2).append("?").append(str).toString();
        } else {
            String strValueOf3 = String.valueOf(zznT().zzpk());
            String strValueOf4 = String.valueOf(zznT().zzpl());
            string = new StringBuilder(String.valueOf(strValueOf3).length() + 1 + String.valueOf(strValueOf4).length() + String.valueOf(str).length()).append(strValueOf3).append(strValueOf4).append("?").append(str).toString();
        }
        try {
            return new URL(string);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private void zzb(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            do {
            } while (inputStream.read(new byte[1024]) > 0);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    zze("Error closing http connection input stream", e);
                }
            }
        }
    }

    private boolean zzg(zzsz zzszVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        String strZza = zza(zzszVar, !zzszVar.zzpS());
        if (strZza == null) {
            zznS().zza(zzszVar, "Error formatting hit for upload");
            return true;
        }
        if (strZza.length() <= zznT().zzoY()) {
            URL urlZzb = zzb(zzszVar, strZza);
            if (urlZzb != null) {
                return zzb(urlZzb) == 200;
            }
            zzbT("Failed to build collect GET endpoint url");
            return false;
        }
        String strZza2 = zza(zzszVar, false);
        if (strZza2 == null) {
            zznS().zza(zzszVar, "Error formatting hit for POST upload");
            return true;
        }
        byte[] bytes = strZza2.getBytes();
        if (bytes.length > zznT().zzpa()) {
            zznS().zza(zzszVar, "Hit payload exceeds size limit");
            return true;
        }
        URL urlZzh = zzh(zzszVar);
        if (urlZzh != null) {
            return zza(urlZzh, bytes) == 200;
        }
        zzbT("Failed to build collect POST endpoint url");
        return false;
    }

    private URL zzh(zzsz zzszVar) {
        String strConcat;
        if (zzszVar.zzpS()) {
            String strValueOf = String.valueOf(zznT().zzpj());
            String strValueOf2 = String.valueOf(zznT().zzpl());
            strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        } else {
            String strValueOf3 = String.valueOf(zznT().zzpk());
            String strValueOf4 = String.valueOf(zznT().zzpl());
            strConcat = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        }
        try {
            return new URL(strConcat);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private String zzi(zzsz zzszVar) {
        return String.valueOf(zzszVar.zzpP());
    }

    private static byte[] zzk(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private URL zzqb() {
        String strValueOf = String.valueOf(zznT().zzpj());
        String strValueOf2 = String.valueOf(zznT().zzpm());
        try {
            return new URL(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    static byte[] zzqc() {
        return zzagz;
    }

    String zza(zzsz zzszVar, boolean z) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry entry : zzszVar.zzfE().entrySet()) {
                String str = (String) entry.getKey();
                if (!"ht".equals(str) && !"qt".equals(str) && !"AppUID".equals(str) && !"z".equals(str) && !"_gmsv".equals(str)) {
                    zza(sb, str, (String) entry.getValue());
                }
            }
            zza(sb, "ht", String.valueOf(zzszVar.zzpQ()));
            zza(sb, "qt", String.valueOf(zznR().currentTimeMillis() - zzszVar.zzpQ()));
            if (z) {
                long jZzpT = zzszVar.zzpT();
                zza(sb, "z", jZzpT != 0 ? String.valueOf(jZzpT) : zzi(zzszVar));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            zze("Failed to encode name or value", e);
            return null;
        }
    }

    List zza(List list, boolean z) {
        com.google.android.gms.common.internal.zzac.zzax(!list.isEmpty());
        zza("Uploading batched hits. compression, count", Boolean.valueOf(z), Integer.valueOf(list.size()));
        zza zzaVar = new zza();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzsz zzszVar = (zzsz) it.next();
            if (!zzaVar.zzj(zzszVar)) {
                break;
            }
            arrayList.add(Long.valueOf(zzszVar.zzpP()));
        }
        if (zzaVar.zzqd() == 0) {
            return arrayList;
        }
        URL urlZzqb = zzqb();
        if (urlZzqb == null) {
            zzbT("Failed to build batching endpoint url");
            return Collections.emptyList();
        }
        int iZzb = z ? zzb(urlZzqb, zzaVar.getPayload()) : zza(urlZzqb, zzaVar.getPayload());
        if (200 == iZzb) {
            zza("Batched upload completed. Hits batched", Integer.valueOf(zzaVar.zzqd()));
            return arrayList;
        }
        zza("Network error uploading hits. status code", Integer.valueOf(iZzb));
        if (zznT().zzpp().contains(Integer.valueOf(iZzb))) {
            zzbS("Server instructed the client to stop batching");
            this.zzagy.start();
        }
        return Collections.emptyList();
    }

    HttpURLConnection zzc(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain http connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout(zznT().zzpw());
        httpURLConnection.setReadTimeout(zznT().zzpx());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", this.zzIA);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    @Override
    protected void zzmS() {
        zza("Network initialized. User agent", this.zzIA);
    }

    public boolean zzqa() {
        NetworkInfo activeNetworkInfo;
        zzmR();
        zzob();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzbP("No network connectivity");
        return false;
    }

    public List zzt(List list) {
        boolean z;
        boolean z2 = true;
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(list);
        if (zznT().zzpp().isEmpty() || !this.zzagy.zzA(zznT().zzpi() * 1000)) {
            z2 = false;
            z = false;
        } else {
            z = zznT().zzpn() != zzsj.NONE;
            if (zznT().zzpo() != zzsm.GZIP) {
                z2 = false;
            }
        }
        return z ? zza(list, z2) : zzu(list);
    }

    List zzu(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzsz zzszVar = (zzsz) it.next();
            if (!zzg(zzszVar)) {
                break;
            }
            arrayList.add(Long.valueOf(zzszVar.zzpP()));
            if (arrayList.size() >= zznT().zzpg()) {
                break;
            }
        }
        return arrayList;
    }
}
