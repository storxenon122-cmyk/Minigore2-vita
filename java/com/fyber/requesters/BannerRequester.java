package com.fyber.requesters;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.ads.banners.NetworkBannerSize;
import com.fyber.b.g;
import java.util.ArrayList;
import java.util.HashMap;

public class BannerRequester extends Requester<BannerRequester> {
    private HashMap d;

    @Override
    protected final Object b() {
        return this;
    }

    public static BannerRequester create(@NonNull AdRequestCallback adRequestCallback) {
        return new BannerRequester(adRequestCallback);
    }

    public static BannerRequester from(@NonNull Requester requester) {
        return new BannerRequester(requester);
    }

    private BannerRequester(Requester requester) {
        super(requester);
        this.d = new HashMap();
    }

    private BannerRequester(@NonNull Callback callback) {
        super(callback);
        this.d = new HashMap();
    }

    @Override
    public void request(Context context) {
        if (a(context)) {
            if (com.fyber.ads.banners.a.a.a().b()) {
                com.fyber.ads.banners.a.a.a(com.fyber.ads.a.b.REQUESTING_OFFERS);
                HashMap mapD = d("CUSTOM_PARAMS_KEY");
                new g(((g.a) ((g.a) ((g.a) new g.a().a(new com.fyber.requesters.a.a((AdRequestCallback) this.a, this.c))).a(mapD)).a(b("PLACEMENT_ID_KEY"))).a(new ArrayList(this.d.values()))).a(context);
                return;
            }
            a(RequestError.UNABLE_TO_REQUEST_ADS);
        }
    }

    @Override
    protected final boolean a() {
        return this.a instanceof AdRequestCallback;
    }

    public BannerRequester withNetworkSize(@NonNull NetworkBannerSize networkBannerSize) {
        this.d.put(networkBannerSize.getNetwork(), networkBannerSize.getSize());
        return this;
    }
}
