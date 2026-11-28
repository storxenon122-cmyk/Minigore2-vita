package com.google.android.gms.ads.internal.overlay;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.internal.zzds;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@zzme
@TargetApi(14)
public class zzd extends zzj implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener {
    private static final Map zzMK = new HashMap();
    private final zzz zzML;
    private final boolean zzMM;
    private int zzMN;
    private int zzMO;
    private MediaPlayer zzMP;
    private Uri zzMQ;
    private int zzMR;
    private int zzMS;
    private int zzMT;
    private int zzMU;
    private int zzMV;
    private zzy zzMW;
    private boolean zzMX;
    private int zzMY;
    private zzi zzMZ;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzhU();
            }
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzhW();
            }
        }
    }

    class 3 implements Runnable {
        final String zzNb;
        final String zzNc;

        3(String str, String str2) {
            this.zzNb = str;
            this.zzNc = str2;
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzl(this.zzNb, this.zzNc);
            }
        }
    }

    class 4 implements Runnable {
        4() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzhT();
            }
        }
    }

    class 5 implements Runnable {
        final int zzNd;
        final int zzNe;

        5(int i, int i2) {
            this.zzNd = i;
            this.zzNe = i2;
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzg(this.zzNd, this.zzNe);
            }
        }
    }

    class 6 implements Runnable {
        6() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).onPaused();
                zzd.zza(zzd.this).zzhX();
            }
        }
    }

    class 7 implements Runnable {
        7() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).zzhV();
            }
        }
    }

    class 8 implements Runnable {
        8() {
        }

        @Override
        public void run() {
            if (zzd.zza(zzd.this) != null) {
                zzd.zza(zzd.this).onPaused();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            zzMK.put(-1004, "MEDIA_ERROR_IO");
            zzMK.put(-1007, "MEDIA_ERROR_MALFORMED");
            zzMK.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
            zzMK.put(-110, "MEDIA_ERROR_TIMED_OUT");
            zzMK.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        }
        zzMK.put(100, "MEDIA_ERROR_SERVER_DIED");
        zzMK.put(1, "MEDIA_ERROR_UNKNOWN");
        zzMK.put(1, "MEDIA_INFO_UNKNOWN");
        zzMK.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        zzMK.put(701, "MEDIA_INFO_BUFFERING_START");
        zzMK.put(702, "MEDIA_INFO_BUFFERING_END");
        zzMK.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        zzMK.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        zzMK.put(802, "MEDIA_INFO_METADATA_UPDATE");
        if (Build.VERSION.SDK_INT >= 19) {
            zzMK.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
            zzMK.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
        }
    }

    public zzd(Context context, boolean z, boolean z2, zzz zzzVar) {
        super(context);
        this.zzMN = 0;
        this.zzMO = 0;
        setSurfaceTextureListener(this);
        this.zzML = zzzVar;
        this.zzMX = z;
        this.zzMM = z2;
        this.zzML.zza((zzj) this);
    }

    private void zzK(int i) {
        if (i == 3) {
            this.zzML.zzix();
            this.zzNS.zzix();
        } else if (this.zzMN == 3) {
            this.zzML.zziy();
            this.zzNS.zziy();
        }
        this.zzMN = i;
    }

    private void zzL(int i) {
        this.zzMO = i;
    }

    static zzi zza(zzd zzdVar) {
        return zzdVar.zzMZ;
    }

    private void zza(float f) {
        if (this.zzMP == null) {
            zzpk.zzbh("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        } else {
            try {
                this.zzMP.setVolume(f, f);
            } catch (IllegalStateException e) {
            }
        }
    }

    private void zzhA() {
        if (this.zzMM && zzhB() && this.zzMP.getCurrentPosition() > 0 && this.zzMO != 3) {
            zzpk.v("AdMediaPlayerView nudging MediaPlayer");
            zza(0.0f);
            this.zzMP.start();
            int currentPosition = this.zzMP.getCurrentPosition();
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis();
            while (zzhB() && this.zzMP.getCurrentPosition() == currentPosition && com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis() - jCurrentTimeMillis <= 250) {
            }
            this.zzMP.pause();
            zzhC();
        }
    }

    private boolean zzhB() {
        return (this.zzMP == null || this.zzMN == -1 || this.zzMN == 0 || this.zzMN == 1) ? false : true;
    }

    private void zzhz() {
        SurfaceTexture surfaceTextureZzim;
        zzpk.v("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (this.zzMQ == null || surfaceTexture == null) {
            return;
        }
        zzy(false);
        try {
            this.zzMP = com.google.android.gms.ads.internal.zzw.zzdd().zzik();
            this.zzMP.setOnBufferingUpdateListener(this);
            this.zzMP.setOnCompletionListener(this);
            this.zzMP.setOnErrorListener(this);
            this.zzMP.setOnInfoListener(this);
            this.zzMP.setOnPreparedListener(this);
            this.zzMP.setOnVideoSizeChangedListener(this);
            this.zzMT = 0;
            if (this.zzMX) {
                this.zzMW = new zzy(getContext());
                this.zzMW.zza(surfaceTexture, getWidth(), getHeight());
                this.zzMW.start();
                surfaceTextureZzim = this.zzMW.zzim();
                if (surfaceTextureZzim == null) {
                    this.zzMW.zzil();
                    this.zzMW = null;
                    surfaceTextureZzim = surfaceTexture;
                }
            } else {
                surfaceTextureZzim = surfaceTexture;
            }
            this.zzMP.setDataSource(getContext(), this.zzMQ);
            this.zzMP.setSurface(com.google.android.gms.ads.internal.zzw.zzde().zza(surfaceTextureZzim));
            this.zzMP.setAudioStreamType(3);
            this.zzMP.setScreenOnWhilePlaying(true);
            this.zzMP.prepareAsync();
            zzK(1);
        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            String strValueOf = String.valueOf(this.zzMQ);
            zzpk.zzc(new StringBuilder(String.valueOf(strValueOf).length() + 36).append("Failed to initialize MediaPlayer at ").append(strValueOf).toString(), e);
            onError(this.zzMP, 1, 0);
        }
    }

    private void zzy(boolean z) {
        zzpk.v("AdMediaPlayerView release");
        if (this.zzMW != null) {
            this.zzMW.zzil();
            this.zzMW = null;
        }
        if (this.zzMP != null) {
            this.zzMP.reset();
            this.zzMP.release();
            this.zzMP = null;
            zzK(0);
            if (z) {
                this.zzMO = 0;
                zzL(0);
            }
        }
    }

    @Override
    public int getCurrentPosition() {
        if (zzhB()) {
            return this.zzMP.getCurrentPosition();
        }
        return 0;
    }

    @Override
    public int getDuration() {
        if (zzhB()) {
            return this.zzMP.getDuration();
        }
        return -1;
    }

    @Override
    public int getVideoHeight() {
        if (this.zzMP != null) {
            return this.zzMP.getVideoHeight();
        }
        return 0;
    }

    @Override
    public int getVideoWidth() {
        if (this.zzMP != null) {
            return this.zzMP.getVideoWidth();
        }
        return 0;
    }

    @Override
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.zzMT = i;
    }

    @Override
    public void onCompletion(MediaPlayer mediaPlayer) {
        zzpk.v("AdMediaPlayerView completion");
        zzK(5);
        zzL(5);
        zzpo.zzXC.post(new 2());
    }

    @Override
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        String str = (String) zzMK.get(Integer.valueOf(i));
        String str2 = (String) zzMK.get(Integer.valueOf(i2));
        zzpk.zzbh(new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length()).append("AdMediaPlayerView MediaPlayer error: ").append(str).append(":").append(str2).toString());
        zzK(-1);
        zzL(-1);
        zzpo.zzXC.post(new 3(str, str2));
        return true;
    }

    @Override
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        String str = (String) zzMK.get(Integer.valueOf(i));
        String str2 = (String) zzMK.get(Integer.valueOf(i2));
        zzpk.v(new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length()).append("AdMediaPlayerView MediaPlayer info: ").append(str).append(":").append(str2).toString());
        return true;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int defaultSize = getDefaultSize(this.zzMR, i);
        int defaultSize2 = getDefaultSize(this.zzMS, i2);
        if (this.zzMR > 0 && this.zzMS > 0 && this.zzMW == null) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            defaultSize2 = View.MeasureSpec.getSize(i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                if (this.zzMR * defaultSize2 < this.zzMS * size) {
                    defaultSize = (this.zzMR * defaultSize2) / this.zzMS;
                } else if (this.zzMR * defaultSize2 > this.zzMS * size) {
                    defaultSize2 = (this.zzMS * size) / this.zzMR;
                    defaultSize = size;
                } else {
                    defaultSize = size;
                }
            } else if (mode == 1073741824) {
                int i3 = (this.zzMS * size) / this.zzMR;
                if (mode2 != Integer.MIN_VALUE || i3 <= defaultSize2) {
                    defaultSize2 = i3;
                    defaultSize = size;
                } else {
                    defaultSize = size;
                }
            } else if (mode2 == 1073741824) {
                defaultSize = (this.zzMR * defaultSize2) / this.zzMS;
                if (mode == Integer.MIN_VALUE && defaultSize > size) {
                    defaultSize = size;
                }
            } else {
                int i4 = this.zzMR;
                int i5 = this.zzMS;
                if (mode2 != Integer.MIN_VALUE || i5 <= defaultSize2) {
                    defaultSize2 = i5;
                    defaultSize = i4;
                } else {
                    defaultSize = (this.zzMR * defaultSize2) / this.zzMS;
                }
                if (mode == Integer.MIN_VALUE && defaultSize > size) {
                    defaultSize2 = (this.zzMS * size) / this.zzMR;
                    defaultSize = size;
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        if (this.zzMW != null) {
            this.zzMW.zzj(defaultSize, defaultSize2);
        }
        if (Build.VERSION.SDK_INT == 16) {
            if ((this.zzMU > 0 && this.zzMU != defaultSize) || (this.zzMV > 0 && this.zzMV != defaultSize2)) {
                zzhA();
            }
            this.zzMU = defaultSize;
            this.zzMV = defaultSize2;
        }
    }

    @Override
    public void onPrepared(MediaPlayer mediaPlayer) {
        zzpk.v("AdMediaPlayerView prepared");
        zzK(2);
        this.zzML.zzhU();
        zzpo.zzXC.post(new 1());
        this.zzMR = mediaPlayer.getVideoWidth();
        this.zzMS = mediaPlayer.getVideoHeight();
        if (this.zzMY != 0) {
            seekTo(this.zzMY);
        }
        zzhA();
        int i = this.zzMR;
        zzpk.zzbg(new StringBuilder(62).append("AdMediaPlayerView stream dimensions: ").append(i).append(" x ").append(this.zzMS).toString());
        if (this.zzMO == 3) {
            play();
        }
        zzhC();
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zzpk.v("AdMediaPlayerView surface created");
        zzhz();
        zzpo.zzXC.post(new 4());
    }

    @Override
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzpk.v("AdMediaPlayerView surface destroyed");
        if (this.zzMP != null && this.zzMY == 0) {
            this.zzMY = this.zzMP.getCurrentPosition();
        }
        if (this.zzMW != null) {
            this.zzMW.zzil();
        }
        zzpo.zzXC.post(new 6());
        zzy(true);
        return true;
    }

    @Override
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zzpk.v("AdMediaPlayerView surface changed");
        boolean z = this.zzMO == 3;
        boolean z2 = this.zzMR == i && this.zzMS == i2;
        if (this.zzMP != null && z && z2) {
            if (this.zzMY != 0) {
                seekTo(this.zzMY);
            }
            play();
        }
        if (this.zzMW != null) {
            this.zzMW.zzj(i, i2);
        }
        zzpo.zzXC.post(new 5(i, i2));
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzML.zzb(this);
        this.zzNR.zza(surfaceTexture, this.zzMZ);
    }

    @Override
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        zzpk.v(new StringBuilder(57).append("AdMediaPlayerView size changed: ").append(i).append(" x ").append(i2).toString());
        this.zzMR = mediaPlayer.getVideoWidth();
        this.zzMS = mediaPlayer.getVideoHeight();
        if (this.zzMR == 0 || this.zzMS == 0) {
            return;
        }
        requestLayout();
    }

    @Override
    public void pause() {
        zzpk.v("AdMediaPlayerView pause");
        if (zzhB() && this.zzMP.isPlaying()) {
            this.zzMP.pause();
            zzK(4);
            zzpo.zzXC.post(new 8());
        }
        zzL(4);
    }

    @Override
    public void play() {
        zzpk.v("AdMediaPlayerView play");
        if (zzhB()) {
            this.zzMP.start();
            zzK(3);
            this.zzNR.zzhV();
            zzpo.zzXC.post(new 7());
        }
        zzL(3);
    }

    @Override
    public void seekTo(int i) {
        zzpk.v(new StringBuilder(34).append("AdMediaPlayerView seek ").append(i).toString());
        if (!zzhB()) {
            this.zzMY = i;
        } else {
            this.zzMP.seekTo(i);
            this.zzMY = 0;
        }
    }

    @Override
    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        zzds zzdsVarZze = zzds.zze(uri);
        if (zzdsVarZze != null) {
            uri = Uri.parse(zzdsVarZze.url);
        }
        this.zzMQ = uri;
        this.zzMY = 0;
        zzhz();
        requestLayout();
        invalidate();
    }

    @Override
    public void stop() {
        zzpk.v("AdMediaPlayerView stop");
        if (this.zzMP != null) {
            this.zzMP.stop();
            this.zzMP.release();
            this.zzMP = null;
            zzK(0);
            zzL(0);
        }
        this.zzML.onStop();
    }

    @Override
    public String toString() {
        String strValueOf = String.valueOf(getClass().getName());
        String strValueOf2 = String.valueOf(Integer.toHexString(hashCode()));
        return new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length()).append(strValueOf).append("@").append(strValueOf2).toString();
    }

    @Override
    public void zza(float f, float f2) {
        if (this.zzMW != null) {
            this.zzMW.zzb(f, f2);
        }
    }

    @Override
    public void zza(zzi zziVar) {
        this.zzMZ = zziVar;
    }

    @Override
    public void zzhC() {
        zza(this.zzNS.zziA());
    }

    @Override
    public String zzhy() {
        String strValueOf = String.valueOf(this.zzMX ? " spherical" : "");
        return strValueOf.length() != 0 ? "MediaPlayer".concat(strValueOf) : new String("MediaPlayer");
    }
}
