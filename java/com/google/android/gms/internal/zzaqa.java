package com.google.android.gms.internal;

import android.os.RemoteException;

public abstract class zzaqa<T> {
    private final int zzAW;
    private final String zzAX;
    private final Object zzAY;

    public static class zza extends zzaqa<Boolean> {
        public zza(int i, String str, Boolean bool) {
            super(i, str, bool, null);
        }

        @Override
        public Boolean zza(zzaqd zzaqdVar) {
            try {
                return Boolean.valueOf(zzaqdVar.getBooleanFlagValue(getKey(), ((Boolean) zzfr()).booleanValue(), getSource()));
            } catch (RemoteException e) {
                return (Boolean) zzfr();
            }
        }
    }

    public static class zzb extends zzaqa<Integer> {
        public zzb(int i, String str, Integer num) {
            super(i, str, num, null);
        }

        @Override
        public Integer zza(zzaqd zzaqdVar) {
            try {
                return Integer.valueOf(zzaqdVar.getIntFlagValue(getKey(), ((Integer) zzfr()).intValue(), getSource()));
            } catch (RemoteException e) {
                return (Integer) zzfr();
            }
        }
    }

    public static class zzc extends zzaqa<Long> {
        public zzc(int i, String str, Long l) {
            super(i, str, l, null);
        }

        @Override
        public Long zza(zzaqd zzaqdVar) {
            try {
                return Long.valueOf(zzaqdVar.getLongFlagValue(getKey(), ((Long) zzfr()).longValue(), getSource()));
            } catch (RemoteException e) {
                return (Long) zzfr();
            }
        }
    }

    public static class zzd extends zzaqa<String> {
        public zzd(int i, String str, String str2) {
            super(i, str, str2, null);
        }

        @Override
        public String zza(zzaqd zzaqdVar) {
            try {
                return zzaqdVar.getStringFlagValue(getKey(), (String) zzfr(), getSource());
            } catch (RemoteException e) {
                return (String) zzfr();
            }
        }
    }

    private zzaqa(int i, String str, Object obj) {
        this.zzAW = i;
        this.zzAX = str;
        this.zzAY = obj;
        zzaqe.zzDE().zza(this);
    }

    zzaqa(int i, String str, Object obj, 1 r4) {
        this(i, str, obj);
    }

    public static zza zzb(int i, String str, Boolean bool) {
        return new zza(i, str, bool);
    }

    public static zzb zzb(int i, String str, int i2) {
        return new zzb(i, str, Integer.valueOf(i2));
    }

    public static zzc zzb(int i, String str, long j) {
        return new zzc(i, str, Long.valueOf(j));
    }

    public static zzd zzc(int i, String str, String str2) {
        return new zzd(i, str, str2);
    }

    public Object get() {
        return zzaqe.zzDF().zzb(this);
    }

    public String getKey() {
        return this.zzAX;
    }

    public int getSource() {
        return this.zzAW;
    }

    protected abstract Object zza(zzaqd zzaqdVar);

    public Object zzfr() {
        return this.zzAY;
    }
}
