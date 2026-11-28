package com.google.android.gms.internal;

public final class zzats {
    public static zza zzbrI = zza.zzl("measurement.service_enabled", true);
    public static zza zzbrJ = zza.zzl("measurement.service_client_enabled", true);
    public static zza zzbrK = zza.zzl("measurement.log_third_party_store_events_enabled", false);
    public static zza zzbrL = zza.zzl("measurement.log_installs_enabled", false);
    public static zza zzbrM = zza.zzl("measurement.log_upgrades_enabled", false);
    public static zza zzbrN = zza.zzl("measurement.log_androidId_enabled", false);
    public static zza zzbrO = zza.zzm("measurement.log_tag", "FA", "FA-SVC");
    public static zza zzbrP = zza.zzj("measurement.ad_id_cache_time", 10000);
    public static zza zzbrQ = zza.zzj("measurement.monitoring.sample_period_millis", 86400000);
    public static zza zzbrR = zza.zzb("measurement.config.cache_time", 86400000, 3600000);
    public static zza zzbrS = zza.zzY("measurement.config.url_scheme", "https");
    public static zza zzbrT = zza.zzY("measurement.config.url_authority", "app-measurement.com");
    public static zza zzbrU = zza.zzB("measurement.upload.max_bundles", 100);
    public static zza zzbrV = zza.zzB("measurement.upload.max_batch_size", 65536);
    public static zza zzbrW = zza.zzB("measurement.upload.max_bundle_size", 65536);
    public static zza zzbrX = zza.zzB("measurement.upload.max_events_per_bundle", 1000);
    public static zza zzbrY = zza.zzB("measurement.upload.max_events_per_day", 100000);
    public static zza zzbrZ = zza.zzB("measurement.upload.max_error_events_per_day", 1000);
    public static zza zzbsa = zza.zzB("measurement.upload.max_public_events_per_day", 50000);
    public static zza zzbsb = zza.zzB("measurement.upload.max_conversions_per_day", 500);
    public static zza zzbsc = zza.zzB("measurement.upload.max_realtime_events_per_day", 10);
    public static zza zzbsd = zza.zzB("measurement.store.max_stored_events_per_app", 100000);
    public static zza zzbse = zza.zzY("measurement.upload.url", "https://app-measurement.com/a");
    public static zza zzbsf = zza.zzj("measurement.upload.backoff_period", 43200000);
    public static zza zzbsg = zza.zzj("measurement.upload.window_interval", 3600000);
    public static zza zzbsh = zza.zzj("measurement.upload.interval", 3600000);
    public static zza zzbsi = zza.zzj("measurement.upload.realtime_upload_interval", 10000);
    public static zza zzbsj = zza.zzj("measurement.upload.debug_upload_interval", 1000);
    public static zza zzbsk = zza.zzj("measurement.upload.minimum_delay", 500);
    public static zza zzbsl = zza.zzj("measurement.alarm_manager.minimum_interval", 60000);
    public static zza zzbsm = zza.zzj("measurement.upload.stale_data_deletion_interval", 86400000);
    public static zza zzbsn = zza.zzj("measurement.upload.refresh_blacklisted_config_interval", 604800000);
    public static zza zzbso = zza.zzj("measurement.upload.initial_upload_delay_time", 15000);
    public static zza zzbsp = zza.zzj("measurement.upload.retry_time", 1800000);
    public static zza zzbsq = zza.zzB("measurement.upload.retry_count", 6);
    public static zza zzbsr = zza.zzj("measurement.upload.max_queue_time", 2419200000L);
    public static zza zzbss = zza.zzB("measurement.lifetimevalue.max_currency_tracked", 4);
    public static zza zzbst = zza.zzB("measurement.audience.filter_result_max_count", 200);
    public static zza zzbsu = zza.zzj("measurement.service_client.idle_disconnect_millis", 5000);

    public static final class zza<V> {
        private final String zzAX;
        private final Object zzaga;
        private final zzaca zzagb;

        private zza(String str, zzaca zzacaVar, Object obj) {
            com.google.android.gms.common.internal.zzac.zzw(zzacaVar);
            this.zzagb = zzacaVar;
            this.zzaga = obj;
            this.zzAX = str;
        }

        static zza zzB(String str, int i) {
            return zzo(str, i, i);
        }

        static zza zzY(String str, String str2) {
            return zzm(str, str2, str2);
        }

        static zza zzb(String str, long j, long j2) {
            return new zza(str, zzaca.zza(str, Long.valueOf(j2)), Long.valueOf(j));
        }

        static zza zzb(String str, boolean z, boolean z2) {
            return new zza(str, zzaca.zzj(str, z2), Boolean.valueOf(z));
        }

        static zza zzj(String str, long j) {
            return zzb(str, j, j);
        }

        static zza zzl(String str, boolean z) {
            return zzb(str, z, z);
        }

        static zza zzm(String str, String str2, String str3) {
            return new zza(str, zzaca.zzB(str, str3), str2);
        }

        static zza zzo(String str, int i, int i2) {
            return new zza(str, zzaca.zza(str, Integer.valueOf(i2)), Integer.valueOf(i));
        }

        public Object get() {
            return this.zzaga;
        }

        public Object get(Object obj) {
            return obj != null ? obj : this.zzaga;
        }

        public String getKey() {
            return this.zzAX;
        }
    }
}
