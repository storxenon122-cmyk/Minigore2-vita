package com.jirbo.adcolony;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.PhoneStateListener;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.VideoView;
import com.immersion.hapticmediasdk.HapticContentSDK;
import com.immersion.hapticmediasdk.HapticContentSDKFactory;
import com.jirbo.adcolony.ADCDownload;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.regex.Matcher;

public abstract class ADCVideo extends Activity implements MediaPlayer.OnPreparedListener, ADCDownload.Listener {
    static int a;
    static int b;
    static int c;
    static boolean d;
    static boolean e;
    static boolean f;
    static boolean g;
    static boolean h;
    static boolean i;
    int A;
    double B;
    boolean G;
    e H;
    ad I;
    AdColonyAd J;
    HapticContentSDK K;
    String L;
    boolean M;
    VideoView P;
    FrameLayout Q;
    FrameLayout R;
    FrameLayout S;
    ADCImage U;
    a V;
    FileInputStream W;
    PhoneStateListener X;
    boolean k;
    boolean l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    double q;
    double r;
    long s;
    long t;
    int u;
    int v;
    int w;
    int x;
    int y;
    int z;
    boolean j = true;
    String C = "";
    String D = "";
    boolean E = true;
    boolean F = true;
    boolean N = true;
    String O = "Your purchase will begin shortly!";
    Rect T = new Rect();
    boolean Y = false;
    boolean Z = false;

    static void a() {
        a = 0;
        d = false;
        e = false;
        g = false;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        int i2 = 1;
        com.jirbo.adcolony.a.ap = false;
        super.onCreate(savedInstanceState);
        this.J = com.jirbo.adcolony.a.Y;
        if (this.J == null) {
            finish();
            return;
        }
        this.M = com.jirbo.adcolony.a.i("haptics_enabled");
        this.L = com.jirbo.adcolony.a.j("haptics_filepath");
        this.O = com.jirbo.adcolony.a.j("in_progress");
        this.D = this.J.y == null ? com.jirbo.adcolony.a.j("video_filepath") : this.J.y.f;
        this.B = com.jirbo.adcolony.a.h("video_duration");
        if (this.M) {
            try {
                this.K = HapticContentSDKFactory.GetNewSDKInstance(0, this);
                this.K.openHaptics(this.L);
            } catch (Exception e2) {
                e2.printStackTrace();
                this.M = false;
            }
            if (this.K == null) {
                this.M = false;
            }
        }
        com.jirbo.adcolony.a.af = !com.jirbo.adcolony.a.i("video_enabled");
        com.jirbo.adcolony.a.ae = !com.jirbo.adcolony.a.i("end_card_enabled");
        com.jirbo.adcolony.a.ag = com.jirbo.adcolony.a.i("load_timeout_enabled");
        com.jirbo.adcolony.a.ah = com.jirbo.adcolony.a.h("load_timeout");
        for (int i3 = 0; i3 < com.jirbo.adcolony.a.aw.size(); i3++) {
            if (com.jirbo.adcolony.a.aw.get(i3) != null) {
                AdColonyNativeAdView adColonyNativeAdView = (AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i3);
                if (adColonyNativeAdView.ag != null) {
                    adColonyNativeAdView.U.setVisibility(4);
                }
                if (adColonyNativeAdView.S != null) {
                    adColonyNativeAdView.S.setVisibility(4);
                }
            }
        }
        if (com.jirbo.adcolony.a.i("v4iap_enabled")) {
            this.J.A = AdColonyIAPEngagement.AUTOMATIC;
            this.J.v = true;
            this.J.n = com.jirbo.adcolony.a.j("product_id");
        }
        e = this.J.u;
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        if (!com.jirbo.adcolony.a.m) {
            if (Build.VERSION.SDK_INT >= 10) {
                setRequestedOrientation(6);
            } else {
                setRequestedOrientation(0);
            }
        } else {
            int i4 = getResources().getConfiguration().orientation;
            com.jirbo.adcolony.a.G = (i4 == 0 || i4 == 6 || i4 == 2) ? 6 : 7;
            if (Build.VERSION.SDK_INT >= 10 && !Build.MODEL.equals("Kindle Fire")) {
                setRequestedOrientation(com.jirbo.adcolony.a.G);
            } else {
                if (Build.MODEL.equals("Kindle Fire")) {
                    getRequestedOrientation();
                    switch (((WindowManager) getSystemService("window")).getDefaultDisplay().getRotation()) {
                        case 0:
                            break;
                        case 1:
                            i2 = 0;
                            break;
                        case 2:
                            i2 = 9;
                            break;
                        default:
                            i2 = 8;
                            break;
                    }
                } else {
                    i2 = i4;
                }
                com.jirbo.adcolony.a.G = i2;
                setRequestedOrientation(i2);
            }
        }
        setVolumeControlStream(3);
        this.H = new e(this);
        this.H.a(this);
        this.Q = new FrameLayout(this);
        this.I = new ad(this);
        this.S = new FrameLayout(this);
        this.V = new a(this);
        this.U = new ADCImage(com.jirbo.adcolony.a.j("browser_icon"));
        AdColonyBrowser.A = false;
        com.jirbo.adcolony.a.Z = this;
        com.jirbo.adcolony.a.aa = this;
    }

