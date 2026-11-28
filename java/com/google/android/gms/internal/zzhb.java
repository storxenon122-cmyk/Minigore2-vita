package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzhf;
import com.google.android.gms.internal.zzlw;
import com.google.android.gms.internal.zzqx;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzhb implements zzha {
    private final Context mContext;
    private final com.google.android.gms.ads.internal.zzs zzGJ;

    @Nullable
    private final JSONObject zzGM;

    @Nullable
    private final zzlw zzGN;

    @Nullable
    private final zzha.zza zzGO;
    private final zzaw zzGP;
    boolean zzGQ;

    @Nullable
    private String zzGR;

    @Nullable
    private zzov zztF;

    @Nullable
    private final zzqh zztt;
    private final Object zzrJ = new Object();
    private WeakReference zzGS = null;

    class 1 extends zzlw.zza {
        final JSONObject zzGT;

        1(zzhb zzhbVar, JSONObject jSONObject) {
            this.zzGT = jSONObject;
        }

        @Override
        public void zze(zzjj zzjjVar) {
            zzjjVar.zza("google.afma.nativeAds.handleClickGmsg", this.zzGT);
        }
    }

    class 2 extends zzlw.zza {
        final JSONObject zzGT;

        2(zzhb zzhbVar, JSONObject jSONObject) {
            this.zzGT = jSONObject;
        }

        @Override
        public void zze(zzjj zzjjVar) {
            zzjjVar.zza("google.afma.nativeAds.handleImpressionPing", this.zzGT);
        }
    }

    private static class zza {
        private final WeakReference zzGU;
        private String zzGV;

        class 1 implements zzid {
            final zzjj zzGW;

            class 1 implements zzqx.zza {
                final Map zzGY;

                1(Map map) {
                    this.zzGY = map;
                }

                @Override
                public void zza(zzqw zzqwVar, boolean z) {
                    zza.zza(zza.this, (String) this.zzGY.get("id"));
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("messageType", "htmlLoaded");
                        jSONObject.put("id", zza.zzb(zza.this));
                        1.this.zzGW.zzb("sendMessageToNativeJs", jSONObject);
                    } catch (JSONException e) {
                        zzpk.zzb("Unable to dispatch sendMessageToNativeJs event", e);
                    }
                }
            }

            1(zzjj zzjjVar) {
                this.zzGW = zzjjVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                zzqw zzqwVar2 = (zzqw) zza.zza(zza.this).get();
                if (zzqwVar2 == null) {
                    this.zzGW.zzb("/loadHtml", this);
                    return;
                }
                zzqwVar2.zzlv().zza(new 1(map));
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    zzqwVar2.loadData(str, "text/html", "UTF-8");
                } else {
                    zzqwVar2.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                }
            }
        }

        class 2 implements zzid {
            final zzjj zzGW;

            2(zzjj zzjjVar) {
                this.zzGW = zzjjVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                zzqw zzqwVar2 = (zzqw) zza.zza(zza.this).get();
                if (zzqwVar2 == null) {
                    this.zzGW.zzb("/showOverlay", this);
                } else {
                    zzqwVar2.getView().setVisibility(0);
                }
            }
        }

        class 3 implements zzid {
            final zzjj zzGW;

            3(zzjj zzjjVar) {
                this.zzGW = zzjjVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                zzqw zzqwVar2 = (zzqw) zza.zza(zza.this).get();
                if (zzqwVar2 == null) {
                    this.zzGW.zzb("/hideOverlay", this);
                } else {
                    zzqwVar2.getView().setVisibility(8);
                }
            }
        }

        class 4 implements zzid {
            final zzjj zzGW;

            4(zzjj zzjjVar) {
                this.zzGW = zzjjVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                JSONObject jSONObject = new JSONObject();
                try {
                    for (String str : map.keySet()) {
                        jSONObject.put(str, map.get(str));
                    }
                    jSONObject.put("id", zza.zzb(zza.this));
                    this.zzGW.zzb("sendMessageToNativeJs", jSONObject);
                } catch (JSONException e) {
                    zzpk.zzb("Unable to dispatch sendMessageToNativeJs event", e);
                }
            }
        }

        class 5 extends zzlw.zza {
            5() {
            }

            @Override
            public void zze(zzjj zzjjVar) {
                zzqw zzqwVar = (zzqw) zza.zza(zza.this).get();
                if (zzqwVar == null) {
                    return;
                }
                zzjjVar.zza("/loadHtml", zza.zza(zza.this, zzjjVar));
                zzjjVar.zza("/showOverlay", zza.zzb(zza.this, zzjjVar));
                zzjjVar.zza("/hideOverlay", zza.zzc(zza.this, zzjjVar));
                zzqwVar.zzlv().zza("/sendMessageToSdk", zza.zzd(zza.this, zzjjVar));
            }
        }

        public zza(zzqw zzqwVar) {
            this.zzGU = new WeakReference(zzqwVar);
        }

        static zzid zza(zza zzaVar, zzjj zzjjVar) {
            return zzaVar.zzf(zzjjVar);
        }

        static String zza(zza zzaVar, String str) {
            zzaVar.zzGV = str;
            return str;
        }

        static WeakReference zza(zza zzaVar) {
            return zzaVar.zzGU;
        }

        static zzid zzb(zza zzaVar, zzjj zzjjVar) {
            return zzaVar.zzg(zzjjVar);
        }

        static String zzb(zza zzaVar) {
            return zzaVar.zzGV;
        }

        static zzid zzc(zza zzaVar, zzjj zzjjVar) {
            return zzaVar.zzh(zzjjVar);
        }

        static zzid zzd(zza zzaVar, zzjj zzjjVar) {
            return zzaVar.zzi(zzjjVar);
        }

        private zzid zzf(zzjj zzjjVar) {
            return new 1(zzjjVar);
        }

        private zzid zzg(zzjj zzjjVar) {
            return new 2(zzjjVar);
        }

        private zzid zzh(zzjj zzjjVar) {
            return new 3(zzjjVar);
        }

        private zzid zzi(zzjj zzjjVar) {
            return new 4(zzjjVar);
        }

        public zzlw.zza zzgh() {
            return new 5();
        }
    }

    public zzhb(Context context, com.google.android.gms.ads.internal.zzs zzsVar, @Nullable zzlw zzlwVar, zzaw zzawVar, @Nullable JSONObject jSONObject, @Nullable zzha.zza zzaVar, @Nullable zzqh zzqhVar, @Nullable String str) {
        this.mContext = context;
        this.zzGJ = zzsVar;
        this.zzGN = zzlwVar;
        this.zzGP = zzawVar;
        this.zzGM = jSONObject;
        this.zzGO = zzaVar;
        this.zztt = zzqhVar;
        this.zzGR = str;
    }

    private JSONObject zza(Map map, View view) {
        JSONObject jSONObject = new JSONObject();
        if (map == null || view == null) {
            return jSONObject;
        }
        try {
            int[] iArrZzk = zzk(view);
            for (Map.Entry entry : map.entrySet()) {
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArrZzk2 = zzk(view2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("width", zzC(zzl(view2)));
                    jSONObject2.put("height", zzC(zzm(view2)));
                    jSONObject2.put("x", zzC(iArrZzk2[0] - iArrZzk[0]));
                    jSONObject2.put("y", zzC(iArrZzk2[1] - iArrZzk[1]));
                    jSONObject.put((String) entry.getKey(), jSONObject2);
                }
            }
        } catch (JSONException e) {
            zzpk.zzbh("Unable to get all view rectangles");
        }
        return jSONObject;
    }

    private JSONObject zzb(Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", zzC(rect.left));
        jSONObject.put("y", zzC(rect.top));
        jSONObject.put("width", zzC(rect.right - rect.left));
        jSONObject.put("height", zzC(rect.bottom - rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    private JSONObject zzb(Map map, View view) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (map == null || view == null) {
            return jSONObject2;
        }
        int[] iArrZzk = zzk(view);
        for (Map.Entry entry : map.entrySet()) {
            View view2 = (View) ((WeakReference) entry.getValue()).get();
            if (view2 != null) {
                int[] iArrZzk2 = zzk(view2);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", zzC(zzl(view2)));
                    jSONObject4.put("height", zzC(zzm(view2)));
                    jSONObject4.put("x", zzC(iArrZzk2[0] - iArrZzk[0]));
                    jSONObject4.put("y", zzC(iArrZzk2[1] - iArrZzk[1]));
                    jSONObject4.put("relative_to", "ad_view");
                    jSONObject3.put("frame", jSONObject4);
                    Rect rect = new Rect();
                    if (view2.getLocalVisibleRect(rect)) {
                        jSONObject = zzb(rect);
                    } else {
                        jSONObject = new JSONObject();
                        jSONObject.put("x", zzC(iArrZzk2[0] - iArrZzk[0]));
                        jSONObject.put("y", zzC(iArrZzk2[1] - iArrZzk[1]));
                        jSONObject.put("width", 0);
                        jSONObject.put("height", 0);
                        jSONObject.put("relative_to", "ad_view");
                    }
                    jSONObject3.put("visible_bounds", jSONObject);
                    if (view2 instanceof TextView) {
                        TextView textView = (TextView) view2;
                        jSONObject3.put("text_color", textView.getCurrentTextColor());
                        jSONObject3.put("font_size", textView.getTextSize());
                        jSONObject3.put("text", textView.getText());
                    }
                    jSONObject2.put((String) entry.getKey(), jSONObject3);
                } catch (JSONException e) {
                    zzpk.zzbh("Unable to get asset views information");
                }
            }
        }
        return jSONObject2;
    }

    private JSONObject zzn(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                jSONObject.put("width", zzC(zzl(view)));
                jSONObject.put("height", zzC(zzm(view)));
            } catch (Exception e) {
                zzpk.zzbh("Unable to get native ad view bounding box");
            }
        }
        return jSONObject;
    }

    private JSONObject zzo(View view) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (view != null) {
            try {
                int[] iArrZzk = zzk(view);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", zzC(zzl(view)));
                jSONObject3.put("height", zzC(zzm(view)));
                jSONObject3.put("x", zzC(iArrZzk[0]));
                jSONObject3.put("y", zzC(iArrZzk[1]));
                jSONObject3.put("relative_to", "window");
                jSONObject2.put("frame", jSONObject3);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObject = zzb(rect);
                } else {
                    jSONObject = new JSONObject();
                    jSONObject.put("x", zzC(iArrZzk[0]));
                    jSONObject.put("y", zzC(iArrZzk[1]));
                    jSONObject.put("width", 0);
                    jSONObject.put("height", 0);
                    jSONObject.put("relative_to", "window");
                }
                jSONObject2.put("visible_bounds", jSONObject);
            } catch (Exception e) {
                zzpk.zzbh("Unable to get native ad view bounding box");
            }
        }
        return jSONObject2;
    }

    @Override
    public Context getContext() {
        return this.mContext;
    }

    int zzC(int i) {
        return zzel.zzeT().zzc(this.mContext, i);
    }

    @Override
    @Nullable
    public View zza(View.OnClickListener onClickListener, boolean z) {
        zzgs zzgsVarZzfT = this.zzGO.zzfT();
        if (zzgsVarZzfT == null) {
            return null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (!z) {
            switch (zzgsVarZzfT.zzfN()) {
                case 0:
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case 1:
                default:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
                case 2:
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
                case 3:
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
            }
        }
        zzgt zzgtVar = new zzgt(this.mContext, zzgsVarZzfT, layoutParams);
        zzgtVar.setOnClickListener(onClickListener);
        zzgtVar.setContentDescription((CharSequence) zzgd.zzEu.get());
        return zzgtVar;
    }

    @Override
    public void zza(View view, zzgy zzgyVar) {
        zzhf zzhfVarZze;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View viewZzfU = this.zzGO.zzfU();
        if (viewZzfU != null) {
            ViewParent parent = viewZzfU.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewZzfU);
            }
            ((FrameLayout) view).addView(viewZzfU, layoutParams);
            this.zzGJ.zza(zzgyVar);
            return;
        }
        if (this.zzGO instanceof zzha.zzb) {
            zzha.zzb zzbVar = (zzha.zzb) this.zzGO;
            if (zzbVar.getImages() == null || zzbVar.getImages().size() <= 0 || (zzhfVarZze = zze(zzbVar.getImages().get(0))) == null) {
                return;
            }
            try {
                IObjectWrapper iObjectWrapperZzfP = zzhfVarZze.zzfP();
                if (iObjectWrapperZzfP != null) {
                    Drawable drawable = (Drawable) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapperZzfP);
                    ImageView imageViewZzgf = zzgf();
                    imageViewZzgf.setImageDrawable(drawable);
                    imageViewZzgf.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ((FrameLayout) view).addView(imageViewZzgf, layoutParams);
                }
            } catch (RemoteException e) {
                zzpk.zzbh("Could not get drawable from image");
            }
        }
    }

    @Override
    public void zza(View view, String str, @Nullable JSONObject jSONObject, Map map, View view2) {
        com.google.android.gms.common.internal.zzac.zzdj("performClick must be called on the main UI thread.");
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("asset", str);
            jSONObject2.put("template", this.zzGO.zzfS());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ad", this.zzGM);
            jSONObject3.put("click", jSONObject2);
            jSONObject3.put("has_custom_click_handler", this.zzGJ.zzz(this.zzGO.getCustomTemplateId()) != null);
            if (((Boolean) zzgd.zzEw.get()).booleanValue()) {
                if (((Boolean) zzgd.zzEx.get()).booleanValue()) {
                    jSONObject3.put("asset_view_signal", zzb(map, view2));
                    jSONObject3.put("ad_view_signal", zzo(view2));
                } else {
                    jSONObject3.put("view_rectangles", zza(map, view2));
                    jSONObject3.put("native_view_rectangle", zzn(view2));
                }
            }
            if (jSONObject != null) {
                jSONObject3.put("click_point", jSONObject);
            }
            try {
                JSONObject jSONObjectOptJSONObject = this.zzGM.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObject2.put("click_signals", this.zzGP.zzT().zza(this.mContext, jSONObjectOptJSONObject.optString("click_string"), view));
            } catch (Exception e) {
                zzpk.zzb("Exception obtaining click signals", e);
            }
            jSONObject3.put("ads_id", this.zzGR);
            this.zzGN.zza(new 1(this, jSONObject3));
        } catch (JSONException e2) {
            zzpk.zzb("Unable to create click JSON.", e2);
        }
    }

    public void zza(View view, Map map, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        if (((Boolean) zzgd.zzEr.get()).booleanValue()) {
            view.setOnTouchListener(onTouchListener);
            view.setClickable(true);
            view.setOnClickListener(onClickListener);
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 != null) {
                        view2.setOnTouchListener(onTouchListener);
                        view2.setClickable(true);
                        view2.setOnClickListener(onClickListener);
                    }
                }
            }
        }
    }

    @Override
    public void zza(View view, Map map, JSONObject jSONObject, View view2) {
        com.google.android.gms.common.internal.zzac.zzdj("performClick must be called on the main UI thread.");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    zza(view, (String) entry.getKey(), jSONObject, map, view2);
                    return;
                }
            }
        }
        if ("2".equals(this.zzGO.zzfS())) {
            zza(view, "2099", jSONObject, map, view2);
        } else if ("1".equals(this.zzGO.zzfS())) {
            zza(view, "1099", jSONObject, map, view2);
        }
    }

    @Override
    public void zzb(View view, Map map) {
        com.google.android.gms.common.internal.zzac.zzdj("recordImpression must be called on the main UI thread.");
        zzq(true);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.zzGM);
            jSONObject.put("ads_id", this.zzGR);
            if (((Boolean) zzgd.zzEw.get()).booleanValue()) {
                if (((Boolean) zzgd.zzEx.get()).booleanValue()) {
                    jSONObject.put("asset_view_signal", zzb(map, view));
                    jSONObject.put("ad_view_signal", zzo(view));
                } else {
                    jSONObject.put("view_rectangles", zza(map, view));
                    jSONObject.put("native_view_rectangle", zzn(view));
                }
            }
            this.zzGN.zza(new 2(this, jSONObject));
        } catch (JSONException e) {
            zzpk.zzb("Unable to create impression JSON.", e);
        }
        this.zzGJ.zza(this);
        this.zzGJ.zzbL();
    }

    @Override
    public void zzc(View view, Map map) {
        if (((Boolean) zzgd.zzEq.get()).booleanValue()) {
            return;
        }
        view.setOnTouchListener(null);
        view.setClickable(false);
        view.setOnClickListener(null);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    view2.setOnTouchListener(null);
                    view2.setClickable(false);
                    view2.setOnClickListener(null);
                }
            }
        }
    }

    @Override
    public void zzd(MotionEvent motionEvent) {
        this.zzGP.zza(motionEvent);
    }

    @Override
    public void zzd(View view, Map map) {
        synchronized (this.zzrJ) {
            if (this.zzGQ) {
                return;
            }
            if (view.isShown()) {
                if (view.getGlobalVisibleRect(new Rect(), null)) {
                    zzb(view, map);
                }
            }
        }
    }

    @Nullable
    zzhf zze(Object obj) {
        if (obj instanceof IBinder) {
            return zzhf.zza.zzB((IBinder) obj);
        }
        return null;
    }

    @Override
    public boolean zzfY() {
        zzgs zzgsVarZzfT = this.zzGO.zzfT();
        return zzgsVarZzfT != null && zzgsVarZzfT.zzfO();
    }

    public zzqw zzgb() {
        if (this.zzGM == null || this.zzGM.optJSONObject("overlay") == null) {
            return null;
        }
        zzqw zzqwVarZzge = zzge();
        zzqwVarZzge.getView().setVisibility(8);
        this.zzGN.zza(new zza(zzqwVarZzge).zzgh());
        return zzqwVarZzge;
    }

    @Override
    public View zzgc() {
        if (this.zzGS != null) {
            return (View) this.zzGS.get();
        }
        return null;
    }

    public void zzgd() {
        this.zzGJ.zzcv();
    }

    zzqw zzge() {
        return com.google.android.gms.ads.internal.zzw.zzcN().zza(this.mContext, zzeg.zzk(this.mContext), false, false, this.zzGP, this.zztt);
    }

    ImageView zzgf() {
        return new ImageView(this.mContext);
    }

    @Nullable
    public zzov zzgg() {
        if (!com.google.android.gms.ads.internal.zzw.zzdl().zzjS()) {
            return null;
        }
        if (this.zztF == null) {
            this.zztF = new zzov(this.mContext, this.zzGJ.getAdUnitId());
        }
        return this.zztF;
    }

    @Override
    public void zzj(View view) {
        this.zzGS = new WeakReference(view);
    }

    int[] zzk(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    int zzl(View view) {
        return view.getMeasuredWidth();
    }

    int zzm(View view) {
        return view.getMeasuredHeight();
    }

    protected void zzq(boolean z) {
        this.zzGQ = z;
    }
}
