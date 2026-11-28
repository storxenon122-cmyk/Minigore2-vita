package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.view.View;
import com.google.android.gms.internal.zzha;
import java.util.Map;
import org.json.JSONObject;

@zzme
public class zzgz extends zzhb {

    @Nullable
    private zzke zzGH;

    @Nullable
    private zzkf zzGI;
    private final com.google.android.gms.ads.internal.zzs zzGJ;

    @Nullable
    private zzha zzGK;
    private boolean zzGL;
    private Object zzrJ;

    private zzgz(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzha.zza zzaVar) {
        super(context, zzsVar, null, zzawVar, null, zzaVar, null, null);
        this.zzGL = false;
        this.zzrJ = new Object();
        this.zzGJ = zzsVar;
    }

    public zzgz(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzke zzkeVar, zzha.zza zzaVar) {
        this(context, zzsVar, zzawVar, zzaVar);
        this.zzGH = zzkeVar;
    }

    public zzgz(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzkf zzkfVar, zzha.zza zzaVar) {
        this(context, zzsVar, zzawVar, zzaVar);
        this.zzGI = zzkfVar;
    }

    @Override
    @android.support.annotation.Nullable
    public android.view.View zza(android.view.View.OnClickListener r5, boolean r6) {
        throw new UnsupportedOperationException("Method not generated: com.google.android.gms.internal.zzgz.zza(android.view.View$OnClickListener, boolean):android.view.View");
    }

    @Override
    public void zza(View view, Map map, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        synchronized (this.zzrJ) {
            this.zzGL = true;
            try {
                if (this.zzGH != null) {
                    this.zzGH.zzm(com.google.android.gms.dynamic.zzd.zzA(view));
                } else if (this.zzGI != null) {
                    this.zzGI.zzm(com.google.android.gms.dynamic.zzd.zzA(view));
                }
            } catch (RemoteException e) {
                zzpk.zzc("Failed to call prepareAd", e);
            }
            this.zzGL = false;
        }
    }

    @Override
    public void zza(View view, Map map, JSONObject jSONObject, View view2) {
        com.google.android.gms.common.internal.zzac.zzdj("performClick must be called on the main UI thread.");
        synchronized (this.zzrJ) {
            if (this.zzGK != null) {
                this.zzGK.zza(view, map, jSONObject, view2);
                this.zzGJ.onAdClicked();
            } else {
                try {
                    if (this.zzGH != null && !this.zzGH.getOverrideClickHandling()) {
                        this.zzGH.zzl(com.google.android.gms.dynamic.zzd.zzA(view));
                        this.zzGJ.onAdClicked();
                    }
                    if (this.zzGI != null && !this.zzGI.getOverrideClickHandling()) {
                        this.zzGI.zzl(com.google.android.gms.dynamic.zzd.zzA(view));
                        this.zzGJ.onAdClicked();
                    }
                } catch (RemoteException e) {
                    zzpk.zzc("Failed to call performClick", e);
                }
            }
        }
    }

    @Override
    public void zzb(View view, Map map) {
        com.google.android.gms.common.internal.zzac.zzdj("recordImpression must be called on the main UI thread.");
        synchronized (this.zzrJ) {
            zzq(true);
            if (this.zzGK != null) {
                this.zzGK.zzb(view, map);
                this.zzGJ.recordImpression();
            } else {
                try {
                    if (this.zzGH != null && !this.zzGH.getOverrideImpressionRecording()) {
                        this.zzGH.recordImpression();
                        this.zzGJ.recordImpression();
                    } else if (this.zzGI != null && !this.zzGI.getOverrideImpressionRecording()) {
                        this.zzGI.recordImpression();
                        this.zzGJ.recordImpression();
                    }
                } catch (RemoteException e) {
                    zzpk.zzc("Failed to call recordImpression", e);
                }
            }
        }
    }

    @Override
    public void zzc(View view, Map map) {
        synchronized (this.zzrJ) {
            try {
                if (this.zzGH != null) {
                    this.zzGH.zzn(com.google.android.gms.dynamic.zzd.zzA(view));
                } else if (this.zzGI != null) {
                    this.zzGI.zzn(com.google.android.gms.dynamic.zzd.zzA(view));
                }
            } catch (RemoteException e) {
                zzpk.zzc("Failed to call untrackView", e);
            }
        }
    }

    public void zzc(@Nullable zzha zzhaVar) {
        synchronized (this.zzrJ) {
            this.zzGK = zzhaVar;
        }
    }

    @Override
    public boolean zzfY() {
        boolean zZzfY;
        synchronized (this.zzrJ) {
            zZzfY = this.zzGK != null ? this.zzGK.zzfY() : this.zzGJ.zzcx();
        }
        return zZzfY;
    }

    public boolean zzfZ() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzGL;
        }
        return z;
    }

    public zzha zzga() {
        zzha zzhaVar;
        synchronized (this.zzrJ) {
            zzhaVar = this.zzGK;
        }
        return zzhaVar;
    }

    @Override
    @Nullable
    public zzqw zzgb() {
        return null;
    }
}
