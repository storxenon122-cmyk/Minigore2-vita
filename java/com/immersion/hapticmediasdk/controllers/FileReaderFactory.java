package com.immersion.hapticmediasdk.controllers;

import com.immersion.content.HapticHeaderUtils;
import com.immersion.hapticmediasdk.utils.FileManager;
import com.immersion.hapticmediasdk.utils.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

public class FileReaderFactory {
    private static final String a = "FileReaderFactory";

    private static int a(String str, FileManager fileManager) {
        File file;
        int iA = 0;
        try {
            if (fileManager != null) {
                file = fileManager.getHapticStorageFile(str);
            } else {
                if (str == null) {
                    return 0;
                }
                file = new File(str);
            }
            if (file.length() == 0) {
                return -1;
            }
            FileChannel channel = 0 == 0 ? new RandomAccessFile(file, "r").getChannel() : null;
            if (channel == null) {
                return 0;
            }
            iA = a(channel);
            channel.close();
            return iA;
        } catch (Exception e) {
            e.printStackTrace();
            return iA;
        }
    }

    private static int a(FileChannel fileChannel) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.position(0);
            if (fileChannel.read(byteBufferAllocate, 16L) != 4) {
                return 0;
            }
            byteBufferAllocate.flip();
            int i = byteBufferAllocate.getInt();
            int i2 = i + 28;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            if (fileChannel.read(byteBufferAllocate2, 0L) != i2) {
                return 0;
            }
            byteBufferAllocate2.position(4);
            int i3 = byteBufferAllocate2.getInt() + 8;
            byteBufferAllocate2.position(20);
            HapticHeaderUtils hapticHeaderUtils = new HapticHeaderUtils();
            hapticHeaderUtils.setEncryptedHSI(byteBufferAllocate2, i);
            return hapticHeaderUtils.getMajorVersionNumber();
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static IHapticFileReader getHapticFileReaderInstance(String str, FileManager fileManager) {
        IHapticFileReader memoryAlignedFileReader = null;
        try {
            switch (a(str, fileManager)) {
                case -1:
                    Log.i(a, "Can't retrieve Major version! Not enough bytes available yet.");
                    break;
                case 0:
                default:
                    Log.e(a, "Unsupported HAPT file version");
                    break;
                case 1:
                    memoryAlignedFileReader = new MemoryMappedFileReader(str, fileManager);
                    break;
                case 2:
                    memoryAlignedFileReader = new MemoryAlignedFileReader(str, fileManager, 2);
                    break;
                case 3:
                    memoryAlignedFileReader = new MemoryAlignedFileReader(str, fileManager, 3);
                    break;
            }
        } catch (Error e) {
            e.printStackTrace();
        }
        return memoryAlignedFileReader;
    }
}
