package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzn;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Callable;

@zzme
public class zzpv {
    private static zzm zzYm;
    private static final Object zzYn = new Object();
    public static final zza zzYo = new 1();

    final class 1 implements zza<Void> {
        1() {
        }

        @Override
        public Object zzh(InputStream inputStream) {
            return null;
        }

        @Override
        public Object zzji() {
            return null;
        }
    }

    class 2 implements zzn.zza {
        final zzc zzYp;
        final String zzsg;

        2(zzpv zzpvVar, String str, zzc zzcVar) {
            this.zzsg = str;
            this.zzYp = zzcVar;
        }

        @Override
        public void zze(zzs zzsVar) {
            String str = this.zzsg;
            String strValueOf = String.valueOf(zzsVar.toString());
            zzpk.zzbh(new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(strValueOf).length()).append("Failed to load URL: ").append(str).append("\n").append(strValueOf).toString());
            this.zzYp.zzb(null);
        }
    }

    class 3 extends zzac {
        final byte[] zzYq;
        final Map zzYr;

        3(zzpv zzpvVar, int i, String str, zzn.zzb zzbVar, zzn.zza zzaVar, byte[] bArr, Map map) {
            super(i, str, zzbVar, zzaVar);
            this.zzYq = bArr;
            this.zzYr = map;
        }

        @Override
        public Map getHeaders() throws com.google.android.gms.internal.zza {
            return this.zzYr == null ? super.getHeaders() : this.zzYr;
        }

        @Override
        public byte[] zzm() throws com.google.android.gms.internal.zza {
            return this.zzYq == null ? super.zzm() : this.zzYq;
        }
    }

    public interface zza<T> {
        Object zzh(InputStream inputStream);

        Object zzji();
    }

    private static class zzb<T> extends zzl<InputStream> {
        private final zza zzYs;
        private final zzn.zzb zzaG;

        class 1 implements zzn.zza {
            final zzn.zzb zzYt;
            final zza zzYu;

            1(zzn.zzb zzbVar, zza zzaVar) {
                this.zzYt = zzbVar;
                this.zzYu = zzaVar;
            }

            @Override
            public void zze(zzs zzsVar) {
                this.zzYt.zzb(this.zzYu.zzji());
            }
        }

        class 2 implements Callable<T> {
            final InputStream zzYv;

            2(InputStream inputStream) {
                this.zzYv = inputStream;
            }

            @Override
            public Object call() {
                return zzb.zza(zzb.this).zzh(this.zzYv);
            }
        }

        class 3 implements Runnable {
            final zzqm zzYx;

            3(zzqm zzqmVar) {
                this.zzYx = zzqmVar;
            }

            @Override
            public void run() {
                try {
                    zzb.zzb(zzb.this).zzb(this.zzYx.get());
                } catch (Exception e) {
                    zzpk.zzb("Error occured while dispatching http response in getter.", e);
                    com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "HttpGetter.deliverResponse.1");
                }
            }
        }

        public zzb(String str, zza zzaVar, zzn.zzb zzbVar) {
            super(0, str, new 1(zzbVar, zzaVar));
            this.zzYs = zzaVar;
            this.zzaG = zzbVar;
        }

        static zza zza(zzb zzbVar) {
            return zzbVar.zzYs;
        }

        static zzn.zzb zzb(zzb zzbVar) {
            return zzbVar.zzaG;
        }

        @Override
        protected zzn zza(zzj zzjVar) {
            return zzn.zza(new ByteArrayInputStream(zzjVar.data), zzy.zzb(zzjVar));
        }

        @Override
        public void zza(InputStream inputStream) {
            zzqm zzqmVarZza = zzpn.zza(new 2(inputStream));
            zzqmVarZza.zzd(new 3(zzqmVarZza));
        }
    }

    private class zzc<T> extends zzqj<T> implements zzn.zzb<T> {
        private zzc(zzpv zzpvVar) {
        }

        zzc(zzpv zzpvVar, 1 r2) {
            this(zzpvVar);
        }

        @Override
        public void zzb(@Nullable Object obj) {
            super.zzh(obj);
        }
    }

    public zzpv(Context context) {
        zzZ(context);
    }

    private static zzm zzZ(Context context) {
        zzm zzmVar;
        synchronized (zzYn) {
            if (zzYm == null) {
                zzYm = zzad.zza(context.getApplicationContext());
            }
            zzmVar = zzYm;
        }
        return zzmVar;
    }

    public zzqm zza(int i, String str, @Nullable Map map, @Nullable byte[] bArr) {
        zzc zzcVar = new zzc(this, null);
        zzYm.zze(new 3(this, i, str, zzcVar, new 2(this, str, zzcVar), bArr, map));
        return zzcVar;
    }

    public <T> zzqm zza(String str, zza zzaVar) {
        zzc zzcVar = new zzc(this, null);
        zzYm.zze(new zzb(str, zzaVar, zzcVar));
        return zzcVar;
    }

    public zzqm zzc(String str, Map map) {
        return zza(0, str, map, null);
    }
}
