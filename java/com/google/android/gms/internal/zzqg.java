package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import com.google.android.gms.internal.zzqe;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

@zzme
public class zzqg implements zzqe.zza {

    @Nullable
    private final String zzIA;

    public zzqg() {
        this(null);
    }

    public zzqg(@Nullable String str) {
        this.zzIA = str;
    }

    @Override
    @WorkerThread
    public void zzu(String str) {
        try {
            String strValueOf = String.valueOf(str);
            zzqf.zzbf(strValueOf.length() != 0 ? "Pinging URL: ".concat(strValueOf) : new String("Pinging URL: "));
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                zzel.zzeT().zza(true, httpURLConnection, this.zzIA);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    zzqf.zzbh(new StringBuilder(String.valueOf(str).length() + 65).append("Received non-success response code ").append(responseCode).append(" from pinging URL: ").append(str).toString());
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e) {
            String strValueOf2 = String.valueOf(e.getMessage());
            zzqf.zzbh(new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(strValueOf2).length()).append("Error while pinging URL: ").append(str).append(". ").append(strValueOf2).toString());
        } catch (IndexOutOfBoundsException e2) {
            String strValueOf3 = String.valueOf(e2.getMessage());
            zzqf.zzbh(new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(strValueOf3).length()).append("Error while parsing ping URL: ").append(str).append(". ").append(strValueOf3).toString());
        } catch (RuntimeException e3) {
            String strValueOf4 = String.valueOf(e3.getMessage());
            zzqf.zzbh(new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(strValueOf4).length()).append("Error while pinging URL: ").append(str).append(". ").append(strValueOf4).toString());
        }
    }
}
