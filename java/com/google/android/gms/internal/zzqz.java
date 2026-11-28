package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.support.annotation.Nullable;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.google.android.gms.internal.zzcy;
import java.util.Map;
import org.json.JSONObject;

@zzme
class zzqz extends FrameLayout implements zzqw {
    private static final int zzNf = Color.argb(0, 0, 0, 0);
    private final zzqw zzZX;
    private final zzqv zzZY;

    public zzqz(zzqw zzqwVar) {
        super(zzqwVar.getContext());
        this.zzZX = zzqwVar;
        this.zzZY = new zzqv(zzqwVar.zzls(), this, this);
        zzqx zzqxVarZzlv = this.zzZX.zzlv();
        if (zzqxVarZzlv != null) {
            zzqxVarZzlv.zzo(this);
        }
        addView(this.zzZX.getView());
    }

    @Override
    public void destroy() {
        this.zzZX.destroy();
    }

    @Override
    public String getRequestId() {
        return this.zzZX.getRequestId();
    }

    @Override
    public int getRequestedOrientation() {
        return this.zzZX.getRequestedOrientation();
    }

    @Override
    public View getView() {
        return this;
    }

    @Override
    public WebView getWebView() {
        return this.zzZX.getWebView();
    }

    @Override
    public boolean isDestroyed() {
        return this.zzZX.isDestroyed();
    }

    @Override
    public void loadData(String str, String str2, String str3) {
        this.zzZX.loadData(str, str2, str3);
    }

    @Override
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.zzZX.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override
    public void loadUrl(String str) {
        this.zzZX.loadUrl(str);
    }

    @Override
    public void onPause() {
        this.zzZY.onPause();
        this.zzZX.onPause();
    }

    @Override
    public void onResume() {
        this.zzZX.onResume();
    }

    @Override
    public void setContext(Context context) {
        this.zzZX.setContext(context);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.zzZX.setOnClickListener(onClickListener);
    }

    @Override
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.zzZX.setOnTouchListener(onTouchListener);
    }

    @Override
    public void setRequestedOrientation(int i) {
        this.zzZX.setRequestedOrientation(i);
    }

    @Override
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.zzZX.setWebChromeClient(webChromeClient);
    }

    @Override
    public void setWebViewClient(WebViewClient webViewClient) {
        this.zzZX.setWebViewClient(webViewClient);
    }

    @Override
    public void stopLoading() {
        this.zzZX.stopLoading();
    }

    @Override
    public void zzK(boolean z) {
        this.zzZX.zzK(z);
    }

    @Override
    public void zzL(boolean z) {
        this.zzZX.zzL(z);
    }

    @Override
    public void zzM(int i) {
        this.zzZX.zzM(i);
    }

    @Override
    public void zzM(boolean z) {
        this.zzZX.zzM(z);
    }

    @Override
    public void zzN(boolean z) {
        this.zzZX.zzN(z);
    }

    @Override
    public void zza(Context context, zzeg zzegVar, zzgl zzglVar) {
        this.zzZY.onDestroy();
        this.zzZX.zza(context, zzegVar, zzglVar);
    }

    @Override
    public void zza(zzcy.zza zzaVar) {
        this.zzZX.zza(zzaVar);
    }

    @Override
    public void zza(zzeg zzegVar) {
        this.zzZX.zza(zzegVar);
    }

    @Override
    public void zza(zzrb zzrbVar) {
        this.zzZX.zza(zzrbVar);
    }

    @Override
    public void zza(String str, zzid zzidVar) {
        this.zzZX.zza(str, zzidVar);
    }

    @Override
    public void zza(String str, Map map) {
        this.zzZX.zza(str, map);
    }

    @Override
    public void zza(String str, JSONObject jSONObject) {
        this.zzZX.zza(str, jSONObject);
    }

    @Override
    public void zzb(com.google.android.gms.ads.internal.overlay.zze zzeVar) {
        this.zzZX.zzb(zzeVar);
    }

    @Override
    public void zzb(@Nullable zzgy zzgyVar) {
        this.zzZX.zzb(zzgyVar);
    }

    @Override
    public void zzb(String str, zzid zzidVar) {
        this.zzZX.zzb(str, zzidVar);
    }

    @Override
    public void zzb(String str, JSONObject jSONObject) {
        this.zzZX.zzb(str, jSONObject);
    }

    @Override
    public zzeg zzbC() {
        return this.zzZX.zzbC();
    }

    @Override
    public void zzbV() {
        this.zzZX.zzbV();
    }

    @Override
    public void zzbW() {
        this.zzZX.zzbW();
    }

    @Override
    public void zzbi(String str) {
        this.zzZX.zzbi(str);
    }

    @Override
    public void zzbj(String str) {
        this.zzZX.zzbj(str);
    }

    @Override
    public com.google.android.gms.ads.internal.zze zzby() {
        return this.zzZX.zzby();
    }

    @Override
    public void zzc(com.google.android.gms.ads.internal.overlay.zze zzeVar) {
        this.zzZX.zzc(zzeVar);
    }

    @Override
    public void zzhK() {
        this.zzZX.zzhK();
    }

    @Override
    public void zzj(String str, String str2) {
        this.zzZX.zzj(str, str2);
    }

    @Override
    public void zzlA() {
        this.zzZY.onDestroy();
        this.zzZX.zzlA();
    }

    @Override
    public boolean zzlB() {
        return this.zzZX.zzlB();
    }

    @Override
    public boolean zzlC() {
        return this.zzZX.zzlC();
    }

    @Override
    public zzqv zzlD() {
        return this.zzZY;
    }

    @Override
    public zzgj zzlE() {
        return this.zzZX.zzlE();
    }

    @Override
    public zzgk zzlF() {
        return this.zzZX.zzlF();
    }

    @Override
    public zzrb zzlG() {
        return this.zzZX.zzlG();
    }

    @Override
    public boolean zzlH() {
        return this.zzZX.zzlH();
    }

    @Override
    public void zzlI() {
        this.zzZX.zzlI();
    }

    @Override
    public void zzlJ() {
        this.zzZX.zzlJ();
    }

    @Override
    public View.OnClickListener zzlK() {
        return this.zzZX.zzlK();
    }

    @Override
    @Nullable
    public zzgy zzlL() {
        return this.zzZX.zzlL();
    }

    @Override
    public void zzlM() {
        setBackgroundColor(zzNf);
        this.zzZX.setBackgroundColor(zzNf);
    }

    @Override
    public void zzlp() {
        this.zzZX.zzlp();
    }

    @Override
    public void zzlq() {
        this.zzZX.zzlq();
    }

    @Override
    public Activity zzlr() {
        return this.zzZX.zzlr();
    }

    @Override
    public Context zzls() {
        return this.zzZX.zzls();
    }

    @Override
    public com.google.android.gms.ads.internal.overlay.zze zzlt() {
        return this.zzZX.zzlt();
    }

    @Override
    public com.google.android.gms.ads.internal.overlay.zze zzlu() {
        return this.zzZX.zzlu();
    }

    @Override
    public zzqx zzlv() {
        return this.zzZX.zzlv();
    }

    @Override
    public boolean zzlw() {
        return this.zzZX.zzlw();
    }

    @Override
    public zzaw zzlx() {
        return this.zzZX.zzlx();
    }

    @Override
    public zzqh zzly() {
        return this.zzZX.zzly();
    }

    @Override
    public boolean zzlz() {
        return this.zzZX.zzlz();
    }
}
