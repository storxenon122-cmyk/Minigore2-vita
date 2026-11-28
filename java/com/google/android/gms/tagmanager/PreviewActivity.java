package com.google.android.gms.tagmanager;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public class PreviewActivity extends Activity {

    class 1 implements DialogInterface.OnClickListener {
        1(PreviewActivity previewActivity) {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    private void zzp(String str, String str2, String str3) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
        alertDialogCreate.setTitle(str);
        alertDialogCreate.setMessage(str2);
        alertDialogCreate.setButton(-1, str3, new 1(this));
        alertDialogCreate.show();
    }

    @Override
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            zzbo.zzbg("Preview activity");
            Uri data = getIntent().getData();
            if (!TagManager.getInstance(this).zzv(data)) {
                String strValueOf = String.valueOf(data);
                String string = new StringBuilder(String.valueOf(strValueOf).length() + 73).append("Cannot preview the app with the uri: ").append(strValueOf).append(". Launching current version instead.").toString();
                zzbo.zzbh(string);
                zzp("Preview failure", string, "Continue");
            }
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage == null) {
                String strValueOf2 = String.valueOf(getPackageName());
                zzbo.zzbg(strValueOf2.length() != 0 ? "No launch activity found for package name: ".concat(strValueOf2) : new String("No launch activity found for package name: "));
            } else {
                String strValueOf3 = String.valueOf(getPackageName());
                zzbo.zzbg(strValueOf3.length() != 0 ? "Invoke the launch activity for package name: ".concat(strValueOf3) : new String("Invoke the launch activity for package name: "));
                startActivity(launchIntentForPackage);
            }
        } catch (Exception e) {
            String strValueOf4 = String.valueOf(e.getMessage());
            zzbo.e(strValueOf4.length() != 0 ? "Calling preview threw an exception: ".concat(strValueOf4) : new String("Calling preview threw an exception: "));
        }
    }
}
