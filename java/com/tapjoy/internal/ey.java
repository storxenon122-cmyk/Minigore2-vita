package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import java.util.Observable;
import java.util.Observer;

abstract class ey {
    volatile a b;

    protected abstract TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj);

    protected abstract String a(Object obj);

    ey() {
    }

    public final boolean c(Object obj) {
        if (!a()) {
            return false;
        }
        a aVarB = null;
        synchronized (this) {
            if (this.b == null) {
                aVarB = b(obj);
                this.b = aVarB;
            }
        }
        if (aVarB == null) {
            return false;
        }
        aVarB.a();
        return true;
    }

    protected a b(Object obj) {
        return new a(this, obj);
    }

    protected boolean a() {
        return !TapjoyConnectCore.isFullScreenViewOpen();
    }

    protected boolean a(Observer observer) {
        if (TapjoyConnectCore.isFullScreenViewOpen()) {
            et.e.addObserver(observer);
            if (TapjoyConnectCore.isFullScreenViewOpen()) {
                return false;
            }
            et.e.deleteObserver(observer);
        }
        if (!fz.a().d()) {
            et.c.addObserver(observer);
            if (!fz.a().d()) {
                return false;
            }
            et.c.deleteObserver(observer);
        }
        return true;
    }

    class a implements TJPlacementListener, Observer {
        private final Object b;
        private final el c;
        private volatile boolean d;
        private TJPlacement e;

        a(ey eyVar, Object obj) {
            this(obj, new el(10000L));
        }

        a(Object obj, el elVar) {
            this.b = obj;
            this.c = elVar;
        }

        final void a() {
            synchronized (this) {
                if (!this.d) {
                    if (this.c.a()) {
                        a("Timed out");
                        return;
                    }
                    if (!TapjoyConnectCore.isConnected()) {
                        et.a.addObserver(this);
                        if (TapjoyConnectCore.isConnected()) {
                            et.a.deleteObserver(this);
                        } else {
                            return;
                        }
                    }
                    if (this.e == null) {
                        if (!ey.this.a()) {
                            a("Cannot request");
                            return;
                        } else {
                            this.e = ey.this.a(TapjoyConnectCore.getContext(), this, this.b);
                            this.e.requestContent();
                            return;
                        }
                    }
                    if (this.e.isContentReady()) {
                        if (ey.this.a((Observer) this)) {
                            this.e.showContent();
                            a(null);
                        }
                    }
                }
            }
        }

        private void a(String str) {
            synchronized (this) {
                String strA = ey.this.a(this.b);
                if (str == null) {
                    TapjoyLog.i("SystemPlacement", "Placement " + strA + " is presented now");
                } else {
                    TapjoyLog.i("SystemPlacement", "Cannot show placement " + strA + " now (" + str + ")");
                }
                this.d = true;
                this.e = null;
                et.a.deleteObserver(this);
                et.e.deleteObserver(this);
                et.c.deleteObserver(this);
            }
            ey eyVar = ey.this;
            synchronized (eyVar) {
                if (eyVar.b == this) {
                    eyVar.b = null;
                }
            }
        }

        @Override
        public final void update(Observable observable, Object data) {
            a();
        }

        @Override
        public final void onRequestSuccess(TJPlacement placement) {
        }

        @Override
        public final void onRequestFailure(TJPlacement placement, TJError error) {
            a(error.message);
        }

        @Override
        public final void onContentReady(TJPlacement placement) {
            a();
        }

        @Override
        public final void onContentShow(TJPlacement placement) {
        }

        @Override
        public final void onContentDismiss(TJPlacement placement) {
        }

        @Override
        public final void onPurchaseRequest(TJPlacement placement, TJActionRequest request, String productId) {
        }

        @Override
        public final void onRewardRequest(TJPlacement placement, TJActionRequest request, String itemId, int quantity) {
        }
    }
}
