package com.google.android.gms.common.util;

import android.support.v4.util.ArrayMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class zzf {
    public static <K, V> Map zza(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        ArrayMap arrayMap = new ArrayMap(6);
        arrayMap.put(obj, obj2);
        arrayMap.put(obj3, obj4);
        arrayMap.put(obj5, obj6);
        arrayMap.put(obj7, obj8);
        arrayMap.put(obj9, obj10);
        arrayMap.put(obj11, obj12);
        return Collections.unmodifiableMap(arrayMap);
    }

    public static <T> Set zza(Object obj, Object obj2, Object obj3) {
        zza zzaVar = new zza(3);
        zzaVar.add(obj);
        zzaVar.add(obj2);
        zzaVar.add(obj3);
        return Collections.unmodifiableSet(zzaVar);
    }

    public static <T> Set zza(Object obj, Object obj2, Object obj3, Object obj4) {
        zza zzaVar = new zza(4);
        zzaVar.add(obj);
        zzaVar.add(obj2);
        zzaVar.add(obj3);
        zzaVar.add(obj4);
        return Collections.unmodifiableSet(zzaVar);
    }

    private static <K, V> void zza(Object[] objArr, Object[] objArr2) {
        if (objArr.length != objArr2.length) {
            int length = objArr.length;
            throw new IllegalArgumentException(new StringBuilder(66).append("Key and values array lengths not equal: ").append(length).append(" != ").append(objArr2.length).toString());
        }
    }

    public static <K, V> Map zzb(Object[] objArr, Object[] objArr2) {
        zza(objArr, objArr2);
        int length = objArr.length;
        switch (length) {
            case 0:
                return zzza();
            case 1:
                return zzd(objArr[0], objArr2[0]);
            default:
                Map arrayMap = length <= 32 ? new ArrayMap(length) : new HashMap(length, 1.0f);
                for (int i = 0; i < length; i++) {
                    arrayMap.put(objArr[i], objArr2[i]);
                }
                return Collections.unmodifiableMap(arrayMap);
        }
    }

    public static <T> Set zzc(Object obj, Object obj2) {
        zza zzaVar = new zza(2);
        zzaVar.add(obj);
        zzaVar.add(obj2);
        return Collections.unmodifiableSet(zzaVar);
    }

    public static <T> Set zzc(Object... objArr) {
        switch (objArr.length) {
            case 0:
                return zzyZ();
            case 1:
                return zzy(objArr[0]);
            case 2:
                return zzc(objArr[0], objArr[1]);
            case 3:
                return zza(objArr[0], objArr[1], objArr[2]);
            case 4:
                return zza(objArr[0], objArr[1], objArr[2], objArr[3]);
            default:
                return Collections.unmodifiableSet(objArr.length <= 32 ? new zza(Arrays.asList(objArr)) : new HashSet(Arrays.asList(objArr)));
        }
    }

    public static <K, V> Map zzd(Object obj, Object obj2) {
        return Collections.singletonMap(obj, obj2);
    }

    public static <T> List zzx(Object obj) {
        return Collections.singletonList(obj);
    }

    public static <T> Set zzy(Object obj) {
        return Collections.singleton(obj);
    }

    public static <T> Set zzyZ() {
        return Collections.emptySet();
    }

    public static <K, V> Map zzza() {
        return Collections.emptyMap();
    }
}
