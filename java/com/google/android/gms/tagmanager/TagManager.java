package com.google.android.gms.tagmanager;

import android.annotation.TargetApi;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.RawRes;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.tagmanager.DataLayer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TagManager {
    private static TagManager zzbIu;
    private final Context mContext;
    private final DataLayer zzbEV;
    private final zzt zzbHu;
    private final zza zzbIr;
    private final zzdb zzbIs;
    private final ConcurrentMap zzbIt;

    class 1 implements DataLayer.zzb {
        1() {
        }

        @Override
        public void zzaa(Map map) {
            Object obj = map.get("event");
            if (obj != null) {
                TagManager.zza(TagManager.this, obj.toString());
            }
        }
    }

    final class 2 implements zza {
        2() {
        }

        @Override
        public zzp zza(Context context, TagManager tagManager, Looper looper, String str, int i, zzt zztVar) {
            return new zzp(context, tagManager, looper, str, i, zztVar);
        }
    }

    class 3 implements ComponentCallbacks2 {
        3() {
        }

        @Override
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override
        public void onLowMemory() {
        }

        @Override
        public void onTrimMemory(int i) {
            if (i == 20) {
                TagManager.this.dispatch();
            }
        }
    }

    public interface zza {
        zzp zza(Context context, TagManager tagManager, Looper looper, String str, int i, zzt zztVar);
    }

    TagManager(Context context, zza zzaVar, DataLayer dataLayer, zzdb zzdbVar) {
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        this.mContext = context.getApplicationContext();
        this.zzbIs = zzdbVar;
        this.zzbIr = zzaVar;
        this.zzbIt = new ConcurrentHashMap();
        this.zzbEV = dataLayer;
        this.zzbEV.zza(new 1());
        this.zzbEV.zza(new zzd(this.mContext));
        this.zzbHu = new zzt();
        zzRE();
        zzRF();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static TagManager getInstance(Context context) {
        TagManager tagManager;
        synchronized (TagManager.class) {
            if (zzbIu == null) {
                if (context == null) {
                    zzbo.e("TagManager.getInstance requires non-null context.");
                    throw new NullPointerException();
                }
                zzbIu = new TagManager(context, new 2(), new DataLayer(new zzx(context)), zzdc.zzRy());
            }
            tagManager = zzbIu;
        }
        return tagManager;
    }

    @TargetApi(14)
    private void zzRE() {
        int i = Build.VERSION.SDK_INT;
        this.mContext.registerComponentCallbacks(new 3());
    }

    private void zzRF() {
        com.google.android.gms.tagmanager.zza.zzbS(this.mContext);
    }

    static void zza(TagManager tagManager, String str) {
        tagManager.zzhs(str);
    }

    private void zzhs(String str) {
        Iterator it = this.zzbIt.values().iterator();
        while (it.hasNext()) {
            ((zzo) it.next()).zzgU(str);
        }
    }

    public void dispatch() {
        this.zzbIs.dispatch();
    }

    public DataLayer getDataLayer() {
        return this.zzbEV;
    }

    public PendingResult loadContainerDefaultOnly(String str, @RawRes int i) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, null, str, i, this.zzbHu);
        zzpVarZza.zzQk();
        return zzpVarZza;
    }

    public PendingResult loadContainerDefaultOnly(String str, @RawRes int i, Handler handler) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, handler.getLooper(), str, i, this.zzbHu);
        zzpVarZza.zzQk();
        return zzpVarZza;
    }

    public PendingResult loadContainerPreferFresh(String str, @RawRes int i) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, null, str, i, this.zzbHu);
        zzpVarZza.zzQm();
        return zzpVarZza;
    }

    public PendingResult loadContainerPreferFresh(String str, @RawRes int i, Handler handler) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, handler.getLooper(), str, i, this.zzbHu);
        zzpVarZza.zzQm();
        return zzpVarZza;
    }

    public PendingResult loadContainerPreferNonDefault(String str, @RawRes int i) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, null, str, i, this.zzbHu);
        zzpVarZza.zzQl();
        return zzpVarZza;
    }

    public PendingResult loadContainerPreferNonDefault(String str, @RawRes int i, Handler handler) {
        zzp zzpVarZza = this.zzbIr.zza(this.mContext, this, handler.getLooper(), str, i, this.zzbHu);
        zzpVarZza.zzQl();
        return zzpVarZza;
    }

    public void setVerboseLoggingEnabled(boolean z) {
        zzbo.setLogLevel(z ? 2 : 5);
    }

    public int zza(zzo zzoVar) {
        this.zzbIt.put(zzoVar.getContainerId(), zzoVar);
        return this.zzbIt.size();
    }

    public boolean zzb(zzo zzoVar) {
        return this.zzbIt.remove(zzoVar.getContainerId()) != null;
    }

    synchronized boolean zzv(Uri uri) {
        boolean z;
        zzcj zzcjVarZzRe = zzcj.zzRe();
        if (zzcjVarZzRe.zzv(uri)) {
            String containerId = zzcjVarZzRe.getContainerId();
            switch (zzcjVarZzRe.zzRf()) {
                case zzbHh:
                    zzo zzoVar = (zzo) this.zzbIt.get(containerId);
                    if (zzoVar != null) {
                        zzoVar.zzgW(null);
                        zzoVar.refresh();
                    }
                    break;
                case zzbHi:
                case zzbHj:
                    for (String str : this.zzbIt.keySet()) {
                        zzo zzoVar2 = (zzo) this.zzbIt.get(str);
                        if (str.equals(containerId)) {
                            zzoVar2.zzgW(zzcjVarZzRe.zzRg());
                            zzoVar2.refresh();
                        } else if (zzoVar2.zzQh() != null) {
                            zzoVar2.zzgW(null);
                            zzoVar2.refresh();
                        }
                    }
                    break;
            }
            z = true;
        } else {
            z = false;
        }
        return z;
    }
}
