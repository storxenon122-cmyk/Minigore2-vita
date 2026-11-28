package com.fyber.reporters;

import android.support.annotation.NonNull;
import com.fyber.reporters.a.d;

public class InstallReporter extends AdvertiserReporter {
    public static InstallReporter create(@NonNull String str) {
        return new InstallReporter(str);
    }

    private InstallReporter(@NonNull String str) {
        super(str);
    }

    @Override
    protected final String c() {
        return "installs";
    }

    @Override
    protected final String a() {
        return this.a.b(null);
    }

    @Override
    protected final String d() {
        return "InstallReporter";
    }

    @Override
    protected final d e() {
        return new a(this);
    }
}
