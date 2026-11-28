package com.google.android.gms.internal;

import android.content.SharedPreferences;

@zzme
public abstract class zzfz<T> {
    private final int zzAW;
    private final String zzAX;
    private final Object zzAY;

    final class 1 extends zzfz<Boolean> {
        1(int i, String str, Boolean bool) {
            super(i, str, bool, null);
        }

        @Override
        public Boolean zza(SharedPreferences sharedPreferences) {
            return Boolean.valueOf(sharedPreferences.getBoolean(getKey(), ((Boolean) zzfr()).booleanValue()));
        }
    }

    final class 2 extends zzfz<Integer> {
        2(int i, String str, Integer num) {
            super(i, str, num, null);
        }

        @Override
        public Integer zza(SharedPreferences sharedPreferences) {
            return Integer.valueOf(sharedPreferences.getInt(getKey(), ((Integer) zzfr()).intValue()));
        }
    }

    final class 3 extends zzfz<Long> {
        3(int i, String str, Long l) {
            super(i, str, l, null);
        }

        @Override
        public Long zza(SharedPreferences sharedPreferences) {
            return Long.valueOf(sharedPreferences.getLong(getKey(), ((Long) zzfr()).longValue()));
        }
    }

    final class 4 extends zzfz<Float> {
        4(int i, String str, Float f) {
            super(i, str, f, null);
        }

        @Override
        public Float zza(SharedPreferences sharedPreferences) {
            return Float.valueOf(sharedPreferences.getFloat(getKey(), ((Float) zzfr()).floatValue()));
        }
    }

    final class 5 extends zzfz<String> {
        5(int i, String str, String str2) {
            super(i, str, str2, null);
        }

        @Override
        public String zza(SharedPreferences sharedPreferences) {
            return sharedPreferences.getString(getKey(), (String) zzfr());
        }
    }

    private zzfz(int i, String str, Object obj) {
        this.zzAW = i;
        this.zzAX = str;
        this.zzAY = obj;
        com.google.android.gms.ads.internal.zzw.zzcX().zza(this);
    }

    zzfz(int i, String str, Object obj, 1 r4) {
        this(i, str, obj);
    }

    public static zzfz zza(int i, String str) {
        zzfz zzfzVarZza = zza(i, str, (String) null);
        com.google.android.gms.ads.internal.zzw.zzcX().zzb(zzfzVarZza);
        return zzfzVarZza;
    }

    public static zzfz zza(int i, String str, float f) {
        return new 4(i, str, Float.valueOf(f));
    }

    public static zzfz zza(int i, String str, int i2) {
        return new 2(i, str, Integer.valueOf(i2));
    }

    public static zzfz zza(int i, String str, long j) {
        return new 3(i, str, Long.valueOf(j));
    }

    public static zzfz zza(int i, String str, Boolean bool) {
        return new 1(i, str, bool);
    }

    public static zzfz zza(int i, String str, String str2) {
        return new 5(i, str, str2);
    }

    public static zzfz zzb(int i, String str) {
        zzfz zzfzVarZza = zza(i, str, (String) null);
        com.google.android.gms.ads.internal.zzw.zzcX().zzc(zzfzVarZza);
        return zzfzVarZza;
    }

    public Object get() {
        return com.google.android.gms.ads.internal.zzw.zzcY().zzd(this);
    }

    public String getKey() {
        return this.zzAX;
    }

    protected abstract Object zza(SharedPreferences sharedPreferences);

    public Object zzfr() {
        return this.zzAY;
    }
}
