package com.fyber.ads.videos.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.WebBackForwardList;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.fyber.Fyber;
import com.fyber.ads.videos.RewardedVideoActivity;
import com.fyber.ads.videos.a.a.a;
import com.fyber.cache.CacheManager;
import com.fyber.mediation.MediationUserActivityListener;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import com.fyber.utils.t;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class l extends FrameLayout implements DialogInterface.OnClickListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, View.OnClickListener, View.OnTouchListener, a.a, MediationUserActivityListener, Runnable {
    private int A;
    private int B;
    private com.fyber.ads.videos.a.a.a C;
    private a D;
    private boolean E;
    private boolean F;
    private boolean G;
    private FrameLayout H;
    private Activity a;
    private String b;
    private VideoView c;
    private MediaPlayer d;
    private long e;
    private double f;
    private com.fyber.c.c.b g;
    private com.fyber.c.a.a h;
    private Integer i;
    private com.fyber.c.b.b j;
    private long k;
    private boolean l;
    private String m;
    private TextView n;
    private volatile boolean o;
    private volatile long p;
    private boolean q;
    private String r;
    private c s;
    private int t;
    private ScheduledExecutorService u;
    private com.fyber.ads.videos.a.b v;
    private final b w;
    private boolean x;
    private boolean y;
    private boolean z;

    public interface a {
        void e();
    }

    static TextView a(l lVar) {
        return lVar.n;
    }

    static void a(l lVar, String str) {
        lVar.a(str);
    }

    static void a(l lVar, String str, String str2, String str3) {
        lVar.a(str, str2, str3, (String) null);
    }

    static void d(l lVar) {
        lVar.i();
    }

    static com.fyber.c.b.b e(l lVar) {
        return lVar.j;
    }

    static long f(l lVar) {
        return lVar.p;
    }

    static boolean g(l lVar) {
        lVar.x = true;
        return true;
    }

    static void h(l lVar) {
        lVar.g();
    }

    static boolean j(l lVar) {
        lVar.o = true;
        return true;
    }

    static void k(l lVar) {
        lVar.f();
    }

    public l(Activity activity, com.fyber.ads.videos.a.b bVar, String str, String str2, String str3, String str4) {
        super(activity);
        this.l = false;
        this.o = false;
        this.t = -1;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = 0;
        this.E = true;
        this.F = false;
        this.G = false;
        this.a = activity;
        this.v = bVar;
        this.b = str;
        this.m = str2;
        this.r = str3;
        this.q = true;
        if (StringUtils.notNullNorEmpty(str4)) {
            this.q = Boolean.parseBoolean(str4);
        }
        this.w = new b(this);
    }

    public final void b() {
        this.g.a();
    }

    @Override
    public final void onPrepared(MediaPlayer mediaPlayer) {
        FyberLogger.d("RewardedVideoPlayerView", "onPrepared()");
        k();
        if (!this.o) {
            this.d = mediaPlayer;
            this.c.start();
            this.C.a();
            i();
            this.e = this.c.getDuration();
            this.f = TimeUnit.MILLISECONDS.toSeconds(this.e);
            this.C.a(this.e);
            this.j = new com.fyber.c.b.b(this.a, Long.valueOf(this.e));
            int iApplyDimension = (int) TypedValue.applyDimension(1, 60.0f, getResources().getDisplayMetrics());
            this.j.setLayoutParams(new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension, 51));
            this.v.a(a(com.fyber.ads.videos.a.a.PlayingEvent, this.e, this.b));
            this.k = (long) Math.min(this.e * 0.25d, 15000.0d);
            addView(this.j);
            this.i = Integer.valueOf(h());
            if (this.i.intValue() == 0) {
                g();
                this.x = true;
            }
            this.u = Executors.newSingleThreadScheduledExecutor();
            this.u.scheduleAtFixedRate(this, 0L, 50L, TimeUnit.MILLISECONDS);
            if (this.n != null) {
                addView(this.n);
            }
        }
    }

    @Override
    public final void onCompletion(MediaPlayer mediaPlayer) {
        FyberLogger.d("RewardedVideoPlayerView", "onCompletion() - mediaPlayer = " + mediaPlayer);
        this.c.stopPlayback();
        e();
        d();
        if (mediaPlayer != null) {
            this.y = true;
            this.v.a(a(com.fyber.ads.videos.a.a.EndedEvent, -1L, this.b));
        } else {
            this.y = false;
            a("onCompletion - video playing more than total duration");
        }
    }

    @Override
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        FyberLogger.e("RewardedVideoPlayerView", "An error occurred, error: " + i);
        this.c.stopPlayback();
        k();
        a(k.f);
        this.G = true;
        return true;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        FyberLogger.d("RewardedVideoPlayerView", "onTouch()");
        if (!StringUtils.notNullNorEmpty(this.m) || this.l || this.d == null || this.g.getVisibility() != 8) {
            return false;
        }
        this.l = true;
        this.d.pause();
        if (((Boolean) this.n.getTag()).booleanValue()) {
            this.n.setTag(false);
            this.n.setVisibility(8);
        }
        if (this.s != null) {
            this.s.setVisibility(0);
            this.s.a(this.m);
            this.s.a();
        } else {
            this.s = new c(this.a, this.m, new m(this));
            this.a.addContentView(this.s, new FrameLayout.LayoutParams(-1, -1));
        }
        a((View) this.h, false);
        this.v.a(a(com.fyber.ads.videos.a.a.ClickThroughEvent, -1L, this.m));
        return true;
    }

    @Override
    public final void onClick(View view) {
        if (!this.l) {
            j();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -1) {
            dialogInterface.cancel();
            this.F = false;
            if (this.E) {
                this.d.start();
                return;
            }
            return;
        }
        a("displayCloseAlertDialog(): Close Video");
    }

    @Override
    public final void notifyOnHomePressed() {
        a("notifyOnHomePressed()");
    }

    @Override
    public final boolean notifyOnBackPressed() {
        if (this.z) {
            return false;
        }
        if (!this.l) {
            if (this.x) {
                if (getVisibility() == 0 && this.d != null) {
                    j();
                } else {
                    a("notifyOnBackPressed()");
                    return false;
                }
            }
        } else if (this.s.e() && this.s.d().canGoBack()) {
            this.s.d().goBack();
        } else {
            if (this.s != null) {
                WebBackForwardList webBackForwardListCopyBackForwardList = this.s.d().copyBackForwardList();
                if (webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()) != null) {
                    if (webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                        this.s.a(this.m);
                        if (!c.b(this.m)) {
                            this.s.b();
                        }
                    } else if (!c.b(webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()).getUrl()) && this.s.d().canGoBack()) {
                        this.s.g();
                        this.s.a();
                    }
                }
                this.s.setVisibility(8);
            }
            if (this.d != null) {
                this.d.start();
            }
            this.s.f();
            this.s.g();
            a((View) this.h, true);
            this.l = false;
        }
        return true;
    }

    private void d() {
        if (this.u != null && !this.u.isShutdown()) {
            this.u.shutdownNow();
        }
        CacheManager.a().b(getContext());
    }

    @Override
    public final void run() {
        int orientation = this.a.getWindowManager().getDefaultDisplay().getOrientation();
        if (this.B != orientation) {
            this.A++;
            if (this.A == 6) {
                this.A = 0;
                this.B = orientation;
                return;
            }
            return;
        }
        if (this.G) {
            return;
        }
        if (this.d.isPlaying() || Build.VERSION.SDK_INT >= 21) {
            if (this.p > this.e + 500) {
                onCompletion(null);
            }
            this.p = this.c.getCurrentPosition();
            if (((Boolean) this.H.getTag()).booleanValue() && this.p > 120) {
                this.H.setTag(false);
                a(k.h);
            }
            this.t++;
            if (this.t == 20) {
                this.t = 0;
            }
            if ((this.t != 0 && this.t != 10) || !this.C.a(this.p, this.E, l())) {
                a(k.c);
                if (this.t == 0) {
                    this.v.a(a(com.fyber.ads.videos.a.a.TimeUpdateEvent, this.p, this.b));
                }
                if (this.n != null && ((Boolean) this.n.getTag()).booleanValue() && this.p > this.k) {
                    a(k.e);
                }
                if (this.h != null && ((Boolean) this.h.getTag()).booleanValue() && this.p > this.i.intValue()) {
                    a(k.d);
                }
            }
        }
    }

    public final void c() {
        a("forceClose");
    }

    private void a(String str) {
        if (!this.y) {
            String strA = a(com.fyber.ads.videos.a.a.CancelEvent, -1L, this.b);
            FyberLogger.d("RewardedVideoPlayerView", str);
            this.v.a(strA);
            k();
            d();
            e();
        }
    }

    private void e() {
        this.z = true;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f();
        } else {
            a(k.i);
        }
        this.c = null;
        this.n = null;
        this.h = null;
        this.j = null;
        this.d = null;
        this.g = null;
        if (this.s != null) {
            this.s.c();
            this.s = null;
        }
        if (this.D != null) {
            this.D.e();
            this.D = null;
        }
        this.a = null;
    }

    private void f() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        if (this.g != null) {
            this.g.b();
        }
    }

    private String a(com.fyber.ads.videos.a.a aVar, long j, String str) {
        switch (o.a[aVar.ordinal()]) {
            case 1:
                return String.format(Locale.ENGLISH, "%s('play', {tpn:'%s', result:'%s', duration:'%.2f', id:'%s'})", "javascript:Sponsorpay.MBE.SDKInterface.notify", "local", aVar, Double.valueOf(this.f), Uri.parse(str).toString());
            case 2:
                return String.format(Locale.ENGLISH, "%s('play', {tpn:'%s', result:'%s', currentTime:'%.3f', duration:'%.2f', id:'%s'})", "javascript:Sponsorpay.MBE.SDKInterface.notify", "local", aVar, Double.valueOf(TimeUnit.MILLISECONDS.toSeconds(j)), Double.valueOf(this.f), Uri.parse(str).toString());
            default:
                return String.format("%s('play', {tpn:'%s', result:'%s', id:'%s'})", "javascript:Sponsorpay.MBE.SDKInterface.notify", "local", aVar, Uri.parse(str).toString());
        }
    }

    private void g() {
        this.h.setTag(false);
        addView(this.h);
    }

    private int h() {
        try {
            int i = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128).metaData.getInt("FYBVideoPlayerOptionCloseButtonDelay", 0) * 1000;
            FyberLogger.d("RewardedVideoPlayerView", "Delay for close button - " + i + "ms");
            if (i >= 0) {
                return i;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            FyberLogger.e("RewardedVideoPlayerView", "Failed to load meta-data from Manifest: " + e.getMessage());
            return 0;
        }
    }

    private void i() {
        if (this.g != null) {
            this.g.setVisibility(8);
        }
    }

    private void j() {
        if (this.q) {
            this.d.pause();
            this.F = true;
            a(t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_EXIT_VIDEO_TEXT), this.r, t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_CLOSE_VIDEO_TEXT), t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_RESUME_VIDEO_TEXT));
            return;
        }
        a("displayCloseAlertDialog without alert");
    }

    @Override
    public final void a(boolean z) {
        FyberLogger.i("RewardedVideoPlayerView", "onBufferingStateChanged - state = " + z);
        if (z) {
            a(k.b);
            if (Build.VERSION.SDK_INT >= 21) {
                this.d.pause();
                this.E = false;
                return;
            }
            return;
        }
        a(k.a);
        if (!l()) {
            this.d.start();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.E = true;
        }
    }

    private void a(String str, String str2, String str3, String str4) {
        if (!this.a.isFinishing()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
            if (StringUtils.notNullNorEmpty(str4)) {
                builder.setPositiveButton(str4, this);
            }
            builder.setTitle(str).setMessage(str2).setCancelable(false).setNegativeButton(str3, this).create().show();
        }
    }

    private void k() {
        this.w.removeMessages(k.g - 1);
    }

    private void a(int i) {
        this.w.sendEmptyMessage(i - 1);
    }

    private boolean l() {
        return this.l || this.F;
    }

    private static void a(View view, boolean z) {
        if (view != null) {
            view.setClickable(z);
        }
    }

    public final void a(a aVar) {
        this.D = aVar;
    }

    private static class b extends Handler {
        private final WeakReference a;

        b(l lVar) {
            this.a = new WeakReference(lVar);
        }

        @Override
        public final void handleMessage(Message message) {
            int i = k.a()[message.what];
            l lVar = (l) this.a.get();
            if (lVar != null) {
                switch (o.b[i - 1]) {
                    case 1:
                        l.b(lVar);
                        break;
                    case 2:
                        l.c(lVar);
                        break;
                    case 3:
                        l.d(lVar);
                        break;
                    case 4:
                        if (l.e(lVar) != null) {
                            l.e(lVar).a(l.f(lVar));
                        }
                        break;
                    case 5:
                        l.g(lVar);
                        l.h(lVar);
                        break;
                    case 6:
                        l.i(lVar);
                        break;
                    case 7:
                        l.d(lVar);
                        l.a(lVar, t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_TITLE), t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_DEFAULT), "OK");
                        break;
                    case 8:
                        FyberLogger.i("RewardedVideoPlayerView", "displayErrorLoadingDialog(): Error Loading video");
                        l.j(lVar);
                        l.a(lVar, t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_TITLE), t.a(Fyber.Settings.UIStringIdentifier.RV_ALERT_DIALOG_MESSAGE), "OK");
                        break;
                    case 9:
                        l.k(lVar);
                        break;
                }
            }
        }
    }

    public final void a() {
        this.c = new VideoView(this.a);
        this.c.setContentDescription("videoPlayer");
        this.h = new com.fyber.c.a.a(this.a);
        int iA = this.h.a();
        this.h.setLayoutParams(new FrameLayout.LayoutParams(iA, iA, 53));
        this.h.setTag(true);
        this.g = new com.fyber.c.c.b(this.a);
        this.g.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.c.setLayoutParams(layoutParams);
        this.H = new FrameLayout(this.a);
        this.H.setBackgroundColor(-16777216);
        this.H.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.H.setTag(true);
        setBackgroundColor(-16777216);
        addView(this.c);
        addView(this.H);
        addView(this.g);
        if (StringUtils.notNullNorEmpty(this.m)) {
            this.n = new TextView(this.a);
            this.n.setTag(true);
            this.n.setGravity(17);
            this.n.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics()), 80));
            this.n.setText(t.a(Fyber.Settings.UIStringIdentifier.RV_CLICKTHROUGH_HINT));
            this.n.setBackgroundColor(-1304543682);
            this.n.setTextColor(-1);
            this.n.setTextSize(1, 14.0f);
            this.n.setContentDescription("clickThroughHint");
        }
        this.c.setVideoURI(CacheManager.a().a(this.b, getContext()));
        this.C = new com.fyber.ads.videos.a.a.a(this);
        this.c.requestFocus();
        this.w.sendEmptyMessageDelayed(k.g - 1, 15000L);
        this.c.setOnPreparedListener(this);
        this.c.setOnCompletionListener(this);
        this.c.setOnErrorListener(this);
        this.c.setOnTouchListener(this);
        this.h.setOnClickListener(this);
        if (!(this.a instanceof RewardedVideoActivity)) {
            return;
        }
        ((RewardedVideoActivity) this.a).setRewardedVideoListener(this);
    }

    static void b(l lVar) {
        lVar.removeView(lVar.H);
    }

    static void c(l lVar) {
        if (lVar.g == null) {
            return;
        }
        lVar.g.setVisibility(0);
    }

    static void i(l lVar) {
        lVar.n.setTag(false);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.7f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new n(lVar));
        lVar.n.startAnimation(alphaAnimation);
    }
}
