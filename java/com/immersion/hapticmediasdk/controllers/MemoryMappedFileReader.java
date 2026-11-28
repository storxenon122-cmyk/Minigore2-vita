package com.immersion.hapticmediasdk.controllers;

import com.immersion.hapticmediasdk.models.HapticFileInformation;
import com.immersion.hapticmediasdk.models.NotEnoughHapticBytesAvailableException;
import com.immersion.hapticmediasdk.utils.FileManager;
import com.immersion.hapticmediasdk.utils.Log;
import com.immersion.hapticmediasdk.utils.Profiler;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import rrrrrr.ccrrrr;

public class MemoryMappedFileReader implements IHapticFileReader {
    private static final String a = "MemoryMappedFileReader";
    private static int g = 40;
    private static int h = 0;
    private static final int j = 4096;
    private static final int k = 12288;
    private File b;
    private FileChannel c;
    private ccrrrr d;
    private ccrrrr e;
    private int f;
    private HapticFileInformation i;
    private String l;
    private final Profiler m = new Profiler();
    private FileManager n;

    public MemoryMappedFileReader(String str, FileManager fileManager) {
        this.l = str;
        this.n = fileManager;
    }

    private int a(ccrrrr ccrrrrVar, int i) {
        return (i - ccrrrrVar.mHapticDataOffset) % ccrrrrVar.mMappedByteBuffer.capacity();
    }

