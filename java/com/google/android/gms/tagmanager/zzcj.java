package com.google.android.gms.tagmanager;

import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

class zzcj {
    private static zzcj zzbHd;
    private volatile String zzbEU;
    private volatile zza zzbHe;
    private volatile String zzbHf;
    private volatile String zzbHg;

    enum zza {
        NONE,
        CONTAINER,
        CONTAINER_DEBUG
    }

    zzcj() {
        clear();
    }

    static zzcj zzRe() {
        zzcj zzcjVar;
        synchronized (zzcj.class) {
            if (zzbHd == null) {
                zzbHd = new zzcj();
            }
            zzcjVar = zzbHd;
        }
        return zzcjVar;
    }

    private String zzhn(String str) {
        return str.split("&")[0].split("=")[1];
    }

    private String zzw(Uri uri) {
        return uri.getQuery().replace("&gtm_debug=x", "");
    }

    void clear() {
        this.zzbHe = zza.NONE;
        this.zzbHf = null;
        this.zzbEU = null;
        this.zzbHg = null;
    }

    String getContainerId() {
        return this.zzbEU;
    }

    zza zzRf() {
        return this.zzbHe;
    }

    String zzRg() {
        return this.zzbHf;
    }

    synchronized boolean zzv(Uri uri) {
        boolean z = true;
        synchronized (this) {
            try {
                String strDecode = URLDecoder.decode(uri.toString(), "UTF-8");
                if (strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_auth=\\S+&gtm_preview=\\d+(&gtm_debug=x)?$")) {
                    String strValueOf = String.valueOf(strDecode);
                    zzbo.v(strValueOf.length() != 0 ? "Container preview url: ".concat(strValueOf) : new String("Container preview url: "));
                    if (strDecode.matches(".*?&gtm_debug=x$")) {
                        this.zzbHe = zza.CONTAINER_DEBUG;
                    } else {
                        this.zzbHe = zza.CONTAINER;
                    }
                    this.zzbHg = zzw(uri);
                    if (this.zzbHe == zza.CONTAINER || this.zzbHe == zza.CONTAINER_DEBUG) {
                        String strValueOf2 = String.valueOf("/r?");
                        String strValueOf3 = String.valueOf(this.zzbHg);
                        this.zzbHf = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                    }
                    this.zzbEU = zzhn(this.zzbHg);
                } else if (!strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_preview=$")) {
                    String strValueOf4 = String.valueOf(strDecode);
                    zzbo.zzbh(strValueOf4.length() != 0 ? "Invalid preview uri: ".concat(strValueOf4) : new String("Invalid preview uri: "));
                    z = false;
                } else if (zzhn(uri.getQuery()).equals(this.zzbEU)) {
                    String strValueOf5 = String.valueOf(this.zzbEU);
                    zzbo.v(strValueOf5.length() != 0 ? "Exit preview mode for container: ".concat(strValueOf5) : new String("Exit preview mode for container: "));
                    this.zzbHe = zza.NONE;
                    this.zzbHf = null;
                } else {
                    z = false;
                }
            } catch (UnsupportedEncodingException e) {
                z = false;
            }
        }
        return z;
    }
}
