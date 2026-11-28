package com.fyber.requesters;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.b.l;
import com.fyber.requesters.a.f;
import java.util.HashMap;

public class InterstitialRequester extends Requester<InterstitialRequester> {
    @Override
    protected final Object b() {
        return this;
    }

    public static InterstitialRequester create(@NonNull RequestCallback requestCallback) {
        return new InterstitialRequester(requestCallback);
    }

    public static InterstitialRequester from(@NonNull Requester requester) {
        return new InterstitialRequester(requester);
    }

    @Override
    public void request(Context context) {
        Callback fVar;
        if (a(context)) {
            if (com.fyber.ads.interstitials.b.a().b()) {
                com.fyber.ads.interstitials.b.a(com.fyber.ads.a.b.REQUESTING_OFFERS);
                HashMap mapD = d("CUSTOM_PARAMS_KEY");
                String strB = b("PLACEMENT_ID_KEY");
                if (this.a instanceof AdRequestCallback) {
                    fVar = new com.fyber.requesters.a.a((AdRequestCallback) this.a, this.c);
                } else {
                    fVar = new f((RequestCallback) this.a, this.c);
                }
                new l((l.a) ((l.a) ((l.a) new l.a().a(fVar)).a(mapD)).a(strB)).a(context);
                return;
            }
            a(RequestError.UNABLE_TO_REQUEST_ADS);
        }
    }

    private InterstitialRequester(RequestCallback requestCallback) {
        super(requestCallback);
    }

    private InterstitialRequester(Requester requester) {
        super(requester);
    }

    @Override
    protected final boolean a() {
        return (this.a instanceof RequestCallback) || (this.a instanceof AdRequestCallback);
    }
}
