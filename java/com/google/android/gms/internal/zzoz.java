package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

@zzme
public final class zzoz implements zzpa {

    class 1 implements Runnable {
        final zzqj zzVZ;
        final Context zztf;

        1(zzoz zzozVar, Context context, zzqj zzqjVar) {
            this.zztf = context;
            this.zzVZ = zzqjVar;
        }

        @Override
        public void run() {
            try {
                this.zzVZ.zzh(AdvertisingIdClient.getAdvertisingIdInfo(this.zztf));
            } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e) {
                this.zzVZ.zze(e);
                zzqf.zzb("Exception while getting advertising Id info", e);
            }
        }
    }

    @Override
    public zzqm zzG(Context context) {
        zzqj zzqjVar = new zzqj();
        if (zzel.zzeT().zzag(context)) {
            zzpn.zza(new 1(this, context, zzqjVar));
        }
        return zzqjVar;
    }

    @Override
    public zzqm zzg(zzmk zzmkVar) {
        return new zzqk(zzmkVar.zzRA);
    }
}
