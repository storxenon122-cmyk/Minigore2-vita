package com.fyber.ads.videos;

import com.fyber.ads.videos.mediation.TPNVideoEvent;
import com.fyber.utils.FyberLogger;
import java.util.Map;

final class p implements com.fyber.ads.videos.mediation.b {
    final m a;

    p(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void a(String str, String str2, TPNVideoEvent tPNVideoEvent, Map map) {
        if (tPNVideoEvent == TPNVideoEvent.Started) {
            d.c(this.a.a, "STARTED");
        }
        String str3 = String.format("%s('play', {tpn:'%s', id:%s, result:'%s', adapter_version:'%s'})", "javascript:Sponsorpay.MBE.SDKInterface.notify", str, map.get("id"), tPNVideoEvent, str2);
        FyberLogger.d("RewardedVideoClient", "Notifying - " + str3);
        d.b(this.a.a, str3);
    }
}
