package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

@zzme
public class zzgf {
    final Context mContext;
    BlockingQueue zzFA;
    ExecutorService zzFB;
    LinkedHashMap zzFC = new LinkedHashMap();
    Map zzFD = new HashMap();
    private AtomicBoolean zzFE = new AtomicBoolean(false);
    private File zzFF;
    String zzFy;
    final String zzwd;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() throws Throwable {
            zzgf.zza(zzgf.this);
        }
    }

    public zzgf(Context context, String str, String str2, Map map) {
        File externalStorageDirectory;
        this.mContext = context;
        this.zzwd = str;
        this.zzFy = str2;
        this.zzFE.set(((Boolean) zzgd.zzCb.get()).booleanValue());
        if (this.zzFE.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            this.zzFF = new File(externalStorageDirectory, "sdk_csi_data.txt");
        }
        for (Map.Entry entry : map.entrySet()) {
            this.zzFC.put((String) entry.getKey(), (String) entry.getValue());
        }
        this.zzFA = new ArrayBlockingQueue(30);
        this.zzFB = Executors.newSingleThreadExecutor();
        this.zzFB.execute(new 1());
        this.zzFD.put("action", zzgi.zzFI);
        this.zzFD.put("ad_format", zzgi.zzFI);
        this.zzFD.put("e", zzgi.zzFJ);
    }

    static void zza(zzgf zzgfVar) throws Throwable {
        zzgfVar.zzfx();
    }

    private void zzb(Map map, String str) throws Throwable {
        String strZza = zza(this.zzFy, map, str);
        if (this.zzFE.get()) {
            zzc(this.zzFF, strZza);
        } else {
            com.google.android.gms.ads.internal.zzw.zzcM().zzf(this.mContext, this.zzwd, strZza);
        }
    }

    private void zzc(@Nullable File file, String str) throws Throwable {
        ?? r1;
        FileOutputStream fileOutputStream;
        if (file == null) {
            zzpk.zzbh("CsiReporter: File doesn't exists. Cannot write CSI data to file.");
            return;
        }
        try {
            try {
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write(str.getBytes());
                    fileOutputStream.write(10);
                    try {
                        fileOutputStream.close();
                        r1 = fileOutputStream;
                    } catch (IOException e) {
                        zzpk.zzc("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    zzpk.zzc("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    r1 = fileOutputStream;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            r1 = fileOutputStream;
                        } catch (IOException e3) {
                            zzpk.zzc("CsiReporter: Cannot close file: sdk_csi_data.txt.", e3);
                            r1 = "CsiReporter: Cannot close file: sdk_csi_data.txt.";
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException e4) {
                        zzpk.zzc("CsiReporter: Cannot close file: sdk_csi_data.txt.", e4);
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            r1 = 0;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    private void zzfx() throws Throwable {
        while (true) {
            try {
                zzgl zzglVar = (zzgl) this.zzFA.take();
                String strZzfD = zzglVar.zzfD();
                if (!TextUtils.isEmpty(strZzfD)) {
                    zzb(zza(this.zzFC, zzglVar.zzfE()), strZzfD);
                }
            } catch (InterruptedException e) {
                zzpk.zzc("CsiReporter:reporter interrupted", e);
                return;
            }
        }
    }

    public zzgi zzV(String str) {
        zzgi zzgiVar = (zzgi) this.zzFD.get(str);
        return zzgiVar != null ? zzgiVar : zzgi.zzFH;
    }

    String zza(String str, Map map, @NonNull String str2) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        StringBuilder sb = new StringBuilder(builderBuildUpon.build().toString());
        sb.append("&").append("it").append("=").append(str2);
        return sb.toString();
    }

    Map zza(Map map, @Nullable Map map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (map2 == null) {
            return linkedHashMap;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            linkedHashMap.put(str, zzV(str).zzg((String) linkedHashMap.get(str), str2));
        }
        return linkedHashMap;
    }

    public boolean zza(zzgl zzglVar) {
        return this.zzFA.offer(zzglVar);
    }

    public void zzc(@Nullable List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzFC.put("e", TextUtils.join(",", list));
    }
}
