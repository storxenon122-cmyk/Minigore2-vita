package com.fyber.cache;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.fyber.cache.internal.a;
import com.fyber.utils.FyberLogger;

final class b extends BroadcastReceiver {
    final CacheVideoDownloadService a;
    private boolean b = true;

    b(CacheVideoDownloadService cacheVideoDownloadService) {
        this.a = cacheVideoDownloadService;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        NetworkInfo networkInfo;
        if (intent.getExtras() != null && (networkInfo = (NetworkInfo) intent.getExtras().get("networkInfo")) != null) {
            if (this.b) {
                this.b = false;
                return;
            }
            if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                a.a aVarH = CacheVideoDownloadService.h(this.a);
                if (aVarH != null) {
                    CacheVideoDownloadService.d(this.a).removeMessages(1310);
                    FyberLogger.i("CacheVideoDownloadService", "Network connection changed to " + aVarH.name());
                    CacheVideoDownloadService.d(this.a).sendMessageDelayed(CacheVideoDownloadService.d(this.a).obtainMessage(1310, aVarH), 1000L);
                    return;
                }
                return;
            }
            FyberLogger.i("CacheVideoDownloadService", "Connectivity lost");
            if (!CacheVideoDownloadService.d(this.a).hasMessages(1300)) {
                CacheVideoDownloadService.d(this.a).sendMessageAtFrontOfQueue(CacheVideoDownloadService.d(this.a).obtainMessage(1300));
            }
        }
    }
}
