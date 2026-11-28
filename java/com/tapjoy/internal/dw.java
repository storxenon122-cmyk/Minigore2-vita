package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import java.util.Hashtable;

final class dw extends dv {
    private final fa b = new 1();

    dw() {
    }

    static boolean a(dw dwVar, Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        return super.a(context, str, hashtable, tJConnectListener);
    }

    final class 1 extends fa {
        1() {
        }

        @Override
        public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
            return dw.a(dw.this, context, str, hashtable, tJConnectListener);
        }
    }

    @Override
    public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        return this.b.b(context, str, hashtable, tJConnectListener);
    }
}
