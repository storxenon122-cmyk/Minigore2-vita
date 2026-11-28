package com.fyber.ads.videos;

import com.fyber.ads.videos.u;

final class c {
    static final int[] a = new int[u.a.values().length];

    static {
        try {
            a[u.a.CLOSE_FINISHED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
        }
        try {
            a[u.a.CLOSE_ABORTED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
        }
        try {
            a[u.a.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
        }
        try {
            a[u.a.PENDING_CLOSE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
        }
        try {
            a[u.a.STARTED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
        }
    }
}
