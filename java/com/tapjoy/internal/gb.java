package com.tapjoy.internal;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import com.tapjoy.TapjoyReceiver;
import com.tapjoy.internal.a;
import com.tapjoy.internal.dy;

public final class gb extends r {
    private static gb c;

    public static synchronized gb b(Context context) {
        if (c == null) {
            c = new gb(context);
        }
        return c;
    }

    final class 1 implements t {
        1() {
        }

        @Override
        public final String a(Context context) {
            return gj.a(context).b.getString("gcm.senderIds", "");
        }

        @Override
        public final void a(Context context, String str) {
            p.a(gj.a(context).b, "gcm.senderIds", str);
        }

        @Override
        public final String b(Context context) {
            return gj.a(context).b.getString("gcm.regId", "");
        }

        @Override
        public final void b(Context context, String str) {
            p.a(gj.a(context).b, "gcm.regId", str);
        }

        @Override
        public final boolean c(Context context) {
            return gj.a(context).b.getBoolean("gcm.stale", true);
        }

        @Override
        public final void a(Context context, boolean z) {
            p.a(gj.a(context).b, "gcm.stale", z);
        }

        @Override
        public final int d(Context context) {
            return gj.a(context).b.getInt("gcm.appVersion", Integer.MIN_VALUE);
        }

        @Override
        public final void a(Context context, int i) {
            p.a(gj.a(context).b, "gcm.appVersion", i);
        }

        @Override
        public final boolean e(Context context) {
            return gj.a(context).b.getBoolean("gcm.onServer", false);
        }

        @Override
        public final void b(Context context, boolean z) {
            gj.a(context).a(z);
        }

        @Override
        public final long f(Context context) {
            return gj.a(context).b.getLong("gcm.onServerExpirationTime", 0L);
        }

        @Override
        public final void a(Context context, long j) {
            SharedPreferences.Editor editorEdit = gj.a(context).b.edit();
            editorEdit.putLong("gcm.onServerExpirationTime", j);
            editorEdit.commit();
        }

        @Override
        public final int g(Context context) {
            return gj.a(context).b.getInt("gcm.backoff", 0);
        }

        @Override
        public final void b(Context context, int i) {
            p.a(gj.a(context).b, "gcm.backoff", i);
        }
    }

    private gb(Context context) {
        super(context, new 1());
    }

    final void e(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        super.a(this.a);
        super.a(new String[]{str}[0]);
    }

    @Override
    public final void a(Context context, String str) {
        new Object[1][0] = str;
        fz.a(context).a(str);
    }

    @Override
    public final void b(String str) {
        new Object[1][0] = str;
        a();
    }

    @Override
    public final boolean a(Context context, Intent intent) {
        boolean z;
        Object[] objArr = {intent, intent.getExtras()};
        String stringExtra = intent.getStringExtra("fiverocks");
        if (stringExtra != null) {
            if (!gc.a(context).f()) {
                String stringExtra2 = intent.getStringExtra("title");
                String stringExtra3 = intent.getStringExtra("message");
                if (stringExtra3 != null) {
                    Bundle extras = intent.getExtras();
                    Object obj = extras.get("rich");
                    Object obj2 = extras.get("sound");
                    Object obj3 = extras.get("important");
                    String string = extras.getString("payload");
                    Object obj4 = extras.get("always");
                    boolean z2 = "true".equals(obj4) || Boolean.TRUE.equals(obj4);
                    Object obj5 = extras.get("repeatable");
                    boolean z3 = "true".equals(obj5) || Boolean.TRUE.equals(obj5);
                    String string2 = extras.getString("placement");
                    int iB = b(extras.get("nid"));
                    if (z2 || !fz.a(context).d()) {
                        String strA = ct.a(stringExtra2);
                        boolean zA = a(obj);
                        boolean zA2 = a(obj2);
                        a(obj3);
                        Notification notificationA = a(context, stringExtra, strA, stringExtra3, zA, zA2, string, string2, iB);
                        fz fzVarA = fz.a(context);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        fzVarA.b(context);
                        if (fzVarA.f.a(stringExtra, jCurrentTimeMillis, z3)) {
                            fy fyVar = fzVarA.g;
                            dy.a aVarA = fyVar.a(eb.APP, "push_show");
                            aVarA.s = new ef(null, null, stringExtra);
                            fyVar.a(aVarA);
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            ((NotificationManager) context.getSystemService("notification")).notify(iB, notificationA);
                        }
                    }
                }
                return true;
            }
            fy fyVar2 = fz.a(context).g;
            dy.a aVarA2 = fyVar2.a(eb.APP, "push_ignore");
            aVarA2.s = new ef(null, null, stringExtra);
            fyVar2.a(aVarA2);
            return true;
        }
        return false;
    }

