package com.fyber.currency.a;

import com.fyber.b.s;
import com.fyber.currency.VirtualCurrencyErrorResponse;
import com.fyber.utils.FyberLogger;
import java.util.Calendar;
import java.util.HashMap;

public final class a {
    public static final VirtualCurrencyErrorResponse a = new VirtualCurrencyErrorResponse(VirtualCurrencyErrorResponse.ErrorType.ERROR_OTHER, "", "Unknown error");
    private HashMap b = new HashMap();

    public final s.a a(String str, String str2) {
        Calendar calendar = Calendar.getInstance();
        a aVar = (a) this.b.get(str != null ? str : str2);
        if (aVar == null) {
            a aVar2 = new a(this, (byte) 0);
            a.a(aVar2, calendar);
            this.b.put(str != null ? str : str2, aVar2);
            aVar = aVar2;
        }
        if (!calendar.before(a.a(aVar))) {
            calendar.add(13, 15);
            a aVar3 = (a) this.b.get(str != null ? str : str2);
            if (aVar3 == null) {
                aVar3 = new a(this, (byte) 0);
                HashMap map = this.b;
                if (str == null) {
                    str = str2;
                }
                map.put(str, aVar3);
            }
            a.a(aVar3, calendar);
            return null;
        }
        a aVar4 = (a) this.b.get(str != null ? str : str2);
        if (aVar4 == null) {
            aVar4 = new a(this, (byte) 0);
            a.a(aVar4, Calendar.getInstance());
            HashMap map2 = this.b;
            if (str == null) {
                str = str2;
            }
            map2.put(str, aVar4);
        }
        s.a aVarB = a.b(aVar4);
        if (aVarB == null) {
            return a;
        }
        FyberLogger.d("VCSCache", "The VCS was queried less than 15s ago.Replying with cached response");
        return aVarB;
    }

    private class a {
        private Calendar b;
        private s.a c;

        private a() {
        }

        a(a aVar, byte b) {
            this();
        }

        static s.a a(a aVar, s.a aVar2) {
            aVar.c = aVar2;
            return aVar2;
        }

        static Calendar a(a aVar) {
            return aVar.b;
        }

        static Calendar a(a aVar, Calendar calendar) {
            aVar.b = calendar;
            return calendar;
        }

        static s.a b(a aVar) {
            return aVar.c;
        }
    }

    public final void a(s.a aVar, String str, String str2) {
        a aVar2 = (a) this.b.get(str != null ? str : str2);
        if (aVar2 == null) {
            aVar2 = new a(this, (byte) 0);
            HashMap map = this.b;
            if (str == null) {
                str = str2;
            }
            map.put(str, aVar2);
        }
        a.a(aVar2, aVar);
    }
}
