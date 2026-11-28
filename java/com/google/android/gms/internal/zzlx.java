package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzlw;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpv;
import com.google.android.gms.internal.zzql;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzlx implements Callable<zzpb> {
    static long zzQl = TimeUnit.SECONDS.toMillis(60);
    private final Context mContext;
    private final zzlw zzGN;
    private final zzaw zzGP;
    private final zzpb.zza zzPR;
    private int zzPY;
    private final zzpv zzQu;
    private final com.google.android.gms.ads.internal.zzs zzQv;
    private boolean zzQw;
    private List zzQx;
    private JSONObject zzQy;
    private String zzQz;
    private final Object zzrJ = new Object();
    private final zzgl zzsn;

    class 1 extends zzlw.zza {
        final String zzQA;
        final zzb zzQB;
        final zzqj zzQC;

        class 1 implements zzid {
            final zzjj zzGW;

            1(zzjj zzjjVar) {
                this.zzGW = zzjjVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                JSONObject jSONObject;
                boolean z;
                try {
                    String str = (String) map.get("success");
                    String str2 = (String) map.get("failure");
                    if (TextUtils.isEmpty(str2)) {
                        jSONObject = new JSONObject(str);
                        z = true;
                    } else {
                        jSONObject = new JSONObject(str2);
                        z = false;
                    }
                } catch (JSONException e) {
                    zzpk.zzb("Malformed native JSON response.", e);
                }
                if (1.this.zzQA.equals(jSONObject.optString("ads_id", ""))) {
                    this.zzGW.zzb("/nativeAdPreProcess", 1.this.zzQB.zzQU);
                    if (z) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ads");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            1.this.zzQC.zzh(jSONArrayOptJSONArray.getJSONObject(0));
                            return;
                        } else {
                            zzlx.this.zzU(3);
                            1.this.zzQC.zzh(null);
                            return;
                        }
                    }
                    zzlx.this.zzU(0);
                    com.google.android.gms.common.internal.zzac.zza(zzlx.this.zzjf(), "Unable to set the ad state error!");
                    1.this.zzQC.zzh(null);
                }
            }
        }

        1(String str, zzb zzbVar, zzqj zzqjVar) {
            this.zzQA = str;
            this.zzQB = zzbVar;
            this.zzQC = zzqjVar;
        }

        @Override
        public void zze(zzjj zzjjVar) {
            1 r0 = new 1(zzjjVar);
            this.zzQB.zzQU = r0;
            zzjjVar.zza("/nativeAdPreProcess", r0);
            try {
                JSONObject jSONObject = new JSONObject(zzlx.zza(zzlx.this).zzWm.body);
                jSONObject.put("ads_id", this.zzQA);
                zzjjVar.zza("google.afma.nativeAds.preProcessJsonGmsg", jSONObject);
            } catch (JSONException e) {
                zzpk.zzc("Exception occurred while invoking javascript", e);
                this.zzQC.zzh(null);
            }
        }

        @Override
        public void zzjd() {
            this.zzQC.zzh(null);
        }
    }

    class 2 implements Runnable {
        final zzqj zzQF;
        final String zzQG;

        2(zzqj zzqjVar, String str) {
            this.zzQF = zzqjVar;
            this.zzQG = str;
        }

        @Override
        public void run() {
            this.zzQF.zzh((zzhs) zzlx.zzb(zzlx.this).zzcu().get(this.zzQG));
        }
    }

    class 3 implements zzid {
        final zzgx zzQH;

        3(zzgx zzgxVar) {
            this.zzQH = zzgxVar;
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzlx.zza(zzlx.this, this.zzQH, (String) map.get("asset"));
        }
    }

    class 4 extends zzlw.zza {
        final zzid zzQI;

        4(zzlx zzlxVar, zzid zzidVar) {
            this.zzQI = zzidVar;
        }

        @Override
        public void zze(zzjj zzjjVar) {
            zzjjVar.zza("/nativeAdCustomClick", this.zzQI);
        }
    }

    class 5 implements zzql.zza<List<zzgu>, zzgs> {
        final String zzQJ;
        final Integer zzQK;
        final Integer zzQL;
        final int zzQM;
        final int zzQN;
        final int zzQO;
        final int zzQP;
        final boolean zzQQ;

        5(zzlx zzlxVar, String str, Integer num, Integer num2, int i, int i2, int i3, int i4, boolean z) {
            this.zzQJ = str;
            this.zzQK = num;
            this.zzQL = num2;
            this.zzQM = i;
            this.zzQN = i2;
            this.zzQO = i3;
            this.zzQP = i4;
            this.zzQQ = z;
        }

        @Override
        public zzgs apply(List list) {
            zzgs zzgsVar;
            if (list != null) {
                try {
                    if (list.isEmpty()) {
                        zzgsVar = null;
                    } else {
                        zzgsVar = new zzgs(this.zzQJ, zzlx.zzi(list), this.zzQK, this.zzQL, this.zzQM > 0 ? Integer.valueOf(this.zzQM) : null, this.zzQN + this.zzQO, this.zzQP, this.zzQQ);
                    }
                } catch (RemoteException e) {
                    zzpk.zzb("Could not get attribution icon", e);
                    return null;
                }
            } else {
                zzgsVar = null;
            }
            return zzgsVar;
        }
    }

    class 6 implements zzpv.zza<zzgu> {
        final String zzMo;
        final boolean zzQR;
        final double zzQS;
        final boolean zzQT;

        6(boolean z, double d, boolean z2, String str) {
            this.zzQR = z;
            this.zzQS = d;
            this.zzQT = z2;
            this.zzMo = str;
        }

        @Override
        @TargetApi(19)
        public zzgu zzh(InputStream inputStream) {
            Bitmap bitmapDecodeStream;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDensity = (int) (160.0d * this.zzQS);
            if (!this.zzQT) {
                options.inPreferredConfig = Bitmap.Config.RGB_565;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            } catch (Exception e) {
                zzpk.zzb("Error grabbing image.", e);
                bitmapDecodeStream = null;
            }
            if (bitmapDecodeStream == null) {
                zzlx.this.zza(2, this.zzQR);
                return null;
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (com.google.android.gms.common.util.zzt.zzzl() && zzpk.zzkI()) {
                int width = bitmapDecodeStream.getWidth();
                zzpk.v(new StringBuilder(108).append("Decoded image w: ").append(width).append(" h:").append(bitmapDecodeStream.getHeight()).append(" bytes: ").append(bitmapDecodeStream.getAllocationByteCount()).append(" time: ").append(jUptimeMillis2 - jUptimeMillis).append(" on ui thread: ").append(Looper.getMainLooper().getThread() == Thread.currentThread()).toString());
            }
            return new zzgu(new BitmapDrawable(Resources.getSystem(), bitmapDecodeStream), Uri.parse(this.zzMo), this.zzQS);
        }

        @Override
        public zzgu zzji() {
            zzlx.this.zza(2, this.zzQR);
            return null;
        }
    }

    public interface zza<T extends zzha.zza> {
        zzha.zza zza(zzlx zzlxVar, JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException;
    }

    class zzb {
        public zzid zzQU;

        zzb(zzlx zzlxVar) {
        }
    }

    public zzlx(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzpv zzpvVar, zzaw zzawVar, zzpb.zza zzaVar, zzgl zzglVar) {
        this.mContext = context;
        this.zzQv = zzsVar;
        this.zzQu = zzpvVar;
        this.zzPR = zzaVar;
        this.zzGP = zzawVar;
        this.zzsn = zzglVar;
        this.zzGN = zza(context, zzaVar, zzsVar, zzawVar);
        this.zzGN.zziT();
        this.zzQw = false;
        this.zzPY = -2;
        this.zzQx = null;
        this.zzQz = null;
    }

    private zzha.zza zza(zza zzaVar, JSONObject jSONObject, String str) throws ExecutionException, JSONException, InterruptedException {
        if (zzjf() || zzaVar == null || jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("tracking_urls_and_actions");
        String[] strArrZzd = zzd(jSONObject2, "impression_tracking_urls");
        this.zzQx = strArrZzd == null ? null : Arrays.asList(strArrZzd);
        this.zzQy = jSONObject2.optJSONObject("active_view");
        this.zzQz = jSONObject.optString("debug_signals");
        zzha.zza zzaVarZza = zzaVar.zza(this, jSONObject);
        if (zzaVarZza == null) {
            zzpk.e("Failed to retrieve ad assets.");
            return null;
        }
        zzaVarZza.zzb(new zzhb(this.mContext, this.zzQv, this.zzGN, this.zzGP, jSONObject, zzaVarZza, this.zzPR.zzTi.zzvn, str));
        return zzaVarZza;
    }

    static zzpb.zza zza(zzlx zzlxVar) {
        return zzlxVar.zzPR;
    }

    private zzqm zza(JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        String string = z ? jSONObject.getString("url") : jSONObject.optString("url");
        double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        if (!TextUtils.isEmpty(string)) {
            return z2 ? new zzqk(new zzgu(null, Uri.parse(string), dOptDouble)) : this.zzQu.zza(string, new 6(z, dOptDouble, zOptBoolean, string));
        }
        zza(0, z);
        return new zzqk(null);
    }

    private void zza(zzha.zza zzaVar) {
        if (zzaVar instanceof zzgx) {
            zzb zzbVar = new zzb(this);
            3 r1 = new 3((zzgx) zzaVar);
            zzbVar.zzQU = r1;
            this.zzGN.zza(new 4(this, r1));
        }
    }

    static void zza(zzlx zzlxVar, zzhn zzhnVar, String str) {
        zzlxVar.zzb(zzhnVar, str);
    }

    private JSONObject zzaH(String str) throws ExecutionException, JSONException, InterruptedException, TimeoutException {
        if (zzjf()) {
            return null;
        }
        zzqj zzqjVar = new zzqj();
        this.zzGN.zza(new 1(str, new zzb(this), zzqjVar));
        return (JSONObject) zzqjVar.get(zzQl, TimeUnit.MILLISECONDS);
    }

    static com.google.android.gms.ads.internal.zzs zzb(zzlx zzlxVar) {
        return zzlxVar.zzQv;
    }

    private zzpb zzb(zzha.zza zzaVar) {
        int i;
        synchronized (this.zzrJ) {
            i = this.zzPY;
            if (zzaVar == null && this.zzPY == -2) {
                i = 0;
            }
        }
        return new zzpb(this.zzPR.zzTi.zzRy, null, this.zzPR.zzWm.zzKF, i, this.zzPR.zzWm.zzKG, this.zzQx, this.zzPR.zzWm.orientation, this.zzPR.zzWm.zzKL, this.zzPR.zzTi.zzRB, false, null, null, null, null, null, 0L, this.zzPR.zzvr, this.zzPR.zzWm.zzSm, this.zzPR.zzWg, this.zzPR.zzWh, this.zzPR.zzWm.zzSs, this.zzQy, i != -2 ? null : zzaVar, null, null, null, this.zzPR.zzWm.zzSF, this.zzPR.zzWm.zzSG, null, this.zzPR.zzWm.zzKI, this.zzQz);
    }

    static zzqw zzb(zzqm zzqmVar) {
        try {
            return (zzqw) zzqmVar.get(((Integer) zzgd.zzEs.get()).intValue(), TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            zzpk.zzc("InterruptedException occurred while waiting for video to load", e);
            Thread.currentThread().interrupt();
            return null;
        } catch (CancellationException e2) {
            e = e2;
            zzpk.zzc("Exception occurred while waiting for video to load", e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            zzpk.zzc("Exception occurred while waiting for video to load", e);
            return null;
        } catch (TimeoutException e4) {
            e = e4;
            zzpk.zzc("Exception occurred while waiting for video to load", e);
            return null;
        }
    }

    private Integer zzb(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException e) {
            return null;
        }
    }

    private void zzb(zzhn zzhnVar, String str) {
        try {
            zzhr zzhrVarZzz = this.zzQv.zzz(zzhnVar.getCustomTemplateId());
            if (zzhrVarZzz != null) {
                zzhrVarZzz.zza(zzhnVar, str);
            }
        } catch (RemoteException e) {
            zzpk.zzc(new StringBuilder(String.valueOf(str).length() + 40).append("Failed to call onCustomClick for asset ").append(str).append(".").toString(), e);
        }
    }

    private String[] zzd(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArrayOptJSONArray.length()];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            strArr[i] = jSONArrayOptJSONArray.getString(i);
        }
        return strArr;
    }

    private static List zzh(List list) throws RemoteException {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Drawable) com.google.android.gms.dynamic.zzd.zzF(((zzgu) it.next()).zzfP()));
        }
        return arrayList;
    }

    static List zzi(List list) throws RemoteException {
        return zzh(list);
    }

    public void zzU(int i) {
        synchronized (this.zzrJ) {
            this.zzQw = true;
            this.zzPY = i;
        }
    }

    zzlw zza(Context context, zzpb.zza zzaVar, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar) {
        return new zzlw(context, zzaVar, zzsVar, zzawVar);
    }

    zzly zza(Context context, zzaw zzawVar, zzpb.zza zzaVar, zzgl zzglVar, com.google.android.gms.ads.internal.zzs zzsVar) {
        return new zzly(context, zzawVar, zzaVar, zzglVar, zzsVar);
    }

    public zzqm zza(JSONObject jSONObject, String str, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject2 = z ? jSONObject.getJSONObject(str) : jSONObject.optJSONObject(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return zza(jSONObject2, z, z2);
    }

    public List zza(JSONObject jSONObject, String str, boolean z, boolean z2, boolean z3) throws JSONException {
        JSONArray jSONArray = z ? jSONObject.getJSONArray(str) : jSONObject.optJSONArray(str);
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null || jSONArray.length() == 0) {
            zza(0, z);
            return arrayList;
        }
        int length = z3 ? jSONArray.length() : 1;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            arrayList.add(zza(jSONObject2, z, z2));
        }
        return arrayList;
    }

    public Future zza(JSONObject jSONObject, String str, boolean z) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        boolean zOptBoolean = jSONObject2.optBoolean("require", true);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return zza(jSONObject2, zOptBoolean, z);
    }

    public void zza(int i, boolean z) {
        if (z) {
            zzU(i);
        }
    }

    protected zza zzc(JSONObject jSONObject) throws ExecutionException, JSONException, InterruptedException, TimeoutException {
        if (zzjf() || jSONObject == null) {
            return null;
        }
        String string = jSONObject.getString("template_id");
        boolean z = this.zzPR.zzTi.zzvF != null ? this.zzPR.zzTi.zzvF.zzHa : false;
        boolean z2 = this.zzPR.zzTi.zzvF != null ? this.zzPR.zzTi.zzvF.zzHc : false;
        if ("2".equals(string)) {
            return new zzlz(z, z2);
        }
        if ("1".equals(string)) {
            return new zzma(z, z2);
        }
        if ("3".equals(string)) {
            String string2 = jSONObject.getString("custom_template_id");
            zzqj zzqjVar = new zzqj();
            zzpo.zzXC.post(new 2(zzqjVar, string2));
            if (zzqjVar.get(zzQl, TimeUnit.MILLISECONDS) != null) {
                return new zzmb(z);
            }
            String strValueOf = String.valueOf(jSONObject.getString("custom_template_id"));
            zzpk.e(strValueOf.length() != 0 ? "No handler for custom template: ".concat(strValueOf) : new String("No handler for custom template: "));
        } else {
            zzU(0);
        }
        return null;
    }

    public zzqm zzc(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return new zzqk(null);
        }
        if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("vast_xml"))) {
            return zza(this.mContext, this.zzGP, this.zzPR, this.zzsn, this.zzQv).zze(jSONObjectOptJSONObject);
        }
        zzpk.zzbh("Required field 'vast_xml' is missing");
        return new zzqk(null);
    }

    public zzqm zzd(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return new zzqk(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("text");
        int iOptInt = jSONObjectOptJSONObject.optInt("text_size", -1);
        Integer numZzb = zzb(jSONObjectOptJSONObject, "text_color");
        Integer numZzb2 = zzb(jSONObjectOptJSONObject, "bg_color");
        int iOptInt2 = jSONObjectOptJSONObject.optInt("animation_ms", 1000);
        int iOptInt3 = jSONObjectOptJSONObject.optInt("presentation_ms", 4000);
        int i = (this.zzPR.zzTi.zzvF == null || this.zzPR.zzTi.zzvF.versionCode < 2) ? 1 : this.zzPR.zzTi.zzvF.zzHd;
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("allow_pub_rendering");
        List arrayList = new ArrayList();
        if (jSONObjectOptJSONObject.optJSONArray("images") != null) {
            arrayList = zza(jSONObjectOptJSONObject, "images", false, false, true);
        } else {
            arrayList.add(zza(jSONObjectOptJSONObject, "image", false, false));
        }
        return zzql.zza(zzql.zzo(arrayList), new 5(this, strOptString, numZzb2, numZzb, iOptInt, iOptInt3, iOptInt2, i, zOptBoolean));
    }

    @Override
    public zzpb call() {
        try {
            this.zzGN.zziU();
            String strZzjg = zzjg();
            JSONObject jSONObjectZzaH = zzaH(strZzjg);
            zzha.zza zzaVarZza = zza(zzc(jSONObjectZzaH), jSONObjectZzaH, strZzjg);
            zza(zzaVarZza);
            return zzb(zzaVarZza);
        } catch (InterruptedException e) {
            if (!this.zzQw) {
                zzU(0);
            }
            return zzb((zzha.zza) null);
        } catch (CancellationException e2) {
            if (!this.zzQw) {
                zzU(0);
            }
            return zzb((zzha.zza) null);
        } catch (ExecutionException e3) {
            if (!this.zzQw) {
                zzU(0);
            }
            return zzb((zzha.zza) null);
        } catch (TimeoutException e4) {
            zzpk.zzc("Timeout when loading native ad.", e4);
            if (!this.zzQw) {
                zzU(0);
            }
            return zzb((zzha.zza) null);
        } catch (JSONException e5) {
            zzpk.zzc("Malformed native JSON response.", e5);
            if (!this.zzQw) {
                zzU(0);
            }
            return zzb((zzha.zza) null);
        }
    }

    public boolean zzjf() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzQw;
        }
        return z;
    }

    String zzjg() {
        return UUID.randomUUID().toString();
    }
}
