package com.tapjoy.internal;

import java.io.IOException;
import java.io.Writer;

public final class br implements bq {
    public final String a;

    public br(String str) {
        this.a = str;
    }

    @Override
    public final void a(Writer writer) throws IOException {
        writer.write(this.a);
    }

    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof br) {
            return this.a.equals(((br) o).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
