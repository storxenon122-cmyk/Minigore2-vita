package com.google.android.gms.tagmanager;

import android.util.Log;

public class zzz implements zzbp {
    private int zzafc = 5;

    @Override
    public void e(String str) {
        if (this.zzafc <= 6) {
            Log.e("GoogleTagManager", str);
        }
    }

    @Override
    public void setLogLevel(int i) {
        this.zzafc = i;
    }

    @Override
    public void v(String str) {
        if (this.zzafc <= 2) {
            Log.v("GoogleTagManager", str);
        }
    }

    @Override
    public void zzb(String str, Throwable th) {
        if (this.zzafc <= 6) {
            Log.e("GoogleTagManager", str, th);
        }
    }

    @Override
    public void zzbf(String str) {
        if (this.zzafc <= 3) {
            Log.d("GoogleTagManager", str);
        }
    }

    @Override
    public void zzbg(String str) {
        if (this.zzafc <= 4) {
            Log.i("GoogleTagManager", str);
        }
    }

    @Override
    public void zzbh(String str) {
        if (this.zzafc <= 5) {
            Log.w("GoogleTagManager", str);
        }
    }

    @Override
    public void zzc(String str, Throwable th) {
        if (this.zzafc <= 5) {
            Log.w("GoogleTagManager", str, th);
        }
    }
}
