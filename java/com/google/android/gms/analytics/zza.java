package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzrt;
import com.google.android.gms.internal.zzrx;
import com.google.android.gms.internal.zzsc;
import java.util.ListIterator;

public class zza extends zzg<zza> {
    private final zzsc zzabn;
    private boolean zzabo;

    public zza(zzsc zzscVar) {
        super(zzscVar.zznU(), zzscVar.zznR());
        this.zzabn = zzscVar;
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.zzabo = z;
    }

    @Override
    protected void zza(zze zzeVar) {
        zzrt zzrtVar = (zzrt) zzeVar.zzb(zzrt.class);
        if (TextUtils.isEmpty(zzrtVar.zzmy())) {
            zzrtVar.setClientId(this.zzabn.zzoi().zzoQ());
        }
        if (this.zzabo && TextUtils.isEmpty(zzrtVar.zznv())) {
            zzrx zzrxVarZzoh = this.zzabn.zzoh();
            zzrtVar.zzbF(zzrxVarZzoh.zznG());
            zzrtVar.zzS(zzrxVarZzoh.zznw());
        }
    }

    public void zzbo(String str) {
        zzac.zzdr(str);
        zzbp(str);
        zzmO().add(new zzb(this.zzabn, str));
    }

    public void zzbp(String str) {
        Uri uriZzbq = zzb.zzbq(str);
        ListIterator listIterator = zzmO().listIterator();
        while (listIterator.hasNext()) {
            if (uriZzbq.equals(((zzi) listIterator.next()).zzmr())) {
                listIterator.remove();
            }
        }
    }

    zzsc zzmn() {
        return this.zzabn;
    }

    @Override
    public zze zzmo() {
        zze zzeVarZzmC = zzmN().zzmC();
        zzeVarZzmC.zza(this.zzabn.zznZ().zzoy());
        zzeVarZzmC.zza(this.zzabn.zzoa().zzpB());
        zzd(zzeVarZzmC);
        return zzeVarZzmC;
    }
}
