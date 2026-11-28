package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

@zzme
@TargetApi(11)
public class zzrd extends WebChromeClient {
    private final zzqw zzIs;

    final class 1 implements DialogInterface.OnCancelListener {
        final JsResult zzaaK;

        1(JsResult jsResult) {
            this.zzaaK = jsResult;
        }

        @Override
        public void onCancel(DialogInterface dialogInterface) {
            this.zzaaK.cancel();
        }
    }

    final class 2 implements DialogInterface.OnClickListener {
        final JsResult zzaaK;

        2(JsResult jsResult) {
            this.zzaaK = jsResult;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            this.zzaaK.cancel();
        }
    }

    final class 3 implements DialogInterface.OnClickListener {
        final JsResult zzaaK;

        3(JsResult jsResult) {
            this.zzaaK = jsResult;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            this.zzaaK.confirm();
        }
    }

    final class 4 implements DialogInterface.OnCancelListener {
        final JsPromptResult zzaaL;

        4(JsPromptResult jsPromptResult) {
            this.zzaaL = jsPromptResult;
        }

        @Override
        public void onCancel(DialogInterface dialogInterface) {
            this.zzaaL.cancel();
        }
    }

    final class 5 implements DialogInterface.OnClickListener {
        final JsPromptResult zzaaL;

        5(JsPromptResult jsPromptResult) {
            this.zzaaL = jsPromptResult;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            this.zzaaL.cancel();
        }
    }

    final class 6 implements DialogInterface.OnClickListener {
        final JsPromptResult zzaaL;
        final EditText zzaaM;

        6(JsPromptResult jsPromptResult, EditText editText) {
            this.zzaaL = jsPromptResult;
            this.zzaaM = editText;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            this.zzaaL.confirm(this.zzaaM.getText().toString());
        }
    }

    static class 7 {
        static final int[] zzaaN = new int[ConsoleMessage.MessageLevel.values().length];

        static {
            try {
                zzaaN[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                zzaaN[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                zzaaN[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                zzaaN[ConsoleMessage.MessageLevel.TIP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                zzaaN[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    public zzrd(zzqw zzqwVar) {
        this.zzIs = zzqwVar;
    }

    private final Context zza(WebView webView) {
        if (!(webView instanceof zzqw)) {
            return webView.getContext();
        }
        zzqw zzqwVar = (zzqw) webView;
        Activity activityZzlr = zzqwVar.zzlr();
        return activityZzlr == null ? zzqwVar.getContext() : activityZzlr;
    }

    private static void zza(AlertDialog.Builder builder, String str, JsResult jsResult) {
        builder.setMessage(str).setPositiveButton(17039370, new 3(jsResult)).setNegativeButton(17039360, new 2(jsResult)).setOnCancelListener(new 1(jsResult)).create().show();
    }

    private static void zza(Context context, AlertDialog.Builder builder, String str, String str2, JsPromptResult jsPromptResult) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(str);
        EditText editText = new EditText(context);
        editText.setText(str2);
        linearLayout.addView(textView);
        linearLayout.addView(editText);
        builder.setView(linearLayout).setPositiveButton(17039370, new 6(jsPromptResult, editText)).setNegativeButton(17039360, new 5(jsPromptResult)).setOnCancelListener(new 4(jsPromptResult)).create().show();
    }

    private final boolean zzml() {
        return com.google.android.gms.ads.internal.zzw.zzcM().zze(this.zzIs.getContext(), this.zzIs.getContext().getPackageName(), "android.permission.ACCESS_FINE_LOCATION") || com.google.android.gms.ads.internal.zzw.zzcM().zze(this.zzIs.getContext(), this.zzIs.getContext().getPackageName(), "android.permission.ACCESS_COARSE_LOCATION");
    }

    @Override
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof zzqw)) {
            zzpk.zzbh("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        com.google.android.gms.ads.internal.overlay.zze zzeVarZzlt = ((zzqw) webView).zzlt();
        if (zzeVarZzlt == null) {
            zzpk.zzbh("Tried to close an AdWebView not associated with an overlay.");
        } else {
            zzeVarZzlt.close();
        }
    }

    @Override
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strValueOf = String.valueOf(consoleMessage.message());
        String strValueOf2 = String.valueOf(consoleMessage.sourceId());
        String string = new StringBuilder(String.valueOf(strValueOf).length() + 19 + String.valueOf(strValueOf2).length()).append("JS: ").append(strValueOf).append(" (").append(strValueOf2).append(":").append(consoleMessage.lineNumber()).append(")").toString();
        if (string.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        switch (7.zzaaN[consoleMessage.messageLevel().ordinal()]) {
            case 1:
                zzpk.e(string);
                break;
            case 2:
                zzpk.zzbh(string);
                break;
            case 3:
            case 4:
                zzpk.zzbg(string);
                break;
            case 5:
                zzpk.zzbf(string);
                break;
            default:
                zzpk.zzbg(string);
                break;
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(this.zzIs.zzlv());
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        long j4 = 5242880 - j3;
        if (j4 <= 0) {
            quotaUpdater.updateQuota(j);
            return;
        }
        if (j == 0) {
            if (j2 > j4 || j2 > 1048576) {
                j2 = 0;
            }
        } else if (j2 == 0) {
            j2 = Math.min(Math.min(131072L, j4) + j, 1048576L);
        } else {
            if (j2 <= Math.min(1048576 - j, j4)) {
                j += j2;
            }
            j2 = j;
        }
        quotaUpdater.updateQuota(j2);
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, zzml(), true);
        }
    }

    @Override
    public final void onHideCustomView() {
        com.google.android.gms.ads.internal.overlay.zze zzeVarZzlt = this.zzIs.zzlt();
        if (zzeVarZzlt == null) {
            zzpk.zzbh("Could not get ad overlay when hiding custom view.");
        } else {
            zzeVarZzlt.zzhD();
        }
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zza(webView), str, str2, null, jsResult, null, false);
    }

    @Override
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zza(webView), str, str2, null, jsResult, null, false);
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zza(webView), str, str2, null, jsResult, null, false);
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return zza(zza(webView), str, str2, str3, null, jsPromptResult, true);
    }

    public final void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
        long j3 = 131072 + j;
        if (5242880 - j2 < j3) {
            quotaUpdater.updateQuota(0L);
        } else {
            quotaUpdater.updateQuota(j3);
        }
    }

    @Override
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        zza(view, -1, customViewCallback);
    }

    protected final void zza(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        com.google.android.gms.ads.internal.overlay.zze zzeVarZzlt = this.zzIs.zzlt();
        if (zzeVarZzlt == null) {
            zzpk.zzbh("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
        } else {
            zzeVarZzlt.zza(view, customViewCallback);
            zzeVarZzlt.setRequestedOrientation(i);
        }
    }

    protected boolean zza(Context context, String str, String str2, String str3, JsResult jsResult, JsPromptResult jsPromptResult, boolean z) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(str);
            if (z) {
                zza(context, builder, str2, str3, jsPromptResult);
            } else {
                zza(builder, str2, jsResult);
            }
            return true;
        } catch (WindowManager.BadTokenException e) {
            zzpk.zzc("Fail to display Dialog.", e);
            return true;
        }
    }
}
