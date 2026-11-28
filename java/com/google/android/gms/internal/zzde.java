package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
@TargetApi(14)
public class zzde extends Thread {
    private final zzdc zzxP;
    private final zzmd zzxQ;
    private boolean mStarted = false;
    private boolean zzxO = false;
    private boolean zzal = false;
    private final Object zzrJ = new Object();
    private final int zzxp = ((Integer) zzgd.zzCd.get()).intValue();
    private final int zzxS = ((Integer) zzgd.zzCe.get()).intValue();
    private final int zzxr = ((Integer) zzgd.zzCf.get()).intValue();
    private final int zzxT = ((Integer) zzgd.zzCg.get()).intValue();
    private final int zzxU = ((Integer) zzgd.zzCj.get()).intValue();
    private final int zzxV = ((Integer) zzgd.zzCl.get()).intValue();
    private final int zzxW = ((Integer) zzgd.zzCm.get()).intValue();
    private final int zzxR = ((Integer) zzgd.zzCh.get()).intValue();
    private final String zzxX = (String) zzgd.zzCo.get();

    class 1 implements Runnable {
        final View zzxY;

        1(View view) {
            this.zzxY = view;
        }

        @Override
        public void run() {
            zzde.this.zzi(this.zzxY);
        }
    }

    class 2 implements Runnable {
        ValueCallback zzya = new 1();
        final zzdb zzyb;
        final WebView zzyc;
        final boolean zzyd;

        class 1 implements ValueCallback<String> {
            1() {
            }

            @Override
            public void onReceiveValue(String str) {
                zzde.this.zza(2.this.zzyb, 2.this.zzyc, str, 2.this.zzyd);
            }
        }

        2(zzdb zzdbVar, WebView webView, boolean z) {
            this.zzyb = zzdbVar;
            this.zzyc = webView;
            this.zzyd = z;
        }

