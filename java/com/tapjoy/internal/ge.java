package com.tapjoy.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.tapjoy.TJContentActivity;
import com.tapjoy.internal.ai;
import com.tapjoy.internal.hq;

public final class ge extends gg {
    public static ge a;
    final fz b;
    final String c;
    final gu d;
    e e;
    long f;
    boolean g = false;
    private boolean l;
    private Context m;

    public ge(fz fzVar, String str, gu guVar, Context context) {
        this.b = fzVar;
        this.c = str;
        this.d = guVar;
        this.m = context;
    }

    @Override
    public final void a() {
        gu guVar = this.d;
        if (guVar.a != null) {
            guVar.a.b();
        }
        if (guVar.b != null) {
            guVar.b.b();
        }
        guVar.c.b();
        if (guVar.e != null) {
            guVar.e.b();
        }
        if (guVar.f != null) {
            guVar.f.b();
        }
        if (guVar.m == null || guVar.m.a == null) {
            return;
        }
        guVar.m.a.b();
    }

    @Override
    public final boolean b() {
        gu guVar = this.d;
        return (guVar.c == null || guVar.c.b == null || (guVar.m != null && guVar.m.a != null && guVar.m.a.b == null) || ((guVar.b == null || guVar.f == null || guVar.b.b == null || guVar.f.b == null) && (guVar.a == null || guVar.e == null || guVar.a.b == null || guVar.e.b == null))) ? false : true;
    }

    @Override
    public final void a(ga gaVar, ev evVar) {
        Activity activityA = c.a(this.m);
        if (activityA != null && !activityA.isFinishing()) {
            try {
                a(activityA, gaVar, evVar);
                new Object[1][0] = this.c;
                return;
            } catch (WindowManager.BadTokenException e) {
            }
        }
        Activity activityA2 = fr.a();
        boolean z = (activityA2 == null || (activityA2.getWindow().getAttributes().flags & 1024) == 0) ? false : true;
        try {
            TJContentActivity.start(fz.a().e, new 1(gaVar, evVar), z);
            new Object[1][0] = this.c;
        } catch (ActivityNotFoundException e2) {
            if (activityA2 != null && !activityA2.isFinishing()) {
                try {
                    a(activityA2, gaVar, evVar);
                    new Object[1][0] = this.c;
                    return;
                } catch (WindowManager.BadTokenException e3) {
                    fw.b("Failed to show the content for \"{}\" caused by no registration of TJContentActivity", this.c);
                    gaVar.a(this.c, this.k, null);
                }
            }
            fw.b("Failed to show the content for \"{}\" caused by no registration of TJContentActivity", this.c);
            gaVar.a(this.c, this.k, null);
        }
    }

    final class 1 extends TJContentActivity.AbstractContentProducer {
        final ga a;
        final ev b;

        1(ga gaVar, ev evVar) {
            this.a = gaVar;
            this.b = evVar;
        }

        @Override
        public final void show(Activity activity) {
            try {
                ge.this.a(activity, this.a, this.b);
            } catch (WindowManager.BadTokenException e) {
                fw.b("Failed to show the content for \"{}\" caused by invalid activity", ge.this.c);
                this.a.a(ge.this.c, ge.this.k, null);
            }
        }

        @Override
        public final void dismiss(Activity activity) {
            ge.this.c();
        }
    }

