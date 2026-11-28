package com.google.android.gms.common.images;

public final class Size {
    private final int zzrC;
    private final int zzrD;

    public Size(int i, int i2) {
        this.zzrC = i;
        this.zzrD = i2;
    }

    public static Size parseSize(String str) throws NumberFormatException {
        if (str == null) {
            throw new IllegalArgumentException("string must not be null");
        }
        int iIndexOf = str.indexOf(42);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(120);
        }
        if (iIndexOf < 0) {
            throw zzdi(str);
        }
        try {
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException e) {
            throw zzdi(str);
        }
    }

    private static NumberFormatException zzdi(String str) {
        throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 16).append("Invalid Size: \"").append(str).append("\"").toString());
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.zzrC == size.zzrC && this.zzrD == size.zzrD;
    }

    public int getHeight() {
        return this.zzrD;
    }

    public int getWidth() {
        return this.zzrC;
    }

    public int hashCode() {
        return this.zzrD ^ ((this.zzrC << 16) | (this.zzrC >>> 16));
    }

    public String toString() {
        int i = this.zzrC;
        return new StringBuilder(23).append(i).append("x").append(this.zzrD).toString();
    }
}
