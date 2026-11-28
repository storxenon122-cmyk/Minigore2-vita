package com.google.android.gms.internal;

import com.google.android.gms.ads.VideoController;
import com.google.android.gms.internal.zzfb;

public final class zzfs extends zzfb.zza {
    private final VideoController.VideoLifecycleCallbacks zzrL;

    public zzfs(VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks) {
        this.zzrL = videoLifecycleCallbacks;
    }

    @Override
    public void onVideoEnd() {
        this.zzrL.onVideoEnd();
    }

    @Override
    public void zzeY() {
    }

    @Override
    public void zzeZ() {
    }

    @Override
    public void zzfa() {
    }
}
