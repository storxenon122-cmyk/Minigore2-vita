package com.tapjoy;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tapjoy.TapjoyErrorMessage;
import java.util.concurrent.CountDownLatch;

@SuppressLint({"SetJavaScriptEnabled"})
public class TJEventOptimizer extends WebView {
    private static String a = "TJEventOptimizer";
    private static TJEventOptimizer b;
    private static CountDownLatch c;
    private Context d;
    private TJAdUnitJSBridge e;

    TJEventOptimizer(Context x0, byte b2) {
        this(x0);
    }

    static TJEventOptimizer a(TJEventOptimizer tJEventOptimizer) {
        b = tJEventOptimizer;
        return tJEventOptimizer;
    }

    static String a() {
        return a;
    }

    static CountDownLatch b() {
        return c;
    }

    private TJEventOptimizer(Context context) {
        super(context);
        this.d = context;
        this.e = new TJAdUnitJSBridge(this.d, this);
        getSettings().setJavaScriptEnabled(true);
        setWebViewClient(new b(this, (byte) 0));
        setWebChromeClient(new a(this, (byte) 0));
        loadUrl(TapjoyConnectCore.getHostURL() + "events/proxy?" + TapjoyUtil.convertURLParams(TapjoyConnectCore.getGenericURLParams(), true));
    }

    public static void init(Context context) throws InterruptedException {
        TapjoyLog.d(a, "Initializing event optimizer");
        c = new CountDownLatch(1);
        TapjoyUtil.runOnMainThread(new 1(context));
        c.await();
        if (b == null) {
            throw new RuntimeException("Failed to init TJEventOptimizer");
        }
    }

    static class 1 implements Runnable {
        final Context a;

        1(Context context) {
            this.a = context;
        }

        @Override
        public final void run() {
            try {
                TJEventOptimizer.a(new TJEventOptimizer(this.a, (byte) 0));
            } catch (Exception e) {
                TapjoyLog.w(TJEventOptimizer.a(), e.getMessage());
            }
            TJEventOptimizer.b().countDown();
        }
    }

    public static TJEventOptimizer getInstance() {
        return b;
    }

    class b extends WebViewClient {
        private b() {
        }

        b(TJEventOptimizer tJEventOptimizer, byte b) {
            this();
        }

        @Override
        public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            TapjoyLog.e(TJEventOptimizer.a(), new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error encountered when instantiating a WebViewClient"));
        }

        @Override
        public final void onPageFinished(WebView view, String url) {
            TapjoyLog.d(TJEventOptimizer.a(), "boostrap html loaded successfully");
        }
    }

    class a extends WebChromeClient {
        private a() {
        }

        a(TJEventOptimizer tJEventOptimizer, byte b) {
            this();
        }

        @Override
        @TargetApi(8)
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            TapjoyLog.d(TJEventOptimizer.a(), "JS CONSOLE: " + consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }
    }
}
