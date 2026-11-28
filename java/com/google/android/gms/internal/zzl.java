package com.google.android.gms.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.zzb;
import com.google.android.gms.internal.zzn;
import com.google.android.gms.internal.zzt;
import java.util.Collections;
import java.util.Map;

public abstract class zzl<T> implements Comparable<zzl<T>> {
    private final zzt.zza zzC;
    private final int zzD;
    private final String zzE;
    private final int zzF;
    private final zzn.zza zzG;
    private Integer zzH;
    private zzm zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private zzp zzN;
    private zzb.zza zzO;

    class 1 implements Runnable {
        final String zzP;
        final long zzQ;

        1(String str, long j) {
            this.zzP = str;
            this.zzQ = j;
        }

        @Override
        public void run() {
            zzl.zzd(zzl.this).zza(this.zzP, this.zzQ);
            zzl.zzd(zzl.this).zzd(toString());
        }
    }

    public enum zza {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public zzl(int i, String str, zzn.zza zzaVar) {
        this.zzC = zzt.zza.zzaj ? new zzt.zza() : null;
        this.zzJ = true;
        this.zzK = false;
        this.zzL = false;
        this.zzM = false;
        this.zzO = null;
        this.zzD = i;
        this.zzE = str;
        this.zzG = zzaVar;
        zza((zzp) new zze());
        this.zzF = zzb(str);
    }

    private static int zzb(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    static zzt.zza zzd(zzl zzlVar) {
        return zzlVar.zzC;
    }

    public Map getHeaders() throws com.google.android.gms.internal.zza {
        return Collections.emptyMap();
    }

    public int getMethod() {
        return this.zzD;
    }

    public String getUrl() {
        return this.zzE;
    }

    public String toString() {
        return "[ ] " + getUrl() + " " + ("0x" + Integer.toHexString(zzf())) + " " + zzo() + " " + this.zzH;
    }

    public final zzl zza(int i) {
        this.zzH = Integer.valueOf(i);
        return this;
    }

    public zzl zza(zzb.zza zzaVar) {
        this.zzO = zzaVar;
        return this;
    }

    public zzl zza(zzm zzmVar) {
        this.zzI = zzmVar;
        return this;
    }

    public zzl zza(zzp zzpVar) {
        this.zzN = zzpVar;
        return this;
    }

    protected abstract zzn zza(zzj zzjVar);

    protected abstract void zza(Object obj);

    protected zzs zzb(zzs zzsVar) {
        return zzsVar;
    }

    @Override
    public int compareTo(zzl zzlVar) {
        zza zzaVarZzo = zzo();
        zza zzaVarZzo2 = zzlVar.zzo();
        return zzaVarZzo == zzaVarZzo2 ? this.zzH.intValue() - zzlVar.zzH.intValue() : zzaVarZzo2.ordinal() - zzaVarZzo.ordinal();
    }

    public void zzc(zzs zzsVar) {
        if (this.zzG != null) {
            this.zzG.zze(zzsVar);
        }
    }

    public void zzc(String str) {
        if (zzt.zza.zzaj) {
            this.zzC.zza(str, Thread.currentThread().getId());
        }
    }

    void zzd(String str) {
        if (this.zzI != null) {
            this.zzI.zzf(this);
        }
        if (zzt.zza.zzaj) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new 1(str, id));
            } else {
                this.zzC.zza(str, id);
                this.zzC.zzd(toString());
            }
        }
    }

    public int zzf() {
        return this.zzF;
    }

    public String zzg() {
        return getUrl();
    }

    public zzb.zza zzh() {
        return this.zzO;
    }

    @Deprecated
    public String zzi() {
        return zzl();
    }

    @Deprecated
    public byte[] zzj() throws com.google.android.gms.internal.zza {
        return null;
    }

    protected String zzk() {
        return "UTF-8";
    }

    public String zzl() {
        return "application/x-www-form-urlencoded; charset=" + zzk();
    }

    public byte[] zzm() throws com.google.android.gms.internal.zza {
        return null;
    }

    public final boolean zzn() {
        return this.zzJ;
    }

    public zza zzo() {
        return zza.NORMAL;
    }

    public final int zzp() {
        return this.zzN.zzc();
    }

    public zzp zzq() {
        return this.zzN;
    }

    public void zzr() {
        this.zzL = true;
    }

    public boolean zzs() {
        return this.zzL;
    }
}
