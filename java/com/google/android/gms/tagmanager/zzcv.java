package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzbjd;
import com.google.android.gms.internal.zzbjf;
import com.google.android.gms.internal.zzbxs;
import com.google.android.gms.internal.zzbxt;
import com.google.android.gms.tagmanager.zzbn;
import com.google.android.gms.tagmanager.zzcj;
import com.google.android.gms.tagmanager.zzp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

class zzcv implements zzp.zzf {
    private final Context mContext;
    private final String zzbEU;
    private zzbn zzbHt;
    private final ExecutorService zzbtI = Executors.newSingleThreadExecutor();

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzcv.this.zzRm();
        }
    }

    class 2 implements Runnable {
        final zzbjd.zza zzbHB;

        2(zzbjd.zza zzaVar) {
            this.zzbHB = zzaVar;
        }

        @Override
        public void run() {
            zzcv.this.zzc(this.zzbHB);
        }
    }

    zzcv(Context context, String str) {
        this.mContext = context;
        this.zzbEU = str;
    }

    private zzbjf.zzc zzM(byte[] bArr) {
        try {
            zzbjf.zzc zzcVarZzb = zzbjf.zzb(zzaj.zzf.zzf(bArr));
            if (zzcVarZzb == null) {
                return zzcVarZzb;
            }
            zzbo.v("The container was successfully loaded from the resource (using binary file)");
            return zzcVarZzb;
        } catch (zzbjf.zzg e) {
            zzbo.zzbh("The resource file is invalid. The container from the binary file is invalid");
            return null;
        } catch (zzbxs e2) {
            zzbo.e("The resource file is corrupted. The container cannot be extracted from the binary file");
            return null;
        }
    }

    private zzbjf.zzc zza(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            return zzbh.zzhl(byteArrayOutputStream.toString("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            zzbo.zzbf("Failed to convert binary resource to string for JSON parsing; the file format is not UTF-8 format.");
            return null;
        } catch (JSONException e2) {
            zzbo.zzbh("Failed to extract the container from the resource file. Resource is a UTF-8 encoded string but doesn't contain a JSON container");
            return null;
        }
    }

    private void zzd(zzbjd.zza zzaVar) throws IllegalArgumentException {
        if (zzaVar.zzlr == null && zzaVar.zzbNf == null) {
            throw new IllegalArgumentException("Resource and SupplementedResource are NULL.");
        }
    }

    @Override
    public synchronized void release() {
        this.zzbtI.shutdown();
    }

    @Override
    public void zzQp() {
        this.zzbtI.execute(new 1());
    }

    void zzRm() {
        if (this.zzbHt == null) {
            throw new IllegalStateException("Callback must be set before execute");
        }
        zzbo.v("Attempting to load resource from disk");
        if ((zzcj.zzRe().zzRf() == zzcj.zza.CONTAINER || zzcj.zzRe().zzRf() == zzcj.zza.CONTAINER_DEBUG) && this.zzbEU.equals(zzcj.zzRe().getContainerId())) {
            this.zzbHt.zza(zzbn.zza.NOT_AVAILABLE);
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(zzRn());
            try {
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        zzbjf.zzc(fileInputStream, byteArrayOutputStream);
                        zzbjd.zza zzaVarZzQ = zzbjd.zza.zzQ(byteArrayOutputStream.toByteArray());
                        zzd(zzaVarZzQ);
                        this.zzbHt.onSuccess(zzaVarZzQ);
                        try {
                            fileInputStream.close();
                        } catch (IOException e) {
                            zzbo.zzbh("Error closing stream for reading resource from disk");
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                            zzbo.zzbh("Error closing stream for reading resource from disk");
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    this.zzbHt.zza(zzbn.zza.IO_ERROR);
                    zzbo.zzbh("Failed to read the resource from disk");
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        zzbo.zzbh("Error closing stream for reading resource from disk");
                    }
                }
            } catch (IllegalArgumentException e5) {
                this.zzbHt.zza(zzbn.zza.IO_ERROR);
                zzbo.zzbh("Failed to read the resource from disk. The resource is inconsistent");
                try {
                    fileInputStream.close();
                } catch (IOException e6) {
                    zzbo.zzbh("Error closing stream for reading resource from disk");
                }
            }
            zzbo.v("The Disk resource was successfully read.");
        } catch (FileNotFoundException e7) {
            zzbo.zzbf("Failed to find the resource in the disk");
            this.zzbHt.zza(zzbn.zza.NOT_AVAILABLE);
        }
    }

    File zzRn() {
        String strValueOf = String.valueOf("resource_");
        String strValueOf2 = String.valueOf(this.zzbEU);
        return new File(this.mContext.getDir("google_tagmanager", 0), strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    @Override
    public void zza(zzbn zzbnVar) {
        this.zzbHt = zzbnVar;
    }

    @Override
    public void zzb(zzbjd.zza zzaVar) {
        this.zzbtI.execute(new 2(zzaVar));
    }

    boolean zzc(zzbjd.zza zzaVar) {
        File fileZzRn = zzRn();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileZzRn);
            try {
                fileOutputStream.write(zzbxt.zzf(zzaVar));
                return true;
            } catch (IOException e) {
                zzbo.zzbh("Error writing resource to disk. Removing resource from disk.");
                fileZzRn.delete();
                try {
                    return false;
                } catch (IOException e2) {
                    return false;
                }
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    zzbo.zzbh("error closing stream for writing resource to disk");
                }
            }
        } catch (FileNotFoundException e4) {
            zzbo.e("Error opening resource file for writing");
            return false;
        }
    }

    @Override
    public zzbjf.zzc zznz(int i) {
        try {
            InputStream inputStreamOpenRawResource = this.mContext.getResources().openRawResource(i);
            String strValueOf = String.valueOf(this.mContext.getResources().getResourceName(i));
            zzbo.v(new StringBuilder(String.valueOf(strValueOf).length() + 66).append("Attempting to load a container from the resource ID ").append(i).append(" (").append(strValueOf).append(")").toString());
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzbjf.zzc(inputStreamOpenRawResource, byteArrayOutputStream);
                zzbjf.zzc zzcVarZza = zza(byteArrayOutputStream);
                if (zzcVarZza != null) {
                    zzbo.v("The container was successfully loaded from the resource (using JSON file format)");
                } else {
                    zzcVarZza = zzM(byteArrayOutputStream.toByteArray());
                }
                return zzcVarZza;
            } catch (IOException e) {
                String strValueOf2 = String.valueOf(this.mContext.getResources().getResourceName(i));
                zzbo.zzbh(new StringBuilder(String.valueOf(strValueOf2).length() + 67).append("Error reading the default container with resource ID ").append(i).append(" (").append(strValueOf2).append(")").toString());
                return null;
            }
        } catch (Resources.NotFoundException e2) {
            zzbo.zzbh(new StringBuilder(98).append("Failed to load the container. No default container resource found with the resource ID ").append(i).toString());
            return null;
        }
    }
}
