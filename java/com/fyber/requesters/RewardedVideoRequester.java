package com.fyber.requesters;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.ads.videos.d;
import com.fyber.ads.videos.u;
import com.fyber.utils.FyberLogger;
import java.util.HashMap;

public class RewardedVideoRequester extends Requester<RewardedVideoRequester> {
    private Context d;
    private a e;

    static Context a(RewardedVideoRequester rewardedVideoRequester) {
        return rewardedVideoRequester.d;
    }

    @Override
    protected final Object b() {
        return this;
    }

    public static RewardedVideoRequester create(@NonNull RequestCallback requestCallback) {
        return new RewardedVideoRequester(requestCallback);
    }

    public static RewardedVideoRequester from(@NonNull Requester requester) {
        return new RewardedVideoRequester(requester);
    }

    public RewardedVideoRequester notifyUserOnCompletion(boolean z) {
        c().put("SHOULD_NOTIFY_ON_USER_ENGAGED", Boolean.valueOf(z));
        return this;
    }

    public RewardedVideoRequester withVirtualCurrencyRequester(VirtualCurrencyRequester virtualCurrencyRequester) {
        c().put("CURRENCY_REQUESTER", virtualCurrencyRequester);
        return this;
    }

    @Override
    public void request(Context context) {
        if (a(context)) {
            boolean zB = d.a.b();
            this.d = context;
            if (zB) {
                HashMap mapD = d("CUSTOM_PARAMS_KEY");
                String strB = b("PLACEMENT_ID_KEY");
                boolean zBooleanValue = c("SHOULD_NOTIFY_ON_USER_ENGAGED").booleanValue();
                VirtualCurrencyRequester virtualCurrencyRequester = (VirtualCurrencyRequester) a("CURRENCY_REQUESTER");
                d.a.a(zBooleanValue);
                d.a.a(mapD);
                d.a.a(virtualCurrencyRequester);
                d.a.a(strB);
                d dVar = d.a;
                if (this.e == null) {
                    this.e = new a(this, (byte) 0);
                }
                dVar.a(this.e);
                try {
                    d.a.a(Fyber.getConfigs().e(), context);
                    return;
                } catch (Exception e) {
                    FyberLogger.e("RewardedVideoRequester", "something went wrong with the video request: " + e.getStackTrace());
                    a(RequestError.UNKNOWN_ERROR);
                    return;
                }
            }
            a(RequestError.UNABLE_TO_REQUEST_ADS);
        }
    }

    private RewardedVideoRequester(Callback callback) {
        super(callback);
    }

    private RewardedVideoRequester(Requester requester) {
        super(requester);
    }

    @Override
    protected final boolean a() {
        return this.a instanceof RequestCallback;
    }

    private class a implements u {
        private a() {
        }

        a(RewardedVideoRequester rewardedVideoRequester, byte b) {
            this();
        }

        @Override
        public final void didReceiveOffers(boolean z) {
            RewardedVideoRequester.this.a(new c(this, z));
        }

        @Override
        public final void didChangeStatus(u.a aVar) {
            if (aVar == u.a.ERROR) {
                RewardedVideoRequester.this.a(RequestError.ERROR_REQUESTING_ADS);
            }
        }
    }
}
