package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzacb;
import com.google.android.gms.internal.zzacc;
import com.google.android.gms.internal.zzacd;
import java.lang.ref.WeakReference;

public abstract class zza {
    final zza zzaEu;
    protected int zzaEw;
    protected int zzaEv = 0;
    protected boolean zzaEx = false;
    private boolean zzaEy = true;
    private boolean zzaEz = false;
    private boolean zzaEA = true;

    static final class zza {
        public final Uri uri;

        public zza(Uri uri) {
            this.uri = uri;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return zzaa.equal(((zza) obj).uri, this.uri);
        }

        public int hashCode() {
            return zzaa.hashCode(this.uri);
        }
    }

    public static final class zzb extends zza {
        private WeakReference zzaEB;

        public zzb(ImageView imageView, int i) {
            super(null, i);
            com.google.android.gms.common.internal.zzc.zzt(imageView);
            this.zzaEB = new WeakReference(imageView);
        }

        public zzb(ImageView imageView, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzc.zzt(imageView);
            this.zzaEB = new WeakReference(imageView);
        }

        private void zza(ImageView imageView, Drawable drawable, boolean z, boolean z2, boolean z3) {
            boolean z4 = (z2 || z3) ? false : true;
            if (z4 && (imageView instanceof zzacc)) {
                int iZzxu = ((zzacc) imageView).zzxu();
                if (this.zzaEw != 0 && iZzxu == this.zzaEw) {
                    return;
                }
            }
            boolean zZzc = zzc(z, z2);
            Drawable drawableZza = zZzc ? zza(imageView.getDrawable(), drawable) : drawable;
            imageView.setImageDrawable(drawableZza);
            if (imageView instanceof zzacc) {
                zzacc zzaccVar = (zzacc) imageView;
                zzaccVar.zzr(z3 ? this.zzaEu.uri : null);
                zzaccVar.zzcQ(z4 ? this.zzaEw : 0);
            }
            if (zZzc) {
                ((zzacb) drawableZza).startTransition(250);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzb)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ImageView imageView = (ImageView) this.zzaEB.get();
            ImageView imageView2 = (ImageView) ((zzb) obj).zzaEB.get();
            return (imageView2 == null || imageView == null || !zzaa.equal(imageView2, imageView)) ? false : true;
        }

        public int hashCode() {
            return 0;
        }

        @Override
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageView imageView = (ImageView) this.zzaEB.get();
            if (imageView != null) {
                zza(imageView, drawable, z, z2, z3);
            }
        }
    }

    public static final class zzc extends zza {
        private WeakReference zzaEC;

        public zzc(ImageManager.OnImageLoadedListener onImageLoadedListener, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzc.zzt(onImageLoadedListener);
            this.zzaEC = new WeakReference(onImageLoadedListener);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzc)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzc zzcVar = (zzc) obj;
            ImageManager.OnImageLoadedListener onImageLoadedListener = (ImageManager.OnImageLoadedListener) this.zzaEC.get();
            ImageManager.OnImageLoadedListener onImageLoadedListener2 = (ImageManager.OnImageLoadedListener) zzcVar.zzaEC.get();
            return onImageLoadedListener2 != null && onImageLoadedListener != null && zzaa.equal(onImageLoadedListener2, onImageLoadedListener) && zzaa.equal(zzcVar.zzaEu, this.zzaEu);
        }

        public int hashCode() {
            return zzaa.hashCode(this.zzaEu);
        }

        @Override
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageManager.OnImageLoadedListener onImageLoadedListener;
            if (z2 || (onImageLoadedListener = (ImageManager.OnImageLoadedListener) this.zzaEC.get()) == null) {
                return;
            }
            onImageLoadedListener.onImageLoaded(this.zzaEu.uri, drawable, z3);
        }
    }

    public zza(Uri uri, int i) {
        this.zzaEw = 0;
        this.zzaEu = new zza(uri);
        this.zzaEw = i;
    }

    private Drawable zza(Context context, zzacd zzacdVar, int i) {
        return context.getResources().getDrawable(i);
    }

    protected zzacb zza(Drawable drawable, Drawable drawable2) {
        if (drawable == null) {
            drawable = null;
        } else if (drawable instanceof zzacb) {
            drawable = ((zzacb) drawable).zzxs();
        }
        return new zzacb(drawable, drawable2);
    }

    void zza(Context context, Bitmap bitmap, boolean z) {
        com.google.android.gms.common.internal.zzc.zzt(bitmap);
        zza(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    void zza(Context context, zzacd zzacdVar) {
        if (this.zzaEA) {
            zza(null, false, true, false);
        }
    }

    void zza(Context context, zzacd zzacdVar, boolean z) {
        zza(this.zzaEw != 0 ? zza(context, zzacdVar, this.zzaEw) : null, z, false, false);
    }

    protected abstract void zza(Drawable drawable, boolean z, boolean z2, boolean z3);

    protected boolean zzc(boolean z, boolean z2) {
        return (!this.zzaEy || z2 || z) ? false : true;
    }

    public void zzcO(int i) {
        this.zzaEw = i;
    }
}
