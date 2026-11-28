package com.fyber.b;

import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public abstract class r<T, V> extends o<V> {
    protected String a;

    protected abstract Object a(int i, String str, String str2);

    protected abstract Object a(Object obj);

    protected abstract Object a(String str);

    public r(com.fyber.utils.u uVar, String str) {
        super(uVar);
        if (StringUtils.nullOrEmpty(str)) {
            throw new IllegalArgumentException("Security token must be set");
        }
        this.a = str;
    }

    @Override
    protected final Object a(com.fyber.utils.k kVar) throws IOException {
        Object objA;
        int iB = kVar.b();
        String str = (String) kVar.c();
        List listA = kVar.a("X-Sponsorpay-Response-Signature");
        String str2 = (listA == null || listA.size() <= 0) ? "" : (String) listA.get(0);
        FyberLogger.d(e(), String.format(Locale.ENGLISH, "Server Response, status code: %d, response body: %s, signature: %s", Integer.valueOf(iB), str, str2));
        if (!a(iB) && a(str, str2)) {
            objA = a(str);
        } else {
            objA = a(iB, str, str2);
        }
        return a(objA);
    }

    protected final boolean a(String str, String str2) {
        return com.fyber.utils.s.a(str, this.a).equals(str2);
    }

    protected static boolean a(int i) {
        return i < 200 || i > 299;
    }
}
