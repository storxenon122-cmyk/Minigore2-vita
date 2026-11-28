package com.google.android.gms.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdSize;
import java.util.Map;
import java.util.Set;

@zzme
public class zzkr extends zzkw {
    static final Set zzLY = com.google.android.gms.common.util.zzf.zzc("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
    private final zzqw zzIs;
    private final Activity zzLO;
    private String zzLZ;
    private boolean zzMa;
    private int zzMb;
    private int zzMc;
    private int zzMd;
    private int zzMe;
    private ImageView zzMf;
    private LinearLayout zzMg;
    private zzkx zzMh;
    private PopupWindow zzMi;
    private RelativeLayout zzMj;
    private ViewGroup zzMk;
    private int zzrC;
    private int zzrD;
    private final Object zzrJ;
    private zzeg zzus;

    class 1 implements View.OnClickListener {
        1() {
        }

        @Override
        public void onClick(View view) {
            zzkr.this.zzs(true);
        }
    }

    public zzkr(zzqw zzqwVar, zzkx zzkxVar) {
        super(zzqwVar, "resize");
        this.zzLZ = "top-right";
        this.zzMa = true;
        this.zzMb = 0;
        this.zzMc = 0;
        this.zzrD = -1;
        this.zzMd = 0;
        this.zzMe = 0;
        this.zzrC = -1;
        this.zzrJ = new Object();
        this.zzIs = zzqwVar;
        this.zzLO = zzqwVar.zzlr();
        this.zzMh = zzkxVar;
    }

    private int[] zzhl() {
        if (!zzhn()) {
            return null;
        }
        if (this.zzMa) {
            return new int[]{this.zzMb + this.zzMd, this.zzMc + this.zzMe};
        }
        int[] iArrZzi = com.google.android.gms.ads.internal.zzw.zzcM().zzi(this.zzLO);
        int[] iArrZzk = com.google.android.gms.ads.internal.zzw.zzcM().zzk(this.zzLO);
        int i = iArrZzi[0];
        int i2 = this.zzMb + this.zzMd;
        int i3 = this.zzMc + this.zzMe;
        if (i2 < 0) {
            i2 = 0;
        } else if (this.zzrC + i2 > i) {
            i2 = i - this.zzrC;
        }
        if (i3 < iArrZzk[0]) {
            i3 = iArrZzk[0];
        } else if (this.zzrD + i3 > iArrZzk[1]) {
            i3 = iArrZzk[1] - this.zzrD;
        }
        return new int[]{i2, i3};
    }

    private void zzj(Map map) {
        if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
            this.zzrC = com.google.android.gms.ads.internal.zzw.zzcM().zzaY((String) map.get("width"));
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
            this.zzrD = com.google.android.gms.ads.internal.zzw.zzcM().zzaY((String) map.get("height"));
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
            this.zzMd = com.google.android.gms.ads.internal.zzw.zzcM().zzaY((String) map.get("offsetX"));
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
            this.zzMe = com.google.android.gms.ads.internal.zzw.zzcM().zzaY((String) map.get("offsetY"));
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
            this.zzMa = Boolean.parseBoolean((String) map.get("allowOffscreen"));
        }
        String str = (String) map.get("customClosePosition");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zzLZ = str;
    }

