package com.immersion.hapticmediasdk.utils;

import android.content.Context;
import android.os.Process;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;

public class FileManager {
    public static final String HAPTIC_STORAGE_FILENAME = "dat.hapt";
    public static final String TAG = "FileManager";
    Context a;
    private int b;

    public FileManager(Context context) {
        this.b = 0;
        this.a = context;
        this.b = Process.myTid();
    }

    public void closeCloseable(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void deleteHapticStorage() {
        File[] fileArrListFiles = new File(getInternalHapticPath()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.getName().endsWith(this.b + HAPTIC_STORAGE_FILENAME)) {
                    file.delete();
                }
            }
        }
    }

    public File getHapticStorageFile(String str) {
        return new File(this.a.getFilesDir().getPath(), getUniqueFileName(str) + HAPTIC_STORAGE_FILENAME);
    }

    public String getInternalHapticPath() {
        return this.a.getFilesDir().getAbsolutePath();
    }

    public String getUniqueFileName(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(str.getBytes(), 0, str.length());
            return String.format("%032x_%d", new BigInteger(1, messageDigest.digest()), Integer.valueOf(this.b));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public BufferedOutputStream makeOutputStream(String str, BufferedInputStream bufferedInputStream) {
        FileOutputStream fileOutputStreamOpenFileOutput;
        byte[] bArr = new byte[1024];
        try {
            fileOutputStreamOpenFileOutput = this.a.openFileOutput(str, 0);
            try {
                int iAvailable = bufferedInputStream.available();
                while (iAvailable > 0) {
                    fileOutputStreamOpenFileOutput.write(bArr, 0, bufferedInputStream.read(bArr));
                    iAvailable = bufferedInputStream.available();
                }
                bufferedInputStream.close();
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStreamOpenFileOutput = null;
        }
        if (fileOutputStreamOpenFileOutput != null) {
            return new BufferedOutputStream(fileOutputStreamOpenFileOutput);
        }
        return null;
    }

    public BufferedOutputStream makeOutputStreamForStreaming(String str) {
        try {
            return new BufferedOutputStream(this.a.openFileOutput(str, 0));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
