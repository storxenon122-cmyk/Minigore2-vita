package com.google.android.gms.internal;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@zzme
public class zziv extends zzis {
    private static final Set zzIJ = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzIK = new DecimalFormat("#,###");
    private File zzIL;
    private boolean zzIM;

    public zziv(zzqw zzqwVar) {
        super(zzqwVar);
        File cacheDir = this.mContext.getCacheDir();
        if (cacheDir == null) {
            zzpk.zzbh("Context.getCacheDir() returned null");
            return;
        }
        this.zzIL = new File(cacheDir, "admobVideoStreams");
        if (!this.zzIL.isDirectory() && !this.zzIL.mkdirs()) {
            String strValueOf = String.valueOf(this.zzIL.getAbsolutePath());
            zzpk.zzbh(strValueOf.length() != 0 ? "Could not create preload cache directory at ".concat(strValueOf) : new String("Could not create preload cache directory at "));
            this.zzIL = null;
        } else {
            if (this.zzIL.setReadable(true, false) && this.zzIL.setExecutable(true, false)) {
                return;
            }
            String strValueOf2 = String.valueOf(this.zzIL.getAbsolutePath());
            zzpk.zzbh(strValueOf2.length() != 0 ? "Could not set cache file permissions at ".concat(strValueOf2) : new String("Could not set cache file permissions at "));
            this.zzIL = null;
        }
    }

    private File zzb(File file) {
        return new File(this.zzIL, String.valueOf(file.getName()).concat(".done"));
    }

    private static void zzc(File file) {
        if (file.isFile()) {
            file.setLastModified(System.currentTimeMillis());
        } else {
            try {
                file.createNewFile();
            } catch (IOException e) {
            }
        }
    }

    @Override
    public void abort() {
        this.zzIM = true;
    }