    private static boolean a(Object obj) {
        return Boolean.TRUE.equals(obj) || "true".equals(obj);
    }

    private static int b(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
            }
        }
        return 0;
    }

    @Override
    public final void a(int i) {
        new Object[1][0] = Integer.valueOf(i);
    }

    @Override
    public final boolean c(String str) {
        new Object[1][0] = str;
        return true;
    }

    @Override
    public final boolean d(String str) {
        new Object[1][0] = str;
        return false;
    }

    private static int a(Bundle bundle, String str, Context context) {
        if (bundle != null) {
            Object obj = bundle.get(str);
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                try {
                    if ("drawable".equals(context.getResources().getResourceTypeName(iIntValue))) {
                        return iIntValue;
                    }
                } catch (Resources.NotFoundException e) {
                }
            }
            if (obj != null) {
                Object[] objArr = {str};
                if (fw.a) {
                    ac.a(4, "Tapjoy", "meta-data of {} invalid", objArr);
                }
            }
        }
        return 0;
    }

    private static Notification a(Context context, String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, int i) {
        Spanned spannedFromHtml;
        CharSequence applicationLabel;
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) TapjoyReceiver.class);
        intent.setAction("com.tapjoy.PUSH_CLICK");
        intent.putExtra("com.tapjoy.PUSH_ID", str);
        if (str4 != null) {
            intent.putExtra("com.tapjoy.PUSH_PAYLOAD", str4);
        }
        if (str5 != null) {
            intent.putExtra("com.tapjoy.PUSH_PLACEMENT", str5);
        }
        int i2 = 134217728;
        if (Build.VERSION.SDK_INT == 19) {
            i2 = 268435456;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i, intent, i2);
        if (broadcast == null) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            int length = str2.length();
            CharSequence charSequence = str2;
            if (length == 0) {
                applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            } else if (z) {
                spannedFromHtml = Html.fromHtml(str2);
            }
            if (z) {
                charSequence = spannedFromHtml;
                charSequence = applicationLabel;
                str3 = Html.fromHtml(str3);
            }
            charSequence = spannedFromHtml;
            charSequence = applicationLabel;
            int iA = a(applicationInfo.metaData, "com.tapjoy.notification.icon", context);
            if (iA == 0) {
                iA = applicationInfo.icon != 0 ? applicationInfo.icon : 17301651;
            }
            int iA2 = a(applicationInfo.metaData, "com.tapjoy.notification.icon.large", context);
            Bitmap bitmapDecodeResource = iA2 != 0 ? BitmapFactory.decodeResource(context.getResources(), iA2) : null;
            a.d dVar = new a.d(context);
            dVar.r.icon = iA;
            dVar.r.tickerText = charSequence;
            dVar.b = charSequence;
            dVar.c = str3;
            dVar.d = broadcast;
            dVar.r.flags |= 16;
            a.c cVar = new a.c();
            cVar.e = charSequence;
            cVar.a = str3;
            a.d dVarA = dVar.a(cVar);
            if (z2) {
                dVarA.r.defaults = 1;
            }
            if (bitmapDecodeResource != null) {
                dVarA.g = bitmapDecodeResource;
            }
            return a.a().a(dVarA);
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }
}
