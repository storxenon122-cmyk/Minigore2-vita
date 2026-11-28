package com.immersion.hapticmediasdk.models;

import android.os.Parcel;
import android.os.Parcelable;
import rrrrrr.rrrcrr;

public class HapticFileInformation implements Parcelable {
    public static final Parcelable.Creator CREATOR = new rrrcrr();
    private String a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int[] i;
    private int j;
    private int k;
    private int l;

    public static class Builder {
        private String a;
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int[] i;
        private int j;
        private int k;
        private int l;

        public static int b0427042704270427Ч0427(Builder builder) {
            return builder.h;
        }

        public static int b04270427Ч0427Ч0427(Builder builder) {
            return builder.d;
        }

        public static int b04270427ЧЧ04270427(Builder builder) {
            return builder.l;
        }

        public static int b0427Ч04270427Ч0427(Builder builder) {
            return builder.f;
        }

        public static int b0427ЧЧ0427Ч0427(Builder builder) {
            return builder.b;
        }

        public static int b0427ЧЧЧ04270427(Builder builder) {
            return builder.j;
        }

        public static int bЧ042704270427Ч0427(Builder builder) {
            return builder.g;
        }

        public static int bЧ0427Ч0427Ч0427(Builder builder) {
            return builder.c;
        }

        public static int bЧ0427ЧЧ04270427(Builder builder) {
            return builder.k;
        }

        public static int bЧЧ04270427Ч0427(Builder builder) {
            return builder.e;
        }

        public static String bЧЧЧ0427Ч0427(Builder builder) {
            return builder.a;
        }

        public static int[] bЧЧЧЧ04270427(Builder builder) {
            return builder.i;
        }

        public HapticFileInformation build() {
            return new HapticFileInformation(this, null);
        }

        public Builder setActuatorArray(int[] iArr) {
            this.i = iArr;
            return this;
        }

        public Builder setBitsPerSample(int i) {
            this.g = i;
            return this;
        }

        public Builder setCompressionScheme(int i) {
            this.j = i;
            return this;
        }

        public Builder setEncoding(int i) {
            this.e = i;
            return this;
        }

        public Builder setFilePath(String str) {
            this.a = str;
            return this;
        }

        public Builder setHapticDataLength(int i) {
            this.k = i;
            return this;
        }

        public Builder setHapticDataStartByteOffset(int i) {
            this.l = i;
            return this;
        }

        public Builder setMajorVersion(int i) {
            this.c = i;
            return this;
        }

        public Builder setMinorVersion(int i) {
            this.d = i;
            return this;
        }

        public Builder setNumberOfChannels(int i) {
            this.h = i;
            return this;
        }

        public Builder setSampleHertz(int i) {
            this.f = i;
            return this;
        }

        public Builder setTotalFileLength(int i) {
            this.b = i;
            return this;
        }
    }

    public HapticFileInformation() {
    }

    public HapticFileInformation(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = new int[this.h];
        for (int i = 0; i < this.h; i++) {
            this.i[i] = parcel.readInt();
        }
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
    }

    private HapticFileInformation(Builder builder) {
        this.a = Builder.bЧЧЧ0427Ч0427(builder);
        this.b = Builder.b0427ЧЧ0427Ч0427(builder);
        this.c = Builder.bЧ0427Ч0427Ч0427(builder);
        this.d = Builder.b04270427Ч0427Ч0427(builder);
        this.e = Builder.bЧЧ04270427Ч0427(builder);
        this.f = Builder.b0427Ч04270427Ч0427(builder);
        this.g = Builder.bЧ042704270427Ч0427(builder);
        this.h = Builder.b0427042704270427Ч0427(builder);
        this.i = Builder.bЧЧЧЧ04270427(builder);
        this.j = Builder.b0427ЧЧЧ04270427(builder);
        this.k = Builder.bЧ0427ЧЧ04270427(builder);
        this.l = Builder.b04270427ЧЧ04270427(builder);
    }

    public HapticFileInformation(Builder builder, rrrcrr rrrcrrVar) {
        this(builder);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public int[] getActuatorArray() {
        return this.i;
    }

    public int getBitsPerSample() {
        return this.g;
    }

    public int getCompressionScheme() {
        return this.j;
    }

    public int getEncoding() {
        return this.e;
    }

    public int getFileLength() {
        return this.b;
    }

    public String getFilePath() {
        return this.a;
    }

    public int getHapticDataLength() {
        return this.k;
    }

    public int getHapticDataStartByteOffset() {
        return this.l;
    }

    public int getMajorVersion() {
        return this.c;
    }

    public int getMinorVersion() {
        return this.d;
    }

    public int getNumberOfChannels() {
        return this.h;
    }

    public int getSampleHertz() {
        return this.f;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        for (int i2 = 0; i2 < this.h; i2++) {
            parcel.writeInt(this.i[i2]);
        }
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
    }
}
