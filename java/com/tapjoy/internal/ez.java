package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.fj;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

public final class ez {
    private static final ez b;
    private static ez c;
    public final ex a = new ex();
    private Context d;

    static {
        ez ezVar = new ez();
        b = ezVar;
        c = ezVar;
    }

    public static ez a() {
        return c;
    }

    public static ex b() {
        return c.a;
    }

    ez() {
    }

    public final synchronized void a(Context context) {
        if (context != null) {
            if (this.d == null) {
                this.d = context;
                SharedPreferences sharedPreferencesC = c();
                String string = c().getString("configurations", null);
                if (string != null) {
                    try {
                        bs bsVarB = bs.b(string);
                        try {
                            Map mapD = bsVarB.d();
                            bsVarB.close();
                            this.a.a(mapD);
                        } catch (Throwable th) {
                            bsVarB.close();
                            throw th;
                        }
                    } catch (Exception e) {
                        sharedPreferencesC.edit().remove("configurations").commit();
                    }
                }
                1 r0 = new 1();
                this.a.addObserver(r0);
                r0.update(this.a, null);
            }
        }
    }

    public final SharedPreferences c() {
        return this.d.getSharedPreferences("tjcPrefrences", 0);
    }

    final class 1 implements Observer {
        1() {
        }

        @Override
        public final void update(Observable observable, Object data) {
            Object objCast;
            ff.a(ez.this.a.a("usage_tracking_enabled", false));
            Iterator it = ez.this.a.b.iterator();
            while (it.hasNext()) {
                Object objA = ((fj.a) it.next()).a("usage_tracking_exclude");
                if (objA != null && List.class.isInstance(objA)) {
                    objCast = List.class.cast(objA);
                    ff.a((Collection) objCast);
                }
            }
            objCast = null;
            ff.a((Collection) objCast);
        }
    }
}
