package com.google.android.gms.internal;

import android.os.RemoteException;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzfa;
import java.util.HashMap;
import java.util.Map;

@zzme
public class zzrb extends zzfa.zza {
    private final zzqw zzIs;
    private int zzaaA;
    private zzfb zzaaB;
    private boolean zzaaC;
    private boolean zzaaD;
    private float zzaaE;
    private float zzaaF;
    private final float zzaaz;
    private final Object zzrJ = new Object();
    private boolean zzrM = true;

    class 1 implements Runnable {
        final Map zzaaG;

        1(Map map) {
            this.zzaaG = map;
        }

        @Override
        public void run() {
            zzrb.zzb(zzrb.this).zza("pubVideoCmd", this.zzaaG);
        }
    }

    class 2 implements Runnable {
        final int zzaaI;
        final int zzaaJ;

        2(int i, int i2) {
            this.zzaaI = i;
            this.zzaaJ = i2;
        }

        @Override
        public void run() {
            synchronized (zzrb.zzc(zzrb.this)) {
                boolean z = this.zzaaI != this.zzaaJ;
                boolean z2 = !zzrb.zzd(zzrb.this) && this.zzaaJ == 1;
                boolean z3 = z && this.zzaaJ == 1;
                boolean z4 = z && this.zzaaJ == 2;
                boolean z5 = z && this.zzaaJ == 3;
                zzrb.zza(zzrb.this, zzrb.zzd(zzrb.this) || z2);
                if (zzrb.zze(zzrb.this) == null) {
                    return;
                }
                if (!z2) {
                    if (z3) {
                        if (z4) {
                            if (z5) {
                                zzrb.zze(zzrb.this).onVideoEnd();
                            }
                            return;
                        } else {
                            zzrb.zze(zzrb.this).zzfa();
                            if (z5) {
                                zzrb.zze(zzrb.this).onVideoEnd();
                            }
                            return;
                        }
                    }
                    zzrb.zze(zzrb.this).zzeZ();
                    if (z4) {
                        if (z5) {
                            zzrb.zze(zzrb.this).onVideoEnd();
                        }
                        return;
                    } else {
                        zzrb.zze(zzrb.this).zzfa();
                        if (z5) {
                            zzrb.zze(zzrb.this).onVideoEnd();
                        }
                        return;
                    }
                }
                try {
                    zzrb.zze(zzrb.this).zzeY();
                } catch (RemoteException e) {
                    zzpk.zzc("Unable to call onVideoStart()", e);
                }
                if (z3) {
                    if (z4) {
                        if (z5) {
                            zzrb.zze(zzrb.this).onVideoEnd();
                        }
                        return;
                    } else {
                        zzrb.zze(zzrb.this).zzfa();
                        if (z5) {
                            zzrb.zze(zzrb.this).onVideoEnd();
                        }
                        return;
                    }
                }
                try {
                    zzrb.zze(zzrb.this).zzeZ();
                } catch (RemoteException e2) {
                    zzpk.zzc("Unable to call onVideoPlay()", e2);
                }
                if (z4) {
                    if (z5) {
                        zzrb.zze(zzrb.this).onVideoEnd();
                    }
                    return;
                }
                try {
                    zzrb.zze(zzrb.this).zzfa();
                } catch (RemoteException e3) {
                    zzpk.zzc("Unable to call onVideoPause()", e3);
                }
                if (z5) {
                    try {
                        zzrb.zze(zzrb.this).onVideoEnd();
                    } catch (RemoteException e4) {
                        zzpk.zzc("Unable to call onVideoEnd()", e4);
                    }
                }
                return;
                throw th;
            }
        }
    }

    public zzrb(zzqw zzqwVar, float f) {
        this.zzIs = zzqwVar;
        this.zzaaz = f;
    }

    static boolean zza(zzrb zzrbVar, boolean z) {
        zzrbVar.zzaaC = z;
        return z;
    }

    static zzqw zzb(zzrb zzrbVar) {
        return zzrbVar.zzIs;
    }

    private void zzbn(String str) {
        zzd(str, null);
    }

    static Object zzc(zzrb zzrbVar) {
        return zzrbVar.zzrJ;
    }

    private void zzd(String str, @Nullable Map map) {
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put("action", str);
        com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1(map2));
    }

    static boolean zzd(zzrb zzrbVar) {
        return zzrbVar.zzaaC;
    }

    static zzfb zze(zzrb zzrbVar) {
        return zzrbVar.zzaaB;
    }

    private void zzl(int i, int i2) {
        com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 2(i, i2));
    }

    @Override
    public float getAspectRatio() {
        float f;
        synchronized (this.zzrJ) {
            f = this.zzaaF;
        }
        return f;
    }

    @Override
    public int getPlaybackState() {
        int i;
        synchronized (this.zzrJ) {
            i = this.zzaaA;
        }
        return i;
    }

    @Override
    public boolean isMuted() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzaaD;
        }
        return z;
    }

    @Override
    public void pause() {
        zzbn("pause");
    }

    @Override
    public void play() {
        zzbn("play");
    }

    public void zzQ(boolean z) {
        synchronized (this.zzrJ) {
            this.zzrM = z;
        }
        zzd("initialState", com.google.android.gms.common.util.zzf.zzd("muteStart", z ? "1" : "0"));
    }

    public void zza(float f, int i, boolean z, float f2) {
        int i2;
        synchronized (this.zzrJ) {
            this.zzaaE = f;
            this.zzaaD = z;
            i2 = this.zzaaA;
            this.zzaaA = i;
            this.zzaaF = f2;
        }
        zzl(i2, i);
    }

    @Override
    public void zza(zzfb zzfbVar) {
        synchronized (this.zzrJ) {
            this.zzaaB = zzfbVar;
        }
    }

    @Override
    public float zzeW() {
        return this.zzaaz;
    }

    @Override
    public float zzeX() {
        float f;
        synchronized (this.zzrJ) {
            f = this.zzaaE;
        }
        return f;
    }

    @Override
    public void zzn(boolean z) {
        zzbn(z ? "mute" : "unmute");
    }
}
