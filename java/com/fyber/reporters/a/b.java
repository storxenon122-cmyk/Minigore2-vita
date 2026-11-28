package com.fyber.reporters.a;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.exceptions.IdException;
import com.fyber.reporters.Reporter;
import com.fyber.utils.u;

public final class b extends Reporter {
    public static b a(@NonNull String str) throws IdException {
        if (com.fyber.a.a.b(str)) {
            throw new IdException("Advertiser AppID cannot be used to report an appstart");
        }
        return new b(str);
    }

    private b(@NonNull String str) {
        super(str);
    }

    @Override
    protected final u a(u uVar) {
        return uVar.a(true);
    }

    @Override
    protected final String c() {
        return "installs";
    }

    @Override
    protected final String d() {
        return "InstallReporter";
    }

    @Override
    protected final d e() {
        return new c(this);
    }

    @Override
    protected final com.fyber.a.a b() {
        return Fyber.getConfigs().e();
    }
}
