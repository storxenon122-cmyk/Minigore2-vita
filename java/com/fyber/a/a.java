package com.fyber.a;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.requesters.RequestError;
import com.fyber.utils.StringUtils;

public final class a {
    public static a a = new a("", "");
    private final String b;
    private String c;
    private final String d;

    a(a aVar, byte b) {
        this(aVar);
    }

    private a(String str, String str2) {
        this.b = str;
        this.c = str2;
        this.d = null;
    }

    private a(a aVar) {
        this.b = a.a(aVar);
        this.c = a.b(aVar);
        this.d = a.c(aVar);
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final void a(@NonNull String str) {
        if (StringUtils.nullOrEmpty(str)) {
            throw new IllegalArgumentException("Invalid userId");
        }
        if (Fyber.getConfigs().d()) {
            this.c = str;
            return;
        }
        throw new IllegalStateException(RequestError.SDK_NOT_STARTED.getDescription());
    }

    public final String c() {
        return this.d;
    }

    public static boolean b(String str) {
        return StringUtils.notNullNorEmpty(str) && str.length() > 16;
    }

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = this.b;
        objArr[1] = StringUtils.notNullNorEmpty(this.c) ? this.c : "N/A";
        objArr[2] = StringUtils.notNullNorEmpty(this.d) ? this.d : "N/A";
        return String.format("AppId - %s\nUserId - %s\nSecurityToken - %s", objArr);
    }

    public static class a {
        private String a;
        private String b;
        private String c;

        static String a(a aVar) {
            return aVar.a;
        }

        static String b(a aVar) {
            return aVar.b;
        }

        static String c(a aVar) {
            return aVar.c;
        }

        public a(@NonNull String str) {
            this.a = StringUtils.trim(str);
        }

        public final a a(String str) {
            this.a = StringUtils.trim(str);
            return this;
        }

        public final a b(String str) {
            this.b = str;
            return this;
        }

        public final a c(String str) {
            this.c = StringUtils.trim(str);
            return this;
        }

        public final a a() {
            return new a(this, (byte) 0);
        }
    }
}
