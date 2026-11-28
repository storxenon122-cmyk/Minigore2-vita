package com.fyber.ads.videos;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

final class a extends BroadcastReceiver {
    final RewardedVideoActivity a;

    a(RewardedVideoActivity rewardedVideoActivity) {
        this.a = rewardedVideoActivity;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if (!(intent.getBooleanExtra("noConnectivity", false) ? false : true)) {
            d.a.g();
        }
    }
}
