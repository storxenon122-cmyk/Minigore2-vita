package com.fyber.b;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;
import java.io.IOException;
import java.util.Map;

public abstract class a extends o<Void> {
    public Map a;

    @NonNull
    protected abstract String b();

    @NonNull
    protected abstract String c();

    protected abstract String d();

    protected a(@NonNull String str, @NonNull com.fyber.ads.a.a aVar) {
        super(null);
        this.d = com.fyber.utils.u.a(d(), Fyber.getConfigs().e()).a(str).a("event", aVar.toString()).a("ad_format", c()).a("rewarded", b()).a();
        FyberLogger.d(e(), String.format("Notifying tracker of event=%s with request_id=%s", aVar, str));
    }

    protected a(@NonNull com.fyber.ads.a.c cVar, @NonNull com.fyber.ads.a.a aVar) {
        super(null);
        com.fyber.a.a aVarE = Fyber.getConfigs().e();
        String strE = cVar.e();
        this.d = com.fyber.utils.u.a(d(), aVarE).a(strE).a("event", aVar.toString()).a("ad_format", c()).a("rewarded", b()).a().a("ad_id", cVar.a()).a("provider_type", cVar.b()).a(cVar.d());
        FyberLogger.d(e(), String.format("Notifying tracker of event=%s with request_id=%s for ad_id=%s and provider_type=%s ", aVar, strE, cVar.a(), cVar.b()));
    }

    @Override
    protected final boolean a() {
        if (this.a != null) {
            this.d.a(this.a);
            FyberLogger.d(e(), "Additional parameters: " + TextUtils.join("\n", this.a.entrySet()));
            return true;
        }
        return true;
    }

    @Override
    protected final Object a(com.fyber.utils.k kVar) throws IOException {
        FyberLogger.d(e(), "Event communication successful - " + (kVar.b() == 200));
        return null;
    }

    @Override
    protected final Object a(IOException iOException) {
        FyberLogger.e(e(), "An exception occurred when trying to send the tracking event: " + iOException);
        return null;
    }
}
