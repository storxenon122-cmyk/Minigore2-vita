package com.fyber.reporters;

import android.support.annotation.NonNull;
import com.fyber.exceptions.IdException;
import com.fyber.reporters.a.d;
import com.fyber.utils.m;
import com.fyber.utils.u;

public class RewardedActionReporter extends AdvertiserReporter {
    private String d;

    static String a(RewardedActionReporter rewardedActionReporter) {
        return rewardedActionReporter.d;
    }

    public static RewardedActionReporter create(@NonNull String str, @NonNull String str2) throws IdException {
        m.a(str2);
        return new RewardedActionReporter(str, str2);
    }

    private RewardedActionReporter(@NonNull String str, @NonNull String str2) {
        super(str);
        this.d = str2;
    }

    @Override
    protected final String a() {
        return this.a.b(this.d);
    }

    @Override
    protected final String c() {
        return "actions";
    }

    @Override
    protected final u a(u uVar) {
        return super.a(uVar.a("action_id", this.d));
    }

    @Override
    protected final d e() {
        return new b(this);
    }

    @Override
    protected final String d() {
        return "RewardedActionReporter";
    }
}
