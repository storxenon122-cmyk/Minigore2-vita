package com.fyber.mediation;

import java.lang.reflect.InvocationTargetException;

final class b implements Runnable {
    final String a;
    final Class[] b;
    final Object[] c;
    final MediationAdapter d;

    b(MediationAdapter mediationAdapter, String str, Class[] clsArr, Object[] objArr) {
        this.d = mediationAdapter;
        this.a = str;
        this.b = clsArr;
        this.c = objArr;
    }

    @Override
    public final void run() {
        for (Object obj : this.d.getListeners()) {
            try {
                obj.getClass().getDeclaredMethod(this.a, this.b).invoke(obj, this.c);
            } catch (IllegalAccessException e) {
            } catch (IllegalArgumentException e2) {
            } catch (NoSuchMethodException e3) {
            } catch (SecurityException e4) {
            } catch (InvocationTargetException e5) {
            }
        }
    }
}
