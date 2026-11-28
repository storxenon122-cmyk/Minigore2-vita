package com.google.android.gms.tagmanager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DataLayer {
    public static final String EVENT_KEY = "event";
    public static final Object OBJECT_NOT_PRESENT = new Object();
    static final String[] zzbFB = "gtm.lifetime".toString().split("\\.");
    private static final Pattern zzbFC = Pattern.compile("(\\d+)\\s*([smhd]?)");
    private final ConcurrentHashMap zzbFD;
    private final Map zzbFE;
    private final ReentrantLock zzbFF;
    private final LinkedList zzbFG;
    private final zzc zzbFH;
    private final CountDownLatch zzbFI;

    class 1 implements zzc {
        1() {
        }

        @Override
        public void zza(zzc.zza zzaVar) {
            zzaVar.zzM(new ArrayList());
        }

        @Override
        public void zza(List list, long j) {
        }

        @Override
        public void zzhc(String str) {
        }
    }

    class 2 implements zzc.zza {
        2() {
        }

        @Override
        public void zzM(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zza zzaVar = (zza) it.next();
                DataLayer.zza(DataLayer.this, DataLayer.this.zzo(zzaVar.zzAX, zzaVar.mValue));
            }
            DataLayer.zza(DataLayer.this).countDown();
        }
    }

    static final class zza {
        public final Object mValue;
        public final String zzAX;

        zza(String str, Object obj) {
            this.zzAX = str;
            this.mValue = obj;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.zzAX.equals(zzaVar.zzAX) && this.mValue.equals(zzaVar.mValue);
        }

        public int hashCode() {
            return Arrays.hashCode(new Integer[]{Integer.valueOf(this.zzAX.hashCode()), Integer.valueOf(this.mValue.hashCode())});
        }

        public String toString() {
            String str = this.zzAX;
            String strValueOf = String.valueOf(this.mValue.toString());
            return new StringBuilder(String.valueOf(str).length() + 13 + String.valueOf(strValueOf).length()).append("Key: ").append(str).append(" value: ").append(strValueOf).toString();
        }
    }

    interface zzb {
        void zzaa(Map map);
    }

    interface zzc {

        public interface zza {
            void zzM(List list);
        }

        void zza(zza zzaVar);

        void zza(List list, long j);

        void zzhc(String str);
    }

    DataLayer() {
        this(new 1());
    }

    DataLayer(zzc zzcVar) {
        this.zzbFH = zzcVar;
        this.zzbFD = new ConcurrentHashMap();
        this.zzbFE = new HashMap();
        this.zzbFF = new ReentrantLock();
        this.zzbFG = new LinkedList();
        this.zzbFI = new CountDownLatch(1);
        zzQw();
    }

    public static List listOf(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static Map mapOf(Object... objArr) {
        if (objArr.length % 2 != 0) {
            throw new IllegalArgumentException("expected even number of key-value pairs");
        }
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= objArr.length) {
                return map;
            }
            if (!(objArr[i2] instanceof String)) {
                String strValueOf = String.valueOf(objArr[i2]);
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 21).append("key is not a string: ").append(strValueOf).toString());
            }
            map.put((String) objArr[i2], objArr[i2 + 1]);
            i = i2 + 2;
        }
    }

    private void zzQw() {
        this.zzbFH.zza(new 2());
    }

    private void zzQx() {
        int i = 0;
        do {
            int i2 = i;
            Map map = (Map) this.zzbFG.poll();
            if (map == null) {
                return;
            }
            zzah(map);
            i = i2 + 1;
        } while (i <= 500);
        this.zzbFG.clear();
        throw new RuntimeException("Seems like an infinite loop of pushing to the data layer");
    }

    static CountDownLatch zza(DataLayer dataLayer) {
        return dataLayer.zzbFI;
    }

    static void zza(DataLayer dataLayer, Map map) {
        dataLayer.zzac(map);
    }

    private void zza(Map map, String str, Collection collection) {
        for (Map.Entry entry : map.entrySet()) {
            String str2 = str.length() == 0 ? "" : ".";
            String str3 = (String) entry.getKey();
            String string = new StringBuilder(String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length()).append(str).append(str2).append(str3).toString();
            if (entry.getValue() instanceof Map) {
                zza((Map) entry.getValue(), string, collection);
            } else if (!string.equals("gtm.lifetime")) {
                collection.add(new zza(string, entry.getValue()));
            }
        }
    }

    private void zzac(Map map) {
        this.zzbFF.lock();
        try {
            this.zzbFG.offer(map);
            if (this.zzbFF.getHoldCount() == 1) {
                zzQx();
            }
            zzad(map);
        } finally {
            this.zzbFF.unlock();
        }
    }

    private void zzad(Map map) {
        Long lZzae = zzae(map);
        if (lZzae == null) {
            return;
        }
        this.zzbFH.zza(zzag(map), lZzae.longValue());
    }

    private Long zzae(Map map) {
        Object objZzaf = zzaf(map);
        if (objZzaf == null) {
            return null;
        }
        return zzhb(objZzaf.toString());
    }

    private Object zzaf(Map map) {
        String[] strArr = zzbFB;
        int length = strArr.length;
        int i = 0;
        Object obj = map;
        while (i < length) {
            String str = strArr[i];
            if (!(obj instanceof Map)) {
                return null;
            }
            i++;
            obj = ((Map) obj).get(str);
        }
        return obj;
    }

    private List zzag(Map map) {
        ArrayList arrayList = new ArrayList();
        zza(map, "", arrayList);
        return arrayList;
    }

    private void zzah(Map map) {
        synchronized (this.zzbFE) {
            for (String str : map.keySet()) {
                zzd(zzo(str, map.get(str)), this.zzbFE);
            }
        }
        zzai(map);
    }

    private void zzai(Map map) {
        Iterator it = this.zzbFD.keySet().iterator();
        while (it.hasNext()) {
            ((zzb) it.next()).zzaa(map);
        }
    }

    static Long zzhb(String str) {
        long j;
        Matcher matcher = zzbFC.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            zzbo.zzbg(strValueOf.length() != 0 ? "unknown _lifetime: ".concat(strValueOf) : new String("unknown _lifetime: "));
            return null;
        }
        try {
            j = Long.parseLong(matcher.group(1));
        } catch (NumberFormatException e) {
            String strValueOf2 = String.valueOf(str);
            zzbo.zzbh(strValueOf2.length() != 0 ? "illegal number in _lifetime value: ".concat(strValueOf2) : new String("illegal number in _lifetime value: "));
            j = 0;
        }
        if (j <= 0) {
            String strValueOf3 = String.valueOf(str);
            zzbo.zzbg(strValueOf3.length() != 0 ? "non-positive _lifetime: ".concat(strValueOf3) : new String("non-positive _lifetime: "));
            return null;
        }
        String strGroup = matcher.group(2);
        if (strGroup.length() == 0) {
            return Long.valueOf(j);
        }
        switch (strGroup.charAt(0)) {
            case 'd':
                return Long.valueOf(j * 1000 * 60 * 60 * 24);
            case 'h':
                return Long.valueOf(j * 1000 * 60 * 60);
            case 'm':
                return Long.valueOf(j * 1000 * 60);
            case 's':
                return Long.valueOf(j * 1000);
            default:
                String strValueOf4 = String.valueOf(str);
                zzbo.zzbh(strValueOf4.length() != 0 ? "unknown units in _lifetime: ".concat(strValueOf4) : new String("unknown units in _lifetime: "));
                return null;
        }
    }

    public Object get(String str) {
        synchronized (this.zzbFE) {
            Map map = this.zzbFE;
            String[] strArrSplit = str.split("\\.");
            int length = strArrSplit.length;
            Object obj = map;
            int i = 0;
            while (i < length) {
                String str2 = strArrSplit[i];
                if (!(obj instanceof Map)) {
                    return null;
                }
                Object obj2 = ((Map) obj).get(str2);
                if (obj2 == null) {
                    return null;
                }
                i++;
                obj = obj2;
            }
            return obj;
        }
    }

    public void push(String str, Object obj) {
        push(zzo(str, obj));
    }

    public void push(Map map) {
        try {
            this.zzbFI.await();
        } catch (InterruptedException e) {
            zzbo.zzbh("DataLayer.push: unexpected InterruptedException");
        }
        zzac(map);
    }

    public void pushEvent(String str, Map map) {
        HashMap map2 = new HashMap(map);
        map2.put(EVENT_KEY, str);
        push(map2);
    }

    public String toString() {
        String string;
        synchronized (this.zzbFE) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : this.zzbFE.entrySet()) {
                sb.append(String.format("{\n\tKey: %s\n\tValue: %s\n}\n", entry.getKey(), entry.getValue()));
            }
            string = sb.toString();
        }
        return string;
    }

    void zza(zzb zzbVar) {
        this.zzbFD.put(zzbVar, 0);
    }

    void zzb(List list, List list2) {
        while (list2.size() < list.size()) {
            list2.add(null);
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return;
            }
            Object obj = list.get(i2);
            if (obj instanceof List) {
                if (!(list2.get(i2) instanceof List)) {
                    list2.set(i2, new ArrayList());
                }
                zzb((List) obj, (List) list2.get(i2));
            } else if (obj instanceof Map) {
                if (!(list2.get(i2) instanceof Map)) {
                    list2.set(i2, new HashMap());
                }
                zzd((Map) obj, (Map) list2.get(i2));
            } else if (obj != OBJECT_NOT_PRESENT) {
                list2.set(i2, obj);
            }
            i = i2 + 1;
        }
    }

    void zzd(Map map, Map map2) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                if (!(map2.get(str) instanceof List)) {
                    map2.put(str, new ArrayList());
                }
                zzb((List) obj, (List) map2.get(str));
            } else if (obj instanceof Map) {
                if (!(map2.get(str) instanceof Map)) {
                    map2.put(str, new HashMap());
                }
                zzd((Map) obj, (Map) map2.get(str));
            } else {
                map2.put(str, obj);
            }
        }
    }

    void zzha(String str) {
        push(str, null);
        this.zzbFH.zzhc(str);
    }

    Map zzo(String str, Object obj) {
        HashMap map = new HashMap();
        String[] strArrSplit = str.toString().split("\\.");
        int i = 0;
        HashMap map2 = map;
        while (i < strArrSplit.length - 1) {
            HashMap map3 = new HashMap();
            map2.put(strArrSplit[i], map3);
            i++;
            map2 = map3;
        }
        map2.put(strArrSplit[strArrSplit.length - 1], obj);
        return map;
    }
}
