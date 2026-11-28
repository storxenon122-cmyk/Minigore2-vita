package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import com.tapjoy.internal.fz;
import com.tapjoy.internal.l;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class InstallReferrerReceiver extends l {
    @Override
    public void onReceive(Context context, Intent intent) {
        String strA = fz.a(context, intent);
        int iA = a(context, intent);
        if (intent.getBooleanExtra("fiverocks:verify", false) && isOrderedBroadcast()) {
            setResultCode(iA + 1);
            if (strA != null) {
                try {
                    setResultData("http://play.google.com/store/apps/details?id=" + context.getPackageName() + "&referrer=" + URLEncoder.encode(strA, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                }
            }
        }
    }
}
