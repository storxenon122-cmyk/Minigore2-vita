package com.google.android.gms.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;

@zzme
public final class zzpm {

    final class 1 extends zza {
        final boolean zzXk;
        final Context zztf;

        1(Context context, boolean z) {
            super(null);
            this.zztf = context;
            this.zzXk = z;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putBoolean("use_https", this.zzXk);
            editorEdit.apply();
        }
    }

    final class 10 extends zza {
        final zzb zzXn;
        final Context zztf;

        10(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putBoolean("use_https", sharedPreferencesZzn.getBoolean("use_https", true));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 11 extends zza {
        final zzb zzXn;
        final Context zztf;

        11(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putInt("request_in_session_count", sharedPreferencesZzn.getInt("request_in_session_count", -1));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 12 extends zza {
        final long zzXs;
        final Context zztf;

        12(Context context, long j) {
            super(null);
            this.zztf = context;
            this.zzXs = j;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putLong("first_ad_req_time_ms", this.zzXs);
            editorEdit.apply();
        }
    }

    final class 13 extends zza {
        final zzb zzXn;
        final Context zztf;

        13(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putLong("first_ad_req_time_ms", sharedPreferencesZzn.getLong("first_ad_req_time_ms", 0L));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 14 extends zza {
        final zzb zzXn;
        final Context zztf;

        14(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putInt("webview_cache_version", sharedPreferencesZzn.getInt("webview_cache_version", 0));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 15 extends zza {
        final boolean zzXt;
        final Context zztf;

        15(Context context, boolean z) {
            super(null);
            this.zztf = context;
            this.zzXt = z;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putBoolean("content_url_opted_out", this.zzXt);
            editorEdit.apply();
        }
    }

    final class 16 extends zza {
        final zzb zzXn;
        final Context zztf;

        16(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putBoolean("content_url_opted_out", sharedPreferencesZzn.getBoolean("content_url_opted_out", true));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 17 extends zza {
        final String zzXl;
        final Context zztf;

        17(Context context, String str) {
            super(null);
            this.zztf = context;
            this.zzXl = str;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putString("content_url_hashes", this.zzXl);
            editorEdit.apply();
        }
    }

    final class 18 extends zza {
        final zzb zzXn;
        final Context zztf;

        18(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putString("content_url_hashes", sharedPreferencesZzn.getString("content_url_hashes", ""));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 2 extends zza {
        final String zzXl;
        final Context zztf;

        2(Context context, String str) {
            super(null);
            this.zztf = context;
            this.zzXl = str;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putString("content_vertical_hashes", this.zzXl);
            editorEdit.apply();
        }
    }

    final class 3 extends zza {
        final boolean zzXm;
        final Context zztf;

        3(Context context, boolean z) {
            super(null);
            this.zztf = context;
            this.zzXm = z;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putBoolean("auto_collect_location", this.zzXm);
            editorEdit.apply();
        }
    }

    final class 4 extends zza {
        final zzb zzXn;
        final Context zztf;

        4(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putBoolean("auto_collect_location", sharedPreferencesZzn.getBoolean("auto_collect_location", false));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 5 extends zza {
        final String zzXo;
        final long zzXp;
        final Context zztf;

        5(Context context, String str, long j) {
            super(null);
            this.zztf = context;
            this.zzXo = str;
            this.zzXp = j;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putString("app_settings_json", this.zzXo);
            editorEdit.putLong("app_settings_last_update_ms", this.zzXp);
            editorEdit.apply();
        }
    }

    final class 6 extends zza {
        final zzb zzXn;
        final Context zztf;

        6(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putString("app_settings_json", sharedPreferencesZzn.getString("app_settings_json", ""));
            bundle.putLong("app_settings_last_update_ms", sharedPreferencesZzn.getLong("app_settings_last_update_ms", 0L));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 7 extends zza {
        final long zzXq;
        final Context zztf;

        7(Context context, long j) {
            super(null);
            this.zztf = context;
            this.zzXq = j;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putLong("app_last_background_time_ms", this.zzXq);
            editorEdit.apply();
        }
    }

    final class 8 extends zza {
        final zzb zzXn;
        final Context zztf;

        8(Context context, zzb zzbVar) {
            super(null);
            this.zztf = context;
            this.zzXn = zzbVar;
        }

        @Override
        public void zzco() {
            SharedPreferences sharedPreferencesZzn = zzpm.zzn(this.zztf);
            Bundle bundle = new Bundle();
            bundle.putLong("app_last_background_time_ms", sharedPreferencesZzn.getLong("app_last_background_time_ms", 0L));
            if (this.zzXn != null) {
                this.zzXn.zzh(bundle);
            }
        }
    }

    final class 9 extends zza {
        final int zzXr;
        final Context zztf;

        9(Context context, int i) {
            super(null);
            this.zztf = context;
            this.zzXr = i;
        }

        @Override
        public void zzco() {
            SharedPreferences.Editor editorEdit = zzpm.zzn(this.zztf).edit();
            editorEdit.putInt("request_in_session_count", this.zzXr);
            editorEdit.apply();
        }
    }

    private static abstract class zza extends zzpj {
        private zza() {
        }

        zza(1 r1) {
            this();
        }

        @Override
        public void onStop() {
        }
    }

    public interface zzb {
        void zzh(Bundle bundle);
    }

    public static Future zza(Context context, int i) {
        return (Future) new 9(context, i).zziP();
    }

    public static Future zza(Context context, long j) {
        return (Future) new 7(context, j).zziP();
    }

    public static Future zza(Context context, zzb zzbVar) {
        return (Future) new 10(context, zzbVar).zziP();
    }

    public static Future zza(Context context, String str, long j) {
        return (Future) new 5(context, str, j).zziP();
    }

    public static Future zzb(Context context, long j) {
        return (Future) new 12(context, j).zziP();
    }

    public static Future zzb(Context context, zzb zzbVar) {
        return (Future) new 14(context, zzbVar).zziP();
    }

    public static Future zzc(Context context, zzb zzbVar) {
        return (Future) new 16(context, zzbVar).zziP();
    }

    public static Future zzc(Context context, boolean z) {
        return (Future) new 1(context, z).zziP();
    }

    public static Future zzd(Context context, zzb zzbVar) {
        return (Future) new 18(context, zzbVar).zziP();
    }

    public static Future zze(Context context, zzb zzbVar) {
        return (Future) new 4(context, zzbVar).zziP();
    }

    public static Future zze(Context context, boolean z) {
        return (Future) new 15(context, z).zziP();
    }

    public static Future zzf(Context context, zzb zzbVar) {
        return (Future) new 6(context, zzbVar).zziP();
    }

    public static Future zzf(Context context, boolean z) {
        return (Future) new 3(context, z).zziP();
    }

    public static Future zzg(Context context, zzb zzbVar) {
        return (Future) new 8(context, zzbVar).zziP();
    }

    public static Future zzh(Context context, zzb zzbVar) {
        return (Future) new 11(context, zzbVar).zziP();
    }

    public static Future zzi(Context context, zzb zzbVar) {
        return (Future) new 13(context, zzbVar).zziP();
    }

    public static SharedPreferences zzn(Context context) {
        return context.getSharedPreferences("admob", 0);
    }

    public static Future zzp(Context context, String str) {
        return (Future) new 17(context, str).zziP();
    }

    public static Future zzq(Context context, String str) {
        return (Future) new 2(context, str).zziP();
    }

    public static void zzr(Context context, String str) {
        SharedPreferences sharedPreferencesZzn = zzn(context);
        Set<String> stringSet = sharedPreferencesZzn.getStringSet("never_pool_slots", Collections.emptySet());
        if (stringSet.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(stringSet);
        hashSet.add(str);
        SharedPreferences.Editor editorEdit = sharedPreferencesZzn.edit();
        editorEdit.putStringSet("never_pool_slots", hashSet);
        editorEdit.apply();
    }

    public static void zzs(Context context, String str) {
        SharedPreferences sharedPreferencesZzn = zzn(context);
        Set<String> stringSet = sharedPreferencesZzn.getStringSet("never_pool_slots", Collections.emptySet());
        if (stringSet.contains(str)) {
            HashSet hashSet = new HashSet(stringSet);
            hashSet.remove(str);
            SharedPreferences.Editor editorEdit = sharedPreferencesZzn.edit();
            editorEdit.putStringSet("never_pool_slots", hashSet);
            editorEdit.apply();
        }
    }

    public static boolean zzt(Context context, String str) {
        return zzn(context).getStringSet("never_pool_slots", Collections.emptySet()).contains(str);
    }
}
