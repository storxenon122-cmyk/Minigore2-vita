package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.webkit.ConsoleMessage;
import android.webkit.WebView;
import android.widget.VideoView;
import com.tapjoy.TJAdUnitJSBridge;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.gn;
import com.tapjoy.mraid.listener.MraidViewListener;
import com.tapjoy.mraid.view.BasicWebView;
import com.tapjoy.mraid.view.MraidView;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class TJAdUnit implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener {
    public static TJVideoListener publisherVideoListener;
    private TJAdUnitWebViewListener a;
    private TJAdUnitVideoListener b;
    private TJAdUnitActivity c;
    private TJAdUnitJSBridge d;
    private BasicWebView e;
    private MraidView f;
    private VideoView g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean l;
    private ScheduledFuture m;
    private AudioManager n;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private volatile boolean u;
    private boolean v;
    private Handler y;
    private Timer k = new Timer();
    private int o = 0;
    private int w = -1;
    private final Runnable x = new 1();

    public interface TJAdUnitVideoListener {
        void onVideoCompleted();

        void onVideoError(String str);

        void onVideoStart();
    }

    public interface TJAdUnitWebViewListener {
        void onClosed();

        void onContentReady();
    }

    static int a(TJAdUnit tJAdUnit, int i) {
        tJAdUnit.o = i;
        return i;
    }

    static AudioManager a(TJAdUnit tJAdUnit) {
        return tJAdUnit.n;
    }

    static boolean a(TJAdUnit tJAdUnit, boolean z) {
        tJAdUnit.s = z;
        return z;
    }

    static int b(TJAdUnit tJAdUnit) {
        return tJAdUnit.o;
    }

    static boolean b(TJAdUnit tJAdUnit, boolean z) {
        tJAdUnit.t = z;
        return z;
    }

    static boolean c(TJAdUnit tJAdUnit, boolean z) {
        tJAdUnit.j = z;
        return z;
    }

    static MraidView d(TJAdUnit tJAdUnit) {
        return tJAdUnit.f;
    }

    static boolean e(TJAdUnit tJAdUnit) {
        return tJAdUnit.s;
    }

    static BasicWebView f(TJAdUnit tJAdUnit) {
        return tJAdUnit.e;
    }

    static VideoView g(TJAdUnit tJAdUnit) {
        return tJAdUnit.g;
    }

    static boolean h(TJAdUnit tJAdUnit) {
        return tJAdUnit.j;
    }

    static int i(TJAdUnit tJAdUnit) {
        return tJAdUnit.h;
    }

    static TJAdUnitJSBridge j(TJAdUnit tJAdUnit) {
        return tJAdUnit.d;
    }

    static Handler l(TJAdUnit tJAdUnit) {
        return tJAdUnit.y;
    }

    static Timer m(TJAdUnit tJAdUnit) {
        return tJAdUnit.k;
    }

    static int n(TJAdUnit tJAdUnit) {
        tJAdUnit.h = 0;
        return 0;
    }

    static TJAdUnitActivity o(TJAdUnit tJAdUnit) {
        return tJAdUnit.c;
    }

    static void p(TJAdUnit tJAdUnit) {
        tJAdUnit.a();
    }

    static boolean q(TJAdUnit tJAdUnit) {
        tJAdUnit.v = true;
        return true;
    }

    static boolean r(TJAdUnit tJAdUnit) {
        return tJAdUnit.r;
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            int streamVolume = TJAdUnit.a(TJAdUnit.this).getStreamVolume(3);
            if (TJAdUnit.b(TJAdUnit.this) != streamVolume) {
                TJAdUnit.a(TJAdUnit.this, streamVolume);
                TJAdUnit.c(TJAdUnit.this);
            }
        }
    }

    public boolean preload(TJPlacementData placementData, Context context) {
        if (this.s || !placementData.isPrerenderingRequested() || !TJPlacementManager.canPreRenderPlacement() || TapjoyConnectCore.isViewOpen()) {
            fireContentReady();
            return false;
        }
        TapjoyLog.i("TJAdUnit", "Pre-rendering ad unit for placement: " + placementData.getPlacementName());
        TJPlacementManager.incrementPlacementPreRenderCount();
        load(placementData, true, context);
        return true;
    }

    public void load(TJPlacementData placementData, boolean shouldPrerenderContent, Context context) {
        this.s = false;
        TapjoyUtil.runOnMainThread(new 2(context, placementData, shouldPrerenderContent));
    }

    final class 2 implements Runnable {
        final Context a;
        final TJPlacementData b;
        final boolean c;

        2(Context context, TJPlacementData tJPlacementData, boolean z) {
            this.a = context;
            this.b = tJPlacementData;
            this.c = z;
        }

        @Override
        public final void run() {
            if (TJAdUnit.a(TJAdUnit.this, this.a)) {
                TapjoyLog.i("TJAdUnit", "Loading ad unit content");
                TJAdUnit.a(TJAdUnit.this, true);
                if (!ct.c(this.b.getRedirectURL())) {
                    if (this.b.isPreloadDisabled()) {
                        TJAdUnit.d(TJAdUnit.this).postUrl(this.b.getRedirectURL(), null);
                    } else {
                        TJAdUnit.d(TJAdUnit.this).loadUrl(this.b.getRedirectURL());
                    }
                } else if (this.b.getBaseURL() != null && this.b.getHttpResponse() != null) {
                    TJAdUnit.d(TJAdUnit.this).loadDataWithBaseURL(this.b.getBaseURL(), this.b.getHttpResponse(), "text/html", "utf-8", null);
                } else {
                    TapjoyLog.e("TJAdUnit", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error loading ad unit content"));
                    TJAdUnit.a(TJAdUnit.this, false);
                }
                TJAdUnit.b(TJAdUnit.this, TJAdUnit.e(TJAdUnit.this) && this.c);
            }
        }
    }

    public void resume(TJAdUnitSaveStateData saveStateData) {
        if (this.d.didLaunchOtherActivity) {
            TapjoyLog.d("TJAdUnit", "onResume bridge.didLaunchOtherActivity callbackID: " + this.d.otherActivityCallbackID);
            this.d.invokeJSCallback(this.d.otherActivityCallbackID, Boolean.TRUE);
            this.d.didLaunchOtherActivity = false;
        }
        if (saveStateData != null) {
            this.h = saveStateData.seekTime;
            this.g.seekTo(this.h);
        }
    }

    public void invokeBridgeCallback(String callbackID, Object... argArray) {
        if (this.d != null && callbackID != null) {
            this.d.invokeJSCallback(callbackID, argArray);
        }
    }

    public void destroy() {
        this.d.destroy();
        if (this.e != null) {
            this.e.removeAllViews();
            this.e = null;
        }
        if (this.f != null) {
            this.f.removeAllViews();
            this.f = null;
        }
        this.k.cancel();
        this.u = false;
        this.r = false;
        setAdUnitActivity(null);
        a();
        if (this.a != null) {
            this.a.onClosed();
        }
        resetContentLoadState();
    }

    public void resetContentLoadState() {
        this.s = false;
        this.v = false;
        this.t = false;
    }

    public void setVisible(boolean visible) {
        this.r = visible;
        if (!this.r || !this.v) {
            return;
        }
        this.d.display();
    }

    public void fireContentReady() {
        if (this.a != null) {
            this.a.onContentReady();
        }
    }

    public void closeRequested(boolean shouldForceClose) {
        if (this.f != null && this.f.videoPlaying()) {
            this.f.videoViewCleanup();
        } else {
            this.d.closeRequested(Boolean.valueOf(shouldForceClose));
        }
    }

    public void setOrientation(int requestedOrientation) {
        int i = 0;
        TJAdUnitActivity tJAdUnitActivity = this.c;
        if (tJAdUnitActivity == null) {
            return;
        }
        TJAdUnitActivity tJAdUnitActivity2 = this.c;
        if (tJAdUnitActivity2 != null) {
            int rotation = tJAdUnitActivity2.getWindowManager().getDefaultDisplay().getRotation();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            tJAdUnitActivity2.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (((rotation != 0 && rotation != 2) || i3 <= i2) && ((rotation != 1 && rotation != 3) || i2 <= i3)) {
                switch (rotation) {
                    case 0:
                        break;
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 8;
                        break;
                    case 3:
                        i = 9;
                        break;
                    default:
                        TapjoyLog.w("TJAdUnit", "Unknown screen orientation. Defaulting to landscape.");
                        break;
                }
            } else {
                switch (rotation) {
                    case 0:
                        i = 1;
                        break;
                    case 1:
                        break;
                    case 2:
                        i = 9;
                        break;
                    case 3:
                        i = 8;
                        break;
                    default:
                        i = 1;
                        break;
                }
            }
        } else {
            i = -1;
        }
        if (this.w != -1) {
            i = this.w;
        }
        if ((a(i) && a(requestedOrientation)) || (b(i) && b(requestedOrientation))) {
            requestedOrientation = this.w;
        }
        tJAdUnitActivity.setRequestedOrientation(requestedOrientation);
        this.w = requestedOrientation;
        this.q = true;
    }

    private void a() {
        TapjoyLog.d("TJAdUnit", "detachVolumeListener");
        if (this.m != null) {
            this.m.cancel(false);
            this.m = null;
        }
        this.n = null;
    }

    private static boolean a(int i) {
        return i == 0 || i == 8 || i == 6 || i == 11;
    }

    private static boolean b(int i) {
        return i == 1 || i == 9 || i == 7 || i == 12;
    }

    public void setAdUnitActivity(TJAdUnitActivity activity) {
        this.c = activity;
        if (this.f != null) {
            this.f.setContext(this.c);
        }
        if (this.d != null) {
            this.d.setAdUnitActivity(this.c);
        }
    }

    final class 3 implements Runnable {
        final String a;
        final TJAdUnitJSBridge.AdUnitAsyncTaskListner b;

        3(String str, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
            this.a = str;
            this.b = adUnitAsyncTaskListner;
        }

        @Override
        public final void run() {
            try {
                TapjoyLog.d("TJAdUnit", "setBackgroundColor: " + this.a);
                TJAdUnit.f(TJAdUnit.this).setBackgroundColor(Color.parseColor(this.a));
                this.b.onComplete(true);
            } catch (Exception e) {
                TapjoyLog.d("TJAdUnit", "Error setting background color. backgroundWebView: " + TJAdUnit.f(TJAdUnit.this) + ", hexColor: " + this.a);
                this.b.onComplete(false);
            }
        }
    }

    public void setBackgroundColor(String hexColor, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new 3(hexColor, adUnitAsyncTaskListner));
    }

    final class 4 implements Runnable {
        final String a;
        final TJAdUnitJSBridge.AdUnitAsyncTaskListner b;

        4(String str, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
            this.a = str;
            this.b = adUnitAsyncTaskListner;
        }

        @Override
        public final void run() {
            try {
                TapjoyLog.d("TJAdUnit", "setBackgroundContent: " + this.a);
                TJAdUnit.f(TJAdUnit.this).loadDataWithBaseURL(null, this.a, "text/html", "utf-8", null);
                this.b.onComplete(true);
            } catch (Exception e) {
                TapjoyLog.d("TJAdUnit", "Error setting background content. backgroundWebView: " + TJAdUnit.f(TJAdUnit.this) + ", content: " + this.a);
                this.b.onComplete(false);
            }
        }
    }

    public void setBackgroundContent(String backgroundHTML, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new 4(backgroundHTML, adUnitAsyncTaskListner));
    }

    public void setWebViewListener(TJAdUnitWebViewListener adUnitWebViewListener) {
        this.a = adUnitWebViewListener;
    }

    public void setVideoListener(TJAdUnitVideoListener adUnitVideoListener) {
        this.b = adUnitVideoListener;
    }

    public int getOrientation() {
        return this.w;
    }

    public boolean hasCalledLoad() {
        return this.s;
    }

    public boolean isPrerendered() {
        return this.t;
    }

    public boolean isLockedOrientation() {
        return this.q;
    }

    public BasicWebView getBackgroundWebView() {
        return this.e;
    }

    public MraidView getWebView() {
        return this.f;
    }

    public boolean getCloseRequested() {
        return this.d.closeRequested;
    }

    final class 5 implements Runnable {
        final String a;
        final TJAdUnitJSBridge.AdUnitAsyncTaskListner b;

        5(String str, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
            this.a = str;
            this.b = adUnitAsyncTaskListner;
        }

        @Override
        public final void run() {
            if (TJAdUnit.g(TJAdUnit.this) != null) {
                TapjoyLog.i("TJAdUnit", "loadVideoUrl: " + this.a);
                TJAdUnit.g(TJAdUnit.this).setVisibility(0);
                TJAdUnit.g(TJAdUnit.this).setVideoPath(this.a);
                TJAdUnit.g(TJAdUnit.this).seekTo(0);
                this.b.onComplete(true);
                return;
            }
            this.b.onComplete(false);
        }
    }

    public void loadVideoUrl(String videoURL, TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new 5(videoURL, adUnitAsyncTaskListner));
    }

    public boolean playVideo() {
        TapjoyLog.i("TJAdUnit", "playVideo");
        if (this.g == null) {
            return false;
        }
        this.g.start();
        this.l = false;
        if (this.y == null) {
            this.y = new Handler(Looper.getMainLooper());
        }
        this.y.postDelayed(new 6(), 200L);
        return true;
    }

    final class 6 implements Runnable {
        6() {
        }

        @Override
        public final void run() {
            if (TJAdUnit.g(TJAdUnit.this).getCurrentPosition() != 0) {
                if (!TJAdUnit.h(TJAdUnit.this)) {
                    TJAdUnit.c(TJAdUnit.this, true);
                    TJAdUnit.this.fireOnVideoStart();
                }
                TJAdUnit.j(TJAdUnit.this).onVideoStarted(TJAdUnit.i(TJAdUnit.this));
                TJAdUnit.k(TJAdUnit.this);
                return;
            }
            TJAdUnit.l(TJAdUnit.this).postDelayed(this, 200L);
        }
    }

    public boolean pauseVideo() {
        if (this.g == null || !this.g.isPlaying()) {
            return false;
        }
        this.k.cancel();
        this.g.pause();
        this.h = this.g.getCurrentPosition();
        TapjoyLog.i("TJAdUnit", "Video paused at: " + this.h);
        this.d.onVideoPaused(this.h);
        return true;
    }

    final class 7 implements Runnable {
        final TJAdUnitJSBridge.AdUnitAsyncTaskListner a;

        7(TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
            this.a = adUnitAsyncTaskListner;
        }

        @Override
        public final void run() {
            TJAdUnit.m(TJAdUnit.this).cancel();
            TJAdUnit.g(TJAdUnit.this).setVisibility(4);
            TJAdUnit.g(TJAdUnit.this).stopPlayback();
            TJAdUnit.c(TJAdUnit.this, false);
            TJAdUnit.n(TJAdUnit.this);
            this.a.onComplete(true);
        }
    }

    public void clearVideo(TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        if (this.g != null) {
            TapjoyUtil.runOnMainThread(new 7(adUnitAsyncTaskListner));
        } else {
            adUnitAsyncTaskListner.onComplete(false);
        }
    }

    public void attachVolumeListener(boolean isAttached, int interval) {
        TJAdUnitActivity tJAdUnitActivity;
        TapjoyLog.d("TJAdUnit", "attachVolumeListener: isAttached=" + isAttached + "; interval=" + interval);
        a();
        if (isAttached && (tJAdUnitActivity = this.c) != null) {
            this.n = (AudioManager) tJAdUnitActivity.getSystemService("audio");
            this.o = this.n.getStreamVolume(3);
            this.p = this.n.getStreamMaxVolume(3);
            this.m = gn.a.scheduleWithFixedDelay(this.x, interval, interval, TimeUnit.MILLISECONDS);
        }
    }

    public VideoView getVideoView() {
        return this.g;
    }

    public int getVideoSeekTime() {
        return this.h;
    }

    public boolean isVideoComplete() {
        return this.l;
    }

    @Override
    public void onPrepared(MediaPlayer mp) {
        TapjoyLog.i("TJAdUnit", "video -- onPrepared");
        int duration = this.g.getDuration();
        int measuredWidth = this.g.getMeasuredWidth();
        int measuredHeight = this.g.getMeasuredHeight();
        if (this.h > 0 && this.g.getCurrentPosition() != this.h) {
            mp.setOnSeekCompleteListener(new 8(duration, measuredWidth, measuredHeight));
        } else {
            this.d.onVideoReady(duration, measuredWidth, measuredHeight);
        }
        mp.setOnInfoListener(this);
    }

    final class 8 implements MediaPlayer.OnSeekCompleteListener {
        final int a;
        final int b;
        final int c;

        8(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override
        public final void onSeekComplete(MediaPlayer mp) {
            TJAdUnit.j(TJAdUnit.this).onVideoReady(this.a, this.b, this.c);
        }
    }

    @Override
    public boolean onError(MediaPlayer mp, int what, int extra) {
        String str;
        String str2;
        TapjoyLog.e("TJAdUnit", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error encountered when instantiating the VideoView: " + what + " - " + extra));
        this.i = true;
        this.k.cancel();
        switch (what) {
            case 100:
                str = "MEDIA_ERROR_SERVER_DIED";
                break;
            default:
                str = "MEDIA_ERROR_UNKNOWN";
                break;
        }
        String str3 = str + " -- ";
        switch (extra) {
            case -1010:
                str2 = "MEDIA_ERROR_UNSUPPORTED";
                break;
            case -1007:
                str2 = "MEDIA_ERROR_MALFORMED";
                break;
            case -1004:
                str2 = str3 + "MEDIA_ERROR_IO";
                break;
            case -110:
                str2 = "MEDIA_ERROR_TIMED_OUT";
                break;
            default:
                str2 = "MEDIA_ERROR_EXTRA_UNKNOWN";
                break;
        }
        this.d.onVideoError(str2);
        fireOnVideoError(str2);
        return what == 1 || extra == -1004;
    }

    @Override
    public void onCompletion(MediaPlayer mp) {
        TapjoyLog.i("TJAdUnit", "video -- onCompletion");
        this.k.cancel();
        this.l = true;
        if (!this.i) {
            this.d.onVideoCompletion();
            fireOnVideoComplete();
        }
        this.i = false;
    }

    public void fireOnVideoStart() {
        TapjoyLog.v("TJAdUnit", "Firing onVideoStart");
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoStart();
        }
        if (this.b != null) {
            this.b.onVideoStart();
        }
    }

    public void fireOnVideoError(String errorMessage) {
        TapjoyLog.e("TJAdUnit", "Firing onVideoError with error: " + errorMessage);
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoError(3);
        }
        if (this.b != null) {
            this.b.onVideoError(errorMessage);
        }
    }

    public void fireOnVideoComplete() {
        TapjoyLog.v("TJAdUnit", "Firing onVideoComplete");
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoComplete();
        }
        if (this.b != null) {
            this.b.onVideoCompleted();
        }
    }

    public String getVolume() {
        return String.format("%.2f", Double.valueOf(((double) this.o) / ((double) this.p)));
    }

    public boolean isMuted() {
        return this.o == 0;
    }

    @Override
    public boolean onInfo(MediaPlayer mp, int what, int extra) {
        String str = "";
        switch (what) {
            case 3:
                str = "MEDIA_INFO_VIDEO_RENDERING_START";
                break;
            case 700:
                str = "MEDIA_INFO_VIDEO_TRACK_LAGGING";
                break;
            case 701:
                str = "MEDIA_INFO_BUFFERING_START";
                break;
            case 702:
                str = "MEDIA_INFO_BUFFERING_END";
                break;
            case 801:
                str = "MEDIA_INFO_NOT_SEEKABLE";
                break;
        }
        this.d.onVideoInfo(str);
        return false;
    }

    final class 9 extends TimerTask {
        9() {
        }

        @Override
        public final void run() {
            TJAdUnit.j(TJAdUnit.this).onVideoProgress(TJAdUnit.g(TJAdUnit.this).getCurrentPosition());
        }
    }

    public TJVideoListener getPublisherVideoListener() {
        return publisherVideoListener;
    }

    class a implements MraidViewListener {
        private a() {
        }

        a(TJAdUnit tJAdUnit, byte b) {
            this();
        }

        @Override
        public final boolean onResizeClose() {
            return false;
        }

        @Override
        public final boolean onResize() {
            return false;
        }

        @Override
        public final boolean onReady() {
            return false;
        }

        @Override
        public final boolean onEventFired() {
            return false;
        }

        @Override
        public final boolean onClose() {
            TJAdUnitActivity tJAdUnitActivityO = TJAdUnit.o(TJAdUnit.this);
            if (tJAdUnitActivityO != null) {
                tJAdUnitActivityO.handleClose();
                return false;
            }
            return false;
        }

        @Override
        @TargetApi(8)
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (TJAdUnit.j(TJAdUnit.this).closeRequested) {
                String[] strArr = {"Uncaught", "uncaught", "Error", "error", "not defined"};
                TapjoyLog.d("TJAdUnit", "shouldClose...");
                TJAdUnitActivity tJAdUnitActivityO = TJAdUnit.o(TJAdUnit.this);
                if (tJAdUnitActivityO != null) {
                    for (int i = 0; i < 5; i++) {
                        if (consoleMessage.message().contains(strArr[i])) {
                            tJAdUnitActivityO.handleClose();
                            break;
                        }
                    }
                }
            }
            return true;
        }

        @Override
        public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            TJAdUnitActivity tJAdUnitActivityO = TJAdUnit.o(TJAdUnit.this);
            if (tJAdUnitActivityO != null) {
                tJAdUnitActivityO.showErrorDialog();
            }
        }

        @Override
        public final void onPageStarted(WebView view, String url, Bitmap favicon) {
            TapjoyLog.d("TJAdUnit", "onPageStarted: " + url);
            if (TJAdUnit.j(TJAdUnit.this) != null) {
                TJAdUnit.j(TJAdUnit.this).allowRedirect = true;
                TJAdUnit.j(TJAdUnit.this).customClose = false;
                TJAdUnit.j(TJAdUnit.this).closeRequested = false;
                TJAdUnit.p(TJAdUnit.this);
            }
        }

        @Override
        public final void onPageFinished(WebView view, String url) {
            TapjoyLog.d("TJAdUnit", "onPageFinished: " + url);
            if (TJAdUnit.this != null && TJAdUnit.d(TJAdUnit.this) != null && TJAdUnit.d(TJAdUnit.this).isMraid()) {
                TJAdUnit.j(TJAdUnit.this).allowRedirect = false;
            }
            TJAdUnitActivity tJAdUnitActivityO = TJAdUnit.o(TJAdUnit.this);
            if (tJAdUnitActivityO != null) {
                tJAdUnitActivityO.setProgressSpinnerVisibility(false);
            }
            TJAdUnit.q(TJAdUnit.this);
            if (TJAdUnit.r(TJAdUnit.this)) {
                TJAdUnit.s(TJAdUnit.this);
            }
            TJAdUnit.j(TJAdUnit.this).flushMessageQueue();
        }

        @Override
        @TargetApi(9)
        public final boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!a()) {
                TJAdUnitActivity tJAdUnitActivityO = TJAdUnit.o(TJAdUnit.this);
                if (tJAdUnitActivityO == null) {
                    return true;
                }
                tJAdUnitActivityO.showErrorDialog();
                return true;
            }
            TapjoyLog.d("TJAdUnit", "interceptURL: " + url);
            if (TJAdUnit.this != null && TJAdUnit.d(TJAdUnit.this) != null && TJAdUnit.d(TJAdUnit.this).isMraid() && url.contains("mraid")) {
                return false;
            }
            if (a(url)) {
                TapjoyLog.d("TJAdUnit", "Open redirecting URL:" + url);
                ((MraidView) view).loadUrlStandard(url);
                return true;
            }
            if (TJAdUnit.j(TJAdUnit.this).allowRedirect) {
                return false;
            }
            view.loadUrl(url);
            return true;
        }

        private static boolean a(String str) {
            try {
                String host = new URL("https://ws.tapjoyads.com/").getHost();
                return (host != null && str.contains(host)) || str.contains(TapjoyConnectCore.getRedirectDomain()) || str.contains(TapjoyUtil.getRedirectDomain(TapjoyConnectCore.getPlacementURL()));
            } catch (MalformedURLException e) {
                return false;
            }
        }

        private boolean a() {
            try {
                NetworkInfo activeNetworkInfo = TJAdUnit.d(TJAdUnit.this).getConnectivityManager().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected();
            } catch (Exception e) {
                return false;
            }
        }
    }

    static void c(TJAdUnit tJAdUnit) {
        tJAdUnit.d.onVolumeChanged();
    }

    static boolean a(TJAdUnit tJAdUnit, Context context) {
        if (Looper.myLooper() == Looper.getMainLooper() && !tJAdUnit.u && context != null) {
            TapjoyLog.d("TJAdUnit", "Constructing ad unit");
            tJAdUnit.u = true;
            tJAdUnit.e = new BasicWebView(context);
            tJAdUnit.e.loadDataWithBaseURL(null, "<!DOCTYPE html><html><head><title>Tapjoy Background Webview</title></head></html>", "text/html", "utf-8", null);
            tJAdUnit.f = new MraidView(context);
            tJAdUnit.f.setListener(new a(tJAdUnit, (byte) 0));
            tJAdUnit.g = new VideoView(context);
            tJAdUnit.g.setOnCompletionListener(tJAdUnit);
            tJAdUnit.g.setOnErrorListener(tJAdUnit);
            tJAdUnit.g.setOnPreparedListener(tJAdUnit);
            tJAdUnit.g.setVisibility(4);
            tJAdUnit.d = new TJAdUnitJSBridge(context, tJAdUnit);
            if (context instanceof TJAdUnitActivity) {
                tJAdUnit.setAdUnitActivity((TJAdUnitActivity) context);
            }
        }
        return tJAdUnit.u;
    }

    static void k(TJAdUnit tJAdUnit) {
        tJAdUnit.k.cancel();
        tJAdUnit.k = new Timer();
        tJAdUnit.k.schedule(tJAdUnit.new 9(), 500L, 500L);
    }

    static void s(TJAdUnit tJAdUnit) {
        tJAdUnit.d.display();
    }
}
