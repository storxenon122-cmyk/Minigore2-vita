package com.google.android.gms.tagmanager;

import android.os.Build;

class zzm<K, V> {
    final zza zzbET = new 1(this);

    class 1 implements zza<K, V> {
        1(zzm zzmVar) {
        }

        @Override
        public int sizeOf(Object obj, Object obj2) {
            return 1;
        }
    }

    public interface zza<K, V> {
        int sizeOf(Object obj, Object obj2);
    }

    public zzl zza(int i, zza zzaVar) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        zzzA();
        return new zzbi(i, zzaVar);
    }

    int zzzA() {
        return Build.VERSION.SDK_INT;
    }
}
