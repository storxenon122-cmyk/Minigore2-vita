package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.R;
import java.util.Map;

@zzme
public class zzkq extends zzkw {
    private final Context mContext;
    private final Map zzFP;
    private String zzLS;
    private long zzLT;
    private long zzLU;
    private String zzLV;
    private String zzLW;

    class 1 implements DialogInterface.OnClickListener {
        1() {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            com.google.android.gms.ads.internal.zzw.zzcM().zzb(zzkq.zza(zzkq.this), zzkq.this.createIntent());
        }
    }

    class 2 implements DialogInterface.OnClickListener {
        2() {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            zzkq.this.zzaz("Operation denied by user.");
        }
    }

    public zzkq(zzqw zzqwVar, Map map) {
        super(zzqwVar, "createCalendarEvent");
        this.zzFP = map;
        this.mContext = zzqwVar.zzlr();
        zzhj();
    }

    static Context zza(zzkq zzkqVar) {
        return zzkqVar.mContext;
    }

    private String zzaw(String str) {
        return TextUtils.isEmpty((CharSequence) this.zzFP.get(str)) ? "" : (String) this.zzFP.get(str);
    }

    private long zzax(String str) {
        String str2 = (String) this.zzFP.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private void zzhj() {
        this.zzLS = zzaw("description");
        this.zzLV = zzaw("summary");
        this.zzLT = zzax("start_ticks");
        this.zzLU = zzax("end_ticks");
        this.zzLW = zzaw("location");
    }

    @TargetApi(14)
    Intent createIntent() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzLS);
        data.putExtra("eventLocation", this.zzLW);
        data.putExtra("description", this.zzLV);
        if (this.zzLT > -1) {
            data.putExtra("beginTime", this.zzLT);
        }
        if (this.zzLU > -1) {
            data.putExtra("endTime", this.zzLU);
        }
        data.setFlags(268435456);
        return data;
    }

    public void execute() {
        if (this.mContext == null) {
            zzaz("Activity context is not available.");
            return;
        }
        if (!com.google.android.gms.ads.internal.zzw.zzcM().zzN(this.mContext).zzfp()) {
            zzaz("This feature is not available on the device.");
            return;
        }
        AlertDialog.Builder builderZzM = com.google.android.gms.ads.internal.zzw.zzcM().zzM(this.mContext);
        Resources resources = com.google.android.gms.ads.internal.zzw.zzcQ().getResources();
        builderZzM.setTitle(resources != null ? resources.getString(R.string.create_calendar_title) : "Create calendar event");
        builderZzM.setMessage(resources != null ? resources.getString(R.string.create_calendar_message) : "Allow Ad to create a calendar event?");
        builderZzM.setPositiveButton(resources != null ? resources.getString(R.string.accept) : "Accept", new 1());
        builderZzM.setNegativeButton(resources != null ? resources.getString(R.string.decline) : "Decline", new 2());
        builderZzM.create().show();
    }
}