        @Override
        public void run() {
            if (this.zzyc.getSettings().getJavaScriptEnabled()) {
                try {
                    this.zzyc.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zzya);
                } catch (Throwable th) {
                    this.zzya.onReceiveValue("");
                }
            }
        }
    }

    @zzme
    class zza {
        final int zzyf;
        final int zzyg;

        zza(zzde zzdeVar, int i, int i2) {
            this.zzyf = i;
            this.zzyg = i2;
        }
    }

    public zzde(zzdc zzdcVar, zzmd zzmdVar) {
        this.zzxP = zzdcVar;
        this.zzxQ = zzmdVar;
        setName("ContentFetchTask");
    }

    @Override
    public void run() {
        while (true) {
            try {
                if (zzek()) {
                    Activity activity = com.google.android.gms.ads.internal.zzw.zzcP().getActivity();
                    if (activity == null) {
                        zzpk.zzbf("ContentFetchThread: no activity. Sleeping.");
                        zzem();
                    } else {
                        zza(activity);
                    }
                } else {
                    zzpk.zzbf("ContentFetchTask: sleeping");
                    zzem();
                }
                Thread.sleep(this.zzxR * 1000);
            } catch (InterruptedException e) {
                zzpk.zzb("Error in ContentFetchTask", e);
            } catch (Throwable th) {
                zzpk.zzb("Error in ContentFetchTask", th);
                this.zzxQ.zza(th, "ContentFetchTask.run");
            }
            synchronized (this.zzrJ) {
                while (this.zzxO) {
                    try {
                        try {
                            zzpk.zzbf("ContentFetchTask: waiting");
                            this.zzrJ.wait();
                        } catch (InterruptedException e2) {
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public void wakeup() {
        synchronized (this.zzrJ) {
            this.zzxO = false;
            this.zzrJ.notifyAll();
            zzpk.zzbf("ContentFetchThread: wakeup");
        }
    }

    zza zza(@Nullable View view, zzdb zzdbVar) {
        int i = 0;
        if (view == null) {
            return new zza(this, 0, 0);
        }
        Context context = com.google.android.gms.ads.internal.zzw.zzcP().getContext();
        if (context != null) {
            String str = (String) view.getTag(context.getResources().getIdentifier((String) zzgd.zzCn.get(), "id", context.getPackageName()));
            if (!TextUtils.isEmpty(this.zzxX) && str != null && str.equals(this.zzxX)) {
                return new zza(this, 0, 0);
            }
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zza(this, 0, 0);
            }
            zzdbVar.zzb(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zza(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof zzqw)) {
            zzdbVar.zzef();
            return zza((WebView) view, zzdbVar, globalVisibleRect) ? new zza(this, 0, 1) : new zza(this, 0, 0);
        }
        if (!(view instanceof ViewGroup)) {
            return new zza(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            zza zzaVarZza = zza(viewGroup.getChildAt(i3), zzdbVar);
            i2 += zzaVarZza.zzyf;
            i += zzaVarZza.zzyg;
        }
        return new zza(this, i2, i);
    }

    void zza(@Nullable Activity activity) {
        if (activity == null) {
            return;
        }
        View viewFindViewById = null;
        try {
            if (activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
                viewFindViewById = activity.getWindow().getDecorView().findViewById(16908290);
            }
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "ContentFetchTask.extractContent");
            zzpk.zzbf("Failed getting root view of activity. Content not extracted.");
        }
        if (viewFindViewById != null) {
            zzh(viewFindViewById);
        }
    }

    void zza(zzdb zzdbVar, WebView webView, String str, boolean z) {
        zzdbVar.zzee();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (TextUtils.isEmpty(webView.getTitle())) {
                    zzdbVar.zza(strOptString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String strValueOf = String.valueOf(webView.getTitle());
                    zzdbVar.zza(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strOptString).length()).append(strValueOf).append("\n").append(strOptString).toString(), z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzdbVar.zzdZ()) {
                this.zzxP.zzb(zzdbVar);
            }
        } catch (JSONException e) {
            zzpk.zzbf("Json string may be malformed.");
        } catch (Throwable th) {
            zzpk.zza("Failed to get webview content.", th);
            this.zzxQ.zza(th, "ContentFetchTask.processWebViewContent");
        }
    }

    boolean zza(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        return runningAppProcessInfo.importance == 100;
    }

    @TargetApi(19)
    boolean zza(WebView webView, zzdb zzdbVar, boolean z) {
        if (!com.google.android.gms.common.util.zzt.zzzl()) {
            return false;
        }
        zzdbVar.zzef();
        webView.post(new 2(zzdbVar, webView, z));
        return true;
    }

    public void zzej() {
        synchronized (this.zzrJ) {
            if (this.mStarted) {
                zzpk.zzbf("Content hash thread already started, quiting...");
            } else {
                this.mStarted = true;
                start();
            }
        }
    }

    boolean zzek() {
        try {
            Context context = com.google.android.gms.ads.internal.zzw.zzcP().getContext();
            if (context == null) {
                return false;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null) {
                return false;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (!zza(runningAppProcessInfo) || keyguardManager.inKeyguardRestrictedInputMode() || !zzi(context)) {
                        break;
                        break;
                        break;
                    }
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "ContentFetchTask.isInForeground");
            return false;
        }
    }

    public zzdb zzel() {
        return this.zzxP.zzei();
    }

    public void zzem() {
        synchronized (this.zzrJ) {
            this.zzxO = true;
            zzpk.zzbf(new StringBuilder(42).append("ContentFetchThread: paused, mPause = ").append(this.zzxO).toString());
        }
    }

    public boolean zzen() {
        return this.zzxO;
    }

    boolean zzh(@Nullable View view) {
        if (view == null) {
            return false;
        }
        view.post(new 1(view));
        return true;
    }

    void zzi(View view) {
        try {
            zzdb zzdbVar = new zzdb(this.zzxp, this.zzxS, this.zzxr, this.zzxT, this.zzxU, this.zzxV, this.zzxW);
            zza zzaVarZza = zza(view, zzdbVar);
            zzdbVar.zzeg();
            if (zzaVarZza.zzyf == 0 && zzaVarZza.zzyg == 0) {
                return;
            }
            if (zzaVarZza.zzyg == 0 && zzdbVar.zzeh() == 0) {
                return;
            }
            if (zzaVarZza.zzyg == 0 && this.zzxP.zza(zzdbVar)) {
                return;
            }
            this.zzxP.zzc(zzdbVar);
        } catch (Exception e) {
            zzpk.zzb("Exception in fetchContentOnUIThread", e);
            this.zzxQ.zza(e, "ContentFetchTask.fetchContent");
        }
    }

    boolean zzi(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return false;
        }
        return powerManager.isScreenOn();
    }
}
