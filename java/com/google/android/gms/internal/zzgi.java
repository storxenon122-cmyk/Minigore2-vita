package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.Map;

@zzme
public abstract class zzgi {

    @zzme
    public static final zzgi zzFH = new 1();

    @zzme
    public static final zzgi zzFI = new 2();

    @zzme
    public static final zzgi zzFJ = new 3();

    final class 1 extends zzgi {
        1() {
        }

        @Override
        public String zzg(@Nullable String str, String str2) {
            return str2;
        }
    }

    final class 2 extends zzgi {
        2() {
        }

        @Override
        public String zzg(@Nullable String str, String str2) {
            return str != null ? str : str2;
        }
    }

    final class 3 extends zzgi {
        3() {
        }

        @Nullable
        private String zzW(@Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            int i = 0;
            int length = str.length();
            while (i < str.length() && str.charAt(i) == ',') {
                i++;
            }
            while (length > 0 && str.charAt(length - 1) == ',') {
                length--;
            }
            return (i == 0 && length == str.length()) ? str : str.substring(i, length);
        }

        @Override
        public String zzg(@Nullable String str, String str2) {
            String strZzW = zzW(str);
            String strZzW2 = zzW(str2);
            return TextUtils.isEmpty(strZzW) ? strZzW2 : TextUtils.isEmpty(strZzW2) ? strZzW : new StringBuilder(String.valueOf(strZzW).length() + 1 + String.valueOf(strZzW2).length()).append(strZzW).append(",").append(strZzW2).toString();
        }
    }

    public final void zza(Map map, String str, String str2) {
        map.put(str, zzg((String) map.get(str), str2));
    }

    public abstract String zzg(@Nullable String str, String str2);
}
