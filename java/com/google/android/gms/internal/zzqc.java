package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import java.util.concurrent.Callable;

@zzme
@TargetApi(17)
public class zzqc {
    private static zzqc zzYH = null;
    String zzIA;

    class 1 implements Callable<String> {
        final Context zzYI;
        final Context zztf;

        1(zzqc zzqcVar, Context context, Context context2) {
            this.zzYI = context;
            this.zztf = context2;
        }

        @Override
        public String call() {
            SharedPreferences sharedPreferences;
            boolean z = true;
            if (this.zzYI != null) {
                zzpk.v("Attempting to read user agent from Google Play Services.");
                sharedPreferences = this.zzYI.getSharedPreferences("admob_user_agent", 1);
                z = false;
            } else {
                zzpk.v("Attempting to read user agent from local cache.");
                sharedPreferences = this.zztf.getSharedPreferences("admob_user_agent", 0);
            }
            String string = sharedPreferences.getString("user_agent", "");
            if (TextUtils.isEmpty(string)) {
                zzpk.v("Reading user agent from WebSettings");
                string = WebSettings.getDefaultUserAgent(this.zztf);
                if (z) {
                    this.zztf.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", string).apply();
                    zzpk.v("Persisting user agent.");
                }
            }
            return string;
        }
    }

    private zzqc() {
    }

    public static zzqc zzld() {
        if (zzYH == null) {
            zzYH = new zzqc();
        }
        return zzYH;
    }

    public void zzaa(Context context) {
        if (TextUtils.isEmpty(this.zzIA)) {
            this.zzIA = (String) zzqb.zzb(new 1(this, com.google.android.gms.common.zzg.getRemoteContext(context), context));
        }
    }

    public void zzab(Context context) {
        zzpk.v("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(this.zzIA)) {
            if (com.google.android.gms.common.zzg.getRemoteContext(context) == null) {
                context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context)).apply();
            }
            this.zzIA = defaultUserAgent;
        }
        zzpk.v("User agent is updated.");
    }

    public String zzac(Context context) {
        zzaa(context);
        return this.zzIA;
    }
}
