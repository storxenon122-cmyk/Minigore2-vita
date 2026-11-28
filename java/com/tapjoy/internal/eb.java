package com.tapjoy.internal;

public enum eb implements dq {
    APP(0),
    CAMPAIGN(1),
    CUSTOM(2),
    USAGES(3);

    public static final dn ADAPTER = new a();
    private final int a;

    eb(int i) {
        this.a = i;
    }

    public static eb a(int i) {
        switch (i) {
            case 0:
                return APP;
            case 1:
                return CAMPAIGN;
            case 2:
                return CUSTOM;
            case 3:
                return USAGES;
            default:
                return null;
        }
    }

    @Override
    public final int a() {
        return this.a;
    }

    static final class a extends dj {
        a() {
            super(eb.class);
        }

        @Override
        public final dq a(int i) {
            return eb.a(i);
        }
    }
}
