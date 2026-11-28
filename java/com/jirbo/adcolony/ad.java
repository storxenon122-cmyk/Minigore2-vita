package com.jirbo.adcolony;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.immersion.hapticmediasdk.HapticContentSDKFactory;
import com.jirbo.adcolony.aa;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.util.Timer;
import java.util.TimerTask;

class ad extends View implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    static float[] aD = new float[80];
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    boolean K;
    boolean L;
    boolean M;
    boolean N;
    boolean O;
    boolean P;
    boolean Q;
    boolean R;
    boolean S;
    boolean T;
    boolean U;
    boolean V;
    boolean W;
    WebView a;
    ADCImage[] aA;
    m aB;
    String[] aC;
    float aE;
    float aF;
    float aG;
    float aH;
    float aI;
    float aJ;
    float aK;
    Paint aL;
    RectF aM;
    c aN;
    Handler aO;
    boolean aa;
    Canvas ab;
    String ac;
    String ad;
    String ae;
    String af;
    String ag;
    ADCDownload ah;
    aa.b ai;
    Paint aj;
    Paint ak;
    Paint al;
    Paint am;
    Rect an;
    ADCImage ao;
    ADCImage ap;
    ADCImage aq;
    ADCImage ar;
    ADCImage as;
    ADCImage at;
    ADCImage au;
    ADCImage av;
    ADCImage aw;
    ADCImage ax;
    ADCImage ay;
    ADCImage[] az;
    WebView b;
    View c;
    ADCVideo d;
    double e;
    double f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;
    int q;
    int r;
    int s;
    int t;
    int u;
    long v;
    long w;
    float x;
    boolean y;
    boolean z;

    ad(ADCVideo aDCVideo) {
        super(aDCVideo);
        this.e = 1.0d;
        this.f = 1.0d;
        this.g = 99;
        this.h = 0;
        this.y = true;
        this.z = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
        this.ac = com.jirbo.adcolony.a.l.a.b;
        this.aj = new Paint();
        this.ak = new Paint(1);
        this.al = new Paint(1);
        this.am = new Paint(1);
        this.an = new Rect();
        this.az = new ADCImage[4];
        this.aA = new ADCImage[4];
        this.aC = new String[4];
        this.aL = new Paint(1);
        this.aM = new RectF();
        this.aN = new c();
        this.aO = new 3();
        this.d = aDCVideo;
        this.M = com.jirbo.adcolony.a.l.a.u;
        if (com.jirbo.adcolony.a.Y != null) {
            this.M |= com.jirbo.adcolony.a.Y.j.z.l.a;
            com.jirbo.adcolony.a.Y.p = com.jirbo.adcolony.a.Y.q;
        }
        this.x = aDCVideo.getResources().getDisplayMetrics().density;
        this.Q = com.jirbo.adcolony.a.ad;
        if (com.jirbo.adcolony.a.ai != null && com.jirbo.adcolony.a.e != null) {
            int iIndexOf = com.jirbo.adcolony.a.ai.indexOf("#");
            com.jirbo.adcolony.a.ai = com.jirbo.adcolony.a.e + (iIndexOf >= 0 ? com.jirbo.adcolony.a.ai.substring(iIndexOf) : "");
        }
        aDCVideo.J.o = com.jirbo.adcolony.a.ai;
        l.a.a("DEC URL = ").b((Object) aDCVideo.J.o);
        if (com.jirbo.adcolony.a.Y != null && com.jirbo.adcolony.a.Y.j.y.d) {
            this.N = !this.Q;
        }
        if (this.N) {
            this.ao = new ADCImage(com.jirbo.adcolony.a.j("end_card_filepath"));
            this.n = this.ao.f;
            this.o = this.ao.g;
            if (this.n == 0) {
                this.n = 480;
            }
            if (this.o == 0) {
                this.o = 320;
            }
            this.az[0] = new ADCImage(com.jirbo.adcolony.a.j("info_image_normal"));
            this.az[1] = new ADCImage(com.jirbo.adcolony.a.j("download_image_normal"));
            this.az[2] = new ADCImage(com.jirbo.adcolony.a.j("replay_image_normal"));
            this.az[3] = new ADCImage(com.jirbo.adcolony.a.j("continue_image_normal"));
            this.aA[0] = new ADCImage(com.jirbo.adcolony.a.j("info_image_down"), true);
            this.aA[1] = new ADCImage(com.jirbo.adcolony.a.j("download_image_down"), true);
            this.aA[2] = new ADCImage(com.jirbo.adcolony.a.j("replay_image_down"), true);
            this.aA[3] = new ADCImage(com.jirbo.adcolony.a.j("continue_image_down"), true);
            this.aC[0] = "Info";
            this.aC[1] = "Download";
            this.aC[2] = "Replay";
            this.aC[3] = "Continue";
        } else if (this.Q) {
            this.at = new ADCImage(com.jirbo.adcolony.a.j("reload_image_normal"));
            this.ar = new ADCImage(com.jirbo.adcolony.a.j("close_image_normal"));
            this.as = new ADCImage(com.jirbo.adcolony.a.j("close_image_down"));
            this.au = new ADCImage(com.jirbo.adcolony.a.j("reload_image_down"));
            this.ax = new ADCImage(com.jirbo.adcolony.a.j("browser_icon"));
            this.c = new b(aDCVideo);
            b();
        }
        if (this.M) {
            this.ap = new ADCImage(com.jirbo.adcolony.a.j("skip_video_image_normal"));
            this.aq = new ADCImage(com.jirbo.adcolony.a.j("skip_video_image_down"));
            this.p = com.jirbo.adcolony.a.h("skip_delay") * 1000;
        }
        this.aL.setStyle(Paint.Style.STROKE);
        float f = 2.0f * aDCVideo.getResources().getDisplayMetrics().density;
        if ((f > 6.0f ? 6.0f : f) < 4.0f) {
        }
        this.aL.setStrokeWidth(2.0f * aDCVideo.getResources().getDisplayMetrics().density);
        this.aL.setColor(-3355444);
        this.S = false;
        this.L = false;
        this.T = false;
        if (com.jirbo.adcolony.a.Y != null) {
            this.L = com.jirbo.adcolony.a.Y.j.z.m.a;
            this.T = com.jirbo.adcolony.a.i("image_overlay_enabled");
        }
        if (this.L) {
            this.av = new ADCImage(com.jirbo.adcolony.a.j("engagement_image_normal"));
            this.aw = new ADCImage(com.jirbo.adcolony.a.j("engagement_image_down"));
            this.af = com.jirbo.adcolony.a.Y.j.z.m.j;
            this.ad = com.jirbo.adcolony.a.Y.j.z.m.l;
            this.ae = com.jirbo.adcolony.a.Y.j.z.m.o;
            this.r = com.jirbo.adcolony.a.Y.j.z.m.c;
            this.q = com.jirbo.adcolony.a.h("engagement_delay") * 1000;
            if (this.ad.equals("")) {
                this.ad = "Learn More";
            }
            if (!this.ae.equals("")) {
                this.G = true;
            }
            if (this.G) {
                this.b = new WebView(aDCVideo);
                this.b.setBackgroundColor(0);
            }
            if (this.av == null || this.aw == null) {
                this.L = false;
            }
        }
        if (this.T) {
            this.ay = new ADCImage(com.jirbo.adcolony.a.j("image_overlay_filepath"));
            this.ay.a(AdColony.isTablet() ? (((double) this.r) * (((double) this.x) / 1.0d)) / ((double) this.ay.g) : (((double) this.r) * (((double) this.x) / 0.75d)) / ((double) this.ay.g));
        }
        if (ADCVideo.d) {
            f();
        }
        this.aj.setColor(-1);
        this.al.setTextSize(24.0f);
        this.al.setColor(-16777216);
        this.ak.setColor(-3355444);
        this.ak.setTextSize(20.0f);
        this.ak.setTextAlign(Paint.Align.CENTER);
        this.am.setTextSize(20.0f);
        this.am.setColor(-1);
        try {
            getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
        } catch (Exception e) {
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (!this.F) {
            a();
            this.ab = canvas;
            switch (this.d.getResources().getConfiguration().orientation) {
                case 0:
                case 6:
                    if (this.d.u < this.d.v) {
                        int i = this.d.u;
                        int i2 = this.d.v;
                        this.d.v = i;
                        this.d.u = i2;
                    }
                    break;
                case 1:
                case 7:
                    if (this.d.u > this.d.v) {
                        int i3 = this.d.u;
                        int i4 = this.d.v;
                        this.d.v = i3;
                        this.d.u = i4;
                    }
                    break;
            }
            if (!this.O && this.M) {
                this.O = this.d.H.getCurrentPosition() > this.p;
            }
            if (!this.P && this.L) {
                this.P = this.d.H.getCurrentPosition() > this.q;
            }
            ADCVideo aDCVideo = this.d;
            if (ADCVideo.d && this.N) {
                canvas.drawARGB((this.d.A >> 24) & 255, 0, 0, 0);
                this.ao.a(canvas, (this.d.u - this.ao.f) / 2, (this.d.v - this.ao.g) / 2);
                int iC = this.ao.c() + ((int) (186.0d * this.e));
                int iD = this.ao.d() + ((int) (470.0d * this.e));
                for (int i5 = 0; i5 < this.az.length; i5++) {
                    if (this.t == i5 + 1 || (this.u == i5 + 1 && !this.A && this.u != 0)) {
                        this.aA[i5].a(this.e);
                        this.aA[i5].a(canvas, iC, iD);
                        iC = (int) (((double) iC) + (((double) 157.0f) * this.e));
                    } else if (this.A || i5 + 1 != this.u) {
                        this.az[i5].a(this.e);
                        this.az[i5].a(canvas, iC, iD);
                        iC = (int) (((double) iC) + (((double) 157.0f) * this.e));
                    }
                    this.ak.setColor(-1);
                    this.ak.clearShadowLayer();
                    canvas.drawText(this.aC[i5], this.az[i5].c() + (this.az[i5].f / 2), this.az[i5].d() + this.az[i5].g, this.ak);
                }
                return;
            }
            ADCVideo aDCVideo2 = this.d;
            if (ADCVideo.d && this.Q) {
                this.ar.a(this.f);
                this.as.a(this.f);
                this.at.a(this.f);
                this.au.a(this.f);
                this.i = this.d.u - this.ar.f;
                this.j = 0;
                this.k = 0;
                this.l = 0;
                if (this.H) {
                    this.as.a(canvas, this.i, this.j);
                } else {
                    this.ar.a(canvas, this.i, this.j);
                }
                if (this.I) {
                    this.au.a(canvas, this.k, this.l);
                } else {
                    this.at.a(canvas, this.k, this.l);
                }
                j();
                return;
            }
            if (this.d.H != null) {
                com.jirbo.adcolony.a.l.a(((double) this.d.H.getCurrentPosition()) / ((double) this.d.H.getDuration()), this.d.J);
                if (this.d.M) {
                    this.d.K.update(this.d.H.getCurrentPosition());
                }
                int currentPosition = this.d.H.getCurrentPosition();
                int i6 = ((this.s - currentPosition) + 999) / 1000;
                int i7 = (this.S && i6 == 1) ? 0 : i6;
                if (i7 == 0) {
                    this.S = true;
                }
                if (currentPosition >= 500) {
                    if (this.B) {
                        this.aF = (float) (360.0d / (((double) this.s) / 1000.0d));
                        this.B = false;
                        this.ak.getTextBounds("0123456789", 0, 9, new Rect());
                        this.aI = r0.height();
                    }
                    this.aG = getWidth();
                    this.aH = getHeight();
                    this.aJ = this.aI;
                    this.aK = (this.d.v - this.aI) - this.m;
                    this.aM.set(this.aJ - (this.aI / 2.0f), this.aK - (2.0f * this.aI), this.aJ + (2.0f * this.aI), this.aK + (this.aI / 2.0f));
                    this.aL.setShadowLayer((int) (4.0d * this.e), 0.0f, 0.0f, -16777216);
                    this.aE = (float) (((((double) this.s) / 1000.0d) - (((double) currentPosition) / 1000.0d)) * ((double) this.aF));
                    canvas.drawArc(this.aM, 270.0f, this.aE, false, this.aL);
                    ADCVideo aDCVideo3 = this.d;
                    if (!ADCVideo.d) {
                        this.ak.setColor(-3355444);
                        this.ak.setShadowLayer((int) (2.0d * this.e), 0.0f, 0.0f, -16777216);
                        this.ak.setTextAlign(Paint.Align.CENTER);
                        this.ak.setLinearText(true);
                        canvas.drawText("" + i7, this.aM.centerX(), (float) (((double) this.aM.centerY()) + (((double) this.ak.getFontMetrics().bottom) * 1.35d)), this.ak);
                    }
                    if (this.M) {
                        ADCVideo aDCVideo4 = this.d;
                        if (!ADCVideo.d && this.O) {
                            if (this.t == 10) {
                                this.aq.a(canvas, this.d.u - this.aq.f, (int) (this.e * 4.0d));
                            } else {
                                this.ap.a(canvas, this.d.u - this.ap.f, (int) (this.e * 4.0d));
                            }
                        }
                    }
                    if (this.L && this.P) {
                        if (!this.G && !this.T) {
                            if (this.J) {
                                this.aw.c((int) ((this.d.u - this.aw.f) - (this.aI / 2.0f)), ((this.d.v - this.aw.g) - this.m) - ((int) (this.aI / 2.0f)));
                                this.aw.a(canvas);
                            } else {
                                this.av.c((int) ((this.d.u - this.av.f) - (this.aI / 2.0f)), ((this.d.v - this.av.g) - this.m) - ((int) (this.aI / 2.0f)));
                                this.av.a(canvas);
                            }
                            this.al.setTextAlign(Paint.Align.CENTER);
                            canvas.drawText(this.ad, this.av.e.centerX(), (float) (((double) this.av.e.centerY()) + (((double) this.al.getFontMetrics().bottom) * 1.35d)), this.al);
                        } else if (!this.G && this.T) {
                            this.ay.c((int) ((this.d.u - this.ay.f) - (this.aI / 2.0f)), ((this.d.v - this.ay.g) - this.m) - ((int) (this.aI / 2.0f)));
                            this.ay.a(canvas);
                        }
                    }
                }
                if (v.I != null) {
                    v.I.onDraw(canvas);
                }
            }
            ADCVideo aDCVideo5 = this.d;
            if (ADCVideo.h) {
                invalidate();
            }
        }
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        this.m = this.d.v - h;
        if (Build.MODEL.equals("Kindle Fire")) {
            this.m = 20;
        }
        if (Build.MODEL.equals("SCH-I800")) {
            this.m = 25;
        }
        if (Build.MODEL.equals("SHW-M380K") || Build.MODEL.equals("SHW-M380S") || Build.MODEL.equals("SHW-M380W")) {
            this.m = 40;
        }
    }

    void a(int i) {
        try {
            if (this.C || i == 10) {
                this.C = false;
                switch (i) {
                    case 1:
                        this.t = 0;
                        com.jirbo.adcolony.a.a("info", "{\"ad_slot\":" + com.jirbo.adcolony.a.Y.i.r.c + "}", this.d.J);
                        String strJ = com.jirbo.adcolony.a.j("info_url");
                        l.b.a("INFO ").b((Object) strJ);
                        if (strJ.startsWith("market:") || strJ.startsWith("amzn:")) {
                            this.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                        } else {
                            AdColonyBrowser.url = strJ;
                            this.d.startActivity(new Intent(this.d, (Class<?>) AdColonyBrowser.class));
                        }
                        break;
                    case 2:
                        this.t = 0;
                        com.jirbo.adcolony.a.a("download", "{\"ad_slot\":" + com.jirbo.adcolony.a.Y.i.r.c + "}", this.d.J);
                        String strJ2 = com.jirbo.adcolony.a.j("download_url");
                        l.b.a("DOWNLOAD ").b((Object) strJ2);
                        if (strJ2.startsWith("market:") || strJ2.startsWith("amzn:")) {
                            this.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ2)));
                        } else {
                            AdColonyBrowser.url = strJ2;
                            this.d.startActivity(new Intent(this.d, (Class<?>) AdColonyBrowser.class));
                        }
                        break;
                    case 3:
                        this.t = 0;
                        i();
                        invalidate();
                        break;
                    case 4:
                        this.t = 0;
                        this.d.H.a();
                        g();
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    default:
                        this.t = 0;
                        break;
                    case 10:
                        this.t = 0;
                        h();
                        break;
                }
                new Handler().postDelayed(new 1(), 1500L);
            }
        } catch (RuntimeException e) {
            this.C = true;
        }
    }

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            ad.this.C = true;
        }
    }

    class 3 extends Handler {
        3() {
        }

        @Override
        public void handleMessage(Message m) {
            if (ad.this.d != null && ad.this.d.H != null) {
                ad.this.a(m.what);
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int iA;
        int action = event.getAction();
        if (v.I != null) {
            v.I.onTouchEvent(event);
            return true;
        }
        int x = (int) event.getX();
        int y = (int) event.getY();
        if (action == 0) {
            ADCVideo aDCVideo = this.d;
            if (ADCVideo.d && this.Q) {
                if (a(this.ar, x, y)) {
                    this.H = true;
                    invalidate();
                    return true;
                }
                if (!a(this.at, x, y)) {
                    return false;
                }
                this.I = true;
                invalidate();
                return true;
            }
            ADCVideo aDCVideo2 = this.d;
            if (ADCVideo.d && this.N) {
                x = (int) (((double) (event.getX() - this.ao.c())) / (this.e * 2.0d));
                y = (int) (((double) (event.getY() - this.ao.d())) / (this.e * 2.0d));
                if (this.t == 0 && y >= 235 && y < 305) {
                    int iA2 = a(x, y);
                    this.t = iA2;
                    this.u = iA2;
                    this.A = false;
                    invalidate();
                }
            }
            if (this.M && this.O && this.d.H != null && a(this.ap, x, y)) {
                this.t = 10;
                this.u = this.t;
                this.A = false;
                invalidate();
                return true;
            }
            if (this.L && this.P && (a(this.av, x, y) || a(this.ay, x, y))) {
                this.J = true;
                invalidate();
                return true;
            }
        } else {
            if (action == 1) {
                ADCVideo aDCVideo3 = this.d;
                if (ADCVideo.d && this.Q) {
                    if (a(this.ar, x, y) && this.H) {
                        this.t = 4;
                        if (this.a != null) {
                            this.a.clearCache(true);
                        }
                        this.aO.sendMessageDelayed(this.aO.obtainMessage(this.t), 250L);
                        return true;
                    }
                    if (a(this.at, x, y) && this.I) {
                        this.t = 3;
                        if (this.a != null) {
                            this.a.clearCache(true);
                        }
                        this.aO.sendMessageDelayed(this.aO.obtainMessage(this.t), 250L);
                        return true;
                    }
                }
                ADCVideo aDCVideo4 = this.d;
                if (ADCVideo.d && this.N) {
                    x = (int) (((double) (event.getX() - this.ao.c())) / (this.e * 2.0d));
                    y = (int) (((double) (event.getY() - this.ao.d())) / (this.e * 2.0d));
                    if (!this.A && y >= 235 && y < 305 && (iA = a(x, y)) > 0 && iA == this.u) {
                        this.aO.sendMessageDelayed(this.aO.obtainMessage(iA), 250L);
                    }
                }
                if (this.M && this.O && this.d.H != null && a(this.ap, x, y)) {
                    this.t = 10;
                    this.A = true;
                    this.u = this.t;
                    this.aO.sendMessageDelayed(this.aO.obtainMessage(this.t), 250L);
                    return true;
                }
                if (this.L && this.P && (a(this.av, x, y) || a(this.ay, x, y))) {
                    this.J = false;
                    if (this.af.startsWith("market:") || this.af.startsWith("amzn:")) {
                        this.d.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.af)));
                    } else if (this.d.J.j.B != null && this.d.J.j.B.c) {
                        this.ag = this.d.J.n;
                        this.d.J.A = AdColonyIAPEngagement.OVERLAY;
                        this.L = false;
                        this.U = true;
                        this.T = false;
                        h();
                    } else {
                        AdColonyBrowser.url = this.af;
                        this.d.startActivity(new Intent(this.d, (Class<?>) AdColonyBrowser.class));
                    }
                    com.jirbo.adcolony.a.a("in_video_engagement", "{\"ad_slot\":" + com.jirbo.adcolony.a.Y.i.r.c + "}", this.d.J);
                    if (com.jirbo.adcolony.a.Y.t && com.jirbo.adcolony.a.Q != null) {
                        if (com.jirbo.adcolony.a.Q.d != null) {
                            com.jirbo.adcolony.a.Q.d.onAdClicked(com.jirbo.adcolony.a.Q);
                        }
                        if (com.jirbo.adcolony.a.Q.e != null) {
                            com.jirbo.adcolony.a.Q.e.onAdClicked(com.jirbo.adcolony.a.Q);
                        }
                    }
                    return true;
                }
                this.H = false;
                this.I = false;
                this.J = false;
                this.A = true;
                this.t = 0;
                invalidate();
                return true;
            }
            if (action == 3) {
                this.H = false;
                this.I = false;
                this.J = false;
                this.A = true;
                this.t = 0;
                invalidate();
                return true;
            }
        }
        return true;
    }

    int a(int i, int i2) {
        if (i >= this.g && i < this.g + 62) {
            return 1;
        }
        if (i >= this.g + 78 && i < this.g + 78 + 62) {
            return 2;
        }
        if (i >= this.g + 78 + 78 && i < this.g + 78 + 78 + 62) {
            return 3;
        }
        if (i < this.g + 78 + 78 + 78 || i >= this.g + 78 + 78 + 78 + 62) {
            return (this.d.H == null || !this.M || i < this.d.H.getWidth() - this.ap.f || i2 > this.ap.g) ? 0 : 10;
        }
        return 4;
    }

    public boolean a(ADCImage aDCImage, int i, int i2) {
        return aDCImage != null && i < (aDCImage.c() + aDCImage.f) + 8 && i > aDCImage.c() + (-8) && i2 < (aDCImage.d() + aDCImage.g) + 8 && i2 > aDCImage.d() + (-8);
    }

    public void a() {
        double d;
        boolean zB = this.d.b();
        this.y |= zB;
        if (this.d.H != null) {
            if (this.s <= 0) {
                this.s = this.d.H.getDuration();
            }
            if (zB) {
                setLayoutParams(new FrameLayout.LayoutParams(this.d.u, this.d.v, 17));
                this.d.H.setLayoutParams(new FrameLayout.LayoutParams(this.d.y, this.d.z, 17));
                this.y = true;
            }
        }
        if (this.y) {
            this.y = false;
            DisplayMetrics displayMetrics = AdColony.activity().getResources().getDisplayMetrics();
            float f = displayMetrics.widthPixels / displayMetrics.xdpi;
            float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
            double dSqrt = Math.sqrt((displayMetrics.heightPixels * displayMetrics.heightPixels) + (displayMetrics.widthPixels * displayMetrics.widthPixels)) / Math.sqrt((f * f) + (f2 * f2));
            this.f = dSqrt / 280.0d < 0.7d ? 0.7d : dSqrt / 280.0d;
            if (!AdColony.isTablet() && this.f == 0.7d) {
                this.f = 1.0d;
            }
            float f3 = this.f * 20.0d < 18.0d ? 18.0f : (float) (this.f * 20.0d);
            float f4 = this.f * 20.0d < 18.0d ? 18.0f : (float) (this.f * 20.0d);
            this.ak.setTextSize(f3);
            this.am.setTextSize(f3);
            this.al.setTextSize(f4);
            if (this.L && this.av != null && this.aw != null) {
                this.av.a(b(this.ad + (this.av.f * 2)), this.av.g);
                this.aw.a(b(this.ad + (this.aw.f * 2)), this.aw.g);
            }
            if (this.d.u > this.d.v) {
                int i = this.d.v;
            } else {
                int i2 = this.d.u;
            }
            this.z = false;
            if (this.Q) {
                if (zB && this.a != null) {
                    this.a.setLayoutParams(new FrameLayout.LayoutParams(this.d.u, this.d.v - this.m, 17));
                }
                this.e = ((double) this.d.z) / 640.0d < 0.9d ? 0.9d : ((double) this.d.z) / 640.0d;
                if (!AdColony.isTablet() && this.e == 0.9d) {
                    this.e = 1.2d;
                }
            }
            if (this.N) {
                double d2 = this.n / this.o;
                if (((double) this.d.u) / d2 > ((double) this.d.v) / 1.0d) {
                    d = ((double) this.d.v) / 1.0d;
                } else {
                    d = ((double) this.d.u) / d2;
                }
                this.d.y = (int) (d2 * d);
                this.d.z = (int) (d * 1.0d);
                this.e = this.d.u > this.d.v ? ((double) this.d.z) / 640.0d : ((double) this.d.z) / 960.0d;
                this.ao.a(((double) this.d.u) / ((double) this.n) > ((double) this.d.v) / ((double) this.o) ? ((double) this.d.v) / ((double) this.o) : ((double) this.d.u) / ((double) this.n));
                this.ao.d(this.d.u, this.d.v);
            }
            if (this.L && this.av != null && this.aw != null) {
                if (this.av != null && this.aw != null && this.av.b != null && this.aw.b != null) {
                    int height = (int) (((double) this.av.b.getHeight()) * this.f);
                    int height2 = (int) (((double) this.aw.b.getHeight()) * this.f);
                    this.av.b(this.av.f, height);
                    this.aw.b(this.aw.f, height2);
                } else {
                    this.L = false;
                }
            }
            if (this.M) {
                this.ap.a(this.f);
                this.aq.a(this.f);
            }
        }
    }

    void b() {
        this.a = new WebView(this.d);
        this.a.setFocusable(true);
        this.a.setHorizontalScrollBarEnabled(false);
        this.a.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
        settings.setBuiltInZoomControls(true);
        settings.setGeolocationEnabled(true);
        this.a.setWebChromeClient(new 4());
        this.d.R = new FrameLayout(this.d);
        if (com.jirbo.adcolony.a.i("hardware_acceleration_disabled")) {
            try {
                this.d.R.getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this.a, 1, null);
            } catch (Exception e) {
            }
        }
        this.aB = new m(this.d, this.a, this.d);
        a aVar = new a(this, null);
        5 r1 = new 5();
        a aVar2 = new 6();
        WebView webView = this.a;
        if (Build.VERSION.SDK_INT < 23) {
            aVar2 = Build.VERSION.SDK_INT >= 21 ? r1 : aVar;
        }
        webView.setWebViewClient(aVar2);
    }

    class 4 extends WebChromeClient {
        4() {
        }

        @Override
        public boolean onConsoleMessage(ConsoleMessage cm) {
            String strSourceId = cm.sourceId();
            if (strSourceId == null) {
                strSourceId = "Internal";
            } else {
                int iLastIndexOf = strSourceId.lastIndexOf(47);
                if (iLastIndexOf != -1) {
                    strSourceId = strSourceId.substring(iLastIndexOf + 1);
                }
            }
            l.b.a(cm.message()).a(" [").a(strSourceId).a(" line ").a(cm.lineNumber()).b((Object) "]");
            return true;
        }

        @Override
        public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
            callback.invoke(origin, true, false);
        }
    }

    class 5 extends a {
        5() {
            super(ad.this, null);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            if (!request.getUrl().toString().endsWith("mraid.js")) {
                return null;
            }
            try {
                return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream(aa.a(com.jirbo.adcolony.a.aj, "").getBytes("UTF-8")));
            } catch (UnsupportedEncodingException e) {
                l.d.b((Object) "UTF-8 not supported.");
                return null;
            }
        }
    }

    class 6 extends a {
        6() {
            super(ad.this, null);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            if (!request.getUrl().toString().endsWith("mraid.js")) {
                return null;
            }
            try {
                return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream(aa.a(com.jirbo.adcolony.a.aj, "").getBytes("UTF-8")));
            } catch (UnsupportedEncodingException e) {
                l.d.b((Object) "UTF-8 not supported.");
                return null;
            }
        }

        @Override
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            if (ad.this.d != null && ad.this.d.J != null && ad.this.a != null) {
                if (ad.this.d.J.y == null) {
                    if (!request.getUrl().equals(ad.this.d.J.o)) {
                        return;
                    }
                } else if (!request.getUrl().equals(ad.this.d.J.y.aq)) {
                    return;
                }
                ad.this.a.loadUrl(ad.this.d.J.y == null ? ad.this.d.J.o : ad.this.d.J.y.aq);
            }
        }
    }

    private class a extends WebViewClient {
        String b;

        private a() {
            this.b = com.jirbo.adcolony.a.ai;
        }

        a(ad adVar, 1 r2) {
            this();
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            l.a.a("DEC request: ").b((Object) url);
            if (url.contains("mraid:")) {
                ad.this.aB.a(url);
                return true;
            }
            if (!url.contains("youtube")) {
                return url.contains("mraid.js");
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:" + url));
            intent.putExtra("VIDEO_ID", url);
            ad.this.d.startActivity(intent);
            return true;
        }

        @Override
        public void onReceivedError(WebView view, int errorCode, String description, String url) {
            if (ad.this.d != null && ad.this.d.J != null && ad.this.a != null) {
                ad.this.a.loadUrl(ad.this.d.J.y == null ? ad.this.d.J.o : ad.this.d.J.y.aq);
            }
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            if (!url.endsWith("mraid.js")) {
                return null;
            }
            try {
                return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream(aa.a(com.jirbo.adcolony.a.aj, "").getBytes("UTF-8")));
            } catch (UnsupportedEncodingException e) {
                l.d.b((Object) "UTF-8 not supported.");
                return null;
            }
        }

        @Override
        public void onLoadResource(WebView view, String url) {
            l.a.a("DEC onLoad: ").b((Object) url);
            if (url.equals(this.b)) {
                l.a.b((Object) "DEC disabling mouse events");
                ad.this.a("if (typeof(CN) != 'undefined' && CN.div) {\n  if (typeof(cn_dispatch_on_touch_begin) != 'undefined') CN.div.removeEventListener('mousedown',  cn_dispatch_on_touch_begin, true);\n  if (typeof(cn_dispatch_on_touch_end) != 'undefined')   CN.div.removeEventListener('mouseup',  cn_dispatch_on_touch_end, true);\n  if (typeof(cn_dispatch_on_touch_move) != 'undefined')  CN.div.removeEventListener('mousemove',  cn_dispatch_on_touch_move, true);\n}\n");
            }
        }

        @Override
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            if (ad.this.d != null && url.equals(this.b)) {
                ad.this.d.k = true;
                ad.this.v = System.currentTimeMillis();
                new Timer().schedule(new 1(), 15000L);
            }
        }

        class 1 extends TimerTask {
            1() {
            }

            @Override
            public void run() {
                if (ad.this.d != null && ad.this.d.J != null && ad.this.a != null && ad.this.D) {
                    ad.this.d.runOnUiThread(new 1());
                }
            }

            class 1 implements Runnable {
                1() {
                }

                @Override
                public void run() {
                    ad.this.a.loadUrl(ad.this.d.J.y == null ? ad.this.d.J.o : ad.this.d.J.y.aq);
                }
            }
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            if (ad.this.d != null) {
                l.a.a("onPageFinished - ").b((Object) url);
                l.a.a("END CARD URL = ").b((Object) this.b);
                l.a.a("equals? ").b(url.equals(this.b));
                if (url.equals(this.b) || com.jirbo.adcolony.a.ai.startsWith("<")) {
                    l.a.b((Object) "DEC FINISHED LOADING");
                    ad.this.D = false;
                    if (ad.this.d != null) {
                        ad.this.d.l = true;
                        ad.this.w = System.currentTimeMillis();
                        if (ad.this.d != null) {
                            ad.this.d.q = (ad.this.w - ad.this.v) / 1000.0d;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ad.this.d.Q.removeView(ad.this.c);
            }
        }
    }

    public void c() {
        if (this.a != null && this.d != null && this.d.J != null) {
            if (this.d.J.o.startsWith("<")) {
                this.a.loadData(this.d.J.o, "text/html", null);
            } else if (this.ah != null) {
                this.a.loadDataWithBaseURL(this.d.J.o, this.ah.p, "text/html", null, null);
            } else {
                return;
            }
            a("var is_tablet=" + (com.jirbo.adcolony.a.m ? "true" : "false") + ";");
            String str = com.jirbo.adcolony.a.m ? "tablet" : "phone";
            a("adc_bridge.adc_version='" + com.jirbo.adcolony.a.al + "'");
            a("adc_bridge.os_version='" + com.jirbo.adcolony.a.ak + "'");
            a("adc_bridge.os_name='android'");
            a("adc_bridge.device_type='" + str + "'");
            a("adc_bridge.fireChangeEvent({state:'default'});");
            a("adc_bridge.fireReadyEvent()");
        }
    }

    @Override
    public void onCompletion(MediaPlayer player) {
        this.W = true;
        d();
    }

    public void d() {
        d dVar = com.jirbo.adcolony.a.l;
        ADCVideo aDCVideo = this.d;
        dVar.a(ADCVideo.e, this.d.J);
        if (this.d != null && this.Q && this.D && com.jirbo.adcolony.a.ag) {
            this.d.Q.addView(this.c);
            new Handler().postDelayed(new 7(), com.jirbo.adcolony.a.ah * 1000);
        }
        if (this.d != null && com.jirbo.adcolony.a.ae) {
            g();
        }
        if (this.d != null && this.d.J != null) {
            com.jirbo.adcolony.a.a("card_shown", this.d.J);
        }
        if (this.aN != null) {
            synchronized (this.aN) {
                this.ai = null;
                if (com.jirbo.adcolony.a.Y.j.y.e) {
                    this.ai = new aa.b(com.jirbo.adcolony.a.Y.j.y.g);
                }
            }
        }
        if (this.Q) {
            Handler handler = new Handler();
            View view = new View(this.d);
            8 r2 = new 8(view);
            view.setBackgroundColor(-16777216);
            if (this.d != null) {
                this.d.Q.addView(view);
            }
            handler.postDelayed(r2, 500L);
            if (this.d != null) {
                this.d.R.setVisibility(0);
            }
        }
        if (this.d != null) {
            this.d.s = System.currentTimeMillis();
        }
        f();
    }

    class 7 implements Runnable {
        7() {
        }

        @Override
        public void run() {
            if (ad.this.D && ad.this.d != null && ad.this.Q && ad.this.a != null) {
                ad.this.d.m = true;
                ad.this.g();
            }
        }
    }

    class 8 implements Runnable {
        final View a;

        8(View view) {
            this.a = view;
        }

        @Override
        public void run() {
            if (ad.this.d != null) {
                ad.this.d.Q.removeView(this.a);
                ad.this.a(true);
                ad.this.d.s = System.currentTimeMillis();
            }
        }
    }

    void e() {
        this.a.loadUrl(com.jirbo.adcolony.a.ai);
        l.a.a("Loading - end card url = ").b((Object) com.jirbo.adcolony.a.ai);
    }

    void a(String str) {
        if (!this.N && this.a != null) {
            if (Build.VERSION.SDK_INT < 19) {
                this.a.loadUrl("javascript:" + str);
            } else {
                this.a.evaluateJavascript(str, null);
            }
        }
    }

    void a(boolean z) {
        if (!this.N) {
            if (z) {
                a("adc_bridge.fireChangeEvent({viewable:true});");
            } else {
                a("adc_bridge.fireChangeEvent({viewable:false});");
            }
        }
    }

    void b(boolean z) {
        if (this.N) {
        }
    }

    @Override
    public boolean onError(MediaPlayer mp, int what, int extra) {
        c(true);
        return true;
    }

    void f() {
        new Handler().postDelayed(new 9(), 300L);
        if (this.d != null && this.d.M) {
            this.d.K.stop();
        }
        if (this.d != null) {
            ADCVideo aDCVideo = this.d;
            ADCVideo.d = true;
        }
        if (this.d != null && this.d.H != null) {
            this.d.H.a();
        }
        v.I = null;
        invalidate();
        this.I = false;
        invalidate();
    }

    class 9 implements Runnable {
        9() {
        }

        @Override
        public void run() {
            if (ad.this == null || ad.this.d == null || ad.this.d.H == null) {
                return;
            }
            ad.this.d.H.setVisibility(8);
        }
    }

    void g() {
        if (this.d != null) {
            if (!this.Q || (this.a != null && this.d.R != null && this.d.Q != null)) {
                this.d.p = true;
                com.jirbo.adcolony.a.N = true;
                this.aa = true;
                this.d.t = System.currentTimeMillis();
                this.d.r += (this.d.t - this.d.s) / 1000.0d;
                com.jirbo.adcolony.a.ap = true;
                for (int i = 0; i < com.jirbo.adcolony.a.aw.size(); i++) {
                    if (com.jirbo.adcolony.a.aw.get(i) != null) {
                        ((AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i)).a(!((AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i)).o);
                    }
                }
                try {
                    this.d.W.close();
                } catch (Exception e) {
                }
                if (com.jirbo.adcolony.a.R != null && com.jirbo.adcolony.a.Q != null) {
                    com.jirbo.adcolony.a.R.onAdClosed(com.jirbo.adcolony.a.Q);
                }
                this.d.Q.removeAllViews();
                this.d.finish();
                this.ai = null;
                if (this.Q) {
                    this.a.destroy();
                    this.a = null;
                    this.aB.b = null;
                    this.aB.c = null;
                    this.c = null;
                }
                com.jirbo.adcolony.a.a(this.d.J);
                AdColonyBrowser.A = true;
                this.d.J = null;
                this.d.V = null;
                this.d.H = null;
                this.aN = null;
                this.d = null;
                com.jirbo.adcolony.a.F = true;
            }
        }
    }

    void h() {
        c(false);
    }

    void c(boolean z) {
        com.jirbo.adcolony.a.N = true;
        if (com.jirbo.adcolony.a.Y.b() && !z) {
            ADCVideo aDCVideo = this.d;
            ADCVideo.a = this.d.H.getCurrentPosition();
            v.I = new v(this.d, (AdColonyV4VCAd) com.jirbo.adcolony.a.Y);
        } else {
            if (com.jirbo.adcolony.a.R != null && com.jirbo.adcolony.a.Q != null) {
                com.jirbo.adcolony.a.R.onAdClosed(com.jirbo.adcolony.a.Q);
            }
            for (int i = 0; i < com.jirbo.adcolony.a.aw.size(); i++) {
                if (com.jirbo.adcolony.a.aw.get(i) != null) {
                    ((AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i)).a(!((AdColonyNativeAdView) com.jirbo.adcolony.a.aw.get(i)).o);
                }
            }
            this.d.p = true;
            this.d.finish();
            com.jirbo.adcolony.a.ab.b(this.d.J);
            com.jirbo.adcolony.a.ap = true;
            com.jirbo.adcolony.a.F = true;
            AdColonyBrowser.A = true;
            this.d.J = null;
        }
        this.aN = null;
    }

    void i() {
        com.jirbo.adcolony.a.a("replay", this.d.J);
        ADCVideo aDCVideo = this.d;
        ADCVideo.e = true;
        ADCVideo aDCVideo2 = this.d;
        ADCVideo.d = false;
        ADCVideo aDCVideo3 = this.d;
        ADCVideo.a = 0;
        this.d.J.u = true;
        this.d.J.p = 0.0d;
        this.S = false;
        View view = new View(this.d);
        view.setBackgroundColor(-16777216);
        this.d.Q.addView(view, new FrameLayout.LayoutParams(this.d.u, this.d.v, 17));
        new Handler().postDelayed(new 10(view), 900L);
        this.d.H.start();
        if (this.d.M) {
            try {
                this.d.K = HapticContentSDKFactory.GetNewSDKInstance(0, this.d);
                this.d.K.openHaptics(this.d.L);
            } catch (Exception e) {
                this.d.M = false;
            }
            if (this.d.K == null) {
                this.d.M = false;
            }
            if (this.d.M) {
                this.d.K.play();
            }
        }
        com.jirbo.adcolony.a.l.a(this.d.J);
        this.d.H.requestFocus();
        this.d.H.setBackgroundColor(0);
        this.d.H.setVisibility(0);
        a(false);
    }

    class 10 implements Runnable {
        final View a;

        10(View view) {
            this.a = view;
        }

        @Override
        public void run() {
            if (ad.this.Q && ad.this.d != null && ad.this.d.R != null && ad.this.d.Q != null) {
                ad.this.d.R.setVisibility(4);
                ad.this.d.Q.removeView(this.a);
            }
        }
    }

    int b(String str) {
        this.al.getTextWidths(str, aD);
        float f = 0.0f;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            f += aD[i];
        }
        return (int) f;
    }

    class 2 implements ViewTreeObserver.OnGlobalLayoutListener {
        final View a;

        2(View view) {
            this.a = view;
        }

        @Override
        public void onGlobalLayout() {
            Rect rect = new Rect();
            this.a.getWindowVisibleDisplayFrame(rect);
            if (ad.this.a != null) {
                ad.this.b((this.a.getRootView().getHeight() - (rect.bottom - rect.top)) - ((ad.this.d.v - ad.this.a.getHeight()) / 2));
            }
            ad.this.k();
        }
    }

    void j() {
        getViewTreeObserver().addOnGlobalLayoutListener(new 2(this));
    }

    void k() {
        if (this.h >= 70 && !this.E) {
            this.E = true;
            b(true);
        } else if (this.E && this.h == 0) {
            this.E = false;
            b(false);
        }
    }

    void b(int i) {
        this.h = i;
        if (i < 0) {
            this.h = 0;
        }
    }

    class b extends View {
        Rect a;

        public b(Activity activity) {
            super(activity);
            this.a = new Rect();
        }

        @Override
        public void onDraw(Canvas canvas) {
            canvas.drawARGB(255, 0, 0, 0);
            getDrawingRect(this.a);
            ad.this.ax.a(canvas, (this.a.width() - ad.this.ax.f) / 2, (this.a.height() - ad.this.ax.g) / 2);
            invalidate();
        }
    }

    class c extends Handler {
        c() {
            a();
        }

        void a() {
            if (this != null) {
                sendMessageDelayed(obtainMessage(), 500L);
            }
        }

        @Override
        public void handleMessage(Message m) {
            if (this != null && ad.this != null && ad.this.d != null && !ad.this.d.isFinishing() && ad.this.d.H != null) {
                a();
                synchronized (this) {
                    if (ad.this.ai != null && ad.this.ai.a() && !ad.this.d.H.isPlaying()) {
                        ad.this.ai = null;
                        ad.this.t = 0;
                        if (ad.this.d.H != null) {
                            ad.this.d.H.a();
                        }
                        ad.this.d.n = true;
                        ad.this.g();
                    }
                }
            }
        }
    }
}
