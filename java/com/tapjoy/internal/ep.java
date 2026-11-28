package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public final class ep {
    public static Object a(Object obj, Class cls) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(obj, Thread.currentThread(), Looper.myLooper()));
    }

    static class a implements InvocationHandler {
        private final Object a;
        private final Thread b;
        private final Looper c;

        static Object a(a aVar) {
            return aVar.a;
        }

        public a(Object obj, Thread thread, Looper looper) {
            this.a = obj;
            this.b = thread;
            this.c = looper;
        }

        @Override
        public final Object invoke(Object proxy, Method method, Object[] args) {
            if (this.b == Thread.currentThread()) {
                return method.invoke(this.a, args);
            }
            if (!method.getReturnType().equals(Void.TYPE)) {
                throw new UnsupportedOperationException("method not return void: " + method.getName());
            }
            1 r1 = new 1(method, args);
            if (this.c != null && new Handler(this.c).post(r1)) {
                return null;
            }
            if (this.b == fr.b() && fr.a.a(r1)) {
                return null;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null || !new Handler(mainLooper).post(r1)) {
                return method.invoke(this.a, args);
            }
            return null;
        }

        final class 1 implements Runnable {
            final Method a;
            final Object[] b;

            1(Method method, Object[] objArr) {
                this.a = method;
                this.b = objArr;
            }

            @Override
            public final void run() {
                try {
                    this.a.invoke(a.a(a.this), this.b);
                } catch (IllegalAccessException e) {
                    throw cu.a(e);
                } catch (IllegalArgumentException e2) {
                    throw cu.a(e2);
                } catch (InvocationTargetException e3) {
                    throw cu.a(e3);
                }
            }
        }
    }
}
