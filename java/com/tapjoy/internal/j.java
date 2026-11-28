package com.tapjoy.internal;

import android.content.SharedPreferences;

public final class j extends o {
    private final boolean c;

    public j(SharedPreferences sharedPreferences, String str) {
        super(sharedPreferences, str);
        this.c = false;
    }

    public final void a(boolean z) {
        this.a.edit().putBoolean(this.b, z).commit();
    }

    public final Boolean a() {
        return Boolean.valueOf(this.a.getBoolean(this.b, this.c));
    }
}
