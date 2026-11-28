package com.fyber.ads.videos.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.t;
import com.fyber.utils.z;
import java.lang.reflect.InvocationTargetException;

public final class c extends LinearLayout implements View.OnClickListener {
    private WebView a;
    private TextView b;
    private TextView c;
    private Activity d;
    private com.fyber.c.a.b e;
    private String f;
    private boolean g;
    private boolean h;
    private a i;

    public interface a {
        void a();
    }

    static TextView a(c cVar) {
        return cVar.c;
    }

    static void a(AlertDialog alertDialog, Fyber.Settings.UIStringIdentifier uIStringIdentifier) {
        b(alertDialog, uIStringIdentifier);
    }

    static void a(c cVar, String str) {
        cVar.c(str);
    }

    static TextView b(c cVar) {
        return cVar.b;
    }

    static String b(c cVar, String str) {
        cVar.f = str;
        return str;
    }

    static boolean c(c cVar) {
        return cVar.h;
    }

    static boolean d(c cVar) {
        cVar.h = false;
        return false;
    }

    static WebView f(c cVar) {
        return cVar.a;
    }

    static void g(c cVar) {
        cVar.h();
    }

    static a h(c cVar) {
        return cVar.i;
    }

    public c(Activity activity, String str, a aVar) {
        super(activity);
        this.g = true;
        this.h = false;
        this.i = aVar;
        setContentDescription("microBrowser");
        this.d = activity;
        this.f = str;
        setBackgroundColor(Color.parseColor("#333333"));
        setOrientation(1);
        RelativeLayout relativeLayout = new RelativeLayout(this.d);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        relativeLayout.setPadding(0, 10, 0, 10);
        relativeLayout.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        this.e = new com.fyber.c.a.b(this.d);
        this.e.setLayoutParams(layoutParams);
        this.e.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14);
        this.b = new TextView(this.d);
        this.b.setLayoutParams(layoutParams2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 17.0f);
        this.b.setTextColor(-1);
        this.b.setSingleLine();
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setId(12345);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.b.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, iApplyDimension2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, 12345);
        this.c = new TextView(this.d);
        this.c.setGravity(17);
        this.c.setLayoutParams(layoutParams3);
        this.c.setTextSize(1, 13.0f);
        this.c.setTextColor(-1);
        this.c.setText(t.a(Fyber.Settings.UIStringIdentifier.RV_LOADING_MESSAGE));
        relativeLayout.addView(this.b);
        relativeLayout.addView(this.c);
        relativeLayout.addView(this.e);
        addView(relativeLayout);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -1);
        this.a = new WebView(this.d);
        this.a.setLayoutParams(layoutParams4);
        this.a.setScrollBarStyle(0);
        this.a.getSettings().setJavaScriptEnabled(true);
        z.a(this.a.getSettings());
        z.a(this.a);
        this.a.setWebChromeClient(new WebChromeClient());
        this.a.setWebViewClient(new d(this));
        c(this.f);
        addView(this.a);
    }

    public final void a(String str) {
        this.f = str;
    }

    public static boolean b(String str) {
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public final void a() {
        this.h = true;
        c(this.f);
    }

    public final void b() {
        this.h = true;
    }

    public final void c() {
        this.d.runOnUiThread(new e(this));
    }

    public final WebView d() {
        return this.a;
    }

    @Override
    public final void onClick(View view) {
        h();
    }

    private void h() {
        this.g = false;
        g();
        this.d.onBackPressed();
    }

    public final boolean e() {
        return this.g;
    }

    public final void f() {
        this.g = true;
    }

    public final void g() {
        try {
            WebView.class.getMethod("onPause", new Class[0]).invoke(this.a, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            FyberLogger.e("NativeVideoPlayerMicroBrowser", "onPause video on micro-browser has raised:" + e.getMessage());
        }
    }

    private void c(String str) {
        if (b(str)) {
            this.a.loadUrl(this.f);
        } else if (str.startsWith("market://")) {
            a(Fyber.Settings.UIStringIdentifier.RV_REDIRECT_DIALOG_MESSAGE_MARKET, str);
        } else {
            a(Fyber.Settings.UIStringIdentifier.RV_REDIRECT_DIALOG_MESSAGE_DEFAULT, str);
        }
    }

    private void a(Fyber.Settings.UIStringIdentifier uIStringIdentifier, String str) {
        c();
        b(new AlertDialog.Builder(getContext()).setTitle(t.a(Fyber.Settings.UIStringIdentifier.RV_REDIRECT_DIALOG_TITLE)).setCancelable(false).setMessage(t.a(uIStringIdentifier)).setPositiveButton("Yes", new g(this, str, this.a.copyBackForwardList(), uIStringIdentifier)).setNegativeButton("No", new f(this, str)).create(), uIStringIdentifier);
    }

    private static void b(AlertDialog alertDialog, Fyber.Settings.UIStringIdentifier uIStringIdentifier) {
        try {
            alertDialog.show();
        } catch (WindowManager.BadTokenException e) {
            FyberLogger.e("NativeVideoPlayerMicroBrowser", "Couldn't show error dialog. Not displayed error message is: " + uIStringIdentifier, e);
        }
    }

    static void e(c cVar) {
        cVar.a.postDelayed(new j(cVar), 200L);
    }
}
