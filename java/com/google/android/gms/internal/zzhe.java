package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Point;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.ads.formats.AdChoicesView;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzhh;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzhe extends zzhh.zza implements View.OnClickListener, View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    static final String[] zzHf = {"2011", "1009"};

    @Nullable
    zzha zzGA;
    private final FrameLayout zzHg;

    @Nullable
    View zzHi;

    @Nullable
    FrameLayout zzrY;
    private final Object zzrJ = new Object();
    Map zzHh = new HashMap();
    boolean zzHj = false;
    Point zzHk = new Point();
    Point zzHl = new Point();
    WeakReference zzHm = new WeakReference(null);

    class 1 implements Runnable {
        final zzhb zzHn;

        1(zzhb zzhbVar) {
            this.zzHn = zzhbVar;
        }

        @Override
        public void run() {
            zzqw zzqwVarZzgb = this.zzHn.zzgb();
            if (zzqwVarZzgb != null && zzhe.this.zzrY != null) {
                zzhe.this.zzrY.addView(zzqwVarZzgb.getView());
            }
            if (this.zzHn instanceof zzgz) {
                return;
            }
            zzhe.zza(zzhe.this, this.zzHn);
        }
    }

    class 2 implements zzgy {
        final View zzHp;

        2(View view) {
            this.zzHp = view;
        }

        @Override
        public void zzc(MotionEvent motionEvent) {
            zzhe.this.onTouch(null, motionEvent);
        }

        @Override
        public void zzfX() {
            zzhe.this.onClick(this.zzHp);
        }
    }

    public zzhe(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.zzHg = frameLayout;
        this.zzrY = frameLayout2;
        com.google.android.gms.ads.internal.zzw.zzdk().zza((View) this.zzHg, (ViewTreeObserver.OnGlobalLayoutListener) this);
        com.google.android.gms.ads.internal.zzw.zzdk().zza((View) this.zzHg, (ViewTreeObserver.OnScrollChangedListener) this);
        this.zzHg.setOnTouchListener(this);
        this.zzHg.setOnClickListener(this);
        zzgd.initialize(this.zzHg.getContext());
    }

    private void zza(zzhb zzhbVar) {
        ViewGroup viewGroup = null;
        boolean zZzfY = zzhbVar.zzfY();
        if (zZzfY && this.zzHh != null) {
            WeakReference weakReference = (WeakReference) this.zzHh.get("1098");
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            }
        }
        boolean z = zZzfY && viewGroup != null;
        this.zzHi = zza(zzhbVar, z);
        if (this.zzHi == null) {
            return;
        }
        if (this.zzHh != null) {
            this.zzHh.put("1007", new WeakReference(this.zzHi));
        }
        if (z) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.zzHi);
            return;
        }
        AdChoicesView adChoicesViewZzp = zzp(zzhbVar.getContext());
        adChoicesViewZzp.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        adChoicesViewZzp.addView(this.zzHi);
        if (this.zzrY != null) {
            this.zzrY.addView(adChoicesViewZzp);
        }
    }

    static void zza(zzhe zzheVar, zzhb zzhbVar) {
        zzheVar.zzb(zzhbVar);
    }

    private void zzb(zzhb zzhbVar) {
        synchronized (this.zzrJ) {
            View viewZzgk = zzgk();
            if (viewZzgk instanceof FrameLayout) {
                zzhbVar.zza(viewZzgk, new 2(viewZzgk));
            } else {
                zzhbVar.zzgd();
            }
        }
    }

    private View zzgk() {
        if (this.zzHh == null) {
            return null;
        }
        for (String str : zzHf) {
            WeakReference weakReference = (WeakReference) this.zzHh.get(str);
            if (weakReference != null) {
                return (View) weakReference.get();
            }
        }
        return null;
    }

    @Override
    public void destroy() {
        synchronized (this.zzrJ) {
            if (this.zzrY != null) {
                this.zzrY.removeAllViews();
            }
            this.zzrY = null;
            this.zzHh = null;
            this.zzHi = null;
            this.zzGA = null;
            this.zzHk = null;
            this.zzHl = null;
            this.zzHm = null;
        }
    }

    int getMeasuredHeight() {
        return this.zzHg.getMeasuredHeight();
    }

    int getMeasuredWidth() {
        return this.zzHg.getMeasuredWidth();
    }

    @Override
    public void onClick(View view) {
        synchronized (this.zzrJ) {
            if (this.zzGA == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", zzC(this.zzHk.x));
                jSONObject.put("y", zzC(this.zzHk.y));
                jSONObject.put("start_x", zzC(this.zzHl.x));
                jSONObject.put("start_y", zzC(this.zzHl.y));
            } catch (JSONException e) {
                zzpk.zzbh("Unable to get click location");
            }
            if (this.zzHi == null || !this.zzHi.equals(view)) {
                this.zzGA.zza(view, this.zzHh, jSONObject, this.zzHg);
            } else if (!(this.zzGA instanceof zzgz)) {
                this.zzGA.zza(view, "1007", jSONObject, this.zzHh, this.zzHg);
            } else if (((zzgz) this.zzGA).zzga() != null) {
                ((zzgz) this.zzGA).zzga().zza(view, "1007", jSONObject, this.zzHh, this.zzHg);
            }
        }
    }

    @Override
    public void onGlobalLayout() {
        synchronized (this.zzrJ) {
            if (this.zzHj) {
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0 && this.zzrY != null) {
                    this.zzrY.setLayoutParams(new FrameLayout.LayoutParams(measuredWidth, measuredHeight));
                    this.zzHj = false;
                }
            }
            if (this.zzGA != null) {
                this.zzGA.zzd(this.zzHg, this.zzHh);
            }
        }
    }

    @Override
    public void onScrollChanged() {
        synchronized (this.zzrJ) {
            if (this.zzGA != null) {
                this.zzGA.zzd(this.zzHg, this.zzHh);
            }
        }
    }

    @Override
    public boolean onTouch(View view, MotionEvent motionEvent) {
        synchronized (this.zzrJ) {
            if (this.zzGA != null) {
                Point pointZze = zze(motionEvent);
                this.zzHk = pointZze;
                if (motionEvent.getAction() == 0) {
                    this.zzHl = pointZze;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setLocation(pointZze.x, pointZze.y);
                this.zzGA.zzd(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        return false;
    }

    int zzC(int i) {
        return zzel.zzeT().zzc(this.zzGA.getContext(), i);
    }

    @Override
    public IObjectWrapper zzU(String str) {
        synchronized (this.zzrJ) {
            if (this.zzHh == null) {
                return null;
            }
            WeakReference weakReference = (WeakReference) this.zzHh.get(str);
            return com.google.android.gms.dynamic.zzd.zzA(weakReference != null ? (View) weakReference.get() : null);
        }
    }

    @Nullable
    View zza(zzhb zzhbVar, boolean z) {
        return zzhbVar.zza(this, z);
    }

    @Override
    public void zzb(IObjectWrapper iObjectWrapper, int i) {
        zzcy zzcyVar;
        if (!com.google.android.gms.ads.internal.zzw.zzdl().zzjS() || (zzcyVar = (zzcy) this.zzHm.get()) == null) {
            return;
        }
        zzcyVar.zzdY();
    }

    @Override
    public void zzd(String str, IObjectWrapper iObjectWrapper) {
        View view = (View) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
        synchronized (this.zzrJ) {
            if (this.zzHh == null) {
                return;
            }
            if (view == null) {
                this.zzHh.remove(str);
            } else {
                this.zzHh.put(str, new WeakReference(view));
                if ("1098".equals(str)) {
                    return;
                }
                view.setOnTouchListener(this);
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    Point zze(MotionEvent motionEvent) {
        this.zzHg.getLocationOnScreen(new int[2]);
        return new Point((int) (motionEvent.getRawX() - r0[0]), (int) (motionEvent.getRawY() - r0[1]));
    }

    @Override
    public void zze(IObjectWrapper iObjectWrapper) {
        synchronized (this.zzrJ) {
            zzj(null);
            Object objZzF = com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper);
            if (!(objZzF instanceof zzhb)) {
                zzpk.zzbh("Not an instance of native engine. This is most likely a transient error");
                return;
            }
            if (this.zzrY != null) {
                this.zzrY.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
                this.zzHg.requestLayout();
            }
            this.zzHj = true;
            zzhb zzhbVar = (zzhb) objZzF;
            if (this.zzGA != null && ((Boolean) zzgd.zzEp.get()).booleanValue()) {
                this.zzGA.zzc(this.zzHg, this.zzHh);
            }
            zzgj();
            if ((this.zzGA instanceof zzgz) && ((zzgz) this.zzGA).zzfZ()) {
                ((zzgz) this.zzGA).zzc(zzhbVar);
            } else {
                this.zzGA = zzhbVar;
                if (zzhbVar instanceof zzgz) {
                    ((zzgz) zzhbVar).zzc(null);
                }
            }
            if (((Boolean) zzgd.zzEp.get()).booleanValue()) {
                this.zzrY.setClickable(false);
            }
            this.zzrY.removeAllViews();
            zza(zzhbVar);
            zzhbVar.zza(this.zzHg, this.zzHh, this, this);
            zzpo.zzXC.post(new 1(zzhbVar));
            zzj(this.zzHg);
            zzgi();
        }
    }

    void zzgi() {
        if (this.zzGA instanceof zzhb) {
            zzhb zzhbVar = (zzhb) this.zzGA;
            if (!com.google.android.gms.ads.internal.zzw.zzdl().zzjS() || zzhbVar == null || zzhbVar.getContext() == null) {
                return;
            }
            zzcy zzcyVar = (zzcy) this.zzHm.get();
            if (zzcyVar == null) {
                zzcyVar = new zzcy(this.zzHg.getContext(), this.zzHg);
                this.zzHm = new WeakReference(zzcyVar);
            }
            zzcyVar.zza(zzhbVar.zzgg());
        }
    }

    void zzgj() {
        if (this.zzGA instanceof zzhb) {
            zzhb zzhbVar = (zzhb) this.zzGA;
            if (!com.google.android.gms.ads.internal.zzw.zzdl().zzjS() || zzhbVar == null || zzhbVar.getContext() == null) {
                return;
            }
            zzov zzovVarZzgg = zzhbVar.zzgg();
            if (zzovVarZzgg != null) {
                zzovVarZzgg.zzC(false);
            }
            zzcy zzcyVar = (zzcy) this.zzHm.get();
            if (zzcyVar == null || zzovVarZzgg == null) {
                return;
            }
            zzcyVar.zzb(zzovVarZzgg);
        }
    }

    void zzj(@Nullable View view) {
        if (this.zzGA != null) {
            zzha zzhaVarZzga = this.zzGA instanceof zzgz ? ((zzgz) this.zzGA).zzga() : this.zzGA;
            if (zzhaVarZzga != null) {
                zzhaVarZzga.zzj(view);
            }
        }
    }

    AdChoicesView zzp(Context context) {
        return new AdChoicesView(context);
    }
}
