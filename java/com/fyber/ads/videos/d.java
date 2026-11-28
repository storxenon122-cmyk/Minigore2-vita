package com.fyber.ads.videos;

import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.fyber.Fyber;
import com.fyber.ads.videos.a.l;
import com.fyber.ads.videos.u;
import com.fyber.cache.CacheManager;
import com.fyber.requesters.VirtualCurrencyRequester;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.util.Locale;
import java.util.Map;

public final class d implements l.a {
    public static final d a = new d();
    private Handler b;
    private Handler c;
    private RewardedVideoActivity d;
    private Context e;
    private WebView f;
    private String h;
    private Map i;
    private VirtualCurrencyRequester l;
    private u m;
    private WebViewClient n;
    private WebChromeClient o;
    private com.fyber.ads.videos.a.l p;
    private com.fyber.ads.videos.mediation.d q;
    private boolean s;
    private boolean g = false;
    private boolean j = true;
    private v k = v.MUST_QUERY_SERVER_FOR_OFFERS;
    private boolean r = false;

    static WebView a(d dVar) {
        return dVar.f;
    }

    static com.fyber.ads.videos.a.l a(d dVar, com.fyber.ads.videos.a.l lVar) {
        dVar.p = lVar;
        return lVar;
    }

    static void a(d dVar, u.a aVar) {
        dVar.a(aVar);
    }

    static void a(d dVar, String str) {
        dVar.d(str);
    }

    static boolean a(d dVar, v vVar) {
        return dVar.a(vVar);
    }

    static boolean a(d dVar, boolean z) {
        dVar.g = z;
        return z;
    }

    static WebView b(d dVar) {
        dVar.f = null;
        return null;
    }

    static void b(d dVar, String str) {
        dVar.c(str);
    }

    static WebViewClient c(d dVar) {
        dVar.n = null;
        return null;
    }

    static void c(d dVar, String str) {
        dVar.b(str);
    }

    static RewardedVideoActivity d(d dVar) {
        dVar.d = null;
        return null;
    }

    static VirtualCurrencyRequester e(d dVar) {
        return dVar.l;
    }

    static Context f(d dVar) {
        dVar.e = null;
        return null;
    }

    static Map h(d dVar) {
        dVar.i = null;
        return null;
    }

    static Handler i(d dVar) {
        return dVar.b;
    }

    static Context j(d dVar) {
        return dVar.e;
    }

    static com.fyber.ads.videos.mediation.d m(d dVar) {
        return dVar.q;
    }

    static boolean o(d dVar) {
        return dVar.s;
    }

    static VirtualCurrencyRequester p(d dVar) {
        dVar.l = null;
        return null;
    }

    static RewardedVideoActivity q(d dVar) {
        return dVar.d;
    }

    static com.fyber.ads.videos.a.l r(d dVar) {
        return dVar.p;
    }

    static v s(d dVar) {
        return dVar.k;
    }

    static boolean t(d dVar) {
        return dVar.g;
    }

