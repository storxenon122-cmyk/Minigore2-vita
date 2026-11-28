package com.google.android.gms.internal;

import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzku {
    private final boolean zzMr;
    private final boolean zzMs;
    private final boolean zzMt;
    private final boolean zzMu;
    private final boolean zzMv;

    public static final class zza {
        private boolean zzMr;
        private boolean zzMs;
        private boolean zzMt;
        private boolean zzMu;
        private boolean zzMv;

        static boolean zza(zza zzaVar) {
            return zzaVar.zzMr;
        }

        static boolean zzb(zza zzaVar) {
            return zzaVar.zzMs;
        }

        static boolean zzc(zza zzaVar) {
            return zzaVar.zzMt;
        }

        static boolean zzd(zza zzaVar) {
            return zzaVar.zzMu;
        }

        static boolean zze(zza zzaVar) {
            return zzaVar.zzMv;
        }

        public zzku zzho() {
            return new zzku(this, null);
        }

        public zza zzt(boolean z) {
            this.zzMr = z;
            return this;
        }

        public zza zzu(boolean z) {
            this.zzMs = z;
            return this;
        }

        public zza zzv(boolean z) {
            this.zzMt = z;
            return this;
        }

        public zza zzw(boolean z) {
            this.zzMu = z;
            return this;
        }

        public zza zzx(boolean z) {
            this.zzMv = z;
            return this;
        }
    }

    private zzku(zza zzaVar) {
        this.zzMr = zza.zza(zzaVar);
        this.zzMs = zza.zzb(zzaVar);
        this.zzMt = zza.zzc(zzaVar);
        this.zzMu = zza.zzd(zzaVar);
        this.zzMv = zza.zze(zzaVar);
    }

    zzku(zza zzaVar, 1 r2) {
        this(zzaVar);
    }

    public JSONObject toJson() {
        try {
            return new JSONObject().put("sms", this.zzMr).put("tel", this.zzMs).put("calendar", this.zzMt).put("storePicture", this.zzMu).put("inlineVideo", this.zzMv);
        } catch (JSONException e) {
            zzpk.zzb("Error occured while obtaining the MRAID capabilities.", e);
            return null;
        }
    }
}
