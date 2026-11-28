package com.fyber.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;

public final class k extends a<k, String> {
    public static k b(String str) throws MalformedURLException {
        return new k(str);
    }

    private k(String str) throws MalformedURLException {
        super(str);
    }

    @Override
    protected final Object a(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStreamC = c(httpURLConnection);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStreamC.read(bArr);
            if (i > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.close();
                return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            }
        }
    }
}
