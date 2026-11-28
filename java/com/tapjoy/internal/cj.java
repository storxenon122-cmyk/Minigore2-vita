package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

public final class cj implements ci {
    private final String a;
    private final URL b;

    public cj(String str, URL url) {
        this.a = str;
        this.b = url;
    }

    @Override
    public final Object a(cf cfVar) throws IOException {
        URI uri;
        URL url = new URL(this.b, cfVar.c());
        String strB = cfVar.b();
        if ("GET".equals(strB) || "DELETE".equals(strB)) {
            Map mapE = cfVar.e();
            if (!mapE.isEmpty()) {
                url = new URL(url, url.getPath() + "?" + en.a(mapE));
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) em.a(url);
        httpURLConnection.setRequestMethod(strB);
        httpURLConnection.setRequestProperty("User-Agent", this.a);
        for (Map.Entry entry : cfVar.a().entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), entry.getValue().toString());
        }
        if (!"GET".equals(strB) && !"DELETE".equals(strB)) {
            if ("POST".equals(strB) || "PUT".equals(strB)) {
                String strD = cfVar.d();
                if (strD == null) {
                    en.a(httpURLConnection, "application/x-www-form-urlencoded", en.a(cfVar.e()), cp.c);
                } else if ("application/json".equals(strD)) {
                    en.a(httpURLConnection, "application/json; charset=utf-8", bm.a((Object) cfVar.e()), cp.c);
                } else {
                    throw new IllegalArgumentException("Unknown content type: " + strD);
                }
            } else {
                throw new IllegalArgumentException("Unknown method: " + strB);
            }
        }
        httpURLConnection.connect();
        switch (httpURLConnection.getResponseCode()) {
            case 200:
            case 201:
            case 409:
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        uri = httpURLConnection.getURL().toURI();
                        break;
                    } catch (URISyntaxException e) {
                        uri = null;
                    }
                    return cfVar.a(uri, inputStream);
                } finally {
                    inputStream.close();
                }
            default:
                throw new IOException("Unexpected status code: " + httpURLConnection.getResponseCode());
        }
    }
}
