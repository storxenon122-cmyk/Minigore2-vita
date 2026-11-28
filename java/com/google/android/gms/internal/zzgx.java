package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import android.support.v4.util.SimpleArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzhn;
import java.util.Arrays;
import java.util.List;

@zzme
public class zzgx extends zzhn.zza implements zzha.zza {
    private zzha zzGA;
    private final String zzGD;
    private final SimpleArrayMap zzGE;
    private final SimpleArrayMap zzGF;
    private final zzgs zzGx;

    @Nullable
    private zzfa zzGy;

    @Nullable
    private View zzGz;
    private final Object zzrJ = new Object();

    class 1 implements zzgy {
        1() {
        }

        @Override
        public void zzc(MotionEvent motionEvent) {
        }

        @Override
        public void zzfX() {
            zzgx.this.performClick("_videoMediaView");
        }
    }

    public zzgx(String str, SimpleArrayMap simpleArrayMap, SimpleArrayMap simpleArrayMap2, zzgs zzgsVar, zzfa zzfaVar, View view) {
        this.zzGD = str;
        this.zzGE = simpleArrayMap;
        this.zzGF = simpleArrayMap2;
        this.zzGx = zzgsVar;
        this.zzGy = zzfaVar;
        this.zzGz = view;
    }

    @Override
    public void destroy() {
        this.zzGA = null;
        this.zzGy = null;
        this.zzGz = null;
    }

    @Override
    public List getAvailableAssetNames() {
        int i = 0;
        String[] strArr = new String[this.zzGE.size() + this.zzGF.size()];
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzGE.size(); i3++) {
            strArr[i2] = (String) this.zzGE.keyAt(i3);
            i2++;
        }
        while (i < this.zzGF.size()) {
            strArr[i2] = (String) this.zzGF.keyAt(i);
            i++;
            i2++;
        }
        return Arrays.asList(strArr);
    }

    @Override
    public String getCustomTemplateId() {
        return this.zzGD;
    }

    @Override
    public void performClick(String str) {
        synchronized (this.zzrJ) {
            if (this.zzGA == null) {
                zzqf.e("Attempt to call performClick before ad initialized.");
            } else {
                this.zzGA.zza(null, str, null, null, null);
            }
        }
    }

    @Override
    public void recordImpression() {
        synchronized (this.zzrJ) {
            if (this.zzGA == null) {
                zzqf.e("Attempt to perform recordImpression before ad initialized.");
            } else {
                this.zzGA.zzb(null, null);
            }
        }
    }

    @Override
    public String zzY(String str) {
        return (String) this.zzGF.get(str);
    }

    @Override
    public zzhf zzZ(String str) {
        return (zzhf) this.zzGE.get(str);
    }

    @Override
    public void zzb(zzha zzhaVar) {
        synchronized (this.zzrJ) {
            this.zzGA = zzhaVar;
        }
    }

    @Override
    public zzfa zzbF() {
        return this.zzGy;
    }

    @Override
    public String zzfS() {
        return "3";
    }

    @Override
    public zzgs zzfT() {
        return this.zzGx;
    }

    @Override
    public View zzfU() {
        return this.zzGz;
    }

    @Override
    public IObjectWrapper zzfW() {
        return com.google.android.gms.dynamic.zzd.zzA(this.zzGA.getContext().getApplicationContext());
    }

    @Override
    public boolean zzj(IObjectWrapper iObjectWrapper) {
        if (this.zzGA == null) {
            zzqf.e("Attempt to call renderVideoInMediaView before ad initialized.");
            return false;
        }
        if (this.zzGz == null) {
            return false;
        }
        1 r1 = new 1();
        this.zzGA.zza((FrameLayout) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper), r1);
        return true;
    }
}
