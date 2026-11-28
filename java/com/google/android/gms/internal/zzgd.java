package com.google.android.gms.internal;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

@zzme
public final class zzgd {
    private static byte[] zzFw;
    public static final zzfz zzBg = zzfz.zza(0, "gads:sdk_core_experiment_id");
    public static final zzfz zzBh = zzfz.zza(0, "gads:sdk_core_location", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40.html");
    public static final zzfz zzBi = zzfz.zza(0, "gads:request_builder:singleton_webview", (Boolean) false);
    public static final zzfz zzBj = zzfz.zza(0, "gads:request_builder:singleton_webview_experiment_id");
    public static final zzfz zzBk = zzfz.zza(0, "gads:sdk_use_dynamic_module", (Boolean) true);
    public static final zzfz zzBl = zzfz.zza(0, "gads:sdk_use_dynamic_module_experiment_id");
    public static final zzfz zzBm = zzfz.zza(0, "gads:sdk_crash_report_enabled", (Boolean) false);
    public static final zzfz zzBn = zzfz.zza(0, "gads:sdk_crash_report_full_stacktrace", (Boolean) false);
    public static final zzfz zzBo = zzfz.zza(0, "gads:sdk_crash_report_class_prefix", "com.google.");
    public static final zzfz zzBp = zzfz.zza(0, "gads:block_autoclicks", (Boolean) false);
    public static final zzfz zzBq = zzfz.zza(0, "gads:block_autoclicks_experiment_id");
    public static final zzfz zzBr = zzfz.zza(0, "gads:spam_app_context:experiment_id");
    public static final zzfz zzBs = zzfz.zza(1, "gads:spam_app_context:enabled", (Boolean) false);
    public static final zzfz zzBt = zzfz.zza(1, "gads:http_url_connection_factory:timeout_millis", 10000);
    public static final zzfz zzBu = zzfz.zza(1, "gads:video_exo_player:version", "1");
    public static final zzfz zzBv = zzfz.zza(0, "gads:video_stream_cache:experiment_id");
    public static final zzfz zzBw = zzfz.zza(1, "gads:video_stream_cache:limit_count", 5);
    public static final zzfz zzBx = zzfz.zza(1, "gads:video_stream_cache:limit_space", 8388608);
    public static final zzfz zzBy = zzfz.zza(1, "gads:video_stream_exo_allocator:segment_size", 65536);
    public static final zzfz zzBz = zzfz.zza(1, "gads:video_stream_exo_cache:buffer_size", 8388608);
    public static final zzfz zzBA = zzfz.zza(1, "gads:video_stream_cache:limit_time_sec", 300L);
    public static final zzfz zzBB = zzfz.zza(1, "gads:video_stream_cache:notify_interval_millis", 1000L);
    public static final zzfz zzBC = zzfz.zza(1, "gads:video_stream_cache:connect_timeout_millis", 10000);
    public static final zzfz zzBD = zzfz.zza(0, "gads:video:metric_reporting_enabled", (Boolean) false);
    public static final zzfz zzBE = zzfz.zza(1, "gads:video:metric_frame_hash_times", "");
    public static final zzfz zzBF = zzfz.zza(1, "gads:video:metric_frame_hash_time_leniency", 500L);
    public static final zzfz zzBG = zzfz.zza(1, "gads:video:force_watermark", (Boolean) false);
    public static final zzfz zzBH = zzfz.zza(1, "gads:video:surface_update_min_spacing_ms", 1000L);
    public static final zzfz zzBI = zzfz.zza(1, "gads:video:spinner:enabled", (Boolean) false);
    public static final zzfz zzBJ = zzfz.zza(1, "gads:video:spinner:scale", 4);
    public static final zzfz zzBK = zzfz.zza(1, "gads:video:spinner:jank_threshold_ms", 50L);
    public static final zzfz zzBL = zzfz.zza(1, "gads:memory_bundle:debug_info", (Boolean) false);
    public static final zzfz zzBM = zzfz.zza(1, "gads:memory_bundle:runtime_info", (Boolean) true);
    public static final zzfz zzBN = zzfz.zzb(0, "gads:spam_ad_id_decorator:experiment_id");
    public static final zzfz zzBO = zzfz.zza(0, "gads:spam_ad_id_decorator:enabled", (Boolean) false);
    public static final zzfz zzBP = zzfz.zza(0, "gads:ad_id_app_context:enabled", (Boolean) false);
    public static final zzfz zzBQ = zzfz.zza(0, "gads:ad_id_app_context:ping_ratio", 0.0f);
    public static final zzfz zzBR = zzfz.zza(0, "gads:ad_id_app_context:experiment_id");
    public static final zzfz zzBS = zzfz.zzb(0, "gads:looper_for_gms_client:experiment_id");
    public static final zzfz zzBT = zzfz.zza(0, "gads:looper_for_gms_client:enabled", (Boolean) true);
    public static final zzfz zzBU = zzfz.zza(0, "gads:sw_ad_request_service:enabled", (Boolean) true);
    public static final zzfz zzBV = zzfz.zza(0, "gads:sw_dynamite:enabled", (Boolean) true);
    public static final zzfz zzBW = zzfz.zza(1, "gad:mraid:url_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/mraid/v2/mraid_app_banner.js");
    public static final zzfz zzBX = zzfz.zza(1, "gad:mraid:url_expanded_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/mraid/v2/mraid_app_expanded_banner.js");
    public static final zzfz zzBY = zzfz.zza(1, "gad:mraid:url_interstitial", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/mraid/v2/mraid_app_interstitial.js");
    public static final zzfz zzBZ = zzfz.zza(0, "gads:enabled_sdk_csi", (Boolean) false);
    public static final zzfz zzCa = zzfz.zza(0, "gads:sdk_csi_server", "https://csi.gstatic.com/csi");
    public static final zzfz zzCb = zzfz.zza(0, "gads:sdk_csi_write_to_file", (Boolean) false);
    public static final zzfz zzCc = zzfz.zza(0, "gads:enable_content_fetching", (Boolean) true);
    public static final zzfz zzCd = zzfz.zza(0, "gads:content_length_weight", 1);
    public static final zzfz zzCe = zzfz.zza(0, "gads:content_age_weight", 1);
    public static final zzfz zzCf = zzfz.zza(0, "gads:min_content_len", 11);
    public static final zzfz zzCg = zzfz.zza(0, "gads:fingerprint_number", 10);
    public static final zzfz zzCh = zzfz.zza(0, "gads:sleep_sec", 10);
    public static final zzfz zzCi = zzfz.zza(1, "gads:enable_content_url_hash", (Boolean) true);
    public static final zzfz zzCj = zzfz.zza(1, "gads:content_vertical_fingerprint_number", 100);
    public static final zzfz zzCk = zzfz.zza(1, "gads:enable_content_vertical_hash", (Boolean) true);
    public static final zzfz zzCl = zzfz.zza(1, "gads:content_vertical_fingerprint_bits", 23);
    public static final zzfz zzCm = zzfz.zza(1, "gads:content_vertical_fingerprint_ngram", 3);
    public static final zzfz zzCn = zzfz.zza(1, "gads:content_fetch_view_tag_id", "googlebot");
    public static final zzfz zzCo = zzfz.zza(1, "gads:content_fetch_exclude_view_tag", "none");
    public static final zzfz zzCp = zzfz.zza(0, "gad:app_index_enabled", (Boolean) true);
    public static final zzfz zzCq = zzfz.zza(0, "gads:app_index:without_content_info_present:enabled", (Boolean) true);
    public static final zzfz zzCr = zzfz.zza(0, "gads:app_index:timeout_ms", 1000L);
    public static final zzfz zzCs = zzfz.zza(0, "gads:app_index:experiment_id");
    public static final zzfz zzCt = zzfz.zza(0, "gads:kitkat_interstitial_workaround:experiment_id");
    public static final zzfz zzCu = zzfz.zza(0, "gads:kitkat_interstitial_workaround:enabled", (Boolean) true);
    public static final zzfz zzCv = zzfz.zza(0, "gads:interstitial_follow_url", (Boolean) true);
    public static final zzfz zzCw = zzfz.zza(0, "gads:interstitial_follow_url:register_click", (Boolean) true);
    public static final zzfz zzCx = zzfz.zza(0, "gads:interstitial_follow_url:experiment_id");
    public static final zzfz zzCy = zzfz.zza(0, "gads:analytics_enabled", (Boolean) true);
    public static final zzfz zzCz = zzfz.zza(0, "gads:ad_key_enabled", (Boolean) false);
    public static final zzfz zzCA = zzfz.zza(1, "gads:sai:enabled", (Boolean) false);
    public static final zzfz zzCB = zzfz.zza(1, "gads:sai:banner_ad_enabled", (Boolean) true);
    public static final zzfz zzCC = zzfz.zza(1, "gads:sai:native_ad_enabled", (Boolean) true);
    public static final zzfz zzCD = zzfz.zza(1, "gads:sai:interstitial_ad_enabled", (Boolean) true);
    public static final zzfz zzCE = zzfz.zza(1, "gads:sai:click_ping_schema", "[\"/aclk\",\"/pcs/click\"]");
    public static final zzfz zzCF = zzfz.zza(1, "gads:sai:impression_ping_schema", "[\"/adview\"]");
    public static final zzfz zzCG = zzfz.zza(1, "gads:sai:click_gmsg_enabled", (Boolean) true);
    public static final zzfz zzCH = zzfz.zza(0, "gads:webview_cache_version", 0);
    public static final zzfz zzCI = zzfz.zza(1, "gads:webview_recycle:enabled", (Boolean) false);
    public static final zzfz zzCJ = zzfz.zza(1, "gads:webview_recycle:experiment_id");
    public static final zzfz zzCK = zzfz.zza(1, "gads:webview:ignore_over_scroll", (Boolean) true);
    public static final zzfz zzCL = zzfz.zzb(0, "gads:pan:experiment_id");
    public static final zzfz zzCM = zzfz.zza(1, "gads:rewarded:experiment_id");
    public static final zzfz zzCN = zzfz.zza(1, "gads:rewarded:adapter_initialization_enabled", (Boolean) false);
    public static final zzfz zzCO = zzfz.zza(1, "gads:rewarded:adapter_timeout_ms", 20000L);
    public static final zzfz zzCP = zzfz.zza(1, "gads:app_activity_tracker:enabled", (Boolean) true);
    public static final zzfz zzCQ = zzfz.zza(1, "gads:app_activity_tracker:notify_background_listeners_delay_ms", 500L);
    public static final zzfz zzCR = zzfz.zza(1, "gads:app_activity_tracker:app_session_timeout_ms", TimeUnit.MINUTES.toMillis(5));
    public static final zzfz zzCS = zzfz.zza(1, "gads:adid_values_in_adrequest:enabled", (Boolean) false);
    public static final zzfz zzCT = zzfz.zza(1, "gads:adid_values_in_adrequest:timeout", 2000L);
    public static final zzfz zzCU = zzfz.zza(1, "gads:disable_adid_values_in_ms", (Boolean) false);
    public static final zzfz zzCV = zzfz.zza(0, "gads:ad_serving:enabled", (Boolean) true);
    public static final zzfz zzCW = zzfz.zza(1, "gads:ad_manager_enforce_arp_invariant:experiment_id");
    public static final zzfz zzCX = zzfz.zza(1, "gads:ad_manager_enforce_arp_invariant:enabled", (Boolean) false);
    public static final zzfz zzCY = zzfz.zza(1, "gads:ad_overlay:delay_page_close_timeout_ms", 5000L);
    public static final zzfz zzCZ = zzfz.zza(1, "gads:banner_ad_pool:schema", "customTargeting");
    public static final zzfz zzDa = zzfz.zza(1, "gads:banner_ad_pool:max_queues", 3);
    public static final zzfz zzDb = zzfz.zza(1, "gads:banner_ad_pool:max_pools", 3);
    public static final zzfz zzDc = zzfz.zza(1, "gads:interstitial_ad_pool:enabled", (Boolean) false);
    public static final zzfz zzDd = zzfz.zza(1, "gads:interstitial_ad_pool:enabled_for_rewarded", (Boolean) false);
    public static final zzfz zzDe = zzfz.zza(1, "gads:interstitial_ad_pool:schema", "customTargeting");
    public static final zzfz zzDf = zzfz.zza(1, "gads:interstitial_ad_pool:request_exclusions", "com.google.ads.mediation.admob.AdMobAdapter/_ad");
    public static final zzfz zzDg = zzfz.zza(1, "gads:interstitial_ad_pool:max_pools", 3);
    public static final zzfz zzDh = zzfz.zza(1, "gads:interstitial_ad_pool:max_pool_depth", 2);
    public static final zzfz zzDi = zzfz.zza(1, "gads:interstitial_ad_pool:time_limit_sec", 1200);
    public static final zzfz zzDj = zzfz.zza(1, "gads:interstitial_ad_pool:ad_unit_exclusions", "(?!)");
    public static final zzfz zzDk = zzfz.zza(1, "gads:interstitial_ad_pool:top_off_latency_min_millis", 0);
    public static final zzfz zzDl = zzfz.zza(1, "gads:interstitial_ad_pool:top_off_latency_range_millis", 0);
    public static final zzfz zzDm = zzfz.zza(1, "gads:interstitial_ad_pool:discard_threshold", Float.NaN);
    public static final zzfz zzDn = zzfz.zza(1, "gads:heap_wastage:bytes", 0);
    public static final zzfz zzDo = zzfz.zza(1, "gads:spherical_video:vertex_shader", "");
    public static final zzfz zzDp = zzfz.zza(1, "gads:spherical_video:fragment_shader", "");
    public static final zzfz zzDq = zzfz.zza(1, "gads:spherical_video:experiment_id");
    public static final zzfz zzDr = zzfz.zza(0, "gads:log:verbose_enabled", (Boolean) false);
    public static final zzfz zzDs = zzfz.zza(1, "gads:include_local_global_rectangles", (Boolean) false);
    public static final zzfz zzDt = zzfz.zza(1, "gads:include_local_global_rectangles:experiment_id");
    public static final zzfz zzDu = zzfz.zza(1, "gads:position_watcher:throttle_ms", 200L);
    public static final zzfz zzDv = zzfz.zza(0, "gads:device_info_caching:enabled", (Boolean) true);
    public static final zzfz zzDw = zzfz.zza(0, "gads:device_info_caching_expiry_ms:expiry", 300000L);
    public static final zzfz zzDx = zzfz.zza(0, "gads:gen204_signals:enabled", (Boolean) false);
    public static final zzfz zzDy = zzfz.zza(0, "gads:webview:error_reporting_enabled", (Boolean) false);
    public static final zzfz zzDz = zzfz.zza(0, "gads:adid_reporting:enabled", (Boolean) false);
    public static final zzfz zzDA = zzfz.zza(0, "gads:ad_settings_page_reporting:enabled", (Boolean) false);
    public static final zzfz zzDB = zzfz.zza(0, "gads:adid_info_gmscore_upgrade_reporting:enabled", (Boolean) false);
    public static final zzfz zzDC = zzfz.zza(0, "gads:request_pkg:enabled", (Boolean) true);
    public static final zzfz zzDD = zzfz.zza(1, "gads:gmsg:disable_back_button:enabled", (Boolean) true);
    public static final zzfz zzDE = zzfz.zza(0, "gads:gmsg:video_meta:enabled", (Boolean) true);
    public static final zzfz zzDF = zzfz.zza(0, "gads:gmsg:video_meta:experiment_id");
    public static final zzfz zzDG = zzfz.zza(1, "gads:network:cache_prediction_duration_s", 300L);
    public static final zzfz zzDH = zzfz.zza(1, "gads:network:network_prediction_timeout_ms", 2000L);
    public static final zzfz zzDI = zzfz.zza(0, "gads:mediation:dynamite_first:admobadapter", (Boolean) true);
    public static final zzfz zzDJ = zzfz.zza(0, "gads:mediation:dynamite_first:adurladapter", (Boolean) true);
    public static final zzfz zzDK = zzfz.zza(1, "gads:bypass_adrequest_service_for_inlined_mediation", (Boolean) true);
    public static final zzfz zzDL = zzfz.zza(0, "gads:ad_loader:timeout_ms", 60000L);
    public static final zzfz zzDM = zzfz.zza(0, "gads:rendering:timeout_ms", 60000L);
    public static final zzfz zzDN = zzfz.zza(0, "gads:adshield:enable_adshield_instrumentation", (Boolean) false);
    public static final zzfz zzDO = zzfz.zza(1, "gads:gestures:task_timeout", 2000L);
    public static final zzfz zzDP = zzfz.zza(1, "gads:gestures:encrypt_size_limit:enabled", (Boolean) false);
    public static final zzfz zzDQ = zzfz.zza(1, "gads:gestures:adb_query:enabled", (Boolean) false);
    public static final zzfz zzDR = zzfz.zza(1, "gads:gestures:adb_click:enabled", (Boolean) false);
    public static final zzfz zzDS = zzfz.zza(1, "gads:gestures:visibility:enabled", (Boolean) false);
    public static final zzfz zzDT = zzfz.zza(1, "gads:gestures:check_initialization_thread:enabled", (Boolean) false);
    public static final zzfz zzDU = zzfz.zza(1, "gads:gestures:get_query_in_non_ui_thread:enabled", (Boolean) true);
    public static final zzfz zzDV = zzfz.zza(0, "gass:client:enabled", (Boolean) true);
    public static final zzfz zzDW = zzfz.zza(0, "gass:enabled", (Boolean) true);
    public static final zzfz zzDX = zzfz.zza(0, "gass:enable_int_signal", (Boolean) true);
    public static final zzfz zzDY = zzfz.zza(0, "gads:adid_notification:first_party_check:enabled", (Boolean) true);
    public static final zzfz zzDZ = zzfz.zza(0, "gads:edu_device_helper:enabled", (Boolean) true);
    public static final zzfz zzEa = zzfz.zza(0, "gads:support_screen_shot", (Boolean) true);
    public static final zzfz zzEb = zzfz.zza(0, "gads:use_get_drawing_cache_for_screenshot:enabled", (Boolean) true);
    public static final zzfz zzEc = zzfz.zza(0, "gads:use_get_drawing_cache_for_screenshot:experiment_id");
    public static final zzfz zzEd = zzfz.zza(1, "gads:sdk_core_constants:experiment_id");
    public static final zzfz zzEe = zzfz.zza(1, "gads:sdk_core_constants:caps", "");
    public static final zzfz zzEf = zzfz.zza(0, "gads:js_flags:update_interval", TimeUnit.HOURS.toMillis(12));
    public static final zzfz zzEg = zzfz.zza(0, "gads:js_flags:mf", (Boolean) false);
    public static final zzfz zzEh = zzfz.zza(0, "gads:custom_render:ping_on_ad_rendered", (Boolean) false);
    public static final zzfz zzEi = zzfz.zza(0, "gads:native:engine_url", "//googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html");
    public static final zzfz zzEj = zzfz.zza(1, "gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html");
    public static final zzfz zzEk = zzfz.zza(1, "gads:native:video_url", "//googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_video_ads.html");
    public static final zzfz zzEl = zzfz.zza(1, "gads:native:video_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_video_ads.html");
    public static final zzfz zzEm = zzfz.zza(1, "gads:singleton_webview_native", (Boolean) false);
    public static final zzfz zzEn = zzfz.zza(1, "gads:native_initialize_Webview_request_time", (Boolean) false);
    public static final zzfz zzEo = zzfz.zza(1, "gads:singleton_webview_native:experiment_id");
    public static final zzfz zzEp = zzfz.zza(1, "gads:enable_untrack_view_native", (Boolean) true);
    public static final zzfz zzEq = zzfz.zza(1, "gads:ignore_untrack_view_google_native", (Boolean) true);
    public static final zzfz zzEr = zzfz.zza(1, "gads:reset_listeners_preparead_native", (Boolean) true);
    public static final zzfz zzEs = zzfz.zza(1, "gads:native_video_load_timeout", 10);
    public static final zzfz zzEt = zzfz.zza(1, "gads:native_video_load_timeout:experiment_id");
    public static final zzfz zzEu = zzfz.zza(1, "gads:ad_choices_content_description", "Ad Choices Icon");
    public static final zzfz zzEv = zzfz.zza(1, "gads:clamp_native_video_player_dimensions", (Boolean) true);
    public static final zzfz zzEw = zzfz.zza(1, "gads:enable_tracking_for_native_ad_views", (Boolean) true);
    public static final zzfz zzEx = zzfz.zza(1, "gads:use_new_json_for_native_view_tracking", (Boolean) true);
    public static final zzfz zzEy = zzfz.zza(1, "gads:fluid_ad:use_wrap_content_height", (Boolean) false);
    public static final zzfz zzEz = zzfz.zza(0, "gads:method_tracing:enabled", (Boolean) false);
    public static final zzfz zzEA = zzfz.zza(0, "gads:method_tracing:duration_ms", 30000L);
    public static final zzfz zzEB = zzfz.zza(0, "gads:method_tracing:count", 5);
    public static final zzfz zzEC = zzfz.zza(0, "gads:method_tracing:filesize", 134217728);
    public static final zzfz zzED = zzfz.zza(1, "gads:auto_location_for_coarse_permission", (Boolean) false);
    public static final zzfz zzEE = zzfz.zzb(1, "gads:auto_location_for_coarse_permission:experiment_id");
    public static final zzfz zzEF = zzfz.zza(1, "gads:auto_location_timeout", 2000L);
    public static final zzfz zzEG = zzfz.zzb(1, "gads:auto_location_timeout:experiment_id");
    public static final zzfz zzEH = zzfz.zza(1, "gads:auto_location_interval", -1L);
    public static final zzfz zzEI = zzfz.zzb(1, "gads:auto_location_interval:experiment_id");
    public static final zzfz zzEJ = zzfz.zza(1, "gads:fetch_app_settings_using_cld:enabled", (Boolean) false);
    public static final zzfz zzEK = zzfz.zza(1, "gads:fetch_app_settings_using_cld:enabled:experiment_id");
    public static final zzfz zzEL = zzfz.zza(1, "gads:fetch_app_settings_using_cld:refresh_interval_ms", 7200000L);
    public static final zzfz zzEM = zzfz.zza(1, "gads:fetch_app_settings_using_cld:refresh_interval_ms:experiment_id");
    public static final zzfz zzEN = zzfz.zza(0, "gads:afs:csa:experiment_id");
    public static final zzfz zzEO = zzfz.zza(0, "gads:afs:csa_webview_gmsg_ad_failed", "gmsg://noAdLoaded");
    public static final zzfz zzEP = zzfz.zza(0, "gads:afs:csa_webview_gmsg_script_load_failed", "gmsg://scriptLoadFailed");
    public static final zzfz zzEQ = zzfz.zza(0, "gads:afs:csa_webview_gmsg_ad_loaded", "gmsg://adResized");
    public static final zzfz zzER = zzfz.zza(0, "gads:afs:csa_webview_static_file_path", "/afs/ads/i/webview.html");
    public static final zzfz zzES = zzfz.zza(0, "gads:afs:csa_webview_custom_domain_param_key", "csa_customDomain");
    public static final zzfz zzET = zzfz.zza(0, "gads:afs:csa_webview_adshield_timeout_ms", 1000L);
    public static final zzfz zzEU = zzfz.zza(0, "gads:afs:csa_ad_manager_enabled", (Boolean) true);
    public static final zzfz zzEV = zzfz.zza(1, "gads:parental_controls:send_from_client", (Boolean) true);
    public static final zzfz zzEW = zzfz.zza(1, "gads:parental_controls:cache_results", (Boolean) true);
    public static final zzfz zzEX = zzfz.zza(1, "gads:parental_controls:timeout", 2000L);
    public static final zzfz zzEY = zzfz.zza(0, "gads:safe_browsing:api_key", "AIzaSyDRKQ9d6kfsoZT2lUnZcZnBYvH69HExNPE");
    public static final zzfz zzEZ = zzfz.zza(0, "gads:safe_browsing:safety_net:delay_ms", 2000L);
    public static final zzfz zzFa = zzfz.zza(0, "gads:safe_browsing:debug", (Boolean) false);
    public static final zzfz zzFb = zzfz.zza(0, "gads:webview_cookie:enabled", (Boolean) true);
    public static final zzfz zzFc = zzfz.zza(1, "gads:cache:max_concurrent_downloads", 10);
    public static final zzfz zzFd = zzfz.zza(1, "gads:cache:javascript_timeout_millis", 5000L);
    public static final zzfz zzFe = zzfz.zza(1, "gads:cache:bind_on_foreground", (Boolean) false);
    public static final zzfz zzFf = zzfz.zza(1, "gads:cache:bind_on_init", (Boolean) false);
    public static final zzfz zzFg = zzfz.zza(1, "gads:cache:bind_on_request", (Boolean) false);
    public static final zzfz zzFh = zzfz.zza(1, "gads:cache:bind_on_request_keep_alive", TimeUnit.SECONDS.toMillis(30));
    public static final zzfz zzFi = zzfz.zza(1, "gads:cache:use_cache_data_source", (Boolean) false);
    public static final zzfz zzFj = zzfz.zza(1, "gads:chrome_custom_tabs:enabled", (Boolean) true);
    public static final zzfz zzFk = zzfz.zza(1, "gads:chrome_custom_tabs:disabled", (Boolean) false);
    public static final zzfz zzFl = zzfz.zza(1, "gads:drx_in_app_preview:enabled", (Boolean) false);
    public static final zzfz zzFm = zzfz.zza(1, "gads:drx_debug_signals:enabled", (Boolean) false);
    public static final zzfz zzFn = zzfz.zza(1, "gads:drx_debug:debug_device_linking_url", "https://www.google.com/dfp/linkDevice");
    public static final zzfz zzFo = zzfz.zza(1, "gads:drx_debug:in_app_preview_status_url", "https://www.google.com/dfp/inAppPreview");
    public static final zzfz zzFp = zzfz.zza(1, "gads:drx_debug:debug_signal_status_url", "https://www.google.com/dfp/debugSignals");
    public static final zzfz zzFq = zzfz.zza(1, "gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData");
    public static final zzfz zzFr = zzfz.zza(1, "gads:drx_debug:timeout_ms", 5000);
    public static final zzfz zzFs = zzfz.zza(1, "gad:pixel_dp_comparision_multiplier", 1);
    public static final zzfz zzFt = zzfz.zza(1, "gad:interstitial_for_multi_window", (Boolean) false);
    public static final zzfz zzFu = zzfz.zza(1, "gad:interstitial_ad_stay_active_in_multi_window", (Boolean) false);
    public static final zzfz zzFv = zzfz.zza(1, "gad:interstitial:close_button_padding_dip", 0);

    final class 1 implements Callable<Void> {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public Void call() {
            com.google.android.gms.ads.internal.zzw.zzcY().initialize(this.zztf);
            return null;
        }
    }

    public static void initialize(Context context) {
        zzqb.zzb(new 1(context));
        int iIntValue = ((Integer) zzDn.get()).intValue();
        if (iIntValue <= 0 || zzFw != null) {
            return;
        }
        zzFw = new byte[iIntValue];
    }

    public static List zzfs() {
        return com.google.android.gms.ads.internal.zzw.zzcX().zzfs();
    }

    public static List zzft() {
        return com.google.android.gms.ads.internal.zzw.zzcX().zzft();
    }
}
