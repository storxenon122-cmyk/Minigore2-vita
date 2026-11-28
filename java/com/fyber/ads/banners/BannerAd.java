package com.fyber.ads.banners;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.Fyber;
import com.fyber.ads.Ad;
import com.fyber.ads.AdFormat;
import com.fyber.ads.banners.mediation.BannerEventListener;
import com.fyber.ads.banners.mediation.BannerWrapper;
import com.fyber.b.f;
import com.fyber.utils.FyberLogger;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;

public class BannerAd extends Ad implements BannerEventListener {
    public static final int POSITION_BOTTOM = 80;
    public static final int POSITION_TOP = 48;
    protected ViewGroup a;
    protected BannerAdListener b;
    private final com.fyber.ads.banners.a.b c;
    private BannerWrapper d;
    private AtomicInteger e;
    private FrameLayout f;
    private int g;

    BannerAd(a aVar, byte b) {
        this(aVar);
    }

    static FrameLayout a(BannerAd bannerAd) {
        return bannerAd.f;
    }

    static FrameLayout a(BannerAd bannerAd, FrameLayout frameLayout) {
        bannerAd.f = frameLayout;
        return frameLayout;
    }

    static BannerWrapper b(BannerAd bannerAd) {
        return bannerAd.d;
    }

    static int c(BannerAd bannerAd) {
        return bannerAd.g;
    }

    static com.fyber.ads.banners.a.b d(BannerAd bannerAd) {
        return bannerAd.c;
    }

    static BannerWrapper e(BannerAd bannerAd) {
        bannerAd.d = null;
        return null;
    }

    private BannerAd(a aVar) {
        this.e = new AtomicInteger(0);
        this.g = 80;
        this.c = aVar.a;
        this.d = aVar.b;
        this.d.setBannerEventListener(this);
    }

    public BannerAd withListener(BannerAdListener bannerAdListener) {
        this.b = bannerAdListener;
        return this;
    }

    public BannerAd displayInView(ViewGroup viewGroup) {
        if (this.d == null) {
            a("This BannerAd appears to have been already destroyed");
        } else {
            this.a = viewGroup;
        }
        return this;
    }

    public BannerAd withPosition(int i) {
        if (this.d == null) {
            a("This BannerAd appears to have been already destroyed");
        } else if (i == 80 || i == 48) {
            this.g = i;
        }
        return this;
    }

    public BannerAd displayAtTop() {
        return withPosition(48);
    }

    public BannerAd displayAtBottom() {
        return withPosition(80);
    }

    public void hide() {
        if (this.d != null) {
            Fyber.getConfigs();
            Fyber.a.a((com.fyber.utils.c) new com.fyber.ads.banners.a(this));
        } else {
            a("This BannerAd appears to have been already destroyed");
        }
    }

    public void show() {
        if (this.d != null) {
            Fyber.getConfigs();
            Fyber.a.a((com.fyber.utils.c) new b(this));
        } else {
            a("This BannerAd appears to have been already destroyed");
        }
    }

    @Override
    public void start(Activity activity) {
        if (this.d == null) {
            a("There's no BannerWrapper for this BannerAd - this banner will not be shown");
        } else {
            if (com.fyber.ads.banners.a.a.a().a()) {
                com.fyber.ads.banners.a.a.a(com.fyber.ads.a.b.SHOWING_OFFERS);
                Fyber.getConfigs();
                Fyber.a.a((com.fyber.utils.c) new c(this, activity));
                return;
            }
            onBannerError(null, "A banner is already being displayed");
        }
    }

    public void destroy() {
        if (this.d != null) {
            Fyber.getConfigs();
            Fyber.a.a((com.fyber.utils.c) new d(this));
            FyberLogger.d("BannerAd", "\"destroy()\" has been called on this BannerAd instance");
            return;
        }
        a("\"destroy()\" was already called on this BannerAd instance");
    }

    @Override
    public boolean canStart() {
        return com.fyber.ads.banners.a.a.a().a() && this.d != null;
    }

    @Override
    public AdFormat getAdFormat() {
        return AdFormat.BANNER;
    }

    @Override
    public void onBannerLoaded(View view) {
        if (!this.e.compareAndSet(0, 1)) {
            f.a(this.c, com.fyber.ads.a.a.ShowRotation, Collections.singletonMap("position", String.valueOf(this.e.getAndIncrement())));
        }
        if (this.b != null) {
            this.b.onAdLoaded(this);
        }
    }

    @Override
    public void onBannerClick(View view) {
        f.a(this.c, com.fyber.ads.a.a.ShowClick);
        if (this.b != null) {
            this.b.onAdClicked(this);
        }
    }

    @Override
    public void onBannerError(View view, String str) {
        f.a(this.c, com.fyber.ads.a.a.ShowError);
        if (this.b != null) {
            this.b.onAdError(this, str);
        }
    }

    @Override
    public void onBannerLeftApplication(View view) {
        if (this.b != null) {
            this.b.onAdLeftApplication(this);
        }
    }

    private void a(String str) {
        FyberLogger.d("BannerAd", str);
        onBannerError(null, "The \"destroy()\" method appears to have been already called");
    }

    public static class a {
        public com.fyber.ads.banners.a.b a;
        public BannerWrapper b;

        public a(com.fyber.ads.banners.a.b bVar, BannerWrapper bannerWrapper) {
            this.a = bVar;
            this.b = bannerWrapper;
        }

        public final BannerAd a() {
            return new BannerAd(this, (byte) 0);
        }
    }
}
