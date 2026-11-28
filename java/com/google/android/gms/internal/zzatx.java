package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.measurement.AppMeasurement;

public class zzatx extends zzauh {
    private final String zzaGr;
    private final long zzbqx;
    private final char zzbsA;
    private final zza zzbsB;
    private final zza zzbsC;
    private final zza zzbsD;
    private final zza zzbsE;
    private final zza zzbsF;
    private final zza zzbsG;
    private final zza zzbsH;
    private final zza zzbsI;
    private final zza zzbsJ;

    class 1 implements Runnable {
        final String zzbsK;

        1(String str) {
            this.zzbsK = str;
        }

        @Override
        public void run() {
            zzaua zzauaVarZzKm = zzatx.this.zzbqc.zzKm();
            if (zzauaVarZzKm.isInitialized()) {
                zzauaVarZzKm.zzbsY.zzcc(this.zzbsK);
            } else {
                zzatx.this.zzn(6, "Persisted config not initialized. Not logging error/warn");
            }
        }
    }

    public class zza {
        private final int mPriority;
        private final boolean zzbsM;
        private final boolean zzbsN;

        zza(int i, boolean z, boolean z2) {
            this.mPriority = i;
            this.zzbsM = z;
            this.zzbsN = z2;
        }

        public void log(String str) {
            zzatx.this.zza(this.mPriority, this.zzbsM, this.zzbsN, str, null, null, null);
        }

        public void zzd(String str, Object obj, Object obj2, Object obj3) {
            zzatx.this.zza(this.mPriority, this.zzbsM, this.zzbsN, str, obj, obj2, obj3);
        }

        public void zze(String str, Object obj, Object obj2) {
            zzatx.this.zza(this.mPriority, this.zzbsM, this.zzbsN, str, obj, obj2, null);
        }

        public void zzj(String str, Object obj) {
            zzatx.this.zza(this.mPriority, this.zzbsM, this.zzbsN, str, obj, null, null);
        }
    }

    private static class zzb {
        private final String zzbsO;

        public zzb(@NonNull String str) {
            this.zzbsO = str;
        }

        static String zza(zzb zzbVar) {
            return zzbVar.zzbsO;
        }
    }

    zzatx(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzaGr = zzKn().zzKK();
        this.zzbqx = zzKn().zzKv();
        if (zzKn().zzoW()) {
            zzKn().zzLg();
            this.zzbsA = 'C';
        } else {
            zzKn().zzLg();
            this.zzbsA = 'c';
        }
        this.zzbsB = new zza(6, false, false);
        this.zzbsC = new zza(6, true, false);
        this.zzbsD = new zza(6, false, true);
        this.zzbsE = new zza(5, false, false);
        this.zzbsF = new zza(5, true, false);
        this.zzbsG = new zza(5, false, true);
        this.zzbsH = new zza(4, false, false);
        this.zzbsI = new zza(3, false, false);
        this.zzbsJ = new zza(2, false, false);
    }

    static String zza(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (str == null) {
            str = "";
        }
        String strZzc = zzc(z, obj);
        String strZzc2 = zzc(z, obj2);
        String strZzc3 = zzc(z, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(strZzc)) {
            sb.append(str2);
            sb.append(strZzc);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzc2)) {
            sb.append(str2);
            sb.append(strZzc2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(strZzc3)) {
            sb.append(str2);
            sb.append(strZzc3);
        }
        return sb.toString();
    }

    static String zzc(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        Object objValueOf = obj instanceof Integer ? Long.valueOf(((Integer) obj).intValue()) : obj;
        if (objValueOf instanceof Long) {
            if (z && Math.abs(((Long) objValueOf).longValue()) >= 100) {
                String str = String.valueOf(objValueOf).charAt(0) == '-' ? "-" : "";
                String strValueOf = String.valueOf(Math.abs(((Long) objValueOf).longValue()));
                return new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(str).length()).append(str).append(Math.round(Math.pow(10.0d, strValueOf.length() - 1))).append("...").append(str).append(Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d)).toString();
            }
            return String.valueOf(objValueOf);
        }
        if (objValueOf instanceof Boolean) {
            return String.valueOf(objValueOf);
        }
        if (!(objValueOf instanceof Throwable)) {
            return objValueOf instanceof zzb ? zzb.zza((zzb) objValueOf) : z ? "-" : String.valueOf(objValueOf);
        }
        Throwable th = (Throwable) objValueOf;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strZzfF = zzfF(AppMeasurement.class.getCanonicalName());
        String strZzfF2 = zzfF(zzaue.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                String strZzfF3 = zzfF(className);
                if (strZzfF3.equals(strZzfF) || strZzfF3.equals(strZzfF2)) {
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb.toString();
    }

    protected static Object zzfE(String str) {
        if (str == null) {
            return null;
        }
        return new zzb(str);
    }

    private static String zzfF(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : str;
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    public zza zzLY() {
        return this.zzbsB;
    }

    public zza zzLZ() {
        return this.zzbsC;
    }

    public zza zzMa() {
        return this.zzbsE;
    }

    public zza zzMb() {
        return this.zzbsG;
    }

    public zza zzMc() {
        return this.zzbsH;
    }

    public zza zzMd() {
        return this.zzbsI;
    }

    public zza zzMe() {
        return this.zzbsJ;
    }

    public String zzMf() {
        Pair pairZzqm = zzKm().zzbsY.zzqm();
        if (pairZzqm == null || pairZzqm == zzaua.zzbsX) {
            return null;
        }
        String strValueOf = String.valueOf(String.valueOf(pairZzqm.second));
        String str = (String) pairZzqm.first;
        return new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length()).append(strValueOf).append(":").append(str).toString();
    }

    protected void zza(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && zzak(i)) {
            zzn(i, zza(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        zzb(i, str, obj, obj2, obj3);
    }

    protected boolean zzak(int i) {
        return Log.isLoggable(this.zzaGr, i);
    }

    public void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        com.google.android.gms.common.internal.zzac.zzw(str);
        zzaud zzaudVarZzMv = this.zzbqc.zzMv();
        if (zzaudVarZzMv == null) {
            zzn(6, "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!zzaudVarZzMv.isInitialized()) {
            zzn(6, "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i >= "01VDIWEA?".length()) {
            i = "01VDIWEA?".length() - 1;
        }
        String strValueOf = String.valueOf("2");
        char cCharAt = "01VDIWEA?".charAt(i);
        char c = this.zzbsA;
        long j = this.zzbqx;
        String strValueOf2 = String.valueOf(zza(true, str, obj, obj2, obj3));
        String string = new StringBuilder(String.valueOf(strValueOf).length() + 23 + String.valueOf(strValueOf2).length()).append(strValueOf).append(cCharAt).append(c).append(j).append(":").append(strValueOf2).toString();
        if (string.length() > 1024) {
            string = str.substring(0, 1024);
        }
        zzaudVarZzMv.zzm(new 1(string));
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    protected void zzn(int i, String str) {
        Log.println(i, this.zzaGr, str);
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
