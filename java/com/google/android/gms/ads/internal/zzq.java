package com.google.android.gms.ads.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzey;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzod;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpr;
import com.google.android.gms.internal.zzqh;

@zzme
public class zzq extends zzey.zza {
    private static final Object zztX = new Object();

    @Nullable
    private static zzq zztY;
    private final Context mContext;
    private boolean zzua;
    private zzqh zzuc;
    private final Object zzrJ = new Object();
    private float zzub = -1.0f;
    private boolean zztZ = false;

    class 1 implements Runnable {
        final Runnable zzud;

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                zzod.zza(zzq.zza(zzq.this), 1.this.zzud);
            }
        }

        1(Runnable runnable) {
            this.zzud = runnable;
        }

        @Override
        public void run() {
            zzw.zzcM().runOnUiThread(new 1());
        }
    }

    zzq(Context context, zzqh zzqhVar) {
        this.mContext = context;
        this.zzuc = zzqhVar;
    }

    static Context zza(zzq zzqVar) {
        return zzqVar.mContext;
    }

    public static zzq zza(Context context, zzqh zzqhVar) {
        zzq zzqVar;
        synchronized (zztX) {
            if (zztY == null) {
                zztY = new zzq(context.getApplicationContext(), zzqhVar);
            }
            zzqVar = zztY;
        }
        return zzqVar;
    }

    @Nullable
    public static zzq zzcp() {
        zzq zzqVar;
        synchronized (zztX) {
            zzqVar = zztY;
        }
        return zzqVar;
    }

    @Override
    public void initialize() {
        synchronized (zztX) {
            if (this.zztZ) {
                zzpk.zzbh("Mobile ads is initialized already.");
                return;
            }
            this.zztZ = true;
            zzgd.initialize(this.mContext);
            zzw.zzcQ().zzc(this.mContext, this.zzuc);
            zzw.zzcR().initialize(this.mContext);
        }
    }

    @Override
    public void setAppMuted(boolean z) {
        synchronized (this.zzrJ) {
            this.zzua = z;
        }
    }

    @Override
    public void setAppVolume(float f) {
        synchronized (this.zzrJ) {
            this.zzub = f;
        }
    }

    @Override
    public void zzb(IObjectWrapper iObjectWrapper, String str) {
        if (iObjectWrapper == null) {
            zzpk.e("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
        if (context == null) {
            zzpk.e("Context is null. Failed to open debug menu.");
            return;
        }
        zzpr zzprVarZzh = zzh(context);
        zzprVarZzh.setAdUnitId(str);
        zzprVarZzh.zzba(this.zzuc.zzba);
        zzprVarZzh.showDialog();
    }

    @Override
    public void zzc(String str, IObjectWrapper iObjectWrapper) {
        1 r0;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzgd.initialize(this.mContext);
        boolean zBooleanValue = ((Boolean) zzgd.zzEJ.get()).booleanValue() | ((Boolean) zzgd.zzCN.get()).booleanValue();
        if (((Boolean) zzgd.zzCN.get()).booleanValue()) {
            r0 = new 1((Runnable) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper));
            z = true;
        } else {
            r0 = null;
            z = zBooleanValue;
        }
        if (z) {
            zzw.zzdi().zza(this.mContext, this.zzuc, str, r0);
        }
    }

    public float zzcq() {
        float f;
        synchronized (this.zzrJ) {
            f = this.zzub;
        }
        return f;
    }

    public boolean zzcr() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzub >= 0.0f;
        }
        return z;
    }

    public boolean zzcs() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzua;
        }
        return z;
    }

    zzpr zzh(Context context) {
        return new zzpr(context);
    }

    @Override
    public void zzy(String str) {
        zzgd.initialize(this.mContext);
        if (TextUtils.isEmpty(str) || !((Boolean) zzgd.zzEJ.get()).booleanValue()) {
            return;
        }
        zzw.zzdi().zza(this.mContext, this.zzuc, str, (Runnable) null);
    }
}
