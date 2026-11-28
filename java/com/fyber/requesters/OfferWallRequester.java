package com.fyber.requesters;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import com.fyber.ads.AdFormat;
import com.fyber.ads.ofw.OfferWallActivity;
import java.util.HashMap;

public class OfferWallRequester extends Requester<OfferWallRequester> {
    @Override
    protected final Object b() {
        return this;
    }

    public static OfferWallRequester create(@NonNull RequestCallback requestCallback) {
        return new OfferWallRequester(requestCallback);
    }

    public static OfferWallRequester from(@NonNull Requester requester) {
        return new OfferWallRequester(requester);
    }

    public OfferWallRequester closeOnRedirect(boolean z) {
        c().put("CLOSE_ON_REDIRECT", Boolean.valueOf(z));
        return this;
    }

    @Override
    public void request(Context context) {
        if (a(context)) {
            boolean zBooleanValue = c("CLOSE_ON_REDIRECT").booleanValue();
            HashMap mapD = d("CUSTOM_PARAMS_KEY");
            a(new a(this, new Intent(context, (Class<?>) OfferWallActivity.class).putExtra("EXTRA_SHOULD_CLOSE_ON_REDIRECT_KEY", zBooleanValue).putExtra("EXTRA_KEY_VALUES_MAP", mapD).putExtra("EXTRA_PLACEMENT_ID_KEY", b("PLACEMENT_ID_KEY")).putExtra("EXTRA_AD_FORMAT", AdFormat.OFFER_WALL)));
        }
    }

    private OfferWallRequester(RequestCallback requestCallback) {
        super(requestCallback);
    }

    private OfferWallRequester(Requester requester) {
        super(requester);
    }

    @Override
    protected final boolean a() {
        return this.a instanceof RequestCallback;
    }
}
