package com.google.android.gms.internal;

import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzag;
import com.google.android.gms.internal.zzay;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class zzbd {
    protected Context zzqn;
    protected Context zzqo;
    private ExecutorService zzqp;
    private DexClassLoader zzqq;
    private zzay zzqr;
    private byte[] zzqs;
    private zzaq zzqz;
    private static final String TAG = zzbd.class.getSimpleName();
    protected static final Object zzqy = new Object();
    protected static final Object zzqC = new Object();
    private static com.google.android.gms.common.zze zzqE = null;
    private volatile AdvertisingIdClient zzqt = null;
    private volatile boolean zzpU = false;
    private Future zzqu = null;
    private volatile zzag.zza zzqv = null;
    private Future zzqw = null;
    private volatile boolean zzqx = false;
    private GoogleApiClient zzqA = null;
    protected boolean zzqB = false;
    protected boolean zzqD = false;
    protected boolean zzqF = false;
    private Map zzqG = new HashMap();

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzbd.zzb(zzbd.this);
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            zzbd.zzc(zzbd.this);
            synchronized (zzbd.zzqy) {
                zzbd.zza(zzbd.this, false);
            }
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            zzgd.initialize(zzbd.this.zzqn);
        }
    }

    private zzbd(Context context) {
        this.zzqn = context;
        this.zzqo = context.getApplicationContext();
    }

    public static zzbd zza(Context context, String str, String str2, boolean z) throws Throwable {
        zzbd zzbdVar = new zzbd(context);
        try {
            zzbdVar.zzb(str, str2, z);
            return zzbdVar;
        } catch (zzba e) {
            return null;
        }
    }

    @NonNull
    private File zza(String str, File file, String str2) throws zzay.zza, IOException {
        File file2 = new File(String.format("%s/%s.jar", file, str2));
        if (!file2.exists()) {
            byte[] bArrZzc = this.zzqr.zzc(this.zzqs, str);
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(bArrZzc, 0, bArrZzc.length);
            fileOutputStream.close();
        }
        return file2;
    }

    private void zza(File file) {
        if (file.exists()) {
            file.delete();
        } else {
            Log.d(TAG, String.format("File %s not found. No need for deletion", file.getAbsolutePath()));
        }
    }

    private void zza(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileInputStream = null;
        fileInputStream = null;
        FileInputStream fileInputStream2 = null;
        File file2 = new File(String.format("%s/%s.tmp", file, str));
        if (file2.exists()) {
            return;
        }
        File file3 = new File(String.format("%s/%s.dex", file, str));
        if (file3.exists()) {
            long length = file3.length();
            if (length > 0) {
                byte[] bArr = new byte[(int) length];
                try {
                    fileInputStream = new FileInputStream(file3);
                    try {
                        if (fileInputStream.read(bArr) <= 0) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e) {
                            }
                            zza(file3);
                            return;
                        }
                        zzag.zzd zzdVar = new zzag.zzd();
                        zzdVar.zzcx = Build.VERSION.SDK.getBytes();
                        zzdVar.zzcw = str.getBytes();
                        byte[] bytes = this.zzqr.zzd(this.zzqs, bArr).getBytes();
                        zzdVar.data = bytes;
                        zzdVar.zzcv = zzao.zzh(bytes);
                        file2.createNewFile();
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArrZzf = zzbxt.zzf(zzdVar);
                            fileOutputStream.write(bArrZzf, 0, bArrZzf.length);
                            fileOutputStream.close();
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e3) {
                            }
                            zza(file3);
                            return;
                        } catch (zzay.zza e4) {
                            fileInputStream2 = fileInputStream;
                        } catch (IOException e5) {
                            fileInputStream2 = fileInputStream;
                        } catch (NoSuchAlgorithmException e6) {
                            fileInputStream2 = fileInputStream;
                        } catch (Throwable th) {
                            fileOutputStream2 = fileOutputStream;
                            th = th;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e7) {
                                }
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e8) {
                                }
                            }
                            zza(file3);
                            throw th;
                        }
                    } catch (zzay.zza e9) {
                        fileOutputStream = null;
                        fileInputStream2 = fileInputStream;
                    } catch (IOException e10) {
                        fileOutputStream = null;
                        fileInputStream2 = fileInputStream;
                    } catch (NoSuchAlgorithmException e11) {
                        fileOutputStream = null;
                        fileInputStream2 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (zzay.zza e12) {
                    fileOutputStream = null;
                } catch (IOException e13) {
                    fileOutputStream = null;
                } catch (NoSuchAlgorithmException e14) {
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e15) {
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e16) {
                    }
                }
                zza(file3);
            }
        }
    }

    static boolean zza(zzbd zzbdVar, boolean z) {
        zzbdVar.zzqx = z;
        return z;
    }

    private void zzaT() {
        try {
            if (this.zzqt != null || this.zzqo == null) {
                return;
            }
            AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(this.zzqo);
            advertisingIdClient.start();
            this.zzqt = advertisingIdClient;
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException e) {
            this.zzqt = null;
        }
    }

    private void zzaU() {
        if (((Boolean) zzgd.zzDV.get()).booleanValue()) {
            zzaV();
        }
    }

    private void zzaW() {
        if (this.zzqD) {
            try {
                this.zzqv = zzaqg.zzq(this.zzqn, this.zzqn.getPackageName(), Integer.toString(this.zzqn.getPackageManager().getPackageInfo(this.zzqn.getPackageName(), 0).versionCode));
            } catch (Throwable th) {
            }
        }
    }

    private void zzaX() {
        this.zzqp.execute(new 3());
        try {
            zzqE = com.google.android.gms.common.zze.zzuY();
            this.zzqB = zzqE.zzaC(this.zzqn) > 0;
            this.zzqD = zzqE.isGooglePlayServicesAvailable(this.zzqn) == 0;
            if (this.zzqn.getApplicationContext() != null) {
                this.zzqA = new GoogleApiClient.Builder(this.zzqn).addApi(zzzk.API).build();
            }
        } catch (Throwable th) {
        }
    }

    static void zzb(zzbd zzbdVar) {
        zzbdVar.zzaT();
    }

    private boolean zzb(File file, String str) throws Throwable {
        ?? fileInputStream;
        ?? r0;
        ?? r1;
        ?? e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        e = 0;
        boolean z = true;
        File file2 = new File(String.format("%s/%s.tmp", file, str));
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(String.format("%s/%s.dex", file, str));
        if (file3.exists()) {
            return false;
        }
        try {
            long length = file2.length();
            if (length <= 0) {
                zza(file2);
                z = false;
            } else {
                byte[] bArr = new byte[(int) length];
                fileInputStream = new FileInputStream(file2);
                try {
                    if (fileInputStream.read(bArr) <= 0) {
                        Log.d(TAG, "Cannot read the cache data.");
                        zza(file2);
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                        }
                        z = false;
                    } else {
                        zzag.zzd zzdVarZze = zzag.zzd.zze(bArr);
                        if (str.equals(new String(zzdVarZze.zzcw)) && Arrays.equals(zzdVarZze.zzcv, zzao.zzh(zzdVarZze.data)) && Arrays.equals(zzdVarZze.zzcx, Build.VERSION.SDK.getBytes())) {
                            byte[] bArrZzc = this.zzqr.zzc(this.zzqs, new String(zzdVarZze.data));
                            file3.createNewFile();
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            e = 0;
                            try {
                                fileOutputStream.write(bArrZzc, 0, bArrZzc.length);
                                try {
                                    fileInputStream.close();
                                } catch (IOException e3) {
                                    e = e3;
                                }
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e = e4;
                                }
                            } catch (zzay.zza e5) {
                                r0 = fileOutputStream;
                                r1 = fileInputStream;
                                if (r1 != 0) {
                                    try {
                                        r1.close();
                                    } catch (IOException e6) {
                                    }
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException e7) {
                                    }
                                }
                                return false;
                            } catch (IOException e8) {
                                r0 = fileOutputStream;
                                r1 = fileInputStream;
                                if (r1 != 0) {
                                    r1.close();
                                }
                                if (r0 != 0) {
                                    r0.close();
                                }
                                return false;
                            } catch (NoSuchAlgorithmException e9) {
                                r0 = fileOutputStream;
                                r1 = fileInputStream;
                                if (r1 != 0) {
                                    r1.close();
                                }
                                if (r0 != 0) {
                                    r0.close();
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                e = fileOutputStream;
                                if (fileInputStream != 0) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e10) {
                                    }
                                }
                                if (e == 0) {
                                    throw th;
                                }
                                try {
                                    e.close();
                                    throw th;
                                } catch (IOException e11) {
                                    throw th;
                                }
                            }
                        } else {
                            zza(file2);
                            try {
                                fileInputStream.close();
                            } catch (IOException e12) {
                            }
                            z = false;
                        }
                    }
                } catch (zzay.zza e13) {
                    r0 = e;
                    r1 = fileInputStream;
                } catch (IOException e14) {
                    r0 = e;
                    r1 = fileInputStream;
                } catch (NoSuchAlgorithmException e15) {
                    r0 = e;
                    r1 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            return z;
        } catch (zzay.zza e16) {
            r0 = e;
            r1 = e;
        } catch (IOException e17) {
            r0 = e;
            r1 = e;
        } catch (NoSuchAlgorithmException e18) {
            r0 = e;
            r1 = e;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = e;
        }
    }

    private boolean zzb(String str, String str2, boolean z) throws Throwable {
        this.zzqp = Executors.newCachedThreadPool();
        zzc(z);
        zzaX();
        zzaU();
        if (zzbf.zzbc() && ((Boolean) zzgd.zzDT.get()).booleanValue()) {
            throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
        }
        zzo(str);
        zzp(str2);
        this.zzqz = new zzaq(this);
        return true;
    }

    static void zzc(zzbd zzbdVar) {
        zzbdVar.zzaW();
    }

    private void zzc(boolean z) {
        this.zzpU = z;
        if (z) {
            this.zzqu = this.zzqp.submit(new 1());
        }
    }

    private void zzo(String str) throws zzba {
        this.zzqr = new zzay(null);
        try {
            this.zzqs = this.zzqr.zzn(str);
        } catch (zzay.zza e) {
            throw new zzba(e);
        }
    }

    private boolean zzp(String str) throws Throwable {
        try {
            File cacheDir = this.zzqn.getCacheDir();
            if (cacheDir == null && (cacheDir = this.zzqn.getDir("dex", 0)) == null) {
                throw new zzba();
            }
            File file = cacheDir;
            String strZzU = zzaz.zzU();
            File fileZza = zza(str, file, strZzU);
            zzb(file, strZzU);
            try {
                this.zzqq = new DexClassLoader(fileZza.getAbsolutePath(), file.getAbsolutePath(), null, this.zzqn.getClassLoader());
                zza(fileZza);
                zza(file, strZzU);
                String str2 = String.format("%s/%s.dex", file, strZzU);
                return true;
            } finally {
                zza(fileZza);
                zza(file, strZzU);
                zzq(String.format("%s/%s.dex", file, strZzU));
            }
        } catch (zzay.zza e) {
            throw new zzba(e);
        } catch (FileNotFoundException e2) {
            throw new zzba(e2);
        } catch (IOException e3) {
            throw new zzba(e3);
        } catch (NullPointerException e4) {
            throw new zzba(e4);
        }
    }

    private void zzq(String str) {
        zza(new File(str));
    }

    public Context getApplicationContext() {
        return this.zzqo;
    }

    public Context getContext() {
        return this.zzqn;
    }

    public int zzQ() {
        zzaq zzaqVarZzaP = zzaP();
        if (zzaqVarZzaP != null) {
            return zzaqVarZzaP.zzQ();
        }
        return Integer.MIN_VALUE;
    }

    public boolean zza(String str, String str2, List list) {
        if (this.zzqG.containsKey(new Pair(str, str2))) {
            return false;
        }
        this.zzqG.put(new Pair(str, str2), new zzbz(this, str, str2, list));
        return true;
    }

    public ExecutorService zzaI() {
        return this.zzqp;
    }

    public DexClassLoader zzaJ() {
        return this.zzqq;
    }

    public zzay zzaK() {
        return this.zzqr;
    }

    public byte[] zzaL() {
        return this.zzqs;
    }

    public GoogleApiClient zzaM() {
        return this.zzqA;
    }

    public boolean zzaN() {
        return this.zzqB;
    }

    public boolean zzaO() {
        return this.zzqF;
    }

    public zzaq zzaP() {
        return this.zzqz;
    }

    public boolean zzaQ() {
        return this.zzqD;
    }

    public zzag.zza zzaR() {
        return this.zzqv;
    }

    public Future zzaS() {
        return this.zzqw;
    }

    public void zzaV() {
        synchronized (zzqy) {
            if (!this.zzqx) {
                this.zzqw = this.zzqp.submit(new 2());
                this.zzqx = true;
            }
        }
    }

    public AdvertisingIdClient zzaY() {
        if (!this.zzpU) {
            return null;
        }
        if (this.zzqt != null) {
            return this.zzqt;
        }
        if (this.zzqu != null) {
            try {
                this.zzqu.get(2000L, TimeUnit.MILLISECONDS);
                this.zzqu = null;
            } catch (InterruptedException e) {
            } catch (ExecutionException e2) {
            } catch (TimeoutException e3) {
                this.zzqu.cancel(true);
            }
        }
        return this.zzqt;
    }

    public void zzaZ() {
        try {
            synchronized (zzqC) {
                if (this.zzqF) {
                    return;
                }
                if (!this.zzqD || this.zzqA == null) {
                    this.zzqF = false;
                } else {
                    this.zzqA.connect();
                    this.zzqF = true;
                }
            }
        } catch (Throwable th) {
        }
    }

    public void zzba() {
        synchronized (zzqC) {
            if (this.zzqF && this.zzqA != null) {
                this.zzqA.disconnect();
                this.zzqF = false;
            }
        }
    }

    public Method zzc(String str, String str2) {
        zzbz zzbzVar = (zzbz) this.zzqG.get(new Pair(str, str2));
        if (zzbzVar == null) {
            return null;
        }
        return zzbzVar.zzbm();
    }
}
