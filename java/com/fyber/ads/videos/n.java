package com.fyber.ads.videos;

import com.fyber.ads.videos.mediation.TPNVideoValidationResult;
import com.fyber.utils.FyberLogger;
import java.util.Map;

final class n implements com.fyber.ads.videos.mediation.a {
    final m a;

    n(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void a(String str, String str2, TPNVideoValidationResult tPNVideoValidationResult, Map map) {
        String str3 = String.format("%s('validate', {tpn:'%s', id:%s, result:'%s', adapter_version:'%s'})", "javascript:Sponsorpay.MBE.SDKInterface.notify", str, map.get("id"), tPNVideoValidationResult, str2);
        FyberLogger.d("RewardedVideoClient", "Notifying - " + str3);
        d.b(this.a.a, str3);
    }
}
