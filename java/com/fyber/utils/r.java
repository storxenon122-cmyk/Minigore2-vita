package com.fyber.utils;

import android.text.TextUtils;
import com.fyber.Fyber;
import java.util.HashMap;

final class r extends HashMap<String, String> {
    final q a;

    r(q qVar) {
        this.a = qVar;
        put("sdk_version", Fyber.RELEASE_VERSION_STRING);
        put("platform", "android");
        put("client", "sdk");
        put("sdk_features", TextUtils.join(",", q.b()));
    }
}
