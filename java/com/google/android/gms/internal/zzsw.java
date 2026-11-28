package com.google.android.gms.internal;

public final class zzsw {
    public static zza zzafj = zza.zzf("analytics.service_enabled", false);
    public static zza zzafk = zza.zzf("analytics.service_client_enabled", true);
    public static zza zzafl = zza.zzd("analytics.log_tag", "GAv4", "GAv4-SVC");
    public static zza zzafm = zza.zzb("analytics.max_tokens", 60);
    public static zza zzafn = zza.zza("analytics.tokens_per_sec", 0.5f);
    public static zza zzafo = zza.zza("analytics.max_stored_hits", 2000, 20000);
    public static zza zzafp = zza.zze("analytics.max_stored_hits_per_app", 2000);
    public static zza zzafq = zza.zze("analytics.max_stored_properties_per_app", 100);
    public static zza zzafr = zza.zza("analytics.local_dispatch_millis", 1800000L, 120000L);
    public static zza zzafs = zza.zza("analytics.initial_local_dispatch_millis", 5000L, 5000L);
    public static zza zzaft = zza.zzb("analytics.min_local_dispatch_millis", 120000);
    public static zza zzafu = zza.zzb("analytics.max_local_dispatch_millis", 7200000);
    public static zza zzafv = zza.zzb("analytics.dispatch_alarm_millis", 7200000);
    public static zza zzafw = zza.zzb("analytics.max_dispatch_alarm_millis", 32400000);
    public static zza zzafx = zza.zze("analytics.max_hits_per_dispatch", 20);
    public static zza zzafy = zza.zze("analytics.max_hits_per_batch", 20);
    public static zza zzafz = zza.zzr("analytics.insecure_host", "http://www.google-analytics.com");
    public static zza zzafA = zza.zzr("analytics.secure_host", "https://ssl.google-analytics.com");
    public static zza zzafB = zza.zzr("analytics.simple_endpoint", "/collect");
    public static zza zzafC = zza.zzr("analytics.batching_endpoint", "/batch");
    public static zza zzafD = zza.zze("analytics.max_get_length", 2036);
    public static zza zzafE = zza.zzd("analytics.batching_strategy.k", zzsj.BATCH_BY_COUNT.name(), zzsj.BATCH_BY_COUNT.name());
    public static zza zzafF = zza.zzr("analytics.compression_strategy.k", zzsm.GZIP.name());
    public static zza zzafG = zza.zze("analytics.max_hits_per_request.k", 20);
    public static zza zzafH = zza.zze("analytics.max_hit_length.k", 8192);
    public static zza zzafI = zza.zze("analytics.max_post_length.k", 8192);
    public static zza zzafJ = zza.zze("analytics.max_batch_post_length", 8192);
    public static zza zzafK = zza.zzr("analytics.fallback_responses.k", "404,502");
    public static zza zzafL = zza.zze("analytics.batch_retry_interval.seconds.k", 3600);
    public static zza zzafM = zza.zzb("analytics.service_monitor_interval", 86400000);
    public static zza zzafN = zza.zze("analytics.http_connection.connect_timeout_millis", 60000);
    public static zza zzafO = zza.zze("analytics.http_connection.read_timeout_millis", 61000);
    public static zza zzafP = zza.zzb("analytics.campaigns.time_limit", 86400000);
    public static zza zzafQ = zza.zzr("analytics.first_party_experiment_id", "");
    public static zza zzafR = zza.zze("analytics.first_party_experiment_variant", 0);
    public static zza zzafS = zza.zzf("analytics.test.disable_receiver", false);
    public static zza zzafT = zza.zza("analytics.service_client.idle_disconnect_millis", 10000L, 10000L);
    public static zza zzafU = zza.zzb("analytics.service_client.connect_timeout_millis", 5000);
    public static zza zzafV = zza.zzb("analytics.service_client.second_connect_delay_millis", 5000);
    public static zza zzafW = zza.zzb("analytics.service_client.unexpected_reconnect_millis", 60000);
    public static zza zzafX = zza.zzb("analytics.service_client.reconnect_throttle_millis", 1800000);
    public static zza zzafY = zza.zzb("analytics.monitoring.sample_period_millis", 86400000);
    public static zza zzafZ = zza.zzb("analytics.initialization_warning_threshold", 5000);

    public static final class zza<V> {
        private final Object zzaga;
        private final zzaca zzagb;

        private zza(zzaca zzacaVar, Object obj) {
            com.google.android.gms.common.internal.zzac.zzw(zzacaVar);
            this.zzagb = zzacaVar;
            this.zzaga = obj;
        }

        static zza zza(String str, float f) {
            return zza(str, f, f);
        }

        static zza zza(String str, float f, float f2) {
            return new zza(zzaca.zza(str, Float.valueOf(f2)), Float.valueOf(f));
        }

        static zza zza(String str, int i, int i2) {
            return new zza(zzaca.zza(str, Integer.valueOf(i2)), Integer.valueOf(i));
        }

        static zza zza(String str, long j, long j2) {
            return new zza(zzaca.zza(str, Long.valueOf(j2)), Long.valueOf(j));
        }

        static zza zza(String str, boolean z, boolean z2) {
            return new zza(zzaca.zzj(str, z2), Boolean.valueOf(z));
        }

        static zza zzb(String str, long j) {
            return zza(str, j, j);
        }

        static zza zzd(String str, String str2, String str3) {
            return new zza(zzaca.zzB(str, str3), str2);
        }

        static zza zze(String str, int i) {
            return zza(str, i, i);
        }

        static zza zzf(String str, boolean z) {
            return zza(str, z, z);
        }

        static zza zzr(String str, String str2) {
            return zzd(str, str2, str2);
        }

        public Object get() {
            return this.zzaga;
        }
    }
}