    final void a(Activity activity, ga gaVar, ev evVar) {
        boolean z;
        cs.a(!this.l);
        this.l = true;
        a = this;
        this.e = new e(activity);
        this.e.setOnCancelListener(new 2(gaVar));
        this.e.setOnDismissListener(new 3(activity, gaVar));
        this.e.setCanceledOnTouchOutside(false);
        hp hpVar = new hp(activity, this.d, new hq(activity, this.d, new 4(activity, gaVar)));
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.addView(hpVar, new FrameLayout.LayoutParams(-2, -2, 17));
        this.e.setContentView(frameLayout);
        if (Boolean.FALSE.booleanValue()) {
            Window window = this.e.getWindow();
            if (Build.VERSION.SDK_INT != 16 || !"4.1.2".equals(Build.VERSION.RELEASE)) {
                z = true;
            } else if (Boolean.FALSE.equals(a(window.getContext()))) {
                z = false;
            } else {
                window.setFlags(16777216, 16777216);
                z = true;
            }
            if (z) {
                int i = ai.a.b;
                aj ajVar = new aj();
                switch (ai.1.a[i - 1]) {
                    case 1:
                        al alVar = new al();
                        alVar.a = false;
                        alVar.b = 60.0f;
                        ajVar.a(alVar.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(1.0f).b(0.3f).a());
                        break;
                    case 2:
                        al alVar2 = new al();
                        alVar2.a = false;
                        alVar2.b = -60.0f;
                        ajVar.a(alVar2.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(-0.4f).b(0.3f).a());
                        break;
                    case 3:
                        al alVar3 = new al();
                        alVar3.a = true;
                        alVar3.b = -60.0f;
                        ajVar.a(alVar3.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(0.3f).b(1.0f).a());
                        break;
                    case 4:
                        al alVar4 = new al();
                        alVar4.a = true;
                        alVar4.b = 60.0f;
                        ajVar.a(alVar4.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(0.3f).b(-0.4f).a());
                        break;
                }
                hpVar.startAnimation(ajVar.b().a());
            }
        }
        try {
            this.e.show();
            this.e.getWindow().setLayout(-1, -1);
            if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                this.e.getWindow().setFlags(1024, 1024);
            }
            this.f = SystemClock.elapsedRealtime();
            this.b.a(this.d.k);
            evVar.a();
            gaVar.c(this.c);
        } catch (WindowManager.BadTokenException e) {
            throw e;
        }
    }

    final class 2 implements DialogInterface.OnCancelListener {
        final ga a;

        2(ga gaVar) {
            this.a = gaVar;
        }

        @Override
        public final void onCancel(DialogInterface dialog) {
            this.a.d(ge.this.c);
        }
    }

    final class 3 implements DialogInterface.OnDismissListener {
        final Activity a;
        final ga b;

        3(Activity activity, ga gaVar) {
            this.a = activity;
            this.b = gaVar;
        }

        @Override
        public final void onDismiss(DialogInterface dialog) {
            String string;
            ge.a = null;
            gg.a(this.a, ge.this.d.g);
            ge.this.b.a(ge.this.d.k, SystemClock.elapsedRealtime() - ge.this.f);
            if (!ge.this.i) {
                this.b.a(ge.this.c, ge.this.k, ge.this.d.h);
            }
            if (ge.this.g && ge.this.d.k != null && ge.this.d.k.containsKey("action_id") && (string = ge.this.d.k.get("action_id").toString()) != null && string.length() > 0) {
                fz fzVar = ge.this.b;
                if (fzVar.b != null) {
                    gi giVar = fzVar.b;
                    String strA = gi.a();
                    String strA2 = giVar.b.a();
                    String strA3 = giVar.a.a();
                    if (strA3 == null || !strA.equals(strA3)) {
                        giVar.a.a(strA);
                        strA2 = "";
                    }
                    if (strA2.length() == 0) {
                        strA2 = string;
                    } else if (!strA2.contains(string)) {
                        strA2 = strA2.concat("," + string);
                    }
                    giVar.b.a(strA2);
                }
            }
            if (this.a instanceof TJContentActivity) {
                this.a.finish();
            }
        }
    }

    final class 4 implements hq.a {
        final Activity a;
        final ga b;

        4(Activity activity, ga gaVar) {
            this.a = activity;
            this.b = gaVar;
        }

        @Override
        public final void a() {
            ge.this.e.cancel();
        }

        @Override
        public final void a(gs gsVar) {
            ge.this.b.a(ge.this.d.k, gsVar.b);
            gg.a(this.a, gsVar.d);
            if (!ct.c(gsVar.e)) {
                ge.this.j.a(this.a, gsVar.e, ct.b(gsVar.f));
                ge.this.i = true;
            }
            this.b.a(ge.this.c, gsVar.g);
            if (gsVar.c) {
                ge.this.e.dismiss();
            }
        }

        @Override
        public final void b() {
            ge.this.g = !ge.this.g;
        }
    }

    public final void c() {
        if (this.e != null) {
            this.e.dismiss();
        }
    }

    private static Boolean a(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                Object obj = bundle.get("tapjoy:hardwareAccelerated");
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return null;
    }
}
