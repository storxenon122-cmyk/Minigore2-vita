package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@zzme
public class zzql {

    final class 1 implements Runnable {
        final zzqj zzZd;
        final zza zzZe;
        final zzqm zzZf;

        1(zzqj zzqjVar, zza zzaVar, zzqm zzqmVar) {
            this.zzZd = zzqjVar;
            this.zzZe = zzaVar;
            this.zzZf = zzqmVar;
        }

        @Override
        public void run() {
            try {
                this.zzZd.zzh(this.zzZe.apply(this.zzZf.get()));
            } catch (InterruptedException | CancellationException | ExecutionException e) {
                this.zzZd.cancel(true);
            }
        }
    }

    final class 2 implements Runnable {
        final AtomicInteger zzZg;
        final int zzZh;
        final zzqj zzZi;
        final List zzZj;

        2(AtomicInteger atomicInteger, int i, zzqj zzqjVar, List list) {
            this.zzZg = atomicInteger;
            this.zzZh = i;
            this.zzZi = zzqjVar;
            this.zzZj = list;
        }

        @Override
        public void run() {
            if (this.zzZg.incrementAndGet() >= this.zzZh) {
                try {
                    this.zzZi.zzh(zzql.zzq(this.zzZj));
                } catch (InterruptedException | ExecutionException e) {
                    zzpk.zzc("Unable to convert list of futures to a future of list", e);
                }
            }
        }
    }

    public interface zza<D, R> {
        Object apply(Object obj);
    }

    public static <A, B> zzqm zza(zzqm zzqmVar, zza zzaVar) {
        zzqj zzqjVar = new zzqj();
        zzqmVar.zzc(new 1(zzqjVar, zzaVar, zzqmVar));
        return zzqjVar;
    }

    public static <T> Object zza(Future future, Object obj, int i, TimeUnit timeUnit) {
        try {
            return future.get(i, timeUnit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return obj;
        } catch (Exception e2) {
            return obj;
        }
    }

    public static <V> zzqm zzo(List list) {
        zzqj zzqjVar = new zzqj();
        int size = list.size();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzqm) it.next()).zzc(new 2(atomicInteger, size, zzqjVar, list));
        }
        return zzqjVar;
    }

    private static <V> List zzp(List list) throws ExecutionException, InterruptedException {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((zzqm) it.next()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    static List zzq(List list) throws ExecutionException, InterruptedException {
        return zzp(list);
    }
}
