package com.google.android.gms.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.android.gms.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@zzme
public class zzpr {
    private final Context mContext;
    private int mState;
    private final float zzMx;
    private String zzXK;
    private float zzXL;
    private float zzXM;
    private float zzXN;
    private String zzts;
    private String zzwd;

    class 1 implements DialogInterface.OnClickListener {
        final int zzXO;
        final int zzXP;
        final int zzXQ;

        1(int i, int i2, int i3) {
            this.zzXO = i;
            this.zzXP = i2;
            this.zzXQ = i3;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == this.zzXO) {
                zzpr.zza(zzpr.this);
                return;
            }
            if (i == this.zzXP && ((Boolean) zzgd.zzFl.get()).booleanValue()) {
                zzpr.zzb(zzpr.this);
            } else if (i == this.zzXQ && ((Boolean) zzgd.zzFm.get()).booleanValue()) {
                zzpr.zzc(zzpr.this);
            }
        }
    }

    class 2 implements DialogInterface.OnClickListener {
        final String zzXS;

        2(String str) {
            this.zzXS = str;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            com.google.android.gms.ads.internal.zzw.zzcM().zzb(zzpr.zzd(zzpr.this), Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", this.zzXS), "Share via"));
        }
    }

    class 3 implements DialogInterface.OnClickListener {
        3(zzpr zzprVar) {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    class 4 implements Runnable {
        4() {
        }

        @Override
        public void run() {
            com.google.android.gms.ads.internal.zzw.zzcU().zzh(zzpr.zzd(zzpr.this), zzpr.zze(zzpr.this), zzpr.zzf(zzpr.this));
        }
    }

    class 5 implements Runnable {
        5() {
        }

        @Override
        public void run() {
            com.google.android.gms.ads.internal.zzw.zzcU().zzi(zzpr.zzd(zzpr.this), zzpr.zze(zzpr.this), zzpr.zzf(zzpr.this));
        }
    }

    public zzpr(Context context) {
        this.mState = 0;
        this.mContext = context;
        this.zzMx = context.getResources().getDisplayMetrics().density;
    }

    public zzpr(Context context, String str) {
        this(context);
        this.zzXK = str;
    }

    private int zza(List list, String str, boolean z) {
        if (!z) {
            return -1;
        }
        list.add(str);
        return list.size() - 1;
    }

    static void zza(zzpr zzprVar) {
        zzprVar.zzkV();
    }

    static void zzb(zzpr zzprVar) {
        zzprVar.zzkW();
    }

    static String zzbc(String str) {
        if (TextUtils.isEmpty(str)) {
            return "No debug information";
        }
        Uri uriBuild = new Uri.Builder().encodedQuery(str.replaceAll("\\+", "%20")).build();
        StringBuilder sb = new StringBuilder();
        Map mapZzg = com.google.android.gms.ads.internal.zzw.zzcM().zzg(uriBuild);
        for (String str2 : mapZzg.keySet()) {
            sb.append(str2).append(" = ").append((String) mapZzg.get(str2)).append("\n\n");
        }
        String strTrim = sb.toString().trim();
        return TextUtils.isEmpty(strTrim) ? "No debug information" : strTrim;
    }

    static void zzc(zzpr zzprVar) {
        zzprVar.zzkX();
    }

    static Context zzd(zzpr zzprVar) {
        return zzprVar.mContext;
    }

    static String zze(zzpr zzprVar) {
        return zzprVar.zzts;
    }

    static String zzf(zzpr zzprVar) {
        return zzprVar.zzwd;
    }

    private void zzkU() {
        if (!(this.mContext instanceof Activity)) {
            zzpk.zzbg("Can not create dialog without Activity Context");
            return;
        }
        Resources resources = com.google.android.gms.ads.internal.zzw.zzcQ().getResources();
        String string = resources != null ? resources.getString(R.string.debug_menu_title) : "Select a Debug Mode";
        String string2 = resources != null ? resources.getString(R.string.debug_menu_ad_information) : "Ad Information";
        String string3 = resources != null ? resources.getString(R.string.debug_menu_creative_preview) : "Creative Preview";
        String string4 = resources != null ? resources.getString(R.string.debug_menu_troubleshooting) : "Troubleshooting";
        ArrayList arrayList = new ArrayList();
        new AlertDialog.Builder(this.mContext).setTitle(string).setItems((CharSequence[]) arrayList.toArray(new String[0]), new 1(zza((List) arrayList, string2, true), zza(arrayList, string3, ((Boolean) zzgd.zzFl.get()).booleanValue()), zza(arrayList, string4, ((Boolean) zzgd.zzFm.get()).booleanValue()))).create().show();
    }

    private void zzkV() {
        if (!(this.mContext instanceof Activity)) {
            zzpk.zzbg("Can not create dialog without Activity Context");
            return;
        }
        String strZzbc = zzbc(this.zzXK);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setMessage(strZzbc);
        builder.setTitle("Ad Information");
        builder.setPositiveButton("Share", new 2(strZzbc));
        builder.setNegativeButton("Close", new 3(this));
        builder.create().show();
    }

    private void zzkW() {
        zzpk.zzbf("Debug mode [Creative Preview] selected.");
        zzpn.zza(new 4());
    }

    private void zzkX() {
        zzpk.zzbf("Debug mode [Troubleshooting] selected.");
        zzpn.zza(new 5());
    }

    public void setAdUnitId(String str) {
        this.zzts = str;
    }

    public void showDialog() {
        if (((Boolean) zzgd.zzFm.get()).booleanValue() || ((Boolean) zzgd.zzFl.get()).booleanValue()) {
            zzkU();
        } else {
            zzkV();
        }
    }

    void zza(int i, float f, float f2) {
        if (i == 0) {
            this.mState = 0;
            this.zzXL = f;
            this.zzXM = f2;
            this.zzXN = f2;
            return;
        }
        if (this.mState != -1) {
            if (i != 2) {
                if (i == 1 && this.mState == 4) {
                    showDialog();
                    return;
                }
                return;
            }
            if (f2 > this.zzXM) {
                this.zzXM = f2;
            } else if (f2 < this.zzXN) {
                this.zzXN = f2;
            }
            if (this.zzXM - this.zzXN > 30.0f * this.zzMx) {
                this.mState = -1;
                return;
            }
            if (this.mState == 0 || this.mState == 2) {
                if (f - this.zzXL >= 50.0f * this.zzMx) {
                    this.zzXL = f;
                    this.mState++;
                }
            } else if ((this.mState == 1 || this.mState == 3) && f - this.zzXL <= (-50.0f) * this.zzMx) {
                this.zzXL = f;
                this.mState++;
            }
            if (this.mState == 1 || this.mState == 3) {
                if (f > this.zzXL) {
                    this.zzXL = f;
                }
            } else {
                if (this.mState != 2 || f >= this.zzXL) {
                    return;
                }
                this.zzXL = f;
            }
        }
    }

    public void zzba(String str) {
        this.zzwd = str;
    }

    public void zzbb(String str) {
        this.zzXK = str;
    }

    public void zzg(MotionEvent motionEvent) {
        int historySize = motionEvent.getHistorySize();
        for (int i = 0; i < historySize; i++) {
            zza(motionEvent.getActionMasked(), motionEvent.getHistoricalX(0, i), motionEvent.getHistoricalY(0, i));
        }
        zza(motionEvent.getActionMasked(), motionEvent.getX(), motionEvent.getY());
    }
}
