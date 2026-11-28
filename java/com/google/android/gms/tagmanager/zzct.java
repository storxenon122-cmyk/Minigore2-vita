package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzbjf;
import com.google.android.gms.internal.zzbji;
import com.google.android.gms.internal.zzbjj;
import com.google.android.gms.internal.zzbjk;
import com.google.android.gms.tagmanager.zzbn;
import com.google.android.gms.tagmanager.zzcj;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

class zzct implements Runnable {
    private final Context mContext;
    private final String zzbEU;
    private volatile String zzbFs;
    private final zzbjj zzbHr;
    private final String zzbHs;
    private zzbn zzbHt;
    private volatile zzt zzbHu;
    private volatile String zzbHv;

    zzct(Context context, String str, zzbjj zzbjjVar, zzt zztVar) {
        this.mContext = context;
        this.zzbHr = zzbjjVar;
        this.zzbEU = str;
        this.zzbHu = zztVar;
        String strValueOf = String.valueOf("/r?id=");
        String strValueOf2 = String.valueOf(str);
        this.zzbHs = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        this.zzbFs = this.zzbHs;
        this.zzbHv = null;
    }

    public zzct(Context context, String str, zzt zztVar) {
        this(context, str, new zzbjj(), zztVar);
    }

    private boolean zzRh() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzbo.v("...no network connectivity");
        return false;
    }

    private void zzRi() {
        if (!zzRh()) {
            this.zzbHt.zza(zzbn.zza.NOT_AVAILABLE);
            return;
        }
        zzbo.v("Start loading resource from network ...");
        String strZzRj = zzRj();
        zzbji zzbjiVarZzTF = this.zzbHr.zzTF();
        InputStream inputStreamZzhX = null;
        try {
            try {
                try {
                    inputStreamZzhX = zzbjiVarZzTF.zzhX(strZzRj);
                } catch (IOException e) {
                    String strValueOf = String.valueOf(e.getMessage());
                    zzbo.zzc(new StringBuilder(String.valueOf(strZzRj).length() + 40 + String.valueOf(strValueOf).length()).append("Error when loading resources from url: ").append(strZzRj).append(" ").append(strValueOf).toString(), e);
                    this.zzbHt.zza(zzbn.zza.IO_ERROR);
                    zzbjiVarZzTF.close();
                    return;
                }
            } catch (zzbjk e2) {
                String strValueOf2 = String.valueOf(strZzRj);
                zzbo.zzbh(strValueOf2.length() != 0 ? "Error when loading resource for url: ".concat(strValueOf2) : new String("Error when loading resource for url: "));
                this.zzbHt.zza(zzbn.zza.SERVER_UNAVAILABLE_ERROR);
            } catch (FileNotFoundException e3) {
                String str = this.zzbEU;
                zzbo.zzbh(new StringBuilder(String.valueOf(strZzRj).length() + 79 + String.valueOf(str).length()).append("No data is retrieved from the given url: ").append(strZzRj).append(". Make sure container_id: ").append(str).append(" is correct.").toString());
                this.zzbHt.zza(zzbn.zza.SERVER_ERROR);
                zzbjiVarZzTF.close();
                return;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzbjf.zzc(inputStreamZzhX, byteArrayOutputStream);
                zzaj.zzj zzjVarZzg = zzaj.zzj.zzg(byteArrayOutputStream.toByteArray());
                String strValueOf3 = String.valueOf(zzjVarZzg);
                zzbo.v(new StringBuilder(String.valueOf(strValueOf3).length() + 43).append("Successfully loaded supplemented resource: ").append(strValueOf3).toString());
                if (zzjVarZzg.zzlr == null && zzjVarZzg.zzlq.length == 0) {
                    String strValueOf4 = String.valueOf(this.zzbEU);
                    zzbo.v(strValueOf4.length() != 0 ? "No change for container: ".concat(strValueOf4) : new String("No change for container: "));
                }
                this.zzbHt.onSuccess(zzjVarZzg);
                zzbjiVarZzTF.close();
                zzbo.v("Load resource from network finished.");
            } catch (IOException e4) {
                String strValueOf5 = String.valueOf(e4.getMessage());
                zzbo.zzc(new StringBuilder(String.valueOf(strZzRj).length() + 51 + String.valueOf(strValueOf5).length()).append("Error when parsing downloaded resources from url: ").append(strZzRj).append(" ").append(strValueOf5).toString(), e4);
                this.zzbHt.zza(zzbn.zza.SERVER_ERROR);
                zzbjiVarZzTF.close();
            }
        } catch (Throwable th) {
            zzbjiVarZzTF.close();
            throw th;
        }
    }

    @Override
    public void run() {
        if (this.zzbHt == null) {
            throw new IllegalStateException("callback must be set before execute");
        }
        zzRi();
    }

    String zzRj() {
        String strValueOf = String.valueOf(this.zzbHu.zzQv());
        String str = this.zzbFs;
        String strValueOf2 = String.valueOf("&v=a65833898");
        String string = new StringBuilder(String.valueOf(strValueOf).length() + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append(strValueOf).append(str).append(strValueOf2).toString();
        if (this.zzbHv != null && !this.zzbHv.trim().equals("")) {
            String strValueOf3 = String.valueOf(string);
            String strValueOf4 = String.valueOf("&pv=");
            String str2 = this.zzbHv;
            string = new StringBuilder(String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(str2).length()).append(strValueOf3).append(strValueOf4).append(str2).toString();
        }
        if (!zzcj.zzRe().zzRf().equals(zzcj.zza.zzbHj)) {
            return string;
        }
        String strValueOf5 = String.valueOf(string);
        String strValueOf6 = String.valueOf("&gtm_debug=x");
        return strValueOf6.length() != 0 ? strValueOf5.concat(strValueOf6) : new String(strValueOf5);
    }

    void zza(zzbn zzbnVar) {
        this.zzbHt = zzbnVar;
    }

    void zzgZ(String str) {
        if (str == null) {
            this.zzbFs = this.zzbHs;
            return;
        }
        String strValueOf = String.valueOf(str);
        zzbo.zzbf(strValueOf.length() != 0 ? "Setting CTFE URL path: ".concat(strValueOf) : new String("Setting CTFE URL path: "));
        this.zzbFs = str;
    }

    void zzho(String str) {
        String strValueOf = String.valueOf(str);
        zzbo.zzbf(strValueOf.length() != 0 ? "Setting previous container version: ".concat(strValueOf) : new String("Setting previous container version: "));
        this.zzbHv = str;
    }
}
