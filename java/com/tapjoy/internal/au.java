package com.tapjoy.internal;

public final class au {

    public static final class a implements ax {
        private final av a;

        public a(av avVar) {
            this.a = avVar;
        }

        @Override
        public final Object a(Object obj) {
            at atVarA;
            Object objA;
            synchronized (this.a) {
                atVarA = this.a.a(obj, false);
            }
            if (atVarA != null) {
                synchronized (atVarA) {
                    objA = atVarA.a();
                }
                return objA;
            }
            return null;
        }

        @Override
        public final void a(Object obj, Object obj2) {
            at atVarA;
            synchronized (this.a) {
                atVarA = this.a.a(obj, true);
            }
            synchronized (atVarA) {
                atVarA.a(obj2);
            }
        }
    }
}
