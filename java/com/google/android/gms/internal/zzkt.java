package com.google.android.gms.internal;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.R;
import java.util.Map;

@zzme
public class zzkt extends zzkw {
    private final Context mContext;
    private final Map zzFP;

    class 1 implements DialogInterface.OnClickListener {
        final String zzMo;
        final String zzMp;

        1(String str, String str2) {
            this.zzMo = str;
            this.zzMp = str2;
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                ((DownloadManager) zzkt.zza(zzkt.this).getSystemService("download")).enqueue(zzkt.this.zzk(this.zzMo, this.zzMp));
            } catch (IllegalStateException e) {
                zzkt.this.zzaz("Could not store picture.");
            }
        }
    }

    class 2 implements DialogInterface.OnClickListener {
        2() {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            zzkt.this.zzaz("User canceled the download.");
        }
    }

    public zzkt(zzqw zzqwVar, Map map) {
        super(zzqwVar, "storePicture");
        this.zzFP = map;
        this.mContext = zzqwVar.zzlr();
    }

    static Context zza(zzkt zzktVar) {
        return zzktVar.mContext;
    }

    public void execute() {
        if (this.mContext == null) {
            zzaz("Activity context is not available");
            return;
        }
        if (!com.google.android.gms.ads.internal.zzw.zzcM().zzN(this.mContext).zzfn()) {
            zzaz("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.zzFP.get("iurl");
        if (TextUtils.isEmpty(str)) {
            zzaz("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            String strValueOf = String.valueOf(str);
            zzaz(strValueOf.length() != 0 ? "Invalid image url: ".concat(strValueOf) : new String("Invalid image url: "));
            return;
        }
        String strZzay = zzay(str);
        if (!com.google.android.gms.ads.internal.zzw.zzcM().zzaZ(strZzay)) {
            String strValueOf2 = String.valueOf(strZzay);
            zzaz(strValueOf2.length() != 0 ? "Image type not recognized: ".concat(strValueOf2) : new String("Image type not recognized: "));
            return;
        }
        Resources resources = com.google.android.gms.ads.internal.zzw.zzcQ().getResources();
        AlertDialog.Builder builderZzM = com.google.android.gms.ads.internal.zzw.zzcM().zzM(this.mContext);
        builderZzM.setTitle(resources != null ? resources.getString(R.string.store_picture_title) : "Save image");
        builderZzM.setMessage(resources != null ? resources.getString(R.string.store_picture_message) : "Allow Ad to store image in Picture gallery?");
        builderZzM.setPositiveButton(resources != null ? resources.getString(R.string.accept) : "Accept", new 1(str, strZzay));
        builderZzM.setNegativeButton(resources != null ? resources.getString(R.string.decline) : "Decline", new 2());
        builderZzM.create().show();
    }

    String zzay(String str) {
        return Uri.parse(str).getLastPathSegment();
    }

    DownloadManager.Request zzk(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
        com.google.android.gms.ads.internal.zzw.zzcO().zza(request);
        return request;
    }
}
