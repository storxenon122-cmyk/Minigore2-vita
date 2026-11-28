package com.tapjoy.internal;

import java.io.IOException;
import java.nio.CharBuffer;

public final class db {
    private static long a(Readable readable, Appendable appendable) throws IOException {
        CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
        long j = 0;
        while (true) {
            int i = readable.read(charBufferAllocate);
            if (i != -1) {
                charBufferAllocate.flip();
                appendable.append(charBufferAllocate, 0, i);
                j += (long) i;
            } else {
                return j;
            }
        }
    }

    public static String a(Readable readable) throws IOException {
        StringBuilder sb = new StringBuilder();
        a(readable, sb);
        return sb.toString();
    }
}
