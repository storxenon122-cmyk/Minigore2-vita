package com.fyber.mediation;

import java.util.HashMap;
import java.util.Locale;

final class e extends HashMap<String, MediationAdapter> {
    private static final long serialVersionUID = 3512263289646462602L;
    final d a;

    e(d dVar) {
        this.a = dVar;
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        return (MediationAdapter) super.put(((String) obj).toLowerCase(Locale.ENGLISH), (MediationAdapter) obj2);
    }

    @Override
    public final Object get(Object obj) {
        return (MediationAdapter) super.get(obj.toString().toLowerCase(Locale.ENGLISH));
    }
}
