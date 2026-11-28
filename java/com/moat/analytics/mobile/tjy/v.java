package com.moat.analytics.mobile.tjy;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;

class v extends MoatFactory {
    private static final AtomicReference c = new AtomicReference();
    private final bl a = new bm();
    private final a b;

    v(Activity activity) {
        ap asVar;
        if (c.get() == null) {
            ap anVar = new an();
            try {
                asVar = new as(ab.instance);
            } catch (Exception e) {
                com.moat.analytics.mobile.tjy.base.exception.a.a(e);
                asVar = anVar;
            }
            c.compareAndSet(null, asVar);
        }
        this.b = new c(activity, (ap) c.get());
        this.b.b();
    }

    private NativeDisplayTracker a(View view, String str) {
        com.moat.analytics.mobile.tjy.base.asserts.a.a(view);
        ap apVar = (ap) c.get();
        return (NativeDisplayTracker) ay.a(apVar, new y(this, new WeakReference(view), apVar, str), new ag());
    }

    private NativeVideoTracker a(String str) {
        ap apVar = (ap) c.get();
        return (NativeVideoTracker) ay.a(apVar, new z(this, apVar, str), new ai());
    }

    private WebAdTracker a(ViewGroup viewGroup) {
        com.moat.analytics.mobile.tjy.base.asserts.a.a(viewGroup);
        ap apVar = (ap) c.get();
        return (WebAdTracker) ay.a(apVar, new x(this, new WeakReference(viewGroup), apVar), new bk());
    }

    private WebAdTracker a(WebView webView) {
        com.moat.analytics.mobile.tjy.base.asserts.a.a(webView);
        WeakReference weakReference = new WeakReference(webView);
        ap apVar = (ap) c.get();
        return (WebAdTracker) ay.a(apVar, new w(this, weakReference, apVar), new bk());
    }

    static a a(v vVar) {
        return vVar.b;
    }

    static bl b(v vVar) {
        return vVar.a;
    }

    public Object a(ac acVar) {
        return acVar.a(this.b, (ap) c.get());
    }

    @Override
    public Object createCustomTracker(ac acVar) {
        try {
            return a(acVar);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            return acVar.a();
        }
    }

    @Override
    public NativeDisplayTracker createNativeDisplayTracker(View view, String str) {
        try {
            return a(view, str);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            return new al();
        }
    }

    @Override
    public NativeVideoTracker createNativeVideoTracker(String str) {
        try {
            return a(str);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            return new am();
        }
    }

    @Override
    public WebAdTracker createWebAdTracker(ViewGroup viewGroup) {
        try {
            return a(viewGroup);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            return new ao();
        }
    }

    @Override
    public WebAdTracker createWebAdTracker(WebView webView) {
        try {
            return a(webView);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            return new ao();
        }
    }

    @Override
    public WebAdTracker createWebDisplayTracker(ViewGroup viewGroup) {
        return createWebAdTracker(viewGroup);
    }

    @Override
    public WebAdTracker createWebDisplayTracker(WebView webView) {
        return createWebAdTracker(webView);
    }
}
