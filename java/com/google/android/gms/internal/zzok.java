package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.internal.zzof;
import com.google.android.gms.internal.zzpb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzok extends zzpj implements zzoj {
    private final Context mContext;
    private final zzpb.zza zzPR;
    private final ArrayList zzVG;
    private final ArrayList zzVH;
    private final HashMap zzVI;
    private final List zzVJ;
    private final HashSet zzVK;
    private final zzns zzVL;
    private final long zzVv;
    private final Object zzrJ;

    class 1 implements Runnable {
        final zzpb zzsX;

        1(zzpb zzpbVar) {
            this.zzsX = zzpbVar;
        }

        @Override
        public void run() {
            zzok.zza(zzok.this).zzb(this.zzsX);
        }
    }

    class 2 implements Runnable {
        final zzpb zzsX;

        2(zzpb zzpbVar) {
            this.zzsX = zzpbVar;
        }

        @Override
        public void run() {
            zzok.zza(zzok.this).zzb(this.zzsX);
        }
    }

    public zzok(Context context, zzpb.zza zzaVar, zzns zznsVar) {
        this(context, zzaVar, zznsVar, ((Long) zzgd.zzCO.get()).longValue());
    }

    zzok(Context context, zzpb.zza zzaVar, zzns zznsVar, long j) {
        this.zzVG = new ArrayList();
        this.zzVH = new ArrayList();
        this.zzVI = new HashMap();
        this.zzVJ = new ArrayList();
        this.zzVK = new HashSet();
        this.zzrJ = new Object();
        this.mContext = context;
        this.zzPR = zzaVar;
        this.zzVL = zznsVar;
        this.zzVv = j;
    }

    private static int zzT(int i) {
        switch (i) {
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
                return 4;
            case 6:
                return 0;
            case 7:
                return 3;
            default:
                return 6;
        }
    }

    static zzns zza(zzok zzokVar) {
        return zzokVar.zzVL;
    }

    private zzpb zza(int i, @Nullable String str, @Nullable zzjq zzjqVar) {
        return new zzpb(this.zzPR.zzTi.zzRy, null, this.zzPR.zzWm.zzKF, i, this.zzPR.zzWm.zzKG, this.zzPR.zzWm.zzSp, this.zzPR.zzWm.orientation, this.zzPR.zzWm.zzKL, this.zzPR.zzTi.zzRB, this.zzPR.zzWm.zzSn, zzjqVar, null, str, this.zzPR.zzWc, null, this.zzPR.zzWm.zzSo, this.zzPR.zzvr, this.zzPR.zzWm.zzSm, this.zzPR.zzWg, this.zzPR.zzWm.zzSr, this.zzPR.zzWm.zzSs, this.zzPR.zzWa, null, this.zzPR.zzWm.zzSC, this.zzPR.zzWm.zzSD, this.zzPR.zzWm.zzSE, this.zzPR.zzWm.zzSF, this.zzPR.zzWm.zzSG, zzjM(), this.zzPR.zzWm.zzKI, this.zzPR.zzWm.zzSJ);
    }

    private zzpb zza(String str, zzjq zzjqVar) {
        return zza(-2, str, zzjqVar);
    }

    private static String zza(zzof zzofVar) {
        String str = zzofVar.zzKq;
        int iZzT = zzT(zzofVar.errorCode);
        return new StringBuilder(String.valueOf(str).length() + 33).append(str).append(".").append(iZzT).append(".").append(zzofVar.zzLn).toString();
    }

    private void zza(String str, String str2, zzjq zzjqVar) {
        synchronized (this.zzrJ) {
            zzol zzolVarZzaN = this.zzVL.zzaN(str);
            if (zzolVarZzaN == null || zzolVarZzaN.zzjO() == null || zzolVarZzaN.zzjN() == null) {
                this.zzVJ.add(new zzof.zza().zzaQ(zzjqVar.zzKq).zzaP(str).zzl(0L).zzae(7).zzjK());
                return;
            }
            zzoe zzoeVarZza = zza(str, str2, zzjqVar, zzolVarZzaN);
            this.zzVG.add((Future) zzoeVarZza.zziP());
            this.zzVH.add(str);
            this.zzVI.put(str, zzoeVarZza);
        }
    }

    private zzpb zzjL() {
        return zza(3, (String) null, (zzjq) null);
    }

    private String zzjM() {
        StringBuilder sb = new StringBuilder("");
        if (this.zzVJ == null) {
            return sb.toString();
        }
        for (zzof zzofVar : this.zzVJ) {
            if (zzofVar != null && !TextUtils.isEmpty(zzofVar.zzKq)) {
                sb.append(String.valueOf(zza(zzofVar)).concat("_"));
            }
        }
        return sb.substring(0, Math.max(0, sb.length() - 1));
    }

    @Override
    public void onStop() {
    }

    protected zzoe zza(String str, String str2, zzjq zzjqVar, zzol zzolVar) {
        return new zzoe(this.mContext, str, str2, zzjqVar, this.zzPR, zzolVar, this, this.zzVv);
    }

    @Override
    public void zza(String str, int i) {
    }

    @Override
    public void zzaO(String str) {
        synchronized (this.zzrJ) {
            this.zzVK.add(str);
        }
    }

    @Override
    public void zzco() {
        zzoe zzoeVar;
        zzoe zzoeVar2;
        zzoe zzoeVar3;
        zzoe zzoeVar4;
        for (zzjq zzjqVar : this.zzPR.zzWc.zzKD) {
            String str = zzjqVar.zzKv;
            for (String string : zzjqVar.zzKp) {
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(string) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(string)) {
                    try {
                        string = new JSONObject(str).getString("class_name");
                    } catch (JSONException e) {
                        zzpk.zzb("Unable to determine custom event class name, skipping...", e);
                    }
                }
                zza(string, str, zzjqVar);
            }
        }
        for (int i = 0; i < this.zzVG.size(); i++) {
            try {
                try {
                    ((Future) this.zzVG.get(i)).get();
                    synchronized (this.zzrJ) {
                        String str2 = (String) this.zzVH.get(i);
                        if (!TextUtils.isEmpty(str2) && (zzoeVar4 = (zzoe) this.zzVI.get(str2)) != null) {
                            this.zzVJ.add(zzoeVar4.zzjH());
                        }
                    }
                    synchronized (this.zzrJ) {
                        if (this.zzVK.contains(this.zzVH.get(i))) {
                            String str3 = (String) this.zzVH.get(i);
                            zzqe.zzYP.post(new 1(zza(str3, this.zzVI.get(str3) != null ? ((zzoe) this.zzVI.get(str3)).zzjI() : null)));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (this.zzrJ) {
                        String str4 = (String) this.zzVH.get(i);
                        if (!TextUtils.isEmpty(str4) && (zzoeVar3 = (zzoe) this.zzVI.get(str4)) != null) {
                            this.zzVJ.add(zzoeVar3.zzjH());
                        }
                        throw th;
                    }
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                synchronized (this.zzrJ) {
                    String str5 = (String) this.zzVH.get(i);
                    if (!TextUtils.isEmpty(str5) && (zzoeVar2 = (zzoe) this.zzVI.get(str5)) != null) {
                        this.zzVJ.add(zzoeVar2.zzjH());
                    }
                    zzqe.zzYP.post(new 2(zzjL()));
                }
            } catch (Exception e3) {
                zzpk.zzc("Unable to resolve rewarded adapter.", e3);
                synchronized (this.zzrJ) {
                    String str6 = (String) this.zzVH.get(i);
                    if (!TextUtils.isEmpty(str6) && (zzoeVar = (zzoe) this.zzVI.get(str6)) != null) {
                        this.zzVJ.add(zzoeVar.zzjH());
                    }
                }
            }
        }
        zzqe.zzYP.post(new 2(zzjL()));
    }
}
