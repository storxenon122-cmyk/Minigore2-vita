package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.analytics.CampaignTrackingReceiver;

public final class InstallReferrerReceiver extends CampaignTrackingReceiver {
    @Override
    protected Class zzms() {
        return InstallReferrerService.class;
    }

    @Override
    protected void zzw(Context context, String str) {
        zzbf.zzhk(str);
        zzbf.zzN(context, str);
    }
}