    @Override
    public void onPrepared(MediaPlayer mp) {
        if (this.j) {
            int duration = this.H.getDuration() / 1000;
            l.a.a("duration, actual_duration = ").a(this.B).a(", ").b(duration);
            if (!(this.B / ((double) duration) > 0.9d && this.B / ((double) duration) < 1.1d)) {
                finish();
            } else {
                com.jirbo.adcolony.a.l.a(this.J);
                this.j = false;
            }
        }
    }

    @Override
    public void onResume() {
        h = true;
        super.onResume();
        if (com.jirbo.adcolony.a.a()) {
            this.p = true;
            finish();
            return;
        }
        AdColony.resume(this);
        b();
        if (this.E) {
            this.E = false;
            if (!d) {
                if (this.I.Q) {
                    this.R.addView(this.I.a);
                }
                if (this.I.Q) {
                    this.R.setVisibility(4);
                }
                if (Build.MODEL.equals("Kindle Fire")) {
                    this.I.m = 20;
                }
                if (Build.MODEL.equals("SCH-I800")) {
                    this.I.m = 25;
                }
                this.Q.addView(this.H, new FrameLayout.LayoutParams(this.y, this.z, 17));
                if (this.I.Q) {
                    this.Q.addView(this.R, new FrameLayout.LayoutParams(this.u, this.v - this.I.m, 17));
                }
                this.Q.addView(this.I, new FrameLayout.LayoutParams(this.u, this.v, 17));
            }
        }
        if (g) {
            this.S.removeView(this.V);
            this.S.addView(this.V);
            setContentView(this.S);
        } else {
            setContentView(this.Q);
            if (d) {
                this.s = System.currentTimeMillis();
            }
        }
        this.H.a((MediaPlayer.OnCompletionListener) this.I);
        this.H.a((MediaPlayer.OnErrorListener) this.I);
        try {
            this.W = new FileInputStream(this.D);
            this.H.a(this.W.getFD());
            if (!i) {
                onWindowFocusChanged(true);
            }
            if (com.jirbo.adcolony.a.af) {
                this.I.a();
                this.I.d();
            }
        } catch (IOException e2) {
            com.jirbo.adcolony.a.e("Unable to play video: " + com.jirbo.adcolony.a.j("video_filepath"));
            this.p = true;
            finish();
            this.I.c(true);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (!com.jirbo.adcolony.a.ap) {
        }
        v.H = false;
        v.I = null;
        if (this.J != null && !this.J.w && this.I != null && !this.I.aa) {
            this.J.f = 1;
            this.J.x = true;
            this.J.a();
        }
    }

    boolean b() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.u = displayMetrics.widthPixels;
        this.v = displayMetrics.heightPixels;
        this.u = displayMetrics.widthPixels;
        this.v = displayMetrics.heightPixels;
        this.A = -16777216;
        getWindow().setBackgroundDrawable(new ColorDrawable(this.A));
        int i2 = this.u;
        int i3 = this.v;
        this.y = i2;
        this.z = i3;
        if (!com.jirbo.adcolony.a.m && this.y < this.z) {
            this.u = i3;
            this.v = i2;
            this.y = i3;
            this.z = i2;
        }
        if (!com.jirbo.adcolony.a.L) {
            return false;
        }
        com.jirbo.adcolony.a.L = false;
        return true;
    }

