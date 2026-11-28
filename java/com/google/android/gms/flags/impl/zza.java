package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import com.google.android.gms.internal.zzaqf;
import java.util.concurrent.Callable;

public abstract class zza<T> {

    public static class zza extends zza<Boolean> {

        final class 1 implements Callable<Boolean> {
            final SharedPreferences zzaXo;
            final String zzaXp;
            final Boolean zzaXq;

            1(SharedPreferences sharedPreferences, String str, Boolean bool) {
                this.zzaXo = sharedPreferences;
                this.zzaXp = str;
                this.zzaXq = bool;
            }

            @Override
            public Boolean call() {
                return Boolean.valueOf(this.zzaXo.getBoolean(this.zzaXp, this.zzaXq.booleanValue()));
            }
        }

        public static Boolean zza(SharedPreferences sharedPreferences, String str, Boolean bool) {
            return (Boolean) zzaqf.zzb(new 1(sharedPreferences, str, bool));
        }
    }

    public static class zzb extends zza<Integer> {

        final class 1 implements Callable<Integer> {
            final SharedPreferences zzaXo;
            final String zzaXp;
            final Integer zzaXr;

            1(SharedPreferences sharedPreferences, String str, Integer num) {
                this.zzaXo = sharedPreferences;
                this.zzaXp = str;
                this.zzaXr = num;
            }

            @Override
            public Integer call() {
                return Integer.valueOf(this.zzaXo.getInt(this.zzaXp, this.zzaXr.intValue()));
            }
        }

        public static Integer zza(SharedPreferences sharedPreferences, String str, Integer num) {
            return (Integer) zzaqf.zzb(new 1(sharedPreferences, str, num));
        }
    }

    public static class zzc extends zza<Long> {

        final class 1 implements Callable<Long> {
            final SharedPreferences zzaXo;
            final String zzaXp;
            final Long zzaXs;

            1(SharedPreferences sharedPreferences, String str, Long l) {
                this.zzaXo = sharedPreferences;
                this.zzaXp = str;
                this.zzaXs = l;
            }

            @Override
            public Long call() {
                return Long.valueOf(this.zzaXo.getLong(this.zzaXp, this.zzaXs.longValue()));
            }
        }

        public static Long zza(SharedPreferences sharedPreferences, String str, Long l) {
            return (Long) zzaqf.zzb(new 1(sharedPreferences, str, l));
        }
    }

    public static class zzd extends zza<String> {

        final class 1 implements Callable<String> {
            final SharedPreferences zzaXo;
            final String zzaXp;
            final String zzaXt;

            1(SharedPreferences sharedPreferences, String str, String str2) {
                this.zzaXo = sharedPreferences;
                this.zzaXp = str;
                this.zzaXt = str2;
            }

            @Override
            public String call() {
                return this.zzaXo.getString(this.zzaXp, this.zzaXt);
            }
        }

        public static String zza(SharedPreferences sharedPreferences, String str, String str2) {
            return (String) zzaqf.zzb(new 1(sharedPreferences, str, str2));
        }
    }
}
