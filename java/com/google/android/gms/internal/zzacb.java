package com.google.android.gms.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

public final class zzacb extends Drawable implements Drawable.Callback {
    private int mFrom;
    private int zzaED;
    private int zzaEE;
    private int zzaEF;
    private int zzaEG;
    private int zzaEH;
    private boolean zzaEI;
    private zzb zzaEJ;
    private Drawable zzaEK;
    private Drawable zzaEL;
    private boolean zzaEM;
    private boolean zzaEN;
    private boolean zzaEO;
    private int zzaEP;
    private boolean zzaEy;
    private long zzafe;

    private static final class zza extends Drawable {
        private static final zza zzaEQ = new zza();
        private static final zza zzaER = new zza(null);

        private static final class zza extends Drawable.ConstantState {
            private zza() {
            }

            zza(1 r1) {
                this();
            }

            @Override
            public int getChangingConfigurations() {
                return 0;
            }

            @Override
            public Drawable newDrawable() {
                return zza.zzxt();
            }
        }

        private zza() {
        }

        static zza zzxt() {
            return zzaEQ;
        }

        @Override
        public void draw(Canvas canvas) {
        }

        @Override
        public Drawable.ConstantState getConstantState() {
            return zzaER;
        }

        @Override
        public int getOpacity() {
            return -2;
        }

        @Override
        public void setAlpha(int i) {
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    static final class zzb extends Drawable.ConstantState {
        int mChangingConfigurations;
        int zzaES;

        zzb(zzb zzbVar) {
            if (zzbVar != null) {
                this.mChangingConfigurations = zzbVar.mChangingConfigurations;
                this.zzaES = zzbVar.zzaES;
            }
        }

        @Override
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override
        public Drawable newDrawable() {
            return new zzacb(this);
        }
    }

    public zzacb(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? zza.zzxt() : drawable;
        this.zzaEK = drawable;
        drawable.setCallback(this);
        this.zzaEJ.zzaES |= drawable.getChangingConfigurations();
        drawable2 = drawable2 == null ? zza.zzxt() : drawable2;
        this.zzaEL = drawable2;
        drawable2.setCallback(this);
        this.zzaEJ.zzaES |= drawable2.getChangingConfigurations();
    }

    zzacb(zzb zzbVar) {
        this.zzaED = 0;
        this.zzaEF = 255;
        this.zzaEH = 0;
        this.zzaEy = true;
        this.zzaEJ = new zzb(zzbVar);
    }

    public boolean canConstantState() {
        if (!this.zzaEM) {
            this.zzaEN = (this.zzaEK.getConstantState() == null || this.zzaEL.getConstantState() == null) ? false : true;
            this.zzaEM = true;
        }
        return this.zzaEN;
    }

    @Override
    public void draw(Canvas canvas) {
        boolean z = false;
        switch (this.zzaED) {
            case 1:
                this.zzafe = SystemClock.uptimeMillis();
                this.zzaED = 2;
                break;
            case 2:
                if (this.zzafe >= 0) {
                    float fUptimeMillis = (SystemClock.uptimeMillis() - this.zzafe) / this.zzaEG;
                    z = fUptimeMillis >= 1.0f;
                    if (z) {
                        this.zzaED = 0;
                    }
                    this.zzaEH = (int) ((Math.min(fUptimeMillis, 1.0f) * (this.zzaEE + 0)) + 0.0f);
                    break;
                }
            default:
                z = z;
                break;
        }
        int i = this.zzaEH;
        boolean z2 = this.zzaEy;
        Drawable drawable = this.zzaEK;
        Drawable drawable2 = this.zzaEL;
        if (z) {
            if (!z2 || i == 0) {
                drawable.draw(canvas);
            }
            if (i == this.zzaEF) {
                drawable2.setAlpha(this.zzaEF);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z2) {
            drawable.setAlpha(this.zzaEF - i);
        }
        drawable.draw(canvas);
        if (z2) {
            drawable.setAlpha(this.zzaEF);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.zzaEF);
        }
        invalidateSelf();
    }

    @Override
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.zzaEJ.mChangingConfigurations | this.zzaEJ.zzaES;
    }

    @Override
    public Drawable.ConstantState getConstantState() {
        if (!canConstantState()) {
            return null;
        }
        this.zzaEJ.mChangingConfigurations = getChangingConfigurations();
        return this.zzaEJ;
    }

    @Override
    public int getIntrinsicHeight() {
        return Math.max(this.zzaEK.getIntrinsicHeight(), this.zzaEL.getIntrinsicHeight());
    }

    @Override
    public int getIntrinsicWidth() {
        return Math.max(this.zzaEK.getIntrinsicWidth(), this.zzaEL.getIntrinsicWidth());
    }

    @Override
    public int getOpacity() {
        if (!this.zzaEO) {
            this.zzaEP = Drawable.resolveOpacity(this.zzaEK.getOpacity(), this.zzaEL.getOpacity());
            this.zzaEO = true;
        }
        return this.zzaEP;
    }

    @Override
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override
    public Drawable mutate() {
        if (!this.zzaEI && super.mutate() == this) {
            if (!canConstantState()) {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
            this.zzaEK.mutate();
            this.zzaEL.mutate();
            this.zzaEI = true;
        }
        return this;
    }

    @Override
    protected void onBoundsChange(Rect rect) {
        this.zzaEK.setBounds(rect);
        this.zzaEL.setBounds(rect);
    }

    @Override
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override
    public void setAlpha(int i) {
        if (this.zzaEH == this.zzaEF) {
            this.zzaEH = i;
        }
        this.zzaEF = i;
        invalidateSelf();
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
        this.zzaEK.setColorFilter(colorFilter);
        this.zzaEL.setColorFilter(colorFilter);
    }

    public void startTransition(int i) {
        this.mFrom = 0;
        this.zzaEE = this.zzaEF;
        this.zzaEH = 0;
        this.zzaEG = i;
        this.zzaED = 1;
        invalidateSelf();
    }

    @Override
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public Drawable zzxs() {
        return this.zzaEL;
    }
}
