package com.google.android.gms.ads.internal.overlay;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqw;
import java.util.HashMap;

@zzme
public class zzl extends FrameLayout implements zzi {
    private final zzqw zzIs;
    private String zzIx;
    private final FrameLayout zzNT;
    private final zzgl zzNU;
    private final zzaa zzNV;
    private final long zzNW;

    @Nullable
    private zzj zzNX;
    private boolean zzNY;
    private boolean zzNZ;
    private boolean zzOa;
    private boolean zzOb;
    private long zzOc;
    private long zzOd;
    private Bitmap zzOe;
    private ImageView zzOf;
    private boolean zzOg;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzl.zza(zzl.this, "surfaceCreated", new String[0]);
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            zzl.zza(zzl.this, "surfaceDestroyed", new String[0]);
        }
    }

    public zzl(Context context, zzqw zzqwVar, int i, boolean z, zzgl zzglVar) {
        super(context);
        this.zzIs = zzqwVar;
        this.zzNU = zzglVar;
        this.zzNT = new FrameLayout(context);
        addView(this.zzNT, new FrameLayout.LayoutParams(-1, -1));
        com.google.android.gms.common.internal.zzc.zzt(zzqwVar.zzby());
        this.zzNX = zzqwVar.zzby().zzsN.zza(context, zzqwVar, i, z, zzglVar);
        if (this.zzNX != null) {
            this.zzNT.addView(this.zzNX, new FrameLayout.LayoutParams(-1, -1, 17));
            if (((Boolean) zzgd.zzBG.get()).booleanValue()) {
                zzic();
            }
        }
        this.zzOf = new ImageView(context);
        this.zzNW = ((Long) zzgd.zzBK.get()).longValue();
        this.zzOb = ((Boolean) zzgd.zzBI.get()).booleanValue();
        if (this.zzNU != null) {
            this.zzNU.zzh("spinner_used", this.zzOb ? "1" : "0");
        }
        this.zzNV = new zzaa(this);
        if (this.zzNX != null) {
            this.zzNX.zza(this);
        }
        if (this.zzNX == null) {
            zzl("AdVideoUnderlay Error", "Allocating player failed.");
        }
    }

    static void zza(zzl zzlVar, String str, String[] strArr) {
        zzlVar.zza(str, strArr);
    }

    private void zza(String str, String... strArr) {
        HashMap map = new HashMap();
        map.put("event", str);
        int length = strArr.length;
        int i = 0;
        String str2 = null;
        while (i < length) {
            String str3 = strArr[i];
            if (str2 != null) {
                map.put(str2, str3);
                str3 = null;
            }
            i++;
            str2 = str3;
        }
        this.zzIs.zza("onVideoEvent", map);
    }

    private void zzh(int i, int i2) {
        if (this.zzOb) {
            int iMax = Math.max(i / ((Integer) zzgd.zzBJ.get()).intValue(), 1);
            int iMax2 = Math.max(i2 / ((Integer) zzgd.zzBJ.get()).intValue(), 1);
            if (this.zzOe != null && this.zzOe.getWidth() == iMax && this.zzOe.getHeight() == iMax2) {
                return;
            }
            this.zzOe = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.zzOg = false;
        }
    }

    public static void zzi(zzqw zzqwVar) {
        HashMap map = new HashMap();
        map.put("event", "no_video_view");
        zzqwVar.zza("onVideoEvent", map);
    }

    @TargetApi(14)
    private void zzie() {
        if (this.zzOe == null) {
            return;
        }
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
        if (this.zzNX.getBitmap(this.zzOe) != null) {
            this.zzOg = true;
        }
        long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - jElapsedRealtime;
        if (zzpk.zzkI()) {
            zzpk.v(new StringBuilder(46).append("Spinner frame grab took ").append(jElapsedRealtime2).append("ms").toString());
        }
        if (jElapsedRealtime2 > this.zzNW) {
            zzpk.zzbh("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.zzOb = false;
            this.zzOe = null;
            if (this.zzNU != null) {
                this.zzNU.zzh("spinner_jank", Long.toString(jElapsedRealtime2));
            }
        }
    }

    private void zzif() {
        if (!this.zzOg || this.zzOe == null || zzih()) {
            return;
        }
        this.zzOf.setImageBitmap(this.zzOe);
        this.zzOf.invalidate();
        this.zzNT.addView(this.zzOf, new FrameLayout.LayoutParams(-1, -1));
        this.zzNT.bringChildToFront(this.zzOf);
    }

    private void zzig() {
        if (zzih()) {
            this.zzNT.removeView(this.zzOf);
        }
    }

    private boolean zzih() {
        return this.zzOf.getParent() != null;
    }

    private void zzii() {
        if (this.zzIs.zzlr() == null || this.zzNZ) {
            return;
        }
        this.zzOa = (this.zzIs.zzlr().getWindow().getAttributes().flags & 128) != 0;
        if (this.zzOa) {
            return;
        }
        this.zzIs.zzlr().getWindow().addFlags(128);
        this.zzNZ = true;
    }

    private void zzij() {
        if (this.zzIs.zzlr() == null || !this.zzNZ || this.zzOa) {
            return;
        }
        this.zzIs.zzlr().getWindow().clearFlags(128);
        this.zzNZ = false;
    }

    public void destroy() {
        this.zzNV.pause();
        if (this.zzNX != null) {
            this.zzNX.stop();
        }
        zzij();
    }

    @Override
    public void onPaused() {
        zza("pause", new String[0]);
        zzij();
        this.zzNY = false;
    }

    public void pause() {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.pause();
    }

    public void play() {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.play();
    }

    public void seekTo(int i) {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.seekTo(i);
    }

    public void zza(float f, float f2) {
        if (this.zzNX != null) {
            this.zzNX.zza(f, f2);
        }
    }

    public void zzaC(String str) {
        this.zzIx = str;
    }

    public void zzb(float f) {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.zzb(f);
    }

    public void zzd(int i, int i2, int i3, int i4) {
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.zzNT.setLayoutParams(layoutParams);
        requestLayout();
    }

    @TargetApi(14)
    public void zzf(MotionEvent motionEvent) {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.dispatchTouchEvent(motionEvent);
    }

    @Override
    public void zzg(int i, int i2) {
        zzh(i, i2);
    }

    @Override
    public void zzhT() {
        this.zzNV.resume();
        zzpo.zzXC.post(new 1());
    }

    @Override
    public void zzhU() {
        if (this.zzNX != null && this.zzOd == 0) {
            zza("canplaythrough", "duration", String.valueOf(this.zzNX.getDuration() / 1000.0f), "videoWidth", String.valueOf(this.zzNX.getVideoWidth()), "videoHeight", String.valueOf(this.zzNX.getVideoHeight()));
        }
    }

    @Override
    public void zzhV() {
        zzii();
        this.zzNY = true;
    }

    @Override
    public void zzhW() {
        zza("ended", new String[0]);
        zzij();
    }

    @Override
    public void zzhX() {
        zzif();
        this.zzNV.pause();
        this.zzOd = this.zzOc;
        zzpo.zzXC.post(new 2());
    }

    @Override
    public void zzhY() {
        if (this.zzNY) {
            zzig();
        }
        zzie();
    }

    public void zzhZ() {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.zzhZ();
    }

    public void zzia() {
        if (this.zzNX == null) {
            return;
        }
        this.zzNX.zzia();
    }

    public void zzib() {
        if (this.zzNX == null) {
            return;
        }
        if (TextUtils.isEmpty(this.zzIx)) {
            zza("no_src", new String[0]);
        } else {
            this.zzNX.setVideoPath(this.zzIx);
        }
    }

    @TargetApi(14)
    public void zzic() {
        if (this.zzNX == null) {
            return;
        }
        TextView textView = new TextView(this.zzNX.getContext());
        String strValueOf = String.valueOf(this.zzNX.zzhy());
        textView.setText(strValueOf.length() != 0 ? "AdMob - ".concat(strValueOf) : new String("AdMob - "));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        this.zzNT.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        this.zzNT.bringChildToFront(textView);
    }

    void zzid() {
        if (this.zzNX == null) {
            return;
        }
        long currentPosition = this.zzNX.getCurrentPosition();
        if (this.zzOc == currentPosition || currentPosition <= 0) {
            return;
        }
        zza("timeupdate", "time", String.valueOf(currentPosition / 1000.0f));
        this.zzOc = currentPosition;
    }

    @Override
    public void zzl(String str, @Nullable String str2) {
        zza("error", "what", str, "extra", str2);
    }
}
