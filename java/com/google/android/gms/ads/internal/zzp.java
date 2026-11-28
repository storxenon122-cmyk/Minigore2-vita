package com.google.android.gms.ads.internal;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.ads.internal.zzg;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgv;
import com.google.android.gms.internal.zzgw;
import com.google.android.gms.internal.zzhf;
import com.google.android.gms.internal.zzid;
import com.google.android.gms.internal.zzjv;
import com.google.android.gms.internal.zzke;
import com.google.android.gms.internal.zzkf;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzqw;
import com.google.android.gms.internal.zzqx;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzp {

    final class 1 implements zzqx.zza {
        final zzgv zztQ;
        final String zztR;
        final zzqw zztS;

        1(zzgv zzgvVar, String str, zzqw zzqwVar) {
            this.zztQ = zzgvVar;
            this.zztR = str;
            this.zztS = zzqwVar;
        }

        @Override
        public void zza(zzqw zzqwVar, boolean z) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("headline", this.zztQ.getHeadline());
                jSONObject.put("body", this.zztQ.getBody());
                jSONObject.put("call_to_action", this.zztQ.getCallToAction());
                jSONObject.put("price", this.zztQ.getPrice());
                jSONObject.put("star_rating", String.valueOf(this.zztQ.getStarRating()));
                jSONObject.put("store", this.zztQ.getStore());
                jSONObject.put("icon", zzp.zza(this.zztQ.zzfQ()));
                JSONArray jSONArray = new JSONArray();
                List images = this.zztQ.getImages();
                if (images != null) {
                    Iterator it = images.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(zzp.zza(zzp.zzf(it.next())));
                    }
                }
                jSONObject.put("images", jSONArray);
                jSONObject.put("extras", zzp.zzb(this.zztQ.getExtras(), this.zztR));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("assets", jSONObject);
                jSONObject2.put("template_id", "2");
                this.zztS.zza("google.afma.nativeExpressAds.loadAssets", jSONObject2);
            } catch (JSONException e) {
                zzpk.zzc("Exception occurred when loading assets", e);
            }
        }
    }

    final class 2 implements zzqx.zza {
        final String zztR;
        final zzqw zztS;
        final zzgw zztT;

        2(zzgw zzgwVar, String str, zzqw zzqwVar) {
            this.zztT = zzgwVar;
            this.zztR = str;
            this.zztS = zzqwVar;
        }

        @Override
        public void zza(zzqw zzqwVar, boolean z) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("headline", this.zztT.getHeadline());
                jSONObject.put("body", this.zztT.getBody());
                jSONObject.put("call_to_action", this.zztT.getCallToAction());
                jSONObject.put("advertiser", this.zztT.getAdvertiser());
                jSONObject.put("logo", zzp.zza(this.zztT.zzfV()));
                JSONArray jSONArray = new JSONArray();
                List images = this.zztT.getImages();
                if (images != null) {
                    Iterator it = images.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(zzp.zza(zzp.zzf(it.next())));
                    }
                }
                jSONObject.put("images", jSONArray);
                jSONObject.put("extras", zzp.zzb(this.zztT.getExtras(), this.zztR));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("assets", jSONObject);
                jSONObject2.put("template_id", "1");
                this.zztS.zza("google.afma.nativeExpressAds.loadAssets", jSONObject2);
            } catch (JSONException e) {
                zzpk.zzc("Exception occurred when loading assets", e);
            }
        }
    }

    final class 3 implements zzid {
        final CountDownLatch zzsw;

        3(CountDownLatch countDownLatch) {
            this.zzsw = countDownLatch;
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            this.zzsw.countDown();
            zzqwVar.getView().setVisibility(0);
        }
    }

    final class 4 implements zzid {
        final CountDownLatch zzsw;

        4(CountDownLatch countDownLatch) {
            this.zzsw = countDownLatch;
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzpk.zzbh("Adapter returned an ad, but assets substitution failed");
            this.zzsw.countDown();
            zzqwVar.destroy();
        }
    }

    final class 5 implements zzid {
        final zzke zztU;
        final zzg.zza zztV;
        final zzkf zztW;

        5(zzke zzkeVar, zzg.zza zzaVar, zzkf zzkfVar) {
            this.zztU = zzkeVar;
            this.zztV = zzaVar;
            this.zztW = zzkfVar;
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            View view = zzqwVar.getView();
            if (view == null) {
                return;
            }
            try {
                if (this.zztU != null) {
                    if (this.zztU.getOverrideClickHandling()) {
                        zzp.zzb(zzqwVar);
                    } else {
                        this.zztU.zzl(com.google.android.gms.dynamic.zzd.zzA(view));
                        this.zztV.onClick();
                    }
                } else if (this.zztW != null) {
                    if (this.zztW.getOverrideClickHandling()) {
                        zzp.zzb(zzqwVar);
                    } else {
                        this.zztW.zzl(com.google.android.gms.dynamic.zzd.zzA(view));
                        this.zztV.onClick();
                    }
                }
            } catch (RemoteException e) {
                zzpk.zzc("Unable to call handleClick on mapper", e);
            }
        }
    }

    private static zzgv zza(zzke zzkeVar) throws RemoteException {
        return new zzgv(zzkeVar.getHeadline(), zzkeVar.getImages(), zzkeVar.getBody(), zzkeVar.zzfQ(), zzkeVar.getCallToAction(), zzkeVar.getStarRating(), zzkeVar.getStore(), zzkeVar.getPrice(), null, zzkeVar.getExtras(), null, null);
    }

    private static zzgw zza(zzkf zzkfVar) throws RemoteException {
        return new zzgw(zzkfVar.getHeadline(), zzkfVar.getImages(), zzkfVar.getBody(), zzkfVar.zzfV(), zzkfVar.getCallToAction(), zzkfVar.getAdvertiser(), null, zzkfVar.getExtras(), null, null);
    }

    static zzid zza(@Nullable zzke zzkeVar, @Nullable zzkf zzkfVar, zzg.zza zzaVar) {
        return new 5(zzkeVar, zzaVar, zzkfVar);
    }

    static zzid zza(CountDownLatch countDownLatch) {
        return new 3(countDownLatch);
    }

    private static String zza(@Nullable Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap == null) {
            zzpk.zzbh("Bitmap is null. Returning empty string");
            return "";
        }
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        String strValueOf = String.valueOf("data:image/png;base64,");
        String strValueOf2 = String.valueOf(strEncodeToString);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    static String zza(@Nullable zzhf zzhfVar) {
        if (zzhfVar == null) {
            zzpk.zzbh("Image is null. Returning empty string");
            return "";
        }
        try {
            Uri uri = zzhfVar.getUri();
            if (uri != null) {
                return uri.toString();
            }
        } catch (RemoteException e) {
            zzpk.zzbh("Unable to get image uri. Trying data uri next");
        }
        return zzb(zzhfVar);
    }

    private static JSONObject zza(@Nullable Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bundle == null || TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject(str);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (bundle.containsKey(next)) {
                if ("image".equals(jSONObject2.getString(next))) {
                    Object obj = bundle.get(next);
                    if (obj instanceof Bitmap) {
                        jSONObject.put(next, zza((Bitmap) obj));
                    } else {
                        zzpk.zzbh("Invalid type. An image type extra should return a bitmap");
                    }
                } else if (bundle.get(next) instanceof Bitmap) {
                    zzpk.zzbh("Invalid asset type. Bitmap should be returned only for image type");
                } else {
                    jSONObject.put(next, String.valueOf(bundle.get(next)));
                }
            }
        }
        return jSONObject;
    }

    public static void zza(@Nullable zzpb zzpbVar, zzg.zza zzaVar) {
        if (zzpbVar == null || !zzh(zzpbVar)) {
            return;
        }
        zzqw zzqwVar = zzpbVar.zzNH;
        View view = zzqwVar != null ? zzqwVar.getView() : null;
        if (view == null) {
            zzpk.zzbh("AdWebView is null");
            return;
        }
        try {
            List list = zzpbVar.zzLi != null ? zzpbVar.zzLi.zzKB : null;
            if (list == null || list.isEmpty()) {
                zzpk.zzbh("No template ids present in mediation response");
                return;
            }
            zzke zzkeVarZzhc = zzpbVar.zzLj != null ? zzpbVar.zzLj.zzhc() : null;
            zzkf zzkfVarZzhd = zzpbVar.zzLj != null ? zzpbVar.zzLj.zzhd() : null;
            if (list.contains("2") && zzkeVarZzhc != null) {
                zzkeVarZzhc.zzm(com.google.android.gms.dynamic.zzd.zzA(view));
                if (!zzkeVarZzhc.getOverrideImpressionRecording()) {
                    zzkeVarZzhc.recordImpression();
                }
                zzqwVar.zzlv().zza("/nativeExpressViewClicked", zza(zzkeVarZzhc, (zzkf) null, zzaVar));
                return;
            }
            if (!list.contains("1") || zzkfVarZzhd == null) {
                zzpk.zzbh("No matching template id and mapper");
                return;
            }
            zzkfVarZzhd.zzm(com.google.android.gms.dynamic.zzd.zzA(view));
            if (!zzkfVarZzhd.getOverrideImpressionRecording()) {
                zzkfVarZzhd.recordImpression();
            }
            zzqwVar.zzlv().zza("/nativeExpressViewClicked", zza((zzke) null, zzkfVarZzhd, zzaVar));
        } catch (RemoteException e) {
            zzpk.zzc("Error occurred while recording impression and registering for clicks", e);
        }
    }

    private static void zza(zzqw zzqwVar) {
        View.OnClickListener onClickListenerZzlK = zzqwVar.zzlK();
        if (onClickListenerZzlK != null) {
            onClickListenerZzlK.onClick(zzqwVar.getView());
        }
    }

    private static void zza(zzqw zzqwVar, zzgv zzgvVar, String str) {
        zzqwVar.zzlv().zza(new 1(zzgvVar, str, zzqwVar));
    }

    private static void zza(zzqw zzqwVar, zzgw zzgwVar, String str) {
        zzqwVar.zzlv().zza(new 2(zzgwVar, str, zzqwVar));
    }

    private static void zza(zzqw zzqwVar, CountDownLatch countDownLatch) {
        zzqwVar.zzlv().zza("/nativeExpressAssetsLoaded", zza(countDownLatch));
        zzqwVar.zzlv().zza("/nativeExpressAssetsLoadingFailed", zzb(countDownLatch));
    }

    public static boolean zza(zzqw zzqwVar, zzjv zzjvVar, CountDownLatch countDownLatch) {
        boolean zZzb = false;
        try {
            zZzb = zzb(zzqwVar, zzjvVar, countDownLatch);
        } catch (RemoteException e) {
            zzpk.zzc("Unable to invoke load assets", e);
        } catch (RuntimeException e2) {
            countDownLatch.countDown();
            throw e2;
        }
        if (!zZzb) {
            countDownLatch.countDown();
        }
        return zZzb;
    }

    static zzid zzb(CountDownLatch countDownLatch) {
        return new 4(countDownLatch);
    }

    private static String zzb(zzhf zzhfVar) {
        String strZza;
        try {
            IObjectWrapper iObjectWrapperZzfP = zzhfVar.zzfP();
            if (iObjectWrapperZzfP == null) {
                zzpk.zzbh("Drawable is null. Returning empty string");
                strZza = "";
            } else {
                Drawable drawable = (Drawable) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapperZzfP);
                if (drawable instanceof BitmapDrawable) {
                    strZza = zza(((BitmapDrawable) drawable).getBitmap());
                } else {
                    zzpk.zzbh("Drawable is not an instance of BitmapDrawable. Returning empty string");
                    strZza = "";
                }
            }
            return strZza;
        } catch (RemoteException e) {
            zzpk.zzbh("Unable to get drawable. Returning empty string");
            return "";
        }
    }

    static JSONObject zzb(Bundle bundle, String str) throws JSONException {
        return zza(bundle, str);
    }

    static void zzb(zzqw zzqwVar) {
        zza(zzqwVar);
    }

    private static boolean zzb(zzqw zzqwVar, zzjv zzjvVar, CountDownLatch countDownLatch) throws RemoteException {
        View view = zzqwVar.getView();
        if (view == null) {
            zzpk.zzbh("AdWebView is null");
            return false;
        }
        view.setVisibility(4);
        List list = zzjvVar.zzLi.zzKB;
        if (list == null || list.isEmpty()) {
            zzpk.zzbh("No template ids present in mediation response");
            return false;
        }
        zza(zzqwVar, countDownLatch);
        zzke zzkeVarZzhc = zzjvVar.zzLj.zzhc();
        zzkf zzkfVarZzhd = zzjvVar.zzLj.zzhd();
        if (list.contains("2") && zzkeVarZzhc != null) {
            zza(zzqwVar, zza(zzkeVarZzhc), zzjvVar.zzLi.zzKA);
        } else {
            if (!list.contains("1") || zzkfVarZzhd == null) {
                zzpk.zzbh("No matching template id and mapper");
                return false;
            }
            zza(zzqwVar, zza(zzkfVarZzhd), zzjvVar.zzLi.zzKA);
        }
        String str = zzjvVar.zzLi.zzKy;
        String str2 = zzjvVar.zzLi.zzKz;
        if (str2 != null) {
            zzqwVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
        } else {
            zzqwVar.loadData(str, "text/html", "UTF-8");
        }
        return true;
    }

    @Nullable
    private static zzhf zze(Object obj) {
        if (obj instanceof IBinder) {
            return zzhf.zza.zzB((IBinder) obj);
        }
        return null;
    }

    static zzhf zzf(Object obj) {
        return zze(obj);
    }

    @Nullable
    public static View zzg(@Nullable zzpb zzpbVar) {
        if (zzpbVar == null) {
            zzpk.e("AdState is null");
            return null;
        }
        if (zzh(zzpbVar) && zzpbVar.zzNH != null) {
            return zzpbVar.zzNH.getView();
        }
        try {
            IObjectWrapper view = zzpbVar.zzLj != null ? zzpbVar.zzLj.getView() : null;
            if (view != null) {
                return (View) com.google.android.gms.dynamic.zzd.zzF(view);
            }
            zzpk.zzbh("View in mediation adapter is null.");
            return null;
        } catch (RemoteException e) {
            zzpk.zzc("Could not get View from mediation adapter.", e);
            return null;
        }
    }

    public static boolean zzh(@Nullable zzpb zzpbVar) {
        return (zzpbVar == null || !zzpbVar.zzSn || zzpbVar.zzLi == null || zzpbVar.zzLi.zzKy == null) ? false : true;
    }
}
