package com.google.android.gms.internal;

import android.content.Context;
import android.view.ViewTreeObserver;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzqx;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

@zzme
public class zzly {
    private final Context mContext;
    private final com.google.android.gms.ads.internal.zzs zzGJ;
    private final zzaw zzGP;
    private final zzpb.zza zzPR;
    private ViewTreeObserver.OnGlobalLayoutListener zzQV;
    private ViewTreeObserver.OnScrollChangedListener zzQW;
    private final zzgl zzsn;
    private final Object zzrJ = new Object();
    private int zzvR = -1;
    private int zzvS = -1;
    private zzpz zzvT = new zzpz(200);

    class 1 implements Runnable {
        final JSONObject zzQX;
        final zzqj zzQY;

        class 1 implements zzqx.zzb {
            final zzqw zztS;

            1(zzqw zzqwVar) {
                this.zztS = zzqwVar;
            }

            @Override
            public void zzk(zzqw zzqwVar) {
                this.zztS.zza("google.afma.nativeAds.renderVideo", 1.this.zzQX);
            }
        }

        class 2 implements zzqx.zza {
            2() {
            }

            @Override
            public void zza(zzqw zzqwVar, boolean z) {
                zzly.zza(zzly.this).zzcw();
                1.this.zzQY.zzh(zzqwVar);
            }
        }

        1(JSONObject jSONObject, zzqj zzqjVar) {
            this.zzQX = jSONObject;
            this.zzQY = zzqjVar;
        }

        @Override
        public void run() {
            try {
                zzqw zzqwVarZzjj = zzly.this.zzjj();
                zzly.zza(zzly.this).zzc(zzqwVarZzjj);
                WeakReference weakReference = new WeakReference(zzqwVarZzjj);
                zzqwVarZzjj.zzlv().zza(zzly.zza(zzly.this, weakReference), zzly.zzb(zzly.this, weakReference));
                zzly.zza(zzly.this, zzqwVarZzjj);
                zzqwVarZzjj.zzlv().zza(new 1(zzqwVarZzjj));
                zzqwVarZzjj.zzlv().zza(new 2());
                zzqwVarZzjj.loadUrl((String) zzgd.zzEl.get());
            } catch (Exception e) {
                zzpk.zzc("Exception occurred while getting video view", e);
                this.zzQY.zzh(null);
            }
        }
    }

    class 2 implements zzid {
        2() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            zzly.zza(zzly.this).zzct();
        }
    }

    class 3 implements ViewTreeObserver.OnGlobalLayoutListener {
        final WeakReference zzRb;

        3(WeakReference weakReference) {
            this.zzRb = weakReference;
        }

        @Override
        public void onGlobalLayout() {
            zzly.zza(zzly.this, this.zzRb, false);
        }
    }

    class 4 implements ViewTreeObserver.OnScrollChangedListener {
        final WeakReference zzRb;

        4(WeakReference weakReference) {
            this.zzRb = weakReference;
        }

        @Override
        public void onScrollChanged() {
            zzly.zza(zzly.this, this.zzRb, true);
        }
    }

    public zzly(Context context, zzaw zzawVar, zzpb.zza zzaVar, zzgl zzglVar, com.google.android.gms.ads.internal.zzs zzsVar) {
        this.mContext = context;
        this.zzGP = zzawVar;
        this.zzPR = zzaVar;
        this.zzsn = zzglVar;
        this.zzGJ = zzsVar;
    }

    static ViewTreeObserver.OnGlobalLayoutListener zza(zzly zzlyVar, WeakReference weakReference) {
        return zzlyVar.zza(weakReference);
    }

    private ViewTreeObserver.OnGlobalLayoutListener zza(WeakReference weakReference) {
        if (this.zzQV == null) {
            this.zzQV = new 3(weakReference);
        }
        return this.zzQV;
    }

    static com.google.android.gms.ads.internal.zzs zza(zzly zzlyVar) {
        return zzlyVar.zzGJ;
    }

    static void zza(zzly zzlyVar, zzqw zzqwVar) {
        zzlyVar.zzj(zzqwVar);
    }

    static void zza(zzly zzlyVar, WeakReference weakReference, boolean z) {
        zzlyVar.zza(weakReference, z);
    }

    private void zza(WeakReference weakReference, boolean z) {
        zzqw zzqwVar;
        if (weakReference == null || (zzqwVar = (zzqw) weakReference.get()) == null || zzqwVar.getView() == null) {
            return;
        }
        if (!z || this.zzvT.tryAcquire()) {
            int[] iArr = new int[2];
            zzqwVar.getView().getLocationOnScreen(iArr);
            int iZzc = zzel.zzeT().zzc(this.mContext, iArr[0]);
            int iZzc2 = zzel.zzeT().zzc(this.mContext, iArr[1]);
            synchronized (this.zzrJ) {
                if (this.zzvR != iZzc || this.zzvS != iZzc2) {
                    this.zzvR = iZzc;
                    this.zzvS = iZzc2;
                    zzqwVar.zzlv().zza(this.zzvR, this.zzvS, !z);
                }
            }
        }
    }

    static ViewTreeObserver.OnScrollChangedListener zzb(zzly zzlyVar, WeakReference weakReference) {
        return zzlyVar.zzb(weakReference);
    }

    private ViewTreeObserver.OnScrollChangedListener zzb(WeakReference weakReference) {
        if (this.zzQW == null) {
            this.zzQW = new 4(weakReference);
        }
        return this.zzQW;
    }

    private void zzj(zzqw zzqwVar) {
        zzqx zzqxVarZzlv = zzqwVar.zzlv();
        zzqxVarZzlv.zza("/video", zzic.zzHQ);
        zzqxVarZzlv.zza("/videoMeta", zzic.zzHR);
        zzqxVarZzlv.zza("/precache", zzic.zzHT);
        zzqxVarZzlv.zza("/delayPageLoaded", zzic.zzHW);
        zzqxVarZzlv.zza("/instrument", zzic.zzHU);
        zzqxVarZzlv.zza("/log", zzic.zzHL);
        zzqxVarZzlv.zza("/videoClicked", zzic.zzHM);
        zzqxVarZzlv.zza("/trackActiveViewUnit", new 2());
    }

    public zzqm zze(JSONObject jSONObject) {
        zzqj zzqjVar = new zzqj();
        com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1(jSONObject, zzqjVar));
        return zzqjVar;
    }

    zzqw zzjj() {
        return com.google.android.gms.ads.internal.zzw.zzcN().zza(this.mContext, zzeg.zzk(this.mContext), false, false, this.zzGP, this.zzPR.zzTi.zzvn, this.zzsn, null, this.zzGJ.zzby());
    }
}
