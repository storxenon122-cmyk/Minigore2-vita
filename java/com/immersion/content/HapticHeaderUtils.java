package com.immersion.content;

import java.nio.ByteBuffer;

public class HapticHeaderUtils extends HeaderUtils {
    private static final String b = "HapticHeaderUtils";
    long a;
    private byte[] c;
    private int d;

    private native int calculateBlockRateNative(long j);

    private native int calculateBlockSizeNative(long j);

    private native int calculateByteOffsetIntoHapticDataNative(long j, int i);

    private native void disposeNative(long j);

    private native String getContentIdNative(long j);

    private native int getEncryptionNative(long j);

    private native int getMajorVersionNumberNative(long j);

    private native int getMinorVersionNumberNative(long j);

    private native int getNumChannelsNative(long j);

    private native long init(byte[] bArr, int i);

    @Override
    public int calculateBlockRate() {
        return calculateBlockRateNative(this.a);
    }

    @Override
    public int calculateBlockSize() {
        return calculateBlockSizeNative(this.a);
    }

    @Override
    public int calculateByteOffsetIntoHapticData(int i) {
        return calculateByteOffsetIntoHapticDataNative(this.a, i);
    }

    @Override
    public void dispose() {
        disposeNative(this.a);
    }

    @Override
    public String getContentUUID() {
        return getContentIdNative(this.a);
    }

    @Override
    public int getEncryption() {
        return getEncryptionNative(this.a);
    }

    @Override
    public int getMajorVersionNumber() {
        return getMajorVersionNumberNative(this.a);
    }

    @Override
    public int getMinorVersionNumber() {
        return getMinorVersionNumberNative(this.a);
    }

    @Override
    public int getNumChannels() {
        return getNumChannelsNative(this.a);
    }

    @Override
    public void setEncryptedHSI(ByteBuffer byteBuffer, int i) {
        this.d = i;
        this.c = new byte[this.d];
        byteBuffer.get(this.c, 0, this.d);
        this.a = init(this.c, this.d);
    }
}
