package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class zzm {
    private AtomicInteger zzX;
    private final Map zzY;
    private final Set zzZ;
    private final PriorityBlockingQueue zzaa;
    private final PriorityBlockingQueue zzab;
    private zzh[] zzac;
    private zzc zzad;
    private List zzae;
    private final zzb zzi;
    private final zzo zzj;
    private final zzg zzy;

    public zzm(zzb zzbVar, zzg zzgVar) {
        this(zzbVar, zzgVar, 4);
    }

    public zzm(zzb zzbVar, zzg zzgVar, int i) {
        this(zzbVar, zzgVar, i, new zzf(new Handler(Looper.getMainLooper())));
    }

    public zzm(zzb zzbVar, zzg zzgVar, int i, zzo zzoVar) {
        this.zzX = new AtomicInteger();
        this.zzY = new HashMap();
        this.zzZ = new HashSet();
        this.zzaa = new PriorityBlockingQueue();
        this.zzab = new PriorityBlockingQueue();
        this.zzae = new ArrayList();
        this.zzi = zzbVar;
        this.zzy = zzgVar;
        this.zzac = new zzh[i];
        this.zzj = zzoVar;
    }

    public int getSequenceNumber() {
        return this.zzX.incrementAndGet();
    }

    public void start() {
        stop();
        this.zzad = new zzc(this.zzaa, this.zzab, this.zzi, this.zzj);
        this.zzad.start();
        for (int i = 0; i < this.zzac.length; i++) {
            zzh zzhVar = new zzh(this.zzab, this.zzy, this.zzi, this.zzj);
            this.zzac[i] = zzhVar;
            zzhVar.start();
        }
    }

    public void stop() {
        if (this.zzad != null) {
            this.zzad.quit();
        }
        for (int i = 0; i < this.zzac.length; i++) {
            if (this.zzac[i] != null) {
                this.zzac[i].quit();
            }
        }
    }

    public <T> zzl zze(zzl zzlVar) {
        zzlVar.zza(this);
        synchronized (this.zzZ) {
            this.zzZ.add(zzlVar);
        }
        zzlVar.zza(getSequenceNumber());
        zzlVar.zzc("add-to-queue");
        if (zzlVar.zzn()) {
            synchronized (this.zzY) {
                String strZzg = zzlVar.zzg();
                if (this.zzY.containsKey(strZzg)) {
                    Queue linkedList = (Queue) this.zzY.get(strZzg);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(zzlVar);
                    this.zzY.put(strZzg, linkedList);
                    if (zzt.DEBUG) {
                        zzt.zza("Request for cacheKey=%s is in flight, putting on hold.", strZzg);
                    }
                } else {
                    this.zzY.put(strZzg, null);
                    this.zzaa.add(zzlVar);
                }
            }
        } else {
            this.zzab.add(zzlVar);
        }
        return zzlVar;
    }

    <T> void zzf(zzl zzlVar) {
        synchronized (this.zzZ) {
            this.zzZ.remove(zzlVar);
        }
        synchronized (this.zzae) {
            Iterator it = this.zzae.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (zzlVar.zzn()) {
            synchronized (this.zzY) {
                String strZzg = zzlVar.zzg();
                Queue queue = (Queue) this.zzY.remove(strZzg);
                if (queue != null) {
                    if (zzt.DEBUG) {
                        zzt.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(queue.size()), strZzg);
                    }
                    this.zzaa.addAll(queue);
                }
            }
        }
    }
}