    public void execute(Map map) {
        RelativeLayout.LayoutParams layoutParams;
        synchronized (this.zzrJ) {
            if (this.zzLO == null) {
                zzaz("Not an activity context. Cannot resize.");
                return;
            }
            if (this.zzIs.zzbC() == null) {
                zzaz("Webview is not yet available, size is not set.");
                return;
            }
            if (this.zzIs.zzbC().zzzz) {
                zzaz("Is interstitial. Cannot resize an interstitial.");
                return;
            }
            if (this.zzIs.zzlz()) {
                zzaz("Cannot resize an expanded banner.");
                return;
            }
            zzj(map);
            if (!zzhk()) {
                zzaz("Invalid width and height options. Cannot resize.");
                return;
            }
            Window window = this.zzLO.getWindow();
            if (window == null || window.getDecorView() == null) {
                zzaz("Activity context is not ready, cannot get window or decor view.");
                return;
            }
            int[] iArrZzhl = zzhl();
            if (iArrZzhl == null) {
                zzaz("Resize location out of screen or close button is not visible.");
                return;
            }
            int iZzb = zzel.zzeT().zzb(this.zzLO, this.zzrC);
            int iZzb2 = zzel.zzeT().zzb(this.zzLO, this.zzrD);
            ViewParent parent = this.zzIs.getView().getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                zzaz("Webview is detached, probably in the middle of a resize or expand.");
                return;
            }
            ((ViewGroup) parent).removeView(this.zzIs.getView());
            if (this.zzMi == null) {
                this.zzMk = (ViewGroup) parent;
                Bitmap bitmapZzp = com.google.android.gms.ads.internal.zzw.zzcM().zzp(this.zzIs.getView());
                this.zzMf = new ImageView(this.zzLO);
                this.zzMf.setImageBitmap(bitmapZzp);
                this.zzus = this.zzIs.zzbC();
                this.zzMk.addView(this.zzMf);
            } else {
                this.zzMi.dismiss();
            }
            this.zzMj = new RelativeLayout(this.zzLO);
            this.zzMj.setBackgroundColor(0);
            this.zzMj.setLayoutParams(new ViewGroup.LayoutParams(iZzb, iZzb2));
            this.zzMi = com.google.android.gms.ads.internal.zzw.zzcM().zza((View) this.zzMj, iZzb, iZzb2, false);
            this.zzMi.setOutsideTouchable(true);
            this.zzMi.setTouchable(true);
            this.zzMi.setClippingEnabled(!this.zzMa);
            this.zzMj.addView(this.zzIs.getView(), -1, -1);
            this.zzMg = new LinearLayout(this.zzLO);
            layoutParams = new RelativeLayout.LayoutParams(zzel.zzeT().zzb(this.zzLO, 50), zzel.zzeT().zzb(this.zzLO, 50));
            switch (this.zzLZ) {
                case "top-left":
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case "top-center":
                    layoutParams.addRule(10);
                    layoutParams.addRule(14);
                    break;
                case "center":
                    layoutParams.addRule(13);
                    break;
                case "bottom-left":
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
                case "bottom-center":
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    break;
                case "bottom-right":
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
                default:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
            }
            this.zzMg.setOnClickListener(new 1());
            this.zzMg.setContentDescription("Close button");
            this.zzMj.addView(this.zzMg, layoutParams);
            try {
                this.zzMi.showAtLocation(window.getDecorView(), 0, zzel.zzeT().zzb(this.zzLO, iArrZzhl[0]), zzel.zzeT().zzb(this.zzLO, iArrZzhl[1]));
                zzc(iArrZzhl[0], iArrZzhl[1]);
                this.zzIs.zza(new zzeg(this.zzLO, new AdSize(this.zzrC, this.zzrD)));
                zzd(iArrZzhl[0], iArrZzhl[1]);
                zzaB("resized");
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(e.getMessage());
                zzaz(strValueOf.length() != 0 ? "Cannot show popup window: ".concat(strValueOf) : new String("Cannot show popup window: "));
                this.zzMj.removeView(this.zzIs.getView());
                if (this.zzMk != null) {
                    this.zzMk.removeView(this.zzMf);
                    this.zzMk.addView(this.zzIs.getView());
                    this.zzIs.zza(this.zzus);
                }
            }
        }
    }

    public void zza(int i, int i2, boolean z) {
        synchronized (this.zzrJ) {
            this.zzMb = i;
            this.zzMc = i2;
            if (this.zzMi != null && z) {
                int[] iArrZzhl = zzhl();
                if (iArrZzhl != null) {
                    this.zzMi.update(zzel.zzeT().zzb(this.zzLO, iArrZzhl[0]), zzel.zzeT().zzb(this.zzLO, iArrZzhl[1]), this.zzMi.getWidth(), this.zzMi.getHeight());
                    zzd(iArrZzhl[0], iArrZzhl[1]);
                } else {
                    zzs(true);
                }
            }
        }
    }

    void zzc(int i, int i2) {
        if (this.zzMh != null) {
            this.zzMh.zza(i, i2, this.zzrC, this.zzrD);
        }
    }

    void zzd(int i, int i2) {
        zzb(i, i2 - com.google.android.gms.ads.internal.zzw.zzcM().zzk(this.zzLO)[0], this.zzrC, this.zzrD);
    }

    public void zze(int i, int i2) {
        this.zzMb = i;
        this.zzMc = i2;
    }

    boolean zzhk() {
        return this.zzrC > -1 && this.zzrD > -1;
    }

    public boolean zzhm() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzMi != null;
        }
        return z;
    }

    boolean zzhn() {
        int i;
        int i2;
        int[] iArrZzi = com.google.android.gms.ads.internal.zzw.zzcM().zzi(this.zzLO);
        int[] iArrZzk = com.google.android.gms.ads.internal.zzw.zzcM().zzk(this.zzLO);
        int i3 = iArrZzi[0];
        int i4 = iArrZzi[1];
        if (this.zzrC < 50 || this.zzrC > i3) {
            zzpk.zzbh("Width is too small or too large.");
            return false;
        }
        if (this.zzrD < 50 || this.zzrD > i4) {
            zzpk.zzbh("Height is too small or too large.");
            return false;
        }
        if (this.zzrD == i4 && this.zzrC == i3) {
            zzpk.zzbh("Cannot resize to a full-screen ad.");
            return false;
        }
        if (this.zzMa) {
            switch (this.zzLZ) {
                case "top-left":
                    i = this.zzMd + this.zzMb;
                    i2 = this.zzMc + this.zzMe;
                    break;
                case "top-center":
                    i = ((this.zzMb + this.zzMd) + (this.zzrC / 2)) - 25;
                    i2 = this.zzMc + this.zzMe;
                    break;
                case "center":
                    i = ((this.zzMb + this.zzMd) + (this.zzrC / 2)) - 25;
                    i2 = ((this.zzMc + this.zzMe) + (this.zzrD / 2)) - 25;
                    break;
                case "bottom-left":
                    i = this.zzMd + this.zzMb;
                    i2 = ((this.zzMc + this.zzMe) + this.zzrD) - 50;
                    break;
                case "bottom-center":
                    i = ((this.zzMb + this.zzMd) + (this.zzrC / 2)) - 25;
                    i2 = ((this.zzMc + this.zzMe) + this.zzrD) - 50;
                    break;
                case "bottom-right":
                    i = ((this.zzMb + this.zzMd) + this.zzrC) - 50;
                    i2 = ((this.zzMc + this.zzMe) + this.zzrD) - 50;
                    break;
                default:
                    i = ((this.zzMb + this.zzMd) + this.zzrC) - 50;
                    i2 = this.zzMc + this.zzMe;
                    break;
            }
            if (i < 0 || i + 50 > i3 || i2 < iArrZzk[0] || i2 + 50 > iArrZzk[1]) {
                return false;
            }
        }
        return true;
    }

    public void zzs(boolean z) {
        synchronized (this.zzrJ) {
            if (this.zzMi != null) {
                this.zzMi.dismiss();
                this.zzMj.removeView(this.zzIs.getView());
                if (this.zzMk != null) {
                    this.zzMk.removeView(this.zzMf);
                    this.zzMk.addView(this.zzIs.getView());
                    this.zzIs.zza(this.zzus);
                }
                if (z) {
                    zzaB("default");
                    if (this.zzMh != null) {
                        this.zzMh.zzcb();
                    }
                }
                this.zzMi = null;
                this.zzMj = null;
                this.zzMk = null;
                this.zzMg = null;
            }
        }
    }
}
