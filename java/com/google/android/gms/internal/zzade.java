package com.google.android.gms.internal;

import android.content.Context;

public class zzade {
    private static Context zzaIy;
    private static Boolean zzaIz;

    public static synchronized boolean zzbg(Context context) {
        boolean zBooleanValue;
        Context applicationContext = context.getApplicationContext();
        if (zzaIy == null || zzaIz == null || zzaIy != applicationContext) {
            zzaIz = null;
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                zzaIz = true;
            } catch (ClassNotFoundException e) {
                zzaIz = false;
            }
            zzaIy = applicationContext;
            zBooleanValue = zzaIz.booleanValue();
        } else {
            zBooleanValue = zzaIz.booleanValue();
        }
        return zBooleanValue;
    }
}
