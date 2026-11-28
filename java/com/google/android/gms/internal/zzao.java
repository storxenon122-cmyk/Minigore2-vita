package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

final class zzao {
    static boolean zzlF = false;
    private static MessageDigest zzlG = null;
    private static final Object zzlH = new Object();
    private static final Object zzlI = new Object();
    static CountDownLatch zzlJ = new CountDownLatch(1);

    private static final class zza implements Runnable {
        private zza() {
        }

        zza(1 r1) {
            this();
        }

        @Override
        public void run() {
            try {
                zzao.zza(MessageDigest.getInstance("MD5"));
            } catch (NoSuchAlgorithmException e) {
            } finally {
                zzao.zzlJ.countDown();
            }
        }
    }

    static void zzO() {
        synchronized (zzlI) {
            if (!zzlF) {
                zzlF = true;
                new Thread(new zza(null)).start();
            }
        }
    }

    static MessageDigest zzP() {
        zzO();
        boolean zAwait = false;
        try {
            zAwait = zzlJ.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
        }
        if (zAwait && zzlG != null) {
            return zzlG;
        }
        return null;
    }

    private static int zza(boolean z) {
        return z ? 239 : 255;
    }

    static String zza(zzag.zza zzaVar, String str, boolean z) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return zza(zzbxt.zzf(zzaVar), str, z);
    }

    static String zza(String str, String str2, boolean z) {
        return zza(str, str2, z, ((Boolean) zzgd.zzDP.get()).booleanValue());
    }

    static String zza(String str, String str2, boolean z, boolean z2) {
        byte[] bArrZzb = zzb(str, str2, z, z2);
        return bArrZzb != null ? zzam.zza(bArrZzb, true) : Integer.toString(7);
    }

    static String zza(byte[] bArr, String str, boolean z) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return zzam.zza(z ? zzb(bArr, str) : zza(bArr, str), true);
    }

    static MessageDigest zza(MessageDigest messageDigest) {
        zzlG = messageDigest;
        return messageDigest;
    }

    static Vector zza(byte[] bArr, int i) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        int length = ((bArr.length + i) - 1) / i;
        Vector vector = new Vector();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * i;
            try {
                vector.add(Arrays.copyOfRange(bArr, i3, bArr.length - i3 > i ? i3 + i : bArr.length));
            } catch (IndexOutOfBoundsException e) {
                return null;
            }
        }
        return vector;
    }

    static void zza(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (str.length() > 32) {
            str = str.substring(0, 32);
        }
        new zzbwl(str.getBytes("UTF-8")).zzaa(bArr);
    }

    static byte[] zza(byte[] bArr, String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        Vector vectorZza = zza(bArr, 255);
        if (vectorZza == null || vectorZza.size() == 0) {
            return zzb(zzbxt.zzf(zzb(4096L)), str);
        }
        zzag.zzf zzfVar = new zzag.zzf();
        zzfVar.zzcA = new byte[vectorZza.size()][];
        Iterator it = vectorZza.iterator();
        int i = 0;
        while (it.hasNext()) {
            zzfVar.zzcA[i] = zzb((byte[]) it.next(), str, false);
            i++;
        }
        zzfVar.zzcv = zzh(bArr);
        return zzbxt.zzf(zzfVar);
    }

    static zzag.zza zzb(long j) {
        zzag.zza zzaVar = new zzag.zza();
        zzaVar.zzbt = Long.valueOf(j);
        return zzaVar;
    }

    static byte[] zzb(String str, String str2, boolean z, boolean z2) {
        zzag.zzc zzcVar = new zzag.zzc();
        try {
            zzcVar.zzct = str.length() < 3 ? str.getBytes("ISO-8859-1") : zzam.zza(str, true);
            zzcVar.zzcu = z ? str2.length() < 3 ? str2.getBytes("ISO-8859-1") : zzam.zza(str2, true) : (str2 == null || str2.length() == 0) ? Integer.toString(5).getBytes("ISO-8859-1") : zzam.zza(zza(str2.getBytes("ISO-8859-1"), (String) null, z2), true);
            return zzbxt.zzf(zzcVar);
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e) {
            return null;
        }
    }

    static byte[] zzb(byte[] bArr, String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return zzb(bArr, str, true);
    }

    private static byte[] zzb(byte[] bArr, String str, boolean z) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        byte[] bArrArray;
        int iZza = zza(z);
        if (bArr.length > iZza) {
            bArr = zzbxt.zzf(zzb(4096L));
        }
        if (bArr.length < iZza) {
            byte[] bArr2 = new byte[iZza - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(iZza + 1).put((byte) bArr.length).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(iZza + 1).put((byte) bArr.length).put(bArr).array();
        }
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(zzh(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        new zzap().zzb(bArrArray, bArr3);
        if (str != null && str.length() > 0) {
            zza(str, bArr3);
        }
        return bArr3;
    }

    public static byte[] zzh(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        synchronized (zzlH) {
            MessageDigest messageDigestZzP = zzP();
            if (messageDigestZzP == null) {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
            messageDigestZzP.reset();
            messageDigestZzP.update(bArr);
            bArrDigest = zzlG.digest();
        }
        return bArrDigest;
    }
}
