package com.tapjoy.internal;

public enum dk {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);

    final int e;

    dk(int i) {
        this.e = i;
    }

    public final dn a() {
        switch (this) {
            case VARINT:
                return dn.j;
            case FIXED32:
                return dn.g;
            case FIXED64:
                return dn.l;
            case LENGTH_DELIMITED:
                return dn.q;
            default:
                throw new AssertionError();
        }
    }
}
