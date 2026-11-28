package com.fyber.ads.videos.mediation;

import android.os.Handler;
import android.os.Message;

final class c implements Handler.Callback {
    final RewardedVideoMediationAdapter a;

    c(RewardedVideoMediationAdapter rewardedVideoMediationAdapter) {
        this.a = rewardedVideoMediationAdapter;
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                this.a.sendValidationEvent(TPNVideoValidationResult.Timeout);
                break;
            case 2:
                this.a.sendVideoEvent(TPNVideoEvent.Timeout);
                break;
        }
        return true;
    }
}
