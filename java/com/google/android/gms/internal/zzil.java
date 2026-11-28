package com.google.android.gms.internal;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@zzme
public final class zzil implements zzid {
    private final com.google.android.gms.ads.internal.zzf zzIo;
    private final zzkr zzIp;
    private final zzif zzIr;

    public static class zza {
        private final zzqw zzIs;

        public zza(zzqw zzqwVar) {
            this.zzIs = zzqwVar;
        }

        public Intent zza(Context context, Map map) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            ResolveInfo resolveInfoZza;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            String strZza = (String) map.get("u");
            if (TextUtils.isEmpty(strZza)) {
                return null;
            }
            if (this.zzIs != null) {
                strZza = com.google.android.gms.ads.internal.zzw.zzcM().zza(this.zzIs, strZza);
            }
            Uri uri = Uri.parse(strZza);
            boolean z = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z2 = Boolean.parseBoolean((String) map.get("use_running_process"));
            Uri uriBuild = "http".equalsIgnoreCase(uri.getScheme()) ? uri.buildUpon().scheme("https").build() : "https".equalsIgnoreCase(uri.getScheme()) ? uri.buildUpon().scheme("http").build() : null;
            ArrayList<ResolveInfo> arrayList = new ArrayList();
            Intent intentZzf = zzf(uri);
            Intent intentZzf2 = zzf(uriBuild);
            ResolveInfo resolveInfoZza2 = zza(context, intentZzf, arrayList);
            if (resolveInfoZza2 != null) {
                return zza(intentZzf, resolveInfoZza2);
            }
            if (intentZzf2 != null && (resolveInfoZza = zza(context, intentZzf2)) != null) {
                Intent intentZza = zza(intentZzf, resolveInfoZza);
                if (zza(context, intentZza) != null) {
                    return intentZza;
                }
            }
            if (arrayList.size() == 0) {
                return intentZzf;
            }
            if (z2 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                for (ResolveInfo resolveInfo : arrayList) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (it.hasNext()) {
                        if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                            return zza(intentZzf, resolveInfo);
                        }
                    }
                }
            }
            return z ? zza(intentZzf, (ResolveInfo) arrayList.get(0)) : intentZzf;
        }

        public Intent zza(Intent intent, ResolveInfo resolveInfo) {
            Intent intent2 = new Intent(intent);
            intent2.setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
            return intent2;
        }

        public ResolveInfo zza(Context context, Intent intent) {
            return zza(context, intent, new ArrayList());
        }

        public ResolveInfo zza(Context context, Intent intent, ArrayList arrayList) {
            ResolveInfo resolveInfo;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
                resolveInfo = null;
            } else {
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= listQueryIntentActivities.size()) {
                        break;
                    }
                    ResolveInfo resolveInfo2 = listQueryIntentActivities.get(i2);
                    if (resolveInfoResolveActivity == null || !resolveInfoResolveActivity.activityInfo.name.equals(resolveInfo2.activityInfo.name)) {
                        i = i2 + 1;
                    } else {
                        resolveInfo = resolveInfoResolveActivity;
                    }
                }
                resolveInfo = null;
            }
            arrayList.addAll(listQueryIntentActivities);
            return resolveInfo;
        }

        public Intent zzf(Uri uri) {
            if (uri == null) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setData(uri);
            intent.setAction("android.intent.action.VIEW");
            return intent;
        }
    }

    public zzil(zzif zzifVar, com.google.android.gms.ads.internal.zzf zzfVar, zzkr zzkrVar) {
        this.zzIr = zzifVar;
        this.zzIo = zzfVar;
        this.zzIp = zzkrVar;
    }

    private static boolean zzd(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    private static int zze(Map map) {
        String str = (String) map.get("o");
        if (str != null) {
            if ("p".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcO().zzkR();
            }
            if ("l".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcO().zzkQ();
            }
            if ("c".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcO().zzkS();
            }
        }
        return -1;
    }

    private static void zzf(zzqw zzqwVar, Map map) {
        Context context = zzqwVar.getContext();
        if (TextUtils.isEmpty((String) map.get("u"))) {
            zzpk.zzbh("Destination url cannot be empty.");
            return;
        }
        try {
            zzqwVar.zzlv().zza(new com.google.android.gms.ads.internal.overlay.zzc(new zza(zzqwVar).zza(context, map)));
        } catch (ActivityNotFoundException e) {
            zzpk.zzbh(e.getMessage());
        }
    }

    private void zzr(boolean z) {
        if (this.zzIp != null) {
            this.zzIp.zzs(z);
        }
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) throws URISyntaxException {
        Intent uri;
        Uri uri2;
        String str = (String) map.get("a");
        if (str == null) {
            zzpk.zzbh("Action missing from an open GMSG.");
            return;
        }
        if (this.zzIo != null && !this.zzIo.zzcd()) {
            this.zzIo.zzx((String) map.get("u"));
            return;
        }
        zzqx zzqxVarZzlv = zzqwVar.zzlv();
        if ("expand".equalsIgnoreCase(str)) {
            if (zzqwVar.zzlz()) {
                zzpk.zzbh("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzr(false);
                zzqxVarZzlv.zza(zzd(map), zze(map));
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str)) {
            String str2 = (String) map.get("u");
            zzr(false);
            if (str2 != null) {
                zzqxVarZzlv.zza(zzd(map), zze(map), str2);
                return;
            } else {
                zzqxVarZzlv.zza(zzd(map), zze(map), (String) map.get("html"), (String) map.get("baseurl"));
                return;
            }
        }
        if ("in_app_purchase".equalsIgnoreCase(str)) {
            String str3 = (String) map.get("product_id");
            String str4 = (String) map.get("report_urls");
            if (this.zzIr != null) {
                if (str4 == null || str4.isEmpty()) {
                    this.zzIr.zza(str3, new ArrayList());
                    return;
                } else {
                    this.zzIr.zza(str3, new ArrayList(Arrays.asList(str4.split(" "))));
                    return;
                }
            }
            return;
        }
        if ("app".equalsIgnoreCase(str) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
            zzr(true);
            zzf(zzqwVar, map);
            return;
        }
        zzr(true);
        String str5 = (String) map.get("intent_url");
        String str6 = (String) map.get("u");
        if (TextUtils.isEmpty(str5)) {
            uri = null;
        } else {
            try {
                uri = Intent.parseUri(str5, 0);
            } catch (URISyntaxException e) {
                String strValueOf = String.valueOf(str5);
                zzpk.zzb(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e);
                uri = null;
            }
        }
        if (uri != null && uri.getData() != null) {
            Uri data = uri.getData();
            String string = data.toString();
            if (TextUtils.isEmpty(string)) {
                uri2 = data;
            } else {
                String strZza = com.google.android.gms.ads.internal.zzw.zzcM().zza(zzqwVar, string);
                try {
                    uri2 = Uri.parse(strZza);
                } catch (Exception e2) {
                    String strValueOf2 = String.valueOf(strZza);
                    zzpk.zzb(strValueOf2.length() != 0 ? "Error parsing the uri: ".concat(strValueOf2) : new String("Error parsing the uri: "), e2);
                    uri2 = data;
                }
            }
            uri.setData(uri2);
        }
        if (uri != null) {
            zzqxVarZzlv.zza(new com.google.android.gms.ads.internal.overlay.zzc(uri));
        } else {
            zzqxVarZzlv.zza(new com.google.android.gms.ads.internal.overlay.zzc((String) map.get("i"), !TextUtils.isEmpty(str6) ? com.google.android.gms.ads.internal.zzw.zzcM().zza(zzqwVar, str6) : str6, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e")));
        }
    }
}
