package com.google.android.gms.internal;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

class zzsq implements Logger {
    private boolean zzabL;
    private int zzafc = 2;

    zzsq() {
    }

    @Override
    public void error(Exception exc) {
    }

    @Override
    public void error(String str) {
    }

    @Override
    public int getLogLevel() {
        return this.zzafc;
    }

    @Override
    public void info(String str) {
    }

    @Override
    public void setLogLevel(int i) {
        this.zzafc = i;
        if (this.zzabL) {
            return;
        }
        String str = (String) zzsw.zzafl.get();
        String str2 = (String) zzsw.zzafl.get();
        Log.i(str, new StringBuilder(String.valueOf(str2).length() + 91).append("Logger is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag.").append(str2).append(" DEBUG").toString());
        this.zzabL = true;
    }

    @Override
    public void verbose(String str) {
    }

    @Override
    public void warn(String str) {
    }
}
