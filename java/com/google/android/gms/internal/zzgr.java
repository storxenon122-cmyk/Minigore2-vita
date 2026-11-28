package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.customtabs.CustomTabsCallback;
import android.support.customtabs.CustomTabsClient;
import android.support.customtabs.CustomTabsServiceConnection;
import android.support.customtabs.CustomTabsSession;
import java.util.List;

@zzme
public class zzgr implements zzbyc {

    @Nullable
    private CustomTabsSession zzFX;

    @Nullable
    private CustomTabsClient zzFY;

    @Nullable
    private CustomTabsServiceConnection zzFZ;

    @Nullable
    private zza zzGa;

    public interface zza {
        void zzfJ();

        void zzfK();
    }

    public static boolean zzo(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
            return false;
        }
        for (int i = 0; i < listQueryIntentActivities.size(); i++) {
            if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i).activityInfo.name)) {
                return resolveInfoResolveActivity.activityInfo.packageName.equals(zzbya.zzcC(context));
            }
        }
        return false;
    }

    public boolean mayLaunchUrl(Uri uri, Bundle bundle, List list) {
        CustomTabsSession customTabsSessionZzfH;
        if (this.zzFY == null || (customTabsSessionZzfH = zzfH()) == null) {
            return false;
        }
        return customTabsSessionZzfH.mayLaunchUrl(uri, bundle, list);
    }

    @Override
    public void zza(CustomTabsClient customTabsClient) {
        this.zzFY = customTabsClient;
        this.zzFY.warmup(0L);
        if (this.zzGa != null) {
            this.zzGa.zzfJ();
        }
    }

    public void zza(zza zzaVar) {
        this.zzGa = zzaVar;
    }

    public void zzd(Activity activity) {
        if (this.zzFZ == null) {
            return;
        }
        activity.unbindService(this.zzFZ);
        this.zzFY = null;
        this.zzFX = null;
        this.zzFZ = null;
    }

    public void zze(Activity activity) {
        String strZzcC;
        if (this.zzFY == null && (strZzcC = zzbya.zzcC(activity)) != null) {
            this.zzFZ = new zzbyb(this);
            CustomTabsClient.bindCustomTabsService(activity, strZzcC, this.zzFZ);
        }
    }

    @Nullable
    public CustomTabsSession zzfH() {
        if (this.zzFY == null) {
            this.zzFX = null;
        } else if (this.zzFX == null) {
            this.zzFX = this.zzFY.newSession((CustomTabsCallback) null);
        }
        return this.zzFX;
    }

    @Override
    public void zzfI() {
        this.zzFY = null;
        this.zzFX = null;
        if (this.zzGa != null) {
            this.zzGa.zzfK();
        }
    }
}