    @Override
    public void onWindowFocusChanged(boolean has_focus) {
        if (this.I != null && this.H != null && this.J != null) {
            if (has_focus) {
                i = false;
                if (this.H != null && !d && h) {
                    if (this.H != null) {
                        if (c != 0) {
                            a = c;
                        }
                        c = 0;
                        if (this.H != null) {
                            this.H.seekTo(a);
                        }
                        if (com.jirbo.adcolony.a.m) {
                            Handler handler = new Handler();
                            1 r1 = new 1();
                            if (this.H != null) {
                                this.H.setBackgroundColor(-16777216);
                            }
                            handler.postDelayed(r1, 900L);
                        } else if (this.H != null) {
                            this.H.setBackgroundColor(0);
                        }
                        if (!v.H && !this.Z && this.I != null) {
                            this.I.S = false;
                            if (this.H != null) {
                                this.H.start();
                            }
                            this.G = true;
                            if (this.N) {
                                if (this.M) {
                                    this.K.play();
                                }
                                if (this.J != null && this.I != null && this.I.a != null) {
                                    this.I.a.loadUrl(this.J.y == null ? this.J.o : this.J.y.aq);
                                }
                                this.N = false;
                            } else if (this.M) {
                                this.K.resume();
                            }
                        }
                        if (this.I != null) {
                            this.I.requestFocus();
                            this.I.invalidate();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (g) {
                    if (this.P != null) {
                        this.P.seekTo(b);
                        this.P.start();
                        return;
                    } else {
                        if (this.S != null) {
                            this.S.removeAllViews();
                        }
                        setContentView(this.Q);
                        return;
                    }
                }
                if (d && this.I != null) {
                    this.I.invalidate();
                    return;
                }
                return;
            }
            if (h && !this.Z && this.H != null) {
                if (this.M) {
                    this.K.pause();
                }
                a = this.H.getCurrentPosition();
                this.H.pause();
                this.G = false;
            }
            i = true;
        }
    }

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (ADCVideo.this.H != null) {
                ADCVideo.this.H.setBackgroundColor(0);
            }
        }
    }

    @Override
    public void on_download_finished(ADCDownload download) {
        try {
            if (this.I != null && this.I.Q) {
                String strA = aa.a(com.jirbo.adcolony.a.aj, "");
                StringBuilder sb = new StringBuilder(strA.length());
                sb.append("<script type=\"text/javascript\">");
                sb.append(strA);
                sb.append("</script>");
                if (download.p == null && this.I != null) {
                    this.I.ah = null;
                    return;
                }
                download.p = download.p.replaceFirst("<script (type=\"text/javascript\")?((\\s)*src=\"mraid.js\"){1}></script>", Matcher.quoteReplacement(sb.toString()));
                if (this.I != null) {
                    this.I.ah = download;
                }
                runOnUiThread(new 2());
            }
        } catch (OutOfMemoryError e2) {
            l.d.b((Object) "OutOfMemoryError - disabling AdColony.");
            if (this.I != null) {
                this.I.c(true);
            }
            AdColony.disable();
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            if (ADCVideo.this.I != null) {
                ADCVideo.this.I.c();
            }
        }
    }

    @Override
    public void onPause() {
        h = false;
        if (com.jirbo.adcolony.a.Q == null || !this.p) {
        }
        if (g) {
            if (this.P != null) {
                b = this.P.getCurrentPosition();
                this.P.stopPlayback();
            }
        } else {
            b = 0;
        }
        if (d) {
            View view = new View(this);
            view.setBackgroundColor(-16777216);
            setContentView(view);
            this.t = System.currentTimeMillis();
            if (!isFinishing()) {
                this.r += (this.t - this.s) / 1000.0d;
            }
        }
        if (this.H != null && !this.Z) {
            if (this.H.getCurrentPosition() != 0) {
                a = this.H.getCurrentPosition();
            }
            this.H.a();
            this.G = false;
            this.H.setBackgroundColor(-16777216);
            if (this.M) {
                this.K.pause();
            }
        } else {
            a = 0;
        }
        if (this.I != null) {
            this.I.A = true;
            this.I.I = false;
            this.I.H = false;
            this.I.J = false;
            this.I.u = 0;
            this.I.t = 0;
            this.I.invalidate();
        }
        super.onPause();
        AdColony.pause();
    }

    @Override
    public boolean onKeyUp(int keycode, KeyEvent event) {
        if (v.I != null && v.I.onKeyDown(keycode, event)) {
            return true;
        }
        if (keycode == 4) {
            if (d) {
                if (g) {
                    this.P.stopPlayback();
                    g = false;
                    this.S.removeAllViews();
                    setContentView(this.Q);
                } else if (this.I != null && this.I.t == 0) {
                    com.jirbo.adcolony.a.ap = true;
                    this.I.g();
                }
            } else if (this.I != null && v.I != null) {
                Iterator it = v.I.o.iterator();
                while (it.hasNext()) {
                    ((ADCImage) it.next()).a();
                }
                v.I = null;
                v.H = false;
                this.H.start();
                this.G = true;
            } else if (this.I != null && this.I.M && this.I.O) {
                com.jirbo.adcolony.a.ap = true;
                this.I.h();
            }
            return true;
        }
        if (keycode == 82) {
            return true;
        }
        return super.onKeyUp(keycode, event);
    }

    @Override
    public boolean onKeyDown(int keycode, KeyEvent event) {
        if (keycode == 4) {
            return true;
        }
        return super.onKeyDown(keycode, event);
    }

    void a(String str) {
        this.C = str;
        g = true;
        this.P = new VideoView(this);
        this.P.setVideoURI(Uri.parse(str));
        new MediaController(this).setMediaPlayer(this.P);
        this.P.setLayoutParams(new FrameLayout.LayoutParams(this.u, this.v, 17));
        this.S.addView(this.P);
        this.S.addView(this.V);
        setContentView(this.S);
        this.P.setOnCompletionListener(new 3());
        this.P.setOnPreparedListener(new 4());
        this.P.start();
    }

    class 3 implements MediaPlayer.OnCompletionListener {
        3() {
        }

        @Override
        public void onCompletion(MediaPlayer media_player) {
            ADCVideo.this.setContentView(ADCVideo.this.Q);
            ADCVideo.this.S.removeAllViews();
            ADCVideo.g = false;
        }
    }

    class 4 implements MediaPlayer.OnPreparedListener {
        4() {
        }

        @Override
        public void onPrepared(MediaPlayer media_player) {
            ADCVideo.this.S.removeViewAt(1);
        }
    }

    class a extends View {
        Rect a;

        public a(Activity activity) {
            super(activity);
            this.a = new Rect();
        }

        @Override
        public void onDraw(Canvas canvas) {
            canvas.drawARGB(255, 0, 0, 0);
            getDrawingRect(this.a);
            ADCVideo.this.U.a(canvas, (this.a.width() - ADCVideo.this.U.f) / 2, (this.a.height() - ADCVideo.this.U.g) / 2);
            invalidate();
        }
    }
}
