package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.ct;

public class TapjoyAppSettings {
    public static final String TAG = TapjoyAppSettings.class.getSimpleName();
    private static TapjoyAppSettings b;
    String a;
    private Context c;
    private SharedPreferences d;

    private TapjoyAppSettings(Context applicationContext) {
        this.c = applicationContext;
        this.d = this.c.getSharedPreferences("tjcPrefrences", 0);
        this.a = this.d.getString("tapjoyLogLevel", null);
        if (ct.c(this.a)) {
            return;
        }
        TapjoyLog.d(TAG, "restoreLoggingLevel from sharedPref -- loggingLevel=" + this.a);
        TapjoyLog.a(this.a, true);
    }

    public static TapjoyAppSettings getInstance() {
        return b;
    }

    public static void init(Context applicationContext) {
        TapjoyLog.d(TAG, "initializing app settings");
        b = new TapjoyAppSettings(applicationContext);
    }

    public void saveLoggingLevel(String level) {
        if (ct.c(level)) {
            TapjoyLog.d(TAG, "saveLoggingLevel -- server logging level is NULL or Empty string");
            return;
        }
        TapjoyLog.d(TAG, "saveLoggingLevel -- currentLevel=" + this.a + ";newLevel=" + level);
        if (ct.c(this.a) || !this.a.equals(level)) {
            SharedPreferences.Editor editorEdit = this.d.edit();
            editorEdit.putString("tapjoyLogLevel", level);
            editorEdit.commit();
            this.a = level;
            TapjoyLog.a(this.a, true);
        }
        TapjoyLog.i(TAG, "Tapjoy remote device debugging set to '" + level + "'. The SDK Debug-setting is: " + (TapjoyLog.isLoggingEnabled() ? "'Enabled'" : "'Disabled'"));
    }

    public void clearLoggingLevel() {
        SharedPreferences.Editor editorEdit = this.d.edit();
        editorEdit.remove("tapjoyLogLevel");
        editorEdit.commit();
        this.a = null;
        boolean zIsLoggingEnabled = TapjoyLog.isLoggingEnabled();
        TapjoyLog.i(TAG, "Tapjoy remote device debugging 'Disabled'. The SDK Debug-setting is: " + (zIsLoggingEnabled ? "'Enabled'" : "'Disabled'"));
        TapjoyLog.setDebugEnabled(zIsLoggingEnabled);
    }

    public void saveConnectResultAndParams(String result, String paramsHash, long expires) {
        if (!ct.c(result) && !ct.c(paramsHash)) {
            SharedPreferences.Editor editorEdit = this.d.edit();
            editorEdit.putString("connectResult", result);
            editorEdit.putString("connectParamsHash", paramsHash);
            if (expires >= 0) {
                editorEdit.putLong("connectResultExpires", expires);
            } else {
                editorEdit.remove("connectResultExpires");
            }
            TapjoyLog.i(TAG, "Stored connect result");
            editorEdit.commit();
        }
    }

    public void removeConnectResult() {
        if (this.d.getString("connectParamsHash", null) != null) {
            SharedPreferences.Editor editorEdit = this.d.edit();
            editorEdit.remove("connectResult");
            editorEdit.remove("connectParamsHash");
            editorEdit.remove("connectResultExpires");
            TapjoyLog.i(TAG, "Removed connect result");
            editorEdit.commit();
        }
    }

    public String getConnectResult(String paramsHash, long currentTimeMillis) {
        String string = this.d.getString("connectResult", null);
        if (ct.c(string) || ct.c(paramsHash) || !paramsHash.equals(this.d.getString("connectParamsHash", null))) {
            return null;
        }
        long j = this.d.getLong("connectResultExpires", -1L);
        if (j < 0 || j >= currentTimeMillis) {
            return string;
        }
        return null;
    }
}