    private d() {
        HandlerThread handlerThread = new HandlerThread("RVTimer", 1);
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), new e(this));
        this.c = new Handler(Looper.getMainLooper(), new g(this));
        this.q = new com.fyber.ads.videos.mediation.d();
    }

    private boolean h() {
        if (this.e != null) {
            try {
                boolean z = this.e.getPackageManager().getApplicationInfo(this.e.getPackageName(), 128).metaData.getBoolean("FYBEnableSSLRewardedVideo", true);
                if (!z) {
                    FyberLogger.d("RewardedVideoClient", "Manifest metadata - disabling SSL");
                }
                return !z;
            } catch (PackageManager.NameNotFoundException | NullPointerException e) {
                FyberLogger.e("RewardedVideoClient", "Failed to load meta-data from Manifest: " + e.getMessage());
            }
        }
        return false;
    }

    public final boolean a(RewardedVideoActivity rewardedVideoActivity, boolean z) {
        if (rewardedVideoActivity != null) {
            if (!this.k.a()) {
                FyberLogger.d("RewardedVideoClient", "RewardedVideoClient is not ready to show offers. Call requestOffers() and wait until your listener is called with the confirmation that offers have been received.");
            } else {
                com.fyber.cache.internal.a aVarB = CacheManager.a().b();
                String str = "";
                if (aVarB != null) {
                    str = String.format(Locale.ENGLISH, ", cache_config_id:'%s'", aVarB.a());
                }
                Locale locale = Locale.ENGLISH;
                CacheManager.a().d();
                String str2 = String.format(locale, "javascript:Sponsorpay.MBE.SDKInterface.do_start({cached_ad_ids:%s, downloaded_videos_count:%d%s})", com.fyber.cache.internal.e.d(), Integer.valueOf(CacheManager.a().d().a()), str);
                FyberLogger.i("RewardedVideoClient", str2);
                c(str2);
                CacheManager.a().d().c();
                this.d = rewardedVideoActivity;
                if (!z) {
                    Fyber.getConfigs();
                    Fyber.a.a((com.fyber.utils.c) new i(this, rewardedVideoActivity));
                }
                this.b.sendEmptyMessageDelayed(1, 10000L);
                return true;
            }
        } else {
            FyberLogger.d("RewardedVideoClient", "The provided activity is null, RewardedVideoClient cannot start the engagement.");
        }
        return false;
    }

    public final void a() {
        if (this.k.equals(v.USER_ENGAGED) || this.k.equals(v.SHOWING_OFFERS) || this.k.equals(v.READY_TO_SHOW_OFFERS)) {
            if (this.k == v.USER_ENGAGED) {
                b("CLOSE_FINISHED");
            } else {
                b("CLOSE_ABORTED");
            }
        }
    }

    public final boolean b() {
        return this.k.c();
    }

    public final boolean c() {
        return this.k.a();
    }

    public final void a(boolean z) {
        this.j = z;
    }

    private void b(String str) {
        if (str.equals("STARTED")) {
            this.b.removeMessages(1);
            if (a(v.SHOWING_OFFERS)) {
                a(u.a.STARTED);
                return;
            }
            return;
        }
        if (!str.equals("CLOSE_FINISHED")) {
            if (str.equals("CLOSE_ABORTED")) {
                this.b.removeMessages(1);
                b(true);
                a(u.a.CLOSE_ABORTED);
                return;
            } else if (str.equals("ERROR")) {
                d(com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_DEFAULT));
                return;
            } else {
                if (str.equals("USER_ENGAGED")) {
                    a(v.USER_ENGAGED);
                    return;
                }
                return;
            }
        }
        if (this.l != null) {
            VirtualCurrencyRequester virtualCurrencyRequester = (VirtualCurrencyRequester) VirtualCurrencyRequester.from(this.l).withPlacementId(this.h);
            this.s = true;
            this.b.postDelayed(new l(this, virtualCurrencyRequester), 3000L);
        }
        b(false);
        a(u.a.CLOSE_FINISHED);
        if (!this.j) {
            return;
        }
        Toast.makeText(this.e, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_REWARD_NOTIFICATION), 1).show();
    }

    private void b(boolean z) {
        if (z) {
            this.l = null;
        }
        if (this.f != null) {
            c("about:blank");
        }
        if (this.p != null) {
            this.p.c();
        }
        this.i = null;
        this.h = null;
        a(v.MUST_QUERY_SERVER_FOR_OFFERS);
    }

    private void c(String str) {
        if (StringUtils.notNullNorEmpty(str)) {
            Message messageObtain = Message.obtain(this.c);
            messageObtain.what = 123;
            messageObtain.obj = str;
            messageObtain.sendToTarget();
        }
    }

    public final boolean a(u uVar) {
        this.m = uVar;
        return true;
    }

    private void a(u.a aVar) {
        if (this.m != null) {
            FyberLogger.i("RewardedVideoClient", "RewardedVideoClientStatus -> " + aVar);
            this.m.didChangeStatus(aVar);
        }
    }

    public final void a(ValueCallback valueCallback) {
        this.q.a(this.f, valueCallback);
    }

    private void d(String str) {
        if (!this.g && this.f != null) {
            this.g = true;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.d == null ? this.e : this.d);
            builder.setTitle(com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_TITLE)).setMessage(str).setNeutralButton(com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_BUTTON_TITLE_DISMISS), new k(this));
            try {
                builder.show();
            } catch (WindowManager.BadTokenException e) {
                this.g = false;
                FyberLogger.e("RewardedVideoClient", "Unable to show the dialog window");
            }
        }
    }

    private boolean a(v vVar) {
        if (this.k == vVar || vVar.ordinal() - this.k.ordinal() > 1) {
            return false;
        }
        this.k = vVar;
        FyberLogger.d("RewardedVideoClient", "RewardedVideoClient mStatus -> " + vVar.name());
        return true;
    }

    public final void d() {
        Message messageObtain = Message.obtain(this.c);
        messageObtain.what = 522;
        messageObtain.sendToTarget();
    }

    @Override
    public final void e() {
        this.p = null;
        this.r = true;
    }

    public final void f() {
        if (this.r && this.k == v.MUST_QUERY_SERVER_FOR_OFFERS) {
            a(u.a.CLOSE_ABORTED);
        }
    }

    public final void g() {
        if (this.k == v.SHOWING_OFFERS) {
            FyberLogger.e("RewardedVideoClient", "Connection has been lost");
            this.b.post(new f(this));
        }
    }

    public final boolean a(com.fyber.a.a aVar, Context context) throws Exception {
        if (this.k.c()) {
            if (this.f == null) {
                this.e = context;
                this.s = false;
                j jVar = new j(this);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    this.f = (WebView) jVar.call();
                } else {
                    this.f = (WebView) Fyber.getConfigs().a(jVar).get();
                }
            }
            this.r = false;
            Fyber.getConfigs().a((Runnable) new h(this, aVar));
            return true;
        }
        FyberLogger.d("RewardedVideoClient", "RewardedVideoClient cannot request offers at this point. It might be requesting offers right now or an offer might be currently being presented to the user.");
        return false;
    }

    public final boolean a(String str) {
        if (this.k.b()) {
            this.h = str;
            a(v.MUST_QUERY_SERVER_FOR_OFFERS);
            return true;
        }
        FyberLogger.d("RewardedVideoClient", "Cannot change the placement ID while a request to the server is going on or an offer is being presented to the user.");
        return false;
    }

    public final boolean a(VirtualCurrencyRequester virtualCurrencyRequester) {
        if (this.k.b()) {
            this.l = virtualCurrencyRequester;
            a(v.MUST_QUERY_SERVER_FOR_OFFERS);
            return true;
        }
        FyberLogger.d("RewardedVideoClient", "Cannot change the currency ID while a request to the server is going on or an offer is being presented to the user.");
        return false;
    }

    public final boolean a(Map map) {
        if (this.k.b()) {
            this.i = map;
            a(v.MUST_QUERY_SERVER_FOR_OFFERS);
            return true;
        }
        FyberLogger.d("RewardedVideoClient", "Cannot change custom parameters while a request to the server is going on or an offer is being presented to the user.");
        return false;
    }

    static void a(d dVar, int i) {
        dVar.b.removeMessages(2);
        boolean z = i > 0;
        if (z) {
            dVar.a(v.READY_TO_SHOW_OFFERS);
        } else {
            dVar.b(true);
        }
        if (dVar.m == null) {
            return;
        }
        dVar.m.didReceiveOffers(z);
    }

    static void g(d dVar) {
        if (dVar.f != null && dVar.p == null) {
            try {
                Class.forName("android.webkit.WebView").getMethod("onPause", null).invoke(dVar.f, null);
            } catch (Exception e) {
                FyberLogger.e("RewardedVideoClient", "onPause error", e);
            }
        }
    }

    static String a(d dVar, com.fyber.a.a aVar) {
        com.fyber.utils.u uVarA = com.fyber.utils.u.a(com.fyber.utils.d.a("videos"), aVar).d().b(dVar.h).a(dVar.i).a("rewarded", "1").a("ad_format", "video").a();
        if (dVar.h()) {
            uVarA.e();
        }
        return uVarA.f();
    }

    static WebChromeClient k(d dVar) {
        if (dVar.o == null) {
            dVar.o = new q(dVar);
        }
        return dVar.o;
    }

    static WebViewClient l(d dVar) {
        if (dVar.n == null) {
            dVar.n = new m(dVar, dVar.d);
        }
        return dVar.n;
    }

    static void n(d dVar) {
        dVar.b(true);
    }
}
