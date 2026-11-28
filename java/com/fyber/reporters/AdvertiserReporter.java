package com.fyber.reporters;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.a.a;
import com.fyber.utils.StringUtils;
import com.fyber.utils.u;

public abstract class AdvertiserReporter extends Reporter {
    protected com.fyber.reporters.a.a a;

    protected abstract String a();

    protected AdvertiserReporter(@NonNull String str) {
        super(str);
    }

    @Override
    public boolean report(Context context) {
        this.a = new com.fyber.reporters.a.a(context);
        return super.report(context);
    }

    @Override
    protected u a(u uVar) {
        String strA = this.a.a();
        if (StringUtils.notNullNorEmpty(strA)) {
            uVar.a("subid", strA);
        }
        String strB = this.a.b();
        if (StringUtils.notNullNorEmpty(strB)) {
            uVar.a("install_referrer", strB);
        }
        return uVar.a("answer_received", a()).a(false);
    }

    @Override
    protected final com.fyber.a.a b() {
        return new a.a(this.b).a();
    }
}
