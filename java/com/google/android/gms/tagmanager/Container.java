package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import com.google.android.gms.internal.zzbjf;
import com.google.android.gms.tagmanager.zzcj;
import com.google.android.gms.tagmanager.zzu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Container {
    private final Context mContext;
    private final String zzbEU;
    private final DataLayer zzbEV;
    private zzcx zzbEW;
    private volatile long zzbEZ;
    private Map zzbEX = new HashMap();
    private Map zzbEY = new HashMap();
    private volatile String zzbFa = "";

    public interface FunctionCallMacroCallback {
        Object getValue(String str, Map map);
    }

    public interface FunctionCallTagCallback {
        void execute(String str, Map map);
    }

    private class zza implements zzu.zza {
        private zza() {
        }

        zza(Container container, 1 r2) {
            this();
        }

        @Override
        public Object zze(String str, Map map) {
            FunctionCallMacroCallback functionCallMacroCallbackZzgS = Container.this.zzgS(str);
            if (functionCallMacroCallbackZzgS == null) {
                return null;
            }
            return functionCallMacroCallbackZzgS.getValue(str, map);
        }
    }

    private class zzb implements zzu.zza {
        private zzb() {
        }

        zzb(Container container, 1 r2) {
            this();
        }

        @Override
        public Object zze(String str, Map map) {
            FunctionCallTagCallback functionCallTagCallbackZzgT = Container.this.zzgT(str);
            if (functionCallTagCallbackZzgT != null) {
                functionCallTagCallbackZzgT.execute(str, map);
            }
            return zzdl.zzRQ();
        }
    }

    Container(Context context, DataLayer dataLayer, String str, long j, zzaj.zzj zzjVar) {
        this.mContext = context;
        this.zzbEV = dataLayer;
        this.zzbEU = str;
        this.zzbEZ = j;
        zza(zzjVar.zzlr);
        if (zzjVar.zzlq != null) {
            zza(zzjVar.zzlq);
        }
    }

    Container(Context context, DataLayer dataLayer, String str, long j, zzbjf.zzc zzcVar) {
        this.mContext = context;
        this.zzbEV = dataLayer;
        this.zzbEU = str;
        this.zzbEZ = j;
        zza(zzcVar);
    }

    private synchronized zzcx zzQg() {
        return this.zzbEW;
    }

    private void zza(zzaj.zzf zzfVar) {
        if (zzfVar == null) {
            throw new NullPointerException();
        }
        try {
            zza(zzbjf.zzb(zzfVar));
        } catch (zzbjf.zzg e) {
            String strValueOf = String.valueOf(zzfVar);
            String strValueOf2 = String.valueOf(e.toString());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(strValueOf2).length()).append("Not loading resource: ").append(strValueOf).append(" because it is invalid: ").append(strValueOf2).toString());
        }
    }

    private void zza(zzbjf.zzc zzcVar) {
        this.zzbFa = zzcVar.getVersion();
        zza(new zzcx(this.mContext, zzcVar, this.zzbEV, new zza(this, null), new zzb(this, null), zzgV(this.zzbFa)));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzbEV.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", this.zzbEU));
        }
    }

    private synchronized void zza(zzcx zzcxVar) {
        this.zzbEW = zzcxVar;
    }

    private void zza(zzaj.zzi[] zziVarArr) {
        ArrayList arrayList = new ArrayList();
        for (zzaj.zzi zziVar : zziVarArr) {
            arrayList.add(zziVar);
        }
        zzQg().zzQ(arrayList);
    }

    public boolean getBoolean(String str) {
        zzcx zzcxVarZzQg = zzQg();
        if (zzcxVarZzQg == null) {
            zzbo.e("getBoolean called for closed container.");
            return zzdl.zzRO().booleanValue();
        }
        try {
            return zzdl.zzi((zzak.zza) zzcxVarZzQg.zzhq(str).getObject()).booleanValue();
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 66).append("Calling getBoolean() threw an exception: ").append(strValueOf).append(" Returning default value.").toString());
            return zzdl.zzRO().booleanValue();
        }
    }

    public String getContainerId() {
        return this.zzbEU;
    }

    public double getDouble(String str) {
        zzcx zzcxVarZzQg = zzQg();
        if (zzcxVarZzQg == null) {
            zzbo.e("getDouble called for closed container.");
            return zzdl.zzRN().doubleValue();
        }
        try {
            return zzdl.zzh((zzak.zza) zzcxVarZzQg.zzhq(str).getObject()).doubleValue();
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 65).append("Calling getDouble() threw an exception: ").append(strValueOf).append(" Returning default value.").toString());
            return zzdl.zzRN().doubleValue();
        }
    }

    public long getLastRefreshTime() {
        return this.zzbEZ;
    }

    public long getLong(String str) {
        zzcx zzcxVarZzQg = zzQg();
        if (zzcxVarZzQg == null) {
            zzbo.e("getLong called for closed container.");
            return zzdl.zzRM().longValue();
        }
        try {
            return zzdl.zzg((zzak.zza) zzcxVarZzQg.zzhq(str).getObject()).longValue();
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 63).append("Calling getLong() threw an exception: ").append(strValueOf).append(" Returning default value.").toString());
            return zzdl.zzRM().longValue();
        }
    }

    public String getString(String str) {
        zzcx zzcxVarZzQg = zzQg();
        if (zzcxVarZzQg == null) {
            zzbo.e("getString called for closed container.");
            return zzdl.zzRQ();
        }
        try {
            return zzdl.zze((zzak.zza) zzcxVarZzQg.zzhq(str).getObject());
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 65).append("Calling getString() threw an exception: ").append(strValueOf).append(" Returning default value.").toString());
            return zzdl.zzRQ();
        }
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    public void registerFunctionCallMacroCallback(String str, FunctionCallMacroCallback functionCallMacroCallback) {
        if (functionCallMacroCallback == null) {
            throw new NullPointerException("Macro handler must be non-null");
        }
        synchronized (this.zzbEX) {
            this.zzbEX.put(str, functionCallMacroCallback);
        }
    }

    public void registerFunctionCallTagCallback(String str, FunctionCallTagCallback functionCallTagCallback) {
        if (functionCallTagCallback == null) {
            throw new NullPointerException("Tag callback must be non-null");
        }
        synchronized (this.zzbEY) {
            this.zzbEY.put(str, functionCallTagCallback);
        }
    }

    void release() {
        this.zzbEW = null;
    }

    public void unregisterFunctionCallMacroCallback(String str) {
        synchronized (this.zzbEX) {
            this.zzbEX.remove(str);
        }
    }

    public void unregisterFunctionCallTagCallback(String str) {
        synchronized (this.zzbEY) {
            this.zzbEY.remove(str);
        }
    }

    public String zzQf() {
        return this.zzbFa;
    }

    FunctionCallMacroCallback zzgS(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zzbEX) {
            functionCallMacroCallback = (FunctionCallMacroCallback) this.zzbEX.get(str);
        }
        return functionCallMacroCallback;
    }

    public FunctionCallTagCallback zzgT(String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzbEY) {
            functionCallTagCallback = (FunctionCallTagCallback) this.zzbEY.get(str);
        }
        return functionCallTagCallback;
    }

    public void zzgU(String str) {
        zzQg().zzgU(str);
    }

    zzaj zzgV(String str) {
        zzcj.zzRe().zzRf().equals(zzcj.zza.zzbHj);
        return new zzbw();
    }
}
