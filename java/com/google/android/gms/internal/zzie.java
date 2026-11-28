package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzie implements zzid {
    private final Context mContext;
    private final zzqh zztt;

    class 1 implements Runnable {
        final Map zzGY;
        final zzqw zzHZ;

        class 1 implements Runnable {
            final JSONObject zzIb;

            1(JSONObject jSONObject) {
                this.zzIb = jSONObject;
            }

            @Override
            public void run() {
                1.this.zzHZ.zzb("fetchHttpRequestCompleted", this.zzIb);
                zzpk.zzbf("Dispatched http response.");
            }
        }

        1(Map map, zzqw zzqwVar) {
            this.zzGY = map;
            this.zzHZ = zzqwVar;
        }

        @Override
        public void run() throws Throwable {
            zzpk.zzbf("Received Http request.");
            JSONObject jSONObjectZzaa = zzie.this.zzaa((String) this.zzGY.get("http_request"));
            if (jSONObjectZzaa == null) {
                zzpk.e("Response should not be null.");
            } else {
                zzpo.zzXC.post(new 1(jSONObjectZzaa));
            }
        }
    }

    @zzme
    static class zza {
        private final String mValue;
        private final String zzAX;

        public zza(String str, String str2) {
            this.zzAX = str;
            this.mValue = str2;
        }

        public String getKey() {
            return this.zzAX;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    @zzme
    static class zzb {
        private final String zzId;
        private final URL zzIe;
        private final ArrayList zzIf;
        private final String zzIg;

        public zzb(String str, URL url, ArrayList arrayList, String str2) {
            this.zzId = str;
            this.zzIe = url;
            if (arrayList == null) {
                this.zzIf = new ArrayList();
            } else {
                this.zzIf = arrayList;
            }
            this.zzIg = str2;
        }

        public String zzgl() {
            return this.zzId;
        }

        public URL zzgm() {
            return this.zzIe;
        }

        public ArrayList zzgn() {
            return this.zzIf;
        }

        public String zzgo() {
            return this.zzIg;
        }
    }

    @zzme
    class zzc {
        private final zzd zzIh;
        private final boolean zzIi;
        private final String zzIj;

        public zzc(zzie zzieVar, boolean z, zzd zzdVar, String str) {
            this.zzIi = z;
            this.zzIh = zzdVar;
            this.zzIj = str;
        }

        public String getReason() {
            return this.zzIj;
        }

        public boolean isSuccess() {
            return this.zzIi;
        }

        public zzd zzgp() {
            return this.zzIh;
        }
    }

    @zzme
    static class zzd {
        private final String zzGr;
        private final String zzId;
        private final int zzIk;
        private final List zzIl;

        public zzd(String str, int i, List list, String str2) {
            this.zzId = str;
            this.zzIk = i;
            if (list == null) {
                this.zzIl = new ArrayList();
            } else {
                this.zzIl = list;
            }
            this.zzGr = str2;
        }

        public String getBody() {
            return this.zzGr;
        }

        public int getResponseCode() {
            return this.zzIk;
        }

        public String zzgl() {
            return this.zzId;
        }

        public Iterable zzgq() {
            return this.zzIl;
        }
    }

    public zzie(Context context, zzqh zzqhVar) {
        this.mContext = context;
        this.zztt = zzqhVar;
    }

    protected zzc zza(zzb zzbVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        Exception e;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection3 = null;
        try {
            httpURLConnection2 = (HttpURLConnection) zzbVar.zzgm().openConnection();
        } catch (Exception e2) {
            httpURLConnection = null;
            e = e2;
        } catch (Throwable th) {
            th = th;
        }
        try {
            com.google.android.gms.ads.internal.zzw.zzcM().zza(this.mContext, this.zztt.zzba, false, httpURLConnection2);
            for (zza zzaVar : zzbVar.zzgn()) {
                httpURLConnection2.addRequestProperty(zzaVar.getKey(), zzaVar.getValue());
            }
            if (!TextUtils.isEmpty(zzbVar.zzgo())) {
                httpURLConnection2.setDoOutput(true);
                byte[] bytes = zzbVar.zzgo().getBytes();
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                bufferedOutputStream.write(bytes);
                bufferedOutputStream.close();
            }
            ArrayList arrayList = new ArrayList();
            if (httpURLConnection2.getHeaderFields() != null) {
                for (Map.Entry<String, List<String>> entry : httpURLConnection2.getHeaderFields().entrySet()) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        arrayList.add(new zza(entry.getKey(), it.next()));
                    }
                }
            }
            zzc zzcVar = new zzc(this, true, new zzd(zzbVar.zzgl(), httpURLConnection2.getResponseCode(), arrayList, com.google.android.gms.ads.internal.zzw.zzcM().zza(new InputStreamReader(httpURLConnection2.getInputStream()))), null);
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return zzcVar;
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = httpURLConnection2;
            try {
                zzc zzcVar2 = new zzc(this, false, null, e.toString());
                if (httpURLConnection == null) {
                    return zzcVar2;
                }
                httpURLConnection.disconnect();
                return zzcVar2;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection3 = httpURLConnection;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                }
                throw th;
            }
        } catch (Throwable th3) {
            httpURLConnection3 = httpURLConnection2;
            th = th3;
            if (httpURLConnection3 != null) {
                httpURLConnection3.disconnect();
            }
            throw th;
        }
    }

    protected JSONObject zza(zzd zzdVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_request_id", zzdVar.zzgl());
            if (zzdVar.getBody() != null) {
                jSONObject.put("body", zzdVar.getBody());
            }
            JSONArray jSONArray = new JSONArray();
            for (zza zzaVar : zzdVar.zzgq()) {
                jSONArray.put(new JSONObject().put("key", zzaVar.getKey()).put("value", zzaVar.getValue()));
            }
            jSONObject.put("headers", jSONArray);
            jSONObject.put("response_code", zzdVar.getResponseCode());
        } catch (JSONException e) {
            zzpk.zzb("Error constructing JSON for http response.", e);
        }
        return jSONObject;
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        zzpn.zza(new 1(map, zzqwVar));
    }

    public JSONObject zzaa(String str) throws Throwable {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            String strOptString = "";
            try {
                strOptString = jSONObject.optString("http_request_id");
                zzc zzcVarZza = zza(zzb(jSONObject));
                if (zzcVarZza.isSuccess()) {
                    jSONObject2.put("response", zza(zzcVarZza.zzgp()));
                    jSONObject2.put("success", true);
                } else {
                    jSONObject2.put("response", new JSONObject().put("http_request_id", strOptString));
                    jSONObject2.put("success", false);
                    jSONObject2.put("reason", zzcVarZza.getReason());
                }
                return jSONObject2;
            } catch (Exception e) {
                try {
                    jSONObject2.put("response", new JSONObject().put("http_request_id", strOptString));
                    jSONObject2.put("success", false);
                    jSONObject2.put("reason", e.toString());
                    return jSONObject2;
                } catch (JSONException e2) {
                    return jSONObject2;
                }
            }
        } catch (JSONException e3) {
            zzpk.e("The request is not a valid JSON.");
            try {
                return new JSONObject().put("success", false);
            } catch (JSONException e4) {
                return new JSONObject();
            }
        }
    }

    protected zzb zzb(JSONObject jSONObject) {
        URL url;
        String strOptString = jSONObject.optString("http_request_id");
        String strOptString2 = jSONObject.optString("url");
        String strOptString3 = jSONObject.optString("post_body", null);
        try {
            url = new URL(strOptString2);
        } catch (MalformedURLException e) {
            zzpk.zzb("Error constructing http request.", e);
            url = null;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("headers");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new zza(jSONObjectOptJSONObject.optString("key"), jSONObjectOptJSONObject.optString("value")));
            }
        }
        return new zzb(strOptString, url, arrayList, strOptString3);
    }
}
