package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzbxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;

public final class zzzk {
    private final String zzRg;
    private final int zzaxp;
    private String zzaxq;
    private int zzaxr;
    private String zzaxs;
    private String zzaxt;
    private final boolean zzaxu;
    private int zzaxv;
    private final zzzl zzaxw;
    private zzd zzaxx;
    private final zzb zzaxy;
    private final com.google.android.gms.common.util.zze zzuP;
    public static final Api.zzf zzaid = new Api.zzf();
    public static final Api.zza zzaie = new 1();

    @Deprecated
    public static final Api API = new Api("ClearcutLogger.API", zzaie, zzaid);

    final class 1 extends Api.zza<zzzp, Api.ApiOptions.NoOptions> {
        1() {
        }

        @Override
        public zzzp zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzzp(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    }

    public class zza {
        private ArrayList zzaxA;
        private ArrayList zzaxB;
        private ArrayList zzaxC;
        private ArrayList zzaxD;
        private boolean zzaxE;
        private final zzbxy.zzd zzaxF;
        private boolean zzaxG;
        private String zzaxq;
        private int zzaxr;
        private String zzaxs;
        private String zzaxt;
        private int zzaxv;
        private final zzc zzaxz;

        private zza(zzzk zzzkVar, byte[] bArr) {
            this(bArr, (zzc) null);
        }

        zza(zzzk zzzkVar, byte[] bArr, 1 r3) {
            this(zzzkVar, bArr);
        }

        private zza(byte[] bArr, zzc zzcVar) {
            this.zzaxr = zzzk.zza(zzzk.this);
            this.zzaxq = zzzk.zzb(zzzk.this);
            this.zzaxs = zzzk.zzc(zzzk.this);
            this.zzaxt = zzzk.zzd(zzzk.this);
            this.zzaxv = zzzk.zze(zzzk.this);
            this.zzaxA = null;
            this.zzaxB = null;
            this.zzaxC = null;
            this.zzaxD = null;
            this.zzaxE = true;
            this.zzaxF = new zzbxy.zzd();
            this.zzaxG = false;
            this.zzaxs = zzzk.zzc(zzzk.this);
            this.zzaxt = zzzk.zzd(zzzk.this);
            this.zzaxF.zzcvr = zzzk.zzf(zzzk.this).currentTimeMillis();
            this.zzaxF.zzcvs = zzzk.zzf(zzzk.this).elapsedRealtime();
            this.zzaxF.zzcvD = zzzk.zzg(zzzk.this).zzH(this.zzaxF.zzcvr);
            if (bArr != null) {
                this.zzaxF.zzcvy = bArr;
            }
            this.zzaxz = zzcVar;
        }

        public zza zzcq(int i) {
            this.zzaxF.zzcvu = i;
            return this;
        }

        public zza zzcr(int i) {
            this.zzaxF.zzri = i;
            return this;
        }

        @Deprecated
        public PendingResult zze(GoogleApiClient googleApiClient) {
            return zzuU();
        }

        public zzzm zzuT() {
            return new zzzm(new zzzu(zzzk.zzi(zzzk.this), zzzk.zzj(zzzk.this), this.zzaxr, this.zzaxq, this.zzaxs, this.zzaxt, zzzk.zzh(zzzk.this), this.zzaxv), this.zzaxF, this.zzaxz, null, zzzk.zze((ArrayList) null), zzzk.zzf((ArrayList) null), zzzk.zze((ArrayList) null), zzzk.zzg((ArrayList) null), this.zzaxE);
        }

        @Deprecated
        public PendingResult zzuU() {
            if (this.zzaxG) {
                throw new IllegalStateException("do not reuse LogEventBuilder");
            }
            this.zzaxG = true;
            zzzm zzzmVarZzuT = zzuT();
            zzzu zzzuVar = zzzmVarZzuT.zzaxI;
            return zzzk.zzk(zzzk.this).zzh(zzzuVar.zzaye, zzzuVar.zzaya) ? zzzk.zzl(zzzk.this).zza(zzzmVarZzuT) : PendingResults.immediatePendingResult(Status.zzazx);
        }
    }

    public interface zzb {
        boolean zzh(String str, int i);
    }

    public interface zzc {
        byte[] zzuV();
    }

    public static class zzd {
        public long zzH(long j) {
            return TimeZone.getDefault().getOffset(j) / 1000;
        }
    }

    public zzzk(Context context, int i, String str, String str2, String str3, boolean z, zzzl zzzlVar, com.google.android.gms.common.util.zze zzeVar, zzd zzdVar, zzb zzbVar) {
        this.zzaxr = -1;
        this.zzaxv = 0;
        this.zzRg = context.getPackageName();
        this.zzaxp = zzaz(context);
        this.zzaxr = i;
        this.zzaxq = str;
        this.zzaxs = str2;
        this.zzaxt = str3;
        this.zzaxu = z;
        this.zzaxw = zzzlVar;
        this.zzuP = zzeVar;
        this.zzaxx = zzdVar == null ? new zzd() : zzdVar;
        this.zzaxv = 0;
        this.zzaxy = zzbVar;
        if (this.zzaxu) {
            com.google.android.gms.common.internal.zzac.zzb(this.zzaxs == null, "can't be anonymous with an upload account");
        }
    }

    public zzzk(Context context, String str, String str2) {
        this(context, -1, str, str2, null, false, zzzo.zzaA(context), com.google.android.gms.common.util.zzi.zzzc(), null, new zzzt(context));
    }

    static int zza(zzzk zzzkVar) {
        return zzzkVar.zzaxr;
    }

    private int zzaz(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.");
            return 0;
        }
    }

    static String zzb(zzzk zzzkVar) {
        return zzzkVar.zzaxq;
    }

    private static int[] zzb(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        int i = 0;
        Iterator it = arrayList.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return iArr;
            }
            i = i2 + 1;
            iArr[i2] = ((Integer) it.next()).intValue();
        }
    }

    static String zzc(zzzk zzzkVar) {
        return zzzkVar.zzaxs;
    }

    private static String[] zzc(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    static String zzd(zzzk zzzkVar) {
        return zzzkVar.zzaxt;
    }

    private static byte[][] zzd(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        return (byte[][]) arrayList.toArray(new byte[0][]);
    }

    static int zze(zzzk zzzkVar) {
        return 0;
    }

    static int[] zze(ArrayList arrayList) {
        return zzb(arrayList);
    }

    static com.google.android.gms.common.util.zze zzf(zzzk zzzkVar) {
        return zzzkVar.zzuP;
    }

    static String[] zzf(ArrayList arrayList) {
        return zzc(arrayList);
    }

    static zzd zzg(zzzk zzzkVar) {
        return zzzkVar.zzaxx;
    }

    static byte[][] zzg(ArrayList arrayList) {
        return zzd(arrayList);
    }

    static boolean zzh(zzzk zzzkVar) {
        return zzzkVar.zzaxu;
    }

    static String zzi(zzzk zzzkVar) {
        return zzzkVar.zzRg;
    }

    static int zzj(zzzk zzzkVar) {
        return zzzkVar.zzaxp;
    }

    static zzb zzk(zzzk zzzkVar) {
        return zzzkVar.zzaxy;
    }

    static zzzl zzl(zzzk zzzkVar) {
        return zzzkVar.zzaxw;
    }

    public zza zzm(byte[] bArr) {
        return new zza(this, bArr, (1) null);
    }
}