    private boolean a() {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                if (this.i != null) {
                    return true;
                }
                if (a(k)) {
                    return false;
                }
                if (this.b == null) {
                    this.b = this.n.getHapticStorageFile(this.l);
                }
                if (this.c == null) {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.b, "r");
                    try {
                        this.c = randomAccessFile2.getChannel();
                        randomAccessFile = randomAccessFile2;
                    } catch (FileNotFoundException e) {
                        e = e;
                        randomAccessFile = randomAccessFile2;
                        Log.e(a, e.getMessage());
                        this.n.closeCloseable(randomAccessFile);
                        this.n.closeCloseable(this.c);
                        return false;
                    }
                }
                if (this.c != null) {
                    return b();
                }
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        }
    }

    private boolean a(int i) {
        return this.f >= i;
    }

    private int b(int i) {
        int sampleHertz = i / (1000 / this.i.getSampleHertz());
        float f = (r0 * r2) / 8.0f;
        float bitsPerSample = (this.i.getBitsPerSample() * this.i.getNumberOfChannels()) / 8;
        int i2 = (int) bitsPerSample;
        if (f > bitsPerSample) {
            i2++;
        }
        return i2 * sampleHertz;
    }

    private boolean b() {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.position(0);
            if (this.c.read(byteBufferAllocate, 16L) != 4) {
                return false;
            }
            byteBufferAllocate.flip();
            int i = byteBufferAllocate.getInt() + 28;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            if (this.c.read(byteBufferAllocate2, 0L) != i) {
                return false;
            }
            byteBufferAllocate2.flip();
            HapticFileInformation.Builder builder = new HapticFileInformation.Builder();
            builder.setFilePath(this.b.getAbsolutePath());
            byteBufferAllocate2.position(4);
            builder.setTotalFileLength(byteBufferAllocate2.getInt() + 8);
            byteBufferAllocate2.position(20);
            builder.setMajorVersion(byteBufferAllocate2.get());
            builder.setMinorVersion(byteBufferAllocate2.get());
            builder.setEncoding(byteBufferAllocate2.get());
            byteBufferAllocate2.position(24);
            builder.setSampleHertz(byteBufferAllocate2.getInt());
            builder.setBitsPerSample(byteBufferAllocate2.get() | (byteBufferAllocate2.get() << 8));
            int i2 = byteBufferAllocate2.get();
            builder.setNumberOfChannels(i2);
            int[] iArr = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                iArr[i3] = byteBufferAllocate2.get();
            }
            builder.setActuatorArray(iArr);
            builder.setCompressionScheme(byteBufferAllocate2.get());
            byteBufferAllocate2.position(byteBufferAllocate2.position() + 4);
            builder.setHapticDataLength(byteBufferAllocate2.getInt());
            builder.setHapticDataStartByteOffset(byteBufferAllocate2.position());
            this.i = builder.build();
            h = ((((g * this.i.getSampleHertz()) / 1000) * this.i.getBitsPerSample()) * this.i.getNumberOfChannels()) / 8;
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static boolean b(ccrrrr ccrrrrVar, int i) {
        return i < ccrrrrVar.mHapticDataOffset;
    }

    private int c(int i) {
        return this.i.getHapticDataStartByteOffset() + b(i);
    }

    private void c() throws NotEnoughHapticBytesAvailableException, IOException {
        if (this.e == null) {
            return;
        }
        int i = this.e.mHapticDataOffset + j;
        this.d = this.e;
        this.e = d(i);
    }

    private static boolean c(ccrrrr ccrrrrVar, int i) {
        return i >= ccrrrrVar.mHapticDataOffset + ccrrrrVar.mMappedByteBuffer.capacity();
    }

    private ccrrrr d(int i) throws NotEnoughHapticBytesAvailableException, IOException {
        this.m.startTiming();
        if (i < this.i.getHapticDataLength()) {
            int hapticDataStartByteOffset = this.i.getHapticDataStartByteOffset() + i;
            int hapticDataLength = i + j <= this.i.getHapticDataLength() ? j : this.i.getHapticDataLength() - i;
            if (i + hapticDataLength > this.f) {
                throw new NotEnoughHapticBytesAvailableException("Not enough bytes available yet.");
            }
            MappedByteBuffer map = this.c.map(FileChannel.MapMode.READ_ONLY, hapticDataStartByteOffset, hapticDataLength);
            if (map != null) {
                map.order(ByteOrder.LITTLE_ENDIAN);
                ccrrrr ccrrrrVar = new ccrrrr(null);
                ccrrrrVar.mMappedByteBuffer = map;
                ccrrrrVar.mHapticDataOffset = i;
                return ccrrrrVar;
            }
        }
        return null;
    }

    private void d() {
        Log.d(a, "%%%%%%%%%%% logBufferState %%%%%%%%%%%");
        if (this.d != null) {
            Log.d(a, "mCurrentMMW capacity = " + this.d.mMappedByteBuffer.capacity());
            Log.d(a, "mCurrentMMW position = " + this.d.mMappedByteBuffer.position());
            Log.d(a, "mCurrentMMW remaining = " + this.d.mMappedByteBuffer.remaining());
            Log.d(a, "mCurrentMMW mHapticDataOffset = " + this.d.mHapticDataOffset);
            Log.d(a, "mCurrentMMW mHapticDataOffset + position = " + (this.d.mHapticDataOffset + this.d.mMappedByteBuffer.position()));
        } else {
            Log.d(a, "mCurrentMMW is null");
        }
        Log.d(a, "--------------------------------------");
        if (this.e != null) {
            Log.d(a, "mNextMMW capacity = " + this.e.mMappedByteBuffer.capacity());
            Log.d(a, "mNextMMW position = " + this.e.mMappedByteBuffer.position());
            Log.d(a, "mNextMMW remaining = " + this.e.mMappedByteBuffer.remaining());
            Log.d(a, "mNextMMW mHapticDataOffset = " + this.e.mHapticDataOffset);
            Log.d(a, "mNextMMW mHapticDataOffset + position = " + (this.e.mHapticDataOffset + this.e.mMappedByteBuffer.position()));
        } else {
            Log.d(a, "mNextMMW is null");
        }
        Log.d(a, "%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
    }

    private static boolean d(ccrrrr ccrrrrVar, int i) {
        return b(ccrrrrVar, i) || c(ccrrrrVar, i);
    }

    private static boolean e(ccrrrr ccrrrrVar, int i) {
        return c(ccrrrrVar, h + i);
    }

    @Override
    public boolean bufferAtPlaybackPosition(int i) {
        if (!a()) {
            return false;
        }
        int iB = b(i);
        if (this.d == null || d(this.d, iB)) {
            try {
                if (this.e == null || d(this.e, iB) || e(this.e, iB)) {
                    if (this.d == null || this.d.mHapticDataOffset != iB) {
                        this.d = d(iB);
                    }
                    if (this.e == null || this.e.mHapticDataOffset != iB + j) {
                        this.e = d(iB + j);
                    }
                    return true;
                }
                c();
            } catch (NotEnoughHapticBytesAvailableException e) {
                Log.w(a, e.getMessage());
                return false;
            } catch (IOException e2) {
                e2.printStackTrace();
                return false;
            }
        }
        if (this.d != null) {
            this.d.mMappedByteBuffer.position(a(this.d, iB));
        }
        return true;
    }

    @Override
    public void close() {
        this.n.closeCloseable(this.c);
    }

    @Override
    public long getBlockOffset(long j2) {
        return 0L;
    }

    @Override
    public int getBlockSizeMS() {
        return g;
    }

    @Override
    public byte[] getBufferForPlaybackPosition(int i) throws NotEnoughHapticBytesAvailableException {
        if (this.d == null || this.d.mHapticDataOffset + this.d.mMappedByteBuffer.position() >= this.i.getHapticDataLength()) {
            return null;
        }
        try {
            byte[] bArr = new byte[h];
            if (h >= this.d.mMappedByteBuffer.remaining()) {
                int iRemaining = this.d.mMappedByteBuffer.remaining();
                int iRemaining2 = h - iRemaining;
                this.d.mMappedByteBuffer.get(bArr, 0, iRemaining);
                if (iRemaining2 > 0 && this.e != null) {
                    if (this.e.mMappedByteBuffer.remaining() < iRemaining2) {
                        iRemaining2 = this.e.mMappedByteBuffer.remaining();
                    }
                    this.e.mMappedByteBuffer.get(bArr, iRemaining, iRemaining2);
                }
                c();
            } else {
                this.d.mMappedByteBuffer.get(bArr, 0, h);
            }
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public byte[] getEncryptedHapticHeader() {
        return new byte[0];
    }

    @Override
    public int getHapticBlockIndex(long j2) {
        return 0;
    }

    @Override
    public HapticFileInformation getHapticFileInformation() {
        return this.i;
    }

    @Override
    public void setBlockSizeMS(int i) {
        g = i;
    }

    @Override
    public void setBytesAvailable(int i) {
        this.f = i;
        a();
    }
}
