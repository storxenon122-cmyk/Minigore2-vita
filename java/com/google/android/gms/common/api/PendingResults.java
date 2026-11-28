package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzaaf;
import com.google.android.gms.internal.zzabk;
import com.google.android.gms.internal.zzabt;

public final class PendingResults {

    private static final class zza<R extends Result> extends zzaaf<R> {
        private final Result zzazs;

        public zza(Result result) {
            super(Looper.getMainLooper());
            this.zzazs = result;
        }

        @Override
        protected Result zzc(Status status) {
            if (status.getStatusCode() != this.zzazs.getStatus().getStatusCode()) {
                throw new UnsupportedOperationException("Creating failed results is not supported");
            }
            return this.zzazs;
        }
    }

    private static final class zzb<R extends Result> extends zzaaf<R> {
        private final Result zzazt;

        public zzb(GoogleApiClient googleApiClient, Result result) {
            super(googleApiClient);
            this.zzazt = result;
        }

        @Override
        protected Result zzc(Status status) {
            return this.zzazt;
        }
    }

    private static final class zzc<R extends Result> extends zzaaf<R> {
        public zzc(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        protected Result zzc(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    private PendingResults() {
    }

    public static PendingResult canceledPendingResult() {
        zzabt zzabtVar = new zzabt(Looper.getMainLooper());
        zzabtVar.cancel();
        return zzabtVar;
    }

    public static <R extends Result> PendingResult canceledPendingResult(Result result) {
        zzac.zzb(result, "Result must not be null");
        zzac.zzb(result.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zza zzaVar = new zza(result);
        zzaVar.cancel();
        return zzaVar;
    }

    public static <R extends Result> OptionalPendingResult immediatePendingResult(Result result) {
        zzac.zzb(result, "Result must not be null");
        zzc zzcVar = new zzc(null);
        zzcVar.zzb(result);
        return new zzabk(zzcVar);
    }

    public static PendingResult immediatePendingResult(Status status) {
        zzac.zzb(status, "Result must not be null");
        zzabt zzabtVar = new zzabt(Looper.getMainLooper());
        zzabtVar.zzb((Result) status);
        return zzabtVar;
    }

    public static <R extends Result> PendingResult zza(Result result, GoogleApiClient googleApiClient) {
        zzac.zzb(result, "Result must not be null");
        zzac.zzb(!result.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zzb zzbVar = new zzb(googleApiClient, result);
        zzbVar.zzb(result);
        return zzbVar;
    }

    public static PendingResult zza(Status status, GoogleApiClient googleApiClient) {
        zzac.zzb(status, "Result must not be null");
        zzabt zzabtVar = new zzabt(googleApiClient);
        zzabtVar.zzb((Result) status);
        return zzabtVar;
    }

    public static <R extends Result> OptionalPendingResult zzb(Result result, GoogleApiClient googleApiClient) {
        zzac.zzb(result, "Result must not be null");
        zzc zzcVar = new zzc(googleApiClient);
        zzcVar.zzb(result);
        return new zzabk(zzcVar);
    }
}
