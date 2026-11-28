package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;

public class zztg extends zzsa {
    private SharedPreferences zzagD;
    private long zzagE;
    private long zzagF;
    private final zza zzagG;

    public final class zza {
        private final String mName;
        private final long zzagH;

        private zza(String str, long j) {
            com.google.android.gms.common.internal.zzac.zzdr(str);
            com.google.android.gms.common.internal.zzac.zzax(j > 0);
            this.mName = str;
            this.zzagH = j;
        }

        zza(zztg zztgVar, String str, long j, 1 r6) {
            this(str, j);
        }

        private void zzqk() {
            long jCurrentTimeMillis = zztg.this.zznR().currentTimeMillis();
            SharedPreferences.Editor editorEdit = zztg.zza(zztg.this).edit();
            editorEdit.remove(zzqp());
            editorEdit.remove(zzqq());
            editorEdit.putLong(zzqo(), jCurrentTimeMillis);
            editorEdit.commit();
        }

        private long zzql() {
            long jZzqn = zzqn();
            if (jZzqn == 0) {
                return 0L;
            }
            return Math.abs(jZzqn - zztg.this.zznR().currentTimeMillis());
        }

        private long zzqn() {
            return zztg.zza(zztg.this).getLong(zzqo(), 0L);
        }

        private String zzqo() {
            return String.valueOf(this.mName).concat(":start");
        }

        private String zzqp() {
            return String.valueOf(this.mName).concat(":count");
        }

        public void zzcc(String str) {
            if (zzqn() == 0) {
                zzqk();
            }
            if (str == null) {
                str = "";
            }
            synchronized (this) {
                long j = zztg.zza(zztg.this).getLong(zzqp(), 0L);
                if (j <= 0) {
                    SharedPreferences.Editor editorEdit = zztg.zza(zztg.this).edit();
                    editorEdit.putString(zzqq(), str);
                    editorEdit.putLong(zzqp(), 1L);
                    editorEdit.apply();
                    return;
                }
                boolean z = (UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) < Long.MAX_VALUE / (j + 1);
                SharedPreferences.Editor editorEdit2 = zztg.zza(zztg.this).edit();
                if (z) {
                    editorEdit2.putString(zzqq(), str);
                }
                editorEdit2.putLong(zzqp(), j + 1);
                editorEdit2.apply();
            }
        }

        public Pair zzqm() {
            long jZzql = zzql();
            if (jZzql < this.zzagH) {
                return null;
            }
            if (jZzql > this.zzagH * 2) {
                zzqk();
                return null;
            }
            String string = zztg.zza(zztg.this).getString(zzqq(), null);
            long j = zztg.zza(zztg.this).getLong(zzqp(), 0L);
            zzqk();
            if (string == null || j <= 0) {
                return null;
            }
            return new Pair(string, Long.valueOf(j));
        }

        protected String zzqq() {
            return String.valueOf(this.mName).concat(":value");
        }
    }

    protected zztg(zzsc zzscVar) {
        super(zzscVar);
        this.zzagF = -1L;
        this.zzagG = new zza(this, "monitoring", zznT().zzpz(), null);
    }

    static SharedPreferences zza(zztg zztgVar) {
        return zztgVar.zzagD;
    }

    public void zzcb(String str) {
        zzmR();
        zzob();
        SharedPreferences.Editor editorEdit = this.zzagD.edit();
        if (TextUtils.isEmpty(str)) {
            editorEdit.remove("installation_campaign");
        } else {
            editorEdit.putString("installation_campaign", str);
        }
        if (editorEdit.commit()) {
            return;
        }
        zzbS("Failed to commit campaign data");
    }

    @Override
    protected void zzmS() {
        this.zzagD = getContext().getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
    }

    public long zzqe() {
        zzmR();
        zzob();
        if (this.zzagE == 0) {
            long j = this.zzagD.getLong("first_run", 0L);
            if (j != 0) {
                this.zzagE = j;
            } else {
                long jCurrentTimeMillis = zznR().currentTimeMillis();
                SharedPreferences.Editor editorEdit = this.zzagD.edit();
                editorEdit.putLong("first_run", jCurrentTimeMillis);
                if (!editorEdit.commit()) {
                    zzbS("Failed to commit first run time");
                }
                this.zzagE = jCurrentTimeMillis;
            }
        }
        return this.zzagE;
    }

    public zztj zzqf() {
        return new zztj(zznR(), zzqe());
    }

    public long zzqg() {
        zzmR();
        zzob();
        if (this.zzagF == -1) {
            this.zzagF = this.zzagD.getLong("last_dispatch", 0L);
        }
        return this.zzagF;
    }

    public void zzqh() {
        zzmR();
        zzob();
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzagD.edit();
        editorEdit.putLong("last_dispatch", jCurrentTimeMillis);
        editorEdit.apply();
        this.zzagF = jCurrentTimeMillis;
    }

    public String zzqi() {
        zzmR();
        zzob();
        String string = this.zzagD.getString("installation_campaign", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    public zza zzqj() {
        return this.zzagG;
    }
}
