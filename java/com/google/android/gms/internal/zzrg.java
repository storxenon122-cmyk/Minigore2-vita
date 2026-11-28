package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.support.annotation.Nullable;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzme
@TargetApi(11)
public class zzrg extends zzqx {
    public zzrg(zzqw zzqwVar, boolean z) {
        super(zzqwVar, z);
    }

    protected WebResourceResponse zza(WebView webView, String str, @Nullable Map map) {
        if (!(webView instanceof zzqw)) {
            zzpk.zzbh("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzqw zzqwVar = (zzqw) webView;
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            return super.shouldInterceptRequest(webView, str);
        }
        if (zzqwVar.zzlv() != null) {
            zzqwVar.zzlv().zzhG();
        }
        try {
            return zzn(zzqwVar.getContext(), zzqwVar.zzly().zzba, zzqwVar.zzbC().zzzz ? (String) zzgd.zzBY.get() : zzqwVar.zzlz() ? (String) zzgd.zzBX.get() : (String) zzgd.zzBW.get());
        } catch (IOException | InterruptedException | ExecutionException | TimeoutException e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzpk.zzbh(strValueOf.length() != 0 ? "Could not fetch MRAID JS. ".concat(strValueOf) : new String("Could not fetch MRAID JS. "));
            return null;
        }
    }

    protected WebResourceResponse zzn(Context context, String str, String str2) throws ExecutionException, InterruptedException, TimeoutException, IOException {
        HashMap map = new HashMap();
        map.put("User-Agent", com.google.android.gms.ads.internal.zzw.zzcM().zzu(context, str));
        map.put("Cache-Control", "max-stale=3600");
        String str3 = (String) new zzpv(context).zzc(str2, map).get(60L, TimeUnit.SECONDS);
        if (str3 == null) {
            return null;
        }
        return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
    }
}
