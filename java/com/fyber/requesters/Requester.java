package com.fyber.requesters;

import android.content.Context;
import android.os.Handler;
import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.utils.i;
import com.fyber.utils.o;
import java.util.HashMap;
import java.util.Map;

public abstract class Requester<T> {
    public static final String EXTRA_AD_FORMAT = "EXTRA_AD_FORMAT";
    protected Callback a;
    protected Map b;
    protected Handler c;

    protected abstract boolean a();

    protected abstract Object b();

    public abstract void request(Context context);

    protected Requester(@NonNull Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback cannot be null");
        }
        this.a = callback;
    }

    protected Requester(@NonNull Requester requester) {
        if (requester == null) {
            throw new IllegalArgumentException("requester cannot be null");
        }
        if (o.b(requester.b)) {
            this.b = new HashMap(requester.b);
        }
        this.a = requester.a;
        this.c = requester.c;
    }

    protected final Object a(@NonNull String str) {
        return (this.b == null || this.b.get(str) == null) ? Fyber.getConfigs().a(str) : this.b.get(str);
    }

    protected final Map c() {
        if (this.b == null) {
            this.b = new HashMap();
        }
        return this.b;
    }

    private HashMap d() {
        if (this.b != null) {
            return (HashMap) c().get("CUSTOM_PARAMS_KEY");
        }
        return null;
    }

    public Object addParameters(Map map) {
        if (o.b(map)) {
            HashMap mapD = d();
            if (mapD == null) {
                mapD = new HashMap();
                c().put("CUSTOM_PARAMS_KEY", mapD);
            }
            mapD.putAll(map);
        }
        return b();
    }

    public Object addParameter(String str, String str2) {
        HashMap mapD = d();
        if (mapD == null) {
            mapD = new HashMap();
            c().put("CUSTOM_PARAMS_KEY", mapD);
        }
        mapD.put(str, str2);
        return b();
    }

    public Object clearParameters() {
        HashMap mapD = d();
        if (mapD != null) {
            mapD.clear();
        }
        return b();
    }

    public Object removeParameter(String str) {
        HashMap mapD = d();
        if (mapD != null) {
            mapD.remove(str);
        }
        return b();
    }

    public Object withPlacementId(String str) {
        c().put("PLACEMENT_ID_KEY", str);
        return b();
    }

    public Object withCallback(@NonNull Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback cannot be null");
        }
        this.a = callback;
        return b();
    }

    public Object invokeCallbackOnHandler(Handler handler) {
        this.c = handler;
        return b();
    }

    protected final boolean a(@NonNull Context context) {
        if (context == null) {
            a(RequestError.NULL_CONTEXT_REFERENCE);
            return false;
        }
        if (!i.e()) {
            a(RequestError.DEVICE_NOT_SUPPORTED);
            return false;
        }
        if (!Fyber.getConfigs().d()) {
            a(RequestError.SDK_NOT_STARTED);
            return false;
        }
        if (!a()) {
            a(RequestError.MISMATCH_CALLBACK_TYPE);
            return false;
        }
        return true;
    }

    protected final void a(RequestError requestError) {
        a(new b(this, requestError));
    }

    protected final String b(String str) {
        Object objA = a(str);
        if (objA == null) {
            return null;
        }
        return objA.toString();
    }

    protected final Boolean c(String str) {
        return (Boolean) a(str);
    }

    protected final HashMap d(String str) {
        return (HashMap) a(str);
    }

    protected final void a(com.fyber.utils.c cVar) {
        if (this.c != null) {
            this.c.post(cVar);
        } else {
            Fyber.getConfigs();
            Fyber.a.a(cVar);
        }
    }
}
