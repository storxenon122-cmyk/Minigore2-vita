package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

public class zzrx extends zzsa {
    public static boolean zzadA;
    private AdvertisingIdClient.Info zzadB;
    private final zztj zzadC;
    private String zzadD;
    private boolean zzadE;
    private Object zzadF;

    zzrx(zzsc zzscVar) {
        super(zzscVar);
        this.zzadE = false;
        this.zzadF = new Object();
        this.zzadC = new zztj(zzscVar.zznR());
    }

    private boolean zza(AdvertisingIdClient.Info info, AdvertisingIdClient.Info info2) {
        String strZzoR;
        String id = info2 == null ? null : info2.getId();
        if (TextUtils.isEmpty(id)) {
            return true;
        }
        String strZzoQ = zznX().zzoQ();
        synchronized (this.zzadF) {
            if (!this.zzadE) {
                this.zzadD = zznJ();
                this.zzadE = true;
            } else if (TextUtils.isEmpty(this.zzadD)) {
                String id2 = info != null ? info.getId() : null;
                if (id2 == null) {
                    String strValueOf = String.valueOf(id);
                    String strValueOf2 = String.valueOf(strZzoQ);
                    return zzbO(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
                }
                String strValueOf3 = String.valueOf(id2);
                String strValueOf4 = String.valueOf(strZzoQ);
                this.zzadD = zzbN(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3));
            }
            String strValueOf5 = String.valueOf(id);
            String strValueOf6 = String.valueOf(strZzoQ);
            String strZzbN = zzbN(strValueOf6.length() != 0 ? strValueOf5.concat(strValueOf6) : new String(strValueOf5));
            if (TextUtils.isEmpty(strZzbN)) {
                return false;
            }
            if (strZzbN.equals(this.zzadD)) {
                return true;
            }
            if (TextUtils.isEmpty(this.zzadD)) {
                strZzoR = strZzoQ;
            } else {
                zzbP("Resetting the client id because Advertising Id changed.");
                strZzoR = zznX().zzoR();
                zza("New client Id", strZzoR);
            }
            String strValueOf7 = String.valueOf(id);
            String strValueOf8 = String.valueOf(strZzoR);
            return zzbO(strValueOf8.length() != 0 ? strValueOf7.concat(strValueOf8) : new String(strValueOf7));
        }
    }

    private static String zzbN(String str) {
        MessageDigest messageDigestZzch = zztm.zzch("MD5");
        if (messageDigestZzch == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZzch.digest(str.getBytes())));
    }

    private boolean zzbO(String str) {
        try {
            String strZzbN = zzbN(str);
            zzbP("Storing hashed adid.");
            FileOutputStream fileOutputStreamOpenFileOutput = getContext().openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strZzbN.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.zzadD = strZzbN;
            return true;
        } catch (IOException e) {
            zze("Error creating hash file", e);
            return false;
        }
    }

    private synchronized AdvertisingIdClient.Info zznH() {
        if (this.zzadC.zzA(1000L)) {
            this.zzadC.start();
            AdvertisingIdClient.Info infoZznI = zznI();
            if (zza(this.zzadB, infoZznI)) {
                this.zzadB = infoZznI;
            } else {
                zzbT("Failed to reset client id on adid change. Not using adid");
                this.zzadB = new AdvertisingIdClient.Info("", false);
            }
        }
        return this.zzadB;
    }

    @Override
    protected void zzmS() {
    }

    public String zznG() {
        zzob();
        AdvertisingIdClient.Info infoZznH = zznH();
        String id = infoZznH != null ? infoZznH.getId() : null;
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return id;
    }

    protected AdvertisingIdClient.Info zznI() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(getContext());
        } catch (IllegalStateException e) {
            zzbS("IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.");
            return null;
        } catch (Throwable th) {
            if (zzadA) {
                return null;
            }
            zzadA = true;
            zzd("Error getting advertiser id", th);
            return null;
        }
    }

    protected String zznJ() {
        String str = null;
        try {
            FileInputStream fileInputStreamOpenFileInput = getContext().openFileInput("gaClientIdData");
            byte[] bArr = new byte[128];
            int i = fileInputStreamOpenFileInput.read(bArr, 0, 128);
            if (fileInputStreamOpenFileInput.available() > 0) {
                zzbS("Hash file seems corrupted, deleting it.");
                fileInputStreamOpenFileInput.close();
                getContext().deleteFile("gaClientIdData");
            } else if (i <= 0) {
                zzbP("Hash file is empty.");
                fileInputStreamOpenFileInput.close();
            } else {
                String str2 = new String(bArr, 0, i);
                try {
                    fileInputStreamOpenFileInput.close();
                    str = str2;
                } catch (FileNotFoundException e) {
                    str = str2;
                } catch (IOException e2) {
                    str = str2;
                    e = e2;
                    zzd("Error reading Hash file, deleting it", e);
                    getContext().deleteFile("gaClientIdData");
                    return str;
                }
            }
        } catch (FileNotFoundException e3) {
        } catch (IOException e4) {
            e = e4;
        }
        return str;
    }

    public boolean zznw() {
        zzob();
        AdvertisingIdClient.Info infoZznH = zznH();
        return (infoZznH == null || infoZznH.isLimitAdTrackingEnabled()) ? false : true;
    }
}
