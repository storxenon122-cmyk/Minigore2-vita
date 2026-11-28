package com.google.android.gms.internal;

public abstract class zzaca<T> {
    protected final String zzAX;
    protected final Object zzAY;
    private Object zzaDE = null;
    private static final Object zztX = new Object();
    private static zza zzaDC = null;
    private static int zzaDD = 0;
    private static String READ_PERMISSION = "com.google.android.providers.gsf.permission.READ_GSERVICES";

    final class 1 extends zzaca<Boolean> {
        1(String str, Boolean bool) {
            super(str, bool);
        }
    }

    final class 2 extends zzaca<Long> {
        2(String str, Long l) {
            super(str, l);
        }
    }

    final class 3 extends zzaca<Integer> {
        3(String str, Integer num) {
            super(str, num);
        }
    }

    final class 4 extends zzaca<Float> {
        4(String str, Float f) {
            super(str, f);
        }
    }

    final class 5 extends zzaca<String> {
        5(String str, String str2) {
            super(str, str2);
        }
    }

    private interface zza {
    }

    protected zzaca(String str, Object obj) {
        this.zzAX = str;
        this.zzAY = obj;
    }

    public static zzaca zzB(String str, String str2) {
        return new 5(str, str2);
    }

    public static zzaca zza(String str, Float f) {
        return new 4(str, f);
    }

    public static zzaca zza(String str, Integer num) {
        return new 3(str, num);
    }

    public static zzaca zza(String str, Long l) {
        return new 2(str, l);
    }

    public static zzaca zzj(String str, boolean z) {
        return new 1(str, Boolean.valueOf(z));
    }
}
