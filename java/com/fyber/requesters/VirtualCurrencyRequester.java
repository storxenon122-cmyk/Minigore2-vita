package com.fyber.requesters;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.b.s;
import com.fyber.utils.StringUtils;
import com.fyber.utils.d;
import com.fyber.utils.u;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

public class VirtualCurrencyRequester extends Requester<VirtualCurrencyRequester> {
    @Override
    protected final Object b() {
        return this;
    }

    public static VirtualCurrencyRequester create(@NonNull VirtualCurrencyCallback virtualCurrencyCallback) {
        return new VirtualCurrencyRequester(virtualCurrencyCallback);
    }

    public static VirtualCurrencyRequester from(@NonNull Requester requester) {
        return new VirtualCurrencyRequester(requester);
    }

    public VirtualCurrencyRequester withTransactionId(String str) {
        c().put("TRANSACTION_ID", str);
        return this;
    }

    public VirtualCurrencyRequester forCurrencyId(String str) {
        c().put("CURRENCY_ID", str);
        return this;
    }

    public VirtualCurrencyRequester withVirtualCurrencyCallback(VirtualCurrencyCallback virtualCurrencyCallback) {
        return (VirtualCurrencyRequester) withCallback(virtualCurrencyCallback);
    }

    public VirtualCurrencyRequester notifyUserOnReward(boolean z) {
        c().put("NOTIFY_USER_ON_REWARD", Boolean.valueOf(z));
        return this;
    }

    @Override
    public void request(Context context) {
        if (a(context)) {
            com.fyber.a.a aVarE = Fyber.getConfigs().e();
            String strC = aVarE.c();
            if (StringUtils.nullOrEmpty(strC)) {
                a(RequestError.SECURITY_TOKEN_NOT_PROVIDED);
                return;
            }
            VirtualCurrencyCallback virtualCurrencyCallback = (VirtualCurrencyCallback) this.a;
            String strB = b("CURRENCY_ID");
            HashMap mapD = d("CUSTOM_PARAMS_KEY");
            String strB2 = b("TRANSACTION_ID");
            Fyber.getConfigs().a((Callable) new s(u.a(d.a("vcs"), aVarE).a().c(), virtualCurrencyCallback, strC, context).a(c("NOTIFY_USER_ON_REWARD").booleanValue()).a((Map) mapD).d(strB2).a(this.c).b(strB).c(b("PLACEMENT_ID_KEY")));
        }
    }

    private VirtualCurrencyRequester(Requester requester) {
        super(requester);
    }

    private VirtualCurrencyRequester(@NonNull VirtualCurrencyCallback virtualCurrencyCallback) {
        super(virtualCurrencyCallback);
    }

    @Override
    protected final boolean a() {
        return this.a instanceof VirtualCurrencyCallback;
    }
}
