package com.google.android.gms.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzps {
    private final Object zzrJ = new Object();
    private String zzXT = "";
    private String zzXU = "";
    private boolean zzXV = false;
    protected String zzXW = "";

    class 1 implements Runnable {
        final String zzXX;
        final boolean zzXY;
        final boolean zzXZ;
        final Context zztf;

        class 1 implements DialogInterface.OnClickListener {
            1() {
            }

            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                com.google.android.gms.ads.internal.zzw.zzcM().zza(1.this.zztf, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
            }
        }

        1(zzps zzpsVar, Context context, String str, boolean z, boolean z2) {
            this.zztf = context;
            this.zzXX = str;
            this.zzXY = z;
            this.zzXZ = z2;
        }

        @Override
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.zztf);
            builder.setMessage(this.zzXX);
            if (this.zzXY) {
                builder.setTitle("Error");
            } else {
                builder.setTitle("Info");
            }
            if (this.zzXZ) {
                builder.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
            } else {
                builder.setPositiveButton("Learn More", new 1());
                builder.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
            }
            builder.create().show();
        }
    }

    private Uri zzb(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("linkedDeviceId", zzY(context));
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }

    private void zzm(Context context, String str, String str2) {
        com.google.android.gms.ads.internal.zzw.zzcM().zza(context, zzb(context, (String) zzgd.zzFn.get(), str, str2));
    }

    public void zzJ(boolean z) {
        synchronized (this.zzrJ) {
            this.zzXV = z;
        }
    }

    public String zzY(Context context) {
        String str;
        synchronized (this.zzrJ) {
            if (TextUtils.isEmpty(this.zzXT)) {
                this.zzXT = com.google.android.gms.ads.internal.zzw.zzcM().zzv(context, "debug_signals_id.txt");
                if (TextUtils.isEmpty(this.zzXT)) {
                    this.zzXT = com.google.android.gms.ads.internal.zzw.zzcM().zzkL();
                    com.google.android.gms.ads.internal.zzw.zzcM().zzg(context, "debug_signals_id.txt", this.zzXT);
                }
            }
            str = this.zzXT;
        }
        return str;
    }

    public void zza(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = zzb(context, (String) zzgd.zzFq.get(), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        com.google.android.gms.ads.internal.zzw.zzcM().zzf(context, str, builderBuildUpon.build().toString());
    }

    protected void zza(Context context, String str, boolean z, boolean z2) {
        if (context instanceof Activity) {
            zzpo.zzXC.post(new 1(this, context, str, z, z2));
        } else {
            zzpk.zzbg("Can not create dialog without Activity Context");
        }
    }

    public void zzbd(String str) {
        synchronized (this.zzrJ) {
            this.zzXU = str;
        }
    }

    public void zzh(Context context, String str, String str2) {
        if (!zzj(context, str, str2)) {
            zza(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
            return;
        }
        if ("2".equals(this.zzXW)) {
            zzpk.zzbf("Creative is not pushed for this device.");
            zza(context, "There was no creative pushed from DFP to the device.", false, false);
        } else if ("1".equals(this.zzXW)) {
            zzpk.zzbf("The app is not linked for creative preview.");
            zzm(context, str, str2);
        } else if ("0".equals(this.zzXW)) {
            zzpk.zzbf("Device is linked for in app preview.");
            zza(context, "The device is successfully linked for creative preview.", false, true);
        }
    }

    public void zzi(Context context, String str, String str2) {
        if (!zzk(context, str, str2)) {
            zzm(context, str, str2);
        } else {
            zzpk.zzbf("Device is linked for debug signals.");
            zza(context, "The device is successfully linked for troubleshooting.", false, true);
        }
    }

    boolean zzj(Context context, String str, String str2) {
        String strZzl = zzl(context, zzb(context, (String) zzgd.zzFo.get(), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strZzl)) {
            zzpk.zzbf("Not linked for in app preview.");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strZzl.trim());
            String strOptString = jSONObject.optString("gct");
            this.zzXW = jSONObject.optString("status");
            zzbd(strOptString);
            return true;
        } catch (JSONException e) {
            zzpk.zzc("Fail to get in app preview response json.", e);
            return false;
        }
    }

    boolean zzk(Context context, String str, String str2) {
        String strZzl = zzl(context, zzb(context, (String) zzgd.zzFp.get(), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strZzl)) {
            zzpk.zzbf("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strZzl.trim()).optString("debug_mode"));
            zzJ(zEquals);
            return zEquals;
        } catch (JSONException e) {
            zzpk.zzc("Fail to get debug mode response json.", e);
            return false;
        }
    }

    public String zzkY() {
        String str;
        synchronized (this.zzrJ) {
            str = this.zzXU;
        }
        return str;
    }

    public boolean zzkZ() {
        boolean z;
        synchronized (this.zzrJ) {
            z = this.zzXV;
        }
        return z;
    }

    protected String zzl(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("User-Agent", com.google.android.gms.ads.internal.zzw.zzcM().zzu(context, str2));
        zzqm zzqmVarZzc = new zzpv(context).zzc(str, map);
        try {
            return (String) zzqmVarZzc.get(((Integer) zzgd.zzFr.get()).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            String strValueOf = String.valueOf(str);
            zzpk.zzb(strValueOf.length() != 0 ? "Interrupted while retriving a response from: ".concat(strValueOf) : new String("Interrupted while retriving a response from: "), e);
            zzqmVarZzc.cancel(true);
            return null;
        } catch (TimeoutException e2) {
            String strValueOf2 = String.valueOf(str);
            zzpk.zzb(strValueOf2.length() != 0 ? "Timeout while retriving a response from: ".concat(strValueOf2) : new String("Timeout while retriving a response from: "), e2);
            zzqmVarZzc.cancel(true);
            return null;
        } catch (Exception e3) {
            String strValueOf3 = String.valueOf(str);
            zzpk.zzb(strValueOf3.length() != 0 ? "Error retriving a response from: ".concat(strValueOf3) : new String("Error retriving a response from: "), e3);
            return null;
        }
    }
}
