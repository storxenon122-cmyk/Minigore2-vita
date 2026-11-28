package com.google.android.gms.ads;

import com.google.android.gms.internal.zzme;

@zzme
public final class VideoOptions {
    private final boolean zzrM;

    public static final class Builder {
        private boolean zzrM = false;

        static boolean zza(Builder builder) {
            return builder.zzrM;
        }

        public VideoOptions build() {
            return new VideoOptions(this, null);
        }

        public Builder setStartMuted(boolean z) {
            this.zzrM = z;
            return this;
        }
    }

    private VideoOptions(Builder builder) {
        this.zzrM = Builder.zza(builder);
    }

    VideoOptions(Builder builder, 1 r2) {
        this(builder);
    }

    public boolean getStartMuted() {
        return this.zzrM;
    }
}
