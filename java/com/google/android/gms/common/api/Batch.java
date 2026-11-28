package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.internal.zzaaf;
import java.util.ArrayList;
import java.util.List;

public final class Batch extends zzaaf<BatchResult> {
    private int zzayM;
    private boolean zzayN;
    private boolean zzayO;
    private final PendingResult[] zzayP;
    private final Object zzrJ;

    class 1 implements PendingResult.zza {
        1() {
        }

        @Override
        public void zzy(Status status) {
            synchronized (Batch.zza(Batch.this)) {
                if (Batch.this.isCanceled()) {
                    return;
                }
                if (status.isCanceled()) {
                    Batch.zza(Batch.this, true);
                } else if (!status.isSuccess()) {
                    Batch.zzb(Batch.this, true);
                }
                Batch.zzb(Batch.this);
                if (Batch.zzc(Batch.this) == 0) {
                    if (Batch.zzd(Batch.this)) {
                        Batch.zze(Batch.this);
                    } else {
                        Batch.this.zzb(new BatchResult(Batch.zzf(Batch.this) ? new Status(13) : Status.zzazx, Batch.zzg(Batch.this)));
                    }
                }
            }
        }
    }

    public static final class Builder {
        private GoogleApiClient zzanE;
        private List zzayR = new ArrayList();

        public Builder(GoogleApiClient googleApiClient) {
            this.zzanE = googleApiClient;
        }

        public <R extends Result> BatchResultToken add(PendingResult pendingResult) {
            BatchResultToken batchResultToken = new BatchResultToken(this.zzayR.size());
            this.zzayR.add(pendingResult);
            return batchResultToken;
        }

        public Batch build() {
            return new Batch(this.zzayR, this.zzanE, null);
        }
    }

    private Batch(List list, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.zzrJ = new Object();
        this.zzayM = list.size();
        this.zzayP = new PendingResult[this.zzayM];
        if (list.isEmpty()) {
            zzb(new BatchResult(Status.zzazx, this.zzayP));
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return;
            }
            PendingResult pendingResult = (PendingResult) list.get(i2);
            this.zzayP[i2] = pendingResult;
            pendingResult.zza(new 1());
            i = i2 + 1;
        }
    }

    Batch(List list, GoogleApiClient googleApiClient, 1 r3) {
        this(list, googleApiClient);
    }

    static Object zza(Batch batch) {
        return batch.zzrJ;
    }

    static boolean zza(Batch batch, boolean z) {
        batch.zzayO = z;
        return z;
    }

    static int zzb(Batch batch) {
        int i = batch.zzayM;
        batch.zzayM = i - 1;
        return i;
    }

    static boolean zzb(Batch batch, boolean z) {
        batch.zzayN = z;
        return z;
    }

    static int zzc(Batch batch) {
        return batch.zzayM;
    }

    static boolean zzd(Batch batch) {
        return batch.zzayO;
    }

    static void zze(Batch batch) {
        super.cancel();
    }

    static boolean zzf(Batch batch) {
        return batch.zzayN;
    }

    static PendingResult[] zzg(Batch batch) {
        return batch.zzayP;
    }

    @Override
    public void cancel() {
        super.cancel();
        for (PendingResult pendingResult : this.zzayP) {
            pendingResult.cancel();
        }
    }

    @Override
    public BatchResult zzc(Status status) {
        return new BatchResult(status, this.zzayP);
    }
}
