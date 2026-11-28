package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.internal.et;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;

public final class er extends ft implements Observer {
    private boolean d;
    private final Map b = new HashMap();
    private final el c = new el();
    private final ey e = new 1();

    static {
        ft.a = new er();
    }

    public static void a() {
    }

    final class 1 extends ey {
        1() {
        }

        @Override
        protected final boolean a() {
            return super.a() && !gk.c();
        }

        @Override
        protected final String a(Object obj) {
            return "AppLaunch";
        }

        @Override
        protected final TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
            return TJPlacementManager.createPlacement(context, "AppLaunch", true, tJPlacementListener);
        }
    }

    private er() {
    }

    @Override
    public final void update(Observable observable, Object data) {
        et.a aVar = et.d;
    }

    @Override
    public final void a(Activity activity) {
        boolean z;
        if (activity == null) {
            if (!this.d && this.c.a()) {
                this.e.c(null);
            }
        } else {
            int taskId = activity.getTaskId();
            if (taskId == -1) {
                z = false;
            } else {
                Intent intent = activity.getIntent();
                Set<String> categories = intent.getCategories();
                if (categories != null && categories.contains("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intent.getAction())) {
                    Integer num = (Integer) this.b.put(intent.getComponent().getClassName(), Integer.valueOf(taskId));
                    z = num == null || num.intValue() != taskId;
                } else {
                    z = false;
                }
            }
            if (z) {
                this.e.c(null);
            } else if (!this.d) {
                this.e.c(null);
            }
        }
        this.d = true;
    }
}