    @Override
    public boolean zzad(String str) {
        ?? Zzb;
        String absolutePath;
        int responseCode;
        if (this.zzIL == null) {
            zza(str, null, "noCacheDir", null);
            return false;
        }
        while (zzgs() > ((Integer) zzgd.zzBw.get()).intValue()) {
            if (!zzgt()) {
                zzpk.zzbh("Unable to expire stream cache");
                zza(str, null, "expireFailed", null);
                return false;
            }
        }
        File file = new File(this.zzIL, zzae(str));
        File fileZzb = zzb(file);
        if (file.isFile() && fileZzb.isFile()) {
            int length = (int) file.length();
            String strValueOf = String.valueOf(str);
            zzpk.zzbf(strValueOf.length() != 0 ? "Stream cache hit at ".concat(strValueOf) : new String("Stream cache hit at "));
            zza(str, file.getAbsolutePath(), length);
            return true;
        }
        String strValueOf2 = String.valueOf(this.zzIL.getAbsolutePath());
        String strValueOf3 = String.valueOf(str);
        String strConcat = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
        synchronized (zzIJ) {
            if (zzIJ.contains(strConcat)) {
                String strValueOf4 = String.valueOf(str);
                zzpk.zzbh(strValueOf4.length() != 0 ? "Stream cache already in progress at ".concat(strValueOf4) : new String("Stream cache already in progress at "));
                zza(str, file.getAbsolutePath(), "inProgress", null);
                return false;
            }
            zzIJ.add(strConcat);
            FileOutputStream fileOutputStream = null;
            try {
                Zzb = com.google.android.gms.ads.internal.zzw.zzcZ().zzb(str, ((Integer) zzgd.zzBC.get()).intValue());
                if (!(Zzb instanceof HttpURLConnection) || (responseCode = ((HttpURLConnection) Zzb).getResponseCode()) < 400) {
                    int contentLength = Zzb.getContentLength();
                    if (contentLength < 0) {
                        String strValueOf5 = String.valueOf(str);
                        zzpk.zzbh(strValueOf5.length() != 0 ? "Stream cache aborted, missing content-length header at ".concat(strValueOf5) : new String("Stream cache aborted, missing content-length header at "));
                        zza(str, file.getAbsolutePath(), "contentLengthMissing", null);
                        zzIJ.remove(strConcat);
                        return false;
                    }
                    String str2 = zzIK.format(contentLength);
                    int iIntValue = ((Integer) zzgd.zzBx.get()).intValue();
                    if (contentLength > iIntValue) {
                        zzpk.zzbh(new StringBuilder(String.valueOf(str2).length() + 33 + String.valueOf(str).length()).append("Content length ").append(str2).append(" exceeds limit at ").append(str).toString());
                        String strValueOf6 = String.valueOf(str2);
                        zza(str, file.getAbsolutePath(), "sizeExceeded", strValueOf6.length() != 0 ? "File too big for full file cache. Size: ".concat(strValueOf6) : new String("File too big for full file cache. Size: "));
                        zzIJ.remove(strConcat);
                        return false;
                    }
                    StringBuilder sbAppend = new StringBuilder(String.valueOf(str2).length() + 20 + String.valueOf(str).length()).append("Caching ").append(str2);
                    absolutePath = " bytes from ";
                    zzpk.zzbf(sbAppend.append(" bytes from ").append(str).toString());
                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(Zzb.getInputStream());
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        FileChannel channel = fileOutputStream2.getChannel();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                        com.google.android.gms.common.util.zze zzeVarZzcS = com.google.android.gms.ads.internal.zzw.zzcS();
                        int i = 0;
                        long jCurrentTimeMillis = zzeVarZzcS.currentTimeMillis();
                        zzpz zzpzVar = new zzpz(((Long) zzgd.zzBB.get()).longValue());
                        long jLongValue = ((Long) zzgd.zzBA.get()).longValue();
                        while (true) {
                            int i2 = readableByteChannelNewChannel.read(byteBufferAllocate);
                            if (i2 < 0) {
                                fileOutputStream2.close();
                                if (zzpk.zzak(3)) {
                                    String str3 = zzIK.format(i);
                                    zzpk.zzbf(new StringBuilder(String.valueOf(str3).length() + 22 + String.valueOf(str).length()).append("Preloaded ").append(str3).append(" bytes from ").append(str).toString());
                                }
                                file.setReadable(true, false);
                                zzc(fileZzb);
                                zza(str, file.getAbsolutePath(), i);
                                zzIJ.remove(strConcat);
                                return true;
                            }
                            i += i2;
                            try {
                                try {
                                    if (i > iIntValue) {
                                        String strValueOf7 = String.valueOf(Integer.toString(i));
                                        if (strValueOf7.length() != 0) {
                                            "File too big for full file cache. Size: ".concat(strValueOf7);
                                        } else {
                                            new String("File too big for full file cache. Size: ");
                                        }
                                        throw new IOException("stream cache file size limit exceeded");
                                    }
                                    byteBufferAllocate.flip();
                                    while (channel.write(byteBufferAllocate) > 0) {
                                    }
                                    byteBufferAllocate.clear();
                                    if (zzeVarZzcS.currentTimeMillis() - jCurrentTimeMillis > 1000 * jLongValue) {
                                        String strValueOf8 = String.valueOf(Long.toString(jLongValue));
                                        new StringBuilder(String.valueOf(strValueOf8).length() + 29).append("Timeout exceeded. Limit: ").append(strValueOf8).append(" sec").toString();
                                        throw new IOException("stream cache time limit exceeded");
                                    }
                                    if (this.zzIM) {
                                        throw new IOException("abort requested");
                                    }
                                    if (zzpzVar.tryAcquire()) {
                                        absolutePath = file.getAbsolutePath();
                                        Zzb = str;
                                        zza(Zzb, absolutePath, i, contentLength, false);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    Zzb = 0;
                                    fileOutputStream = fileOutputStream2;
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    Zzb = 0;
                                    fileOutputStream = fileOutputStream2;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                fileOutputStream = fileOutputStream2;
                            } catch (RuntimeException e4) {
                                e = e4;
                                fileOutputStream = fileOutputStream2;
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        Zzb = 0;
                        absolutePath = "error";
                        fileOutputStream = fileOutputStream2;
                    } catch (RuntimeException e6) {
                        e = e6;
                        Zzb = 0;
                        absolutePath = "error";
                        fileOutputStream = fileOutputStream2;
                    }
                } else {
                    absolutePath = "badUrl";
                    try {
                        String strValueOf9 = String.valueOf(Integer.toString(responseCode));
                        Zzb = strValueOf9.length() != 0 ? "HTTP request failed. Code: ".concat(strValueOf9) : new String("HTTP request failed. Code: ");
                        try {
                            throw new IOException(new StringBuilder(String.valueOf(str).length() + 32).append("HTTP status code ").append(responseCode).append(" at ").append(str).toString());
                        } catch (IOException e7) {
                            e = e7;
                        } catch (RuntimeException e8) {
                            e = e8;
                        }
                    } catch (IOException e9) {
                        e = e9;
                        Zzb = 0;
                    } catch (RuntimeException e10) {
                        e = e10;
                        Zzb = 0;
                    }
                }
            } catch (IOException e11) {
                e = e11;
                Zzb = 0;
                absolutePath = "error";
            } catch (RuntimeException e12) {
                e = e12;
                Zzb = 0;
                absolutePath = "error";
            }
            if (e instanceof RuntimeException) {
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "VideoStreamFullFileCache.preload");
            }
            try {
                fileOutputStream.close();
            } catch (IOException e13) {
            } catch (NullPointerException e14) {
            }
            if (this.zzIM) {
                zzpk.zzbg(new StringBuilder(String.valueOf(str).length() + 26).append("Preload aborted for URL \"").append(str).append("\"").toString());
            } else {
                zzpk.zzc(new StringBuilder(String.valueOf(str).length() + 25).append("Preload failed for URL \"").append(str).append("\"").toString(), e);
            }
            if (file.exists() && !file.delete()) {
                String strValueOf10 = String.valueOf(file.getAbsolutePath());
                zzpk.zzbh(strValueOf10.length() != 0 ? "Could not delete partial cache file at ".concat(strValueOf10) : new String("Could not delete partial cache file at "));
            }
            zza(str, file.getAbsolutePath(), absolutePath, Zzb);
            zzIJ.remove(strConcat);
            return false;
        }
    }

    public int zzgs() {
        int i = 0;
        if (this.zzIL != null) {
            for (File file : this.zzIL.listFiles()) {
                if (!file.getName().endsWith(".done")) {
                    i++;
                }
            }
        }
        return i;
    }

    public boolean zzgt() {
        boolean zDelete;
        long jLastModified;
        File file;
        if (this.zzIL == null) {
            return false;
        }
        File file2 = null;
        long j = Long.MAX_VALUE;
        File[] fileArrListFiles = this.zzIL.listFiles();
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file3 = fileArrListFiles[i];
            if (file3.getName().endsWith(".done")) {
                jLastModified = j;
                file = file2;
            } else {
                jLastModified = file3.lastModified();
                if (jLastModified < j) {
                    file = file3;
                } else {
                    jLastModified = j;
                    file = file2;
                }
            }
            i++;
            file2 = file;
            j = jLastModified;
        }
        if (file2 != null) {
            zDelete = file2.delete();
            File fileZzb = zzb(file2);
            if (fileZzb.isFile()) {
                zDelete &= fileZzb.delete();
            }
        } else {
            zDelete = false;
        }
        return zDelete;
    }
}
