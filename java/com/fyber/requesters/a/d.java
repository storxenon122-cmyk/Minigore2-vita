package com.fyber.requesters.a;

import android.os.Handler;
import com.fyber.Fyber;
import com.fyber.requesters.Callback;
import com.fyber.requesters.RequestError;

public abstract class d implements Callback {
    protected final Callback a;
    protected final Handler b;

    public d(Callback callback, Handler handler) {
        this.a = callback;
        this.b = handler;
    }

    @Override
    public void onRequestError(RequestError requestError) {
        a(new e(this, requestError));
    }

    protected final void a(com.fyber.utils.c cVar) {
        if (this.b != null) {
            this.b.post(cVar);
        } else {
            Fyber.getConfigs();
            Fyber.a.a(cVar);
        }
    }
}
