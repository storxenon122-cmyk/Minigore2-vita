package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public final class zzd implements zzi {
    private static final Uri zzabS;
    private final LogPrinter zzabT = new LogPrinter(4, "GA/LogCatTransport");

    class 1 implements Comparator<zzf> {
        1(zzd zzdVar) {
        }

        @Override
        public int compare(zzf zzfVar, zzf zzfVar2) {
            return zzfVar.getClass().getCanonicalName().compareTo(zzfVar2.getClass().getCanonicalName());
        }
    }

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("local");
        zzabS = builder.build();
    }

    @Override
    public void zzb(zze zzeVar) {
        ArrayList arrayList = new ArrayList(zzeVar.zzmD());
        Collections.sort(arrayList, new 1(this));
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String string = ((zzf) it.next()).toString();
            if (!TextUtils.isEmpty(string)) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(string);
            }
        }
        this.zzabT.println(sb.toString());
    }

    @Override
    public Uri zzmr() {
        return zzabS;
    }
}
