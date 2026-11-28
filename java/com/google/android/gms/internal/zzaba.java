package com.google.android.gms.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.R;
import com.google.android.gms.common.api.Status;

@Deprecated
public final class zzaba {
    private static zzaba zzaCM;
    private static final Object zztX = new Object();
    private final String mAppId;
    private final Status zzaCN;
    private final boolean zzaCO;
    private final boolean zzaCP;

    zzaba(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        if (identifier != 0) {
            boolean z = resources.getInteger(identifier) != 0;
            this.zzaCP = z ? false : true;
            z = z;
        } else {
            this.zzaCP = false;
        }
        this.zzaCO = z;
        String strZzaV = com.google.android.gms.common.internal.zzz.zzaV(context);
        strZzaV = strZzaV == null ? new com.google.android.gms.common.internal.zzam(context).getString("google_app_id") : strZzaV;
        if (TextUtils.isEmpty(strZzaV)) {
            this.zzaCN = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.mAppId = null;
        } else {
            this.mAppId = strZzaV;
            this.zzaCN = Status.zzazx;
        }
    }

    public static Status zzaQ(Context context) {
        Status status;
        com.google.android.gms.common.internal.zzac.zzb(context, "Context must not be null.");
        synchronized (zztX) {
            if (zzaCM == null) {
                zzaCM = new zzaba(context);
            }
            status = zzaCM.zzaCN;
        }
        return status;
    }

    private static zzaba zzde(String str) {
        zzaba zzabaVar;
        synchronized (zztX) {
            if (zzaCM == null) {
                throw new IllegalStateException(new StringBuilder(String.valueOf(str).length() + 34).append("Initialize must be called before ").append(str).append(".").toString());
            }
            zzabaVar = zzaCM;
        }
        return zzabaVar;
    }

    public static String zzwQ() {
        return zzde("getGoogleAppId").mAppId;
    }

    public static boolean zzwR() {
        return zzde("isMeasurementExplicitlyDisabled").zzaCP;
    }
}
