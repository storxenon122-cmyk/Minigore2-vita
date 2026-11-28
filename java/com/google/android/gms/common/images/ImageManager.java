package com.google.android.gms.common.images;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.util.LruCache;
import android.util.Log;
import android.widget.ImageView;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.images.zza;
import com.google.android.gms.internal.zzacd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ImageManager {
    private static final Object zzaEf = new Object();
    private static HashSet zzaEg = new HashSet();
    private static ImageManager zzaEh;
    private static ImageManager zzaEi;
    private final Context mContext;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService zzaEj = Executors.newFixedThreadPool(4);
    private final zza zzaEk;
    private final zzacd zzaEl;
    private final Map zzaEm;
    private final Map zzaEn;
    private final Map zzaEo;

    @KeepName
    private final class ImageReceiver extends ResultReceiver {
        private final Uri mUri;
        private final ArrayList zzaEp;

        ImageReceiver(Uri uri) {
            super(new Handler(Looper.getMainLooper()));
            this.mUri = uri;
            this.zzaEp = new ArrayList();
        }

        static ArrayList zza(ImageReceiver imageReceiver) {
            return imageReceiver.zzaEp;
        }

        @Override
        public void onReceiveResult(int i, Bundle bundle) {
            ImageManager.zzf(ImageManager.this).execute(ImageManager.this.new zzb(this.mUri, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }

        public void zzb(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzc.zzdj("ImageReceiver.addImageRequest() must be called in the main thread");
            this.zzaEp.add(zzaVar);
        }

        public void zzc(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzc.zzdj("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.zzaEp.remove(zzaVar);
        }

        public void zzxr() {
            Intent intent = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
            intent.putExtra("com.google.android.gms.extras.uri", this.mUri);
            intent.putExtra("com.google.android.gms.extras.resultReceiver", this);
            intent.putExtra("com.google.android.gms.extras.priority", 3);
            ImageManager.zzb(ImageManager.this).sendBroadcast(intent);
        }
    }

    public interface OnImageLoadedListener {
        void onImageLoaded(Uri uri, Drawable drawable, boolean z);
    }

    private static final class zza extends LruCache<zza.zza, Bitmap> {
        public zza(Context context) {
            super(zzaR(context));
        }

        private static int zzaR(Context context) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (int) (((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass()) * 1048576 * 0.33f);
        }

        @Override
        public int sizeOf(zza.zza zzaVar, Bitmap bitmap) {
            return bitmap.getHeight() * bitmap.getRowBytes();
        }

        @Override
        public void entryRemoved(boolean z, zza.zza zzaVar, Bitmap bitmap, Bitmap bitmap2) {
            super.entryRemoved(z, zzaVar, bitmap, bitmap2);
        }
    }

    private final class zzb implements Runnable {
        private final Uri mUri;
        private final ParcelFileDescriptor zzaEr;

        public zzb(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.mUri = uri;
            this.zzaEr = parcelFileDescriptor;
        }

        @Override
        public void run() {
            com.google.android.gms.common.internal.zzc.zzdk("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            boolean z = false;
            Bitmap bitmapDecodeFileDescriptor = null;
            if (this.zzaEr != null) {
                try {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(this.zzaEr.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    String strValueOf = String.valueOf(this.mUri);
                    Log.e("ImageManager", new StringBuilder(String.valueOf(strValueOf).length() + 34).append("OOM while loading bitmap for uri: ").append(strValueOf).toString(), e);
                    z = true;
                }
                try {
                    this.zzaEr.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.zzg(ImageManager.this).post(ImageManager.this.new zze(this.mUri, bitmapDecodeFileDescriptor, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e3) {
                String strValueOf2 = String.valueOf(this.mUri);
                Log.w("ImageManager", new StringBuilder(String.valueOf(strValueOf2).length() + 32).append("Latch interrupted while posting ").append(strValueOf2).toString());
            }
        }
    }

    private final class zzc implements Runnable {
        private final com.google.android.gms.common.images.zza zzaEs;

        public zzc(com.google.android.gms.common.images.zza zzaVar) {
            this.zzaEs = zzaVar;
        }

        @Override
        public void run() {
            com.google.android.gms.common.internal.zzc.zzdj("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.zza(ImageManager.this).get(this.zzaEs);
            if (imageReceiver != null) {
                ImageManager.zza(ImageManager.this).remove(this.zzaEs);
                imageReceiver.zzc(this.zzaEs);
            }
            zza.zza zzaVar = this.zzaEs.zzaEu;
            if (zzaVar.uri == null) {
                this.zzaEs.zza(ImageManager.zzb(ImageManager.this), ImageManager.zzc(ImageManager.this), true);
                return;
            }
            Bitmap bitmapZza = ImageManager.zza(ImageManager.this, zzaVar);
            if (bitmapZza != null) {
                this.zzaEs.zza(ImageManager.zzb(ImageManager.this), bitmapZza, true);
                return;
            }
            Long l = (Long) ImageManager.zzd(ImageManager.this).get(zzaVar.uri);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.zzaEs.zza(ImageManager.zzb(ImageManager.this), ImageManager.zzc(ImageManager.this), true);
                    return;
                }
                ImageManager.zzd(ImageManager.this).remove(zzaVar.uri);
            }
            this.zzaEs.zza(ImageManager.zzb(ImageManager.this), ImageManager.zzc(ImageManager.this));
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.zze(ImageManager.this).get(zzaVar.uri);
            if (imageReceiver2 == null) {
                imageReceiver2 = ImageManager.this.new ImageReceiver(zzaVar.uri);
                ImageManager.zze(ImageManager.this).put(zzaVar.uri, imageReceiver2);
            }
            imageReceiver2.zzb(this.zzaEs);
            if (!(this.zzaEs instanceof zza.zzc)) {
                ImageManager.zza(ImageManager.this).put(this.zzaEs, imageReceiver2);
            }
            synchronized (ImageManager.zzuH()) {
                if (!ImageManager.zzxq().contains(zzaVar.uri)) {
                    ImageManager.zzxq().add(zzaVar.uri);
                    imageReceiver2.zzxr();
                }
            }
        }
    }

    private static final class zzd implements ComponentCallbacks2 {
        private final zza zzaEk;

        public zzd(zza zzaVar) {
            this.zzaEk = zzaVar;
        }

        @Override
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override
        public void onLowMemory() {
            this.zzaEk.evictAll();
        }

        @Override
        public void onTrimMemory(int i) {
            if (i >= 60) {
                this.zzaEk.evictAll();
            } else if (i >= 20) {
                this.zzaEk.trimToSize(this.zzaEk.size() / 2);
            }
        }
    }

    private final class zze implements Runnable {
        private final Bitmap mBitmap;
        private final Uri mUri;
        private boolean zzaEt;
        private final CountDownLatch zztj;

        public zze(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.mUri = uri;
            this.mBitmap = bitmap;
            this.zzaEt = z;
            this.zztj = countDownLatch;
        }

        private void zza(ImageReceiver imageReceiver, boolean z) {
            ArrayList arrayListZza = ImageReceiver.zza(imageReceiver);
            int size = arrayListZza.size();
            for (int i = 0; i < size; i++) {
                com.google.android.gms.common.images.zza zzaVar = (com.google.android.gms.common.images.zza) arrayListZza.get(i);
                if (z) {
                    zzaVar.zza(ImageManager.zzb(ImageManager.this), this.mBitmap, false);
                } else {
                    ImageManager.zzd(ImageManager.this).put(this.mUri, Long.valueOf(SystemClock.elapsedRealtime()));
                    zzaVar.zza(ImageManager.zzb(ImageManager.this), ImageManager.zzc(ImageManager.this), false);
                }
                if (!(zzaVar instanceof zza.zzc)) {
                    ImageManager.zza(ImageManager.this).remove(zzaVar);
                }
            }
        }

        @Override
        public void run() {
            com.google.android.gms.common.internal.zzc.zzdj("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.mBitmap != null;
            if (ImageManager.zzh(ImageManager.this) != null) {
                if (this.zzaEt) {
                    ImageManager.zzh(ImageManager.this).evictAll();
                    System.gc();
                    this.zzaEt = false;
                    ImageManager.zzg(ImageManager.this).post(this);
                    return;
                }
                if (z) {
                    ImageManager.zzh(ImageManager.this).put(new zza.zza(this.mUri), this.mBitmap);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.zze(ImageManager.this).remove(this.mUri);
            if (imageReceiver != null) {
                zza(imageReceiver, z);
            }
            this.zztj.countDown();
            synchronized (ImageManager.zzuH()) {
                ImageManager.zzxq().remove(this.mUri);
            }
        }
    }

    private ImageManager(Context context, boolean z) {
        this.mContext = context.getApplicationContext();
        if (z) {
            this.zzaEk = new zza(this.mContext);
            this.mContext.registerComponentCallbacks(new zzd(this.zzaEk));
        } else {
            this.zzaEk = null;
        }
        this.zzaEl = new zzacd();
        this.zzaEm = new HashMap();
        this.zzaEn = new HashMap();
        this.zzaEo = new HashMap();
    }

    public static ImageManager create(Context context) {
        return zzg(context, false);
    }

    static Bitmap zza(ImageManager imageManager, zza.zza zzaVar) {
        return imageManager.zza(zzaVar);
    }

    private Bitmap zza(zza.zza zzaVar) {
        if (this.zzaEk == null) {
            return null;
        }
        return (Bitmap) this.zzaEk.get(zzaVar);
    }

    static Map zza(ImageManager imageManager) {
        return imageManager.zzaEm;
    }

    static Context zzb(ImageManager imageManager) {
        return imageManager.mContext;
    }

    static zzacd zzc(ImageManager imageManager) {
        return imageManager.zzaEl;
    }

    static Map zzd(ImageManager imageManager) {
        return imageManager.zzaEo;
    }

    static Map zze(ImageManager imageManager) {
        return imageManager.zzaEn;
    }

    static ExecutorService zzf(ImageManager imageManager) {
        return imageManager.zzaEj;
    }

    static Handler zzg(ImageManager imageManager) {
        return imageManager.mHandler;
    }

    public static ImageManager zzg(Context context, boolean z) {
        if (z) {
            if (zzaEi == null) {
                zzaEi = new ImageManager(context, true);
            }
            return zzaEi;
        }
        if (zzaEh == null) {
            zzaEh = new ImageManager(context, false);
        }
        return zzaEh;
    }

    static zza zzh(ImageManager imageManager) {
        return imageManager.zzaEk;
    }

    static Object zzuH() {
        return zzaEf;
    }

    static HashSet zzxq() {
        return zzaEg;
    }

    public void loadImage(ImageView imageView, int i) {
        zza(new zza.zzb(imageView, i));
    }

    public void loadImage(ImageView imageView, Uri uri) {
        zza(new zza.zzb(imageView, uri));
    }

    public void loadImage(ImageView imageView, Uri uri, int i) {
        zza.zzb zzbVar = new zza.zzb(imageView, uri);
        zzbVar.zzcO(i);
        zza(zzbVar);
    }

    public void loadImage(OnImageLoadedListener onImageLoadedListener, Uri uri) {
        zza(new zza.zzc(onImageLoadedListener, uri));
    }

    public void loadImage(OnImageLoadedListener onImageLoadedListener, Uri uri, int i) {
        zza.zzc zzcVar = new zza.zzc(onImageLoadedListener, uri);
        zzcVar.zzcO(i);
        zza(zzcVar);
    }

    public void zza(com.google.android.gms.common.images.zza zzaVar) {
        com.google.android.gms.common.internal.zzc.zzdj("ImageManager.loadImage() must be called in the main thread");
        new zzc(zzaVar).run();
    }
}
