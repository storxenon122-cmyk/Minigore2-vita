package com.chartboost.sdk.Libraries;

import com.chartboost.sdk.Libraries.f;
import java.util.concurrent.TimeUnit;

public interface a {
    public static final int a = (int) TimeUnit.DAYS.toSeconds(7);
    public static final f.a b = f.b(f.b(), new 1());

    static class 1 extends f.e {
        1() {
        }

        @Override
        public boolean a(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            return iIntValue >= 200 && iIntValue < 300;
        }

        @Override
        public String a() {
            return "Must be a valid status code (>=200 && <300)";
        }
    }
}
