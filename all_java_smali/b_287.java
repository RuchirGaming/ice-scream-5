package com.applovin.impl.sdk.c;

import android.net.Uri;
import com.applovin.impl.a.j;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.sdk.AppLovinAdSize;
import com.google.android.exoplayer2.audio.AacUtil;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b<T> implements Comparable {
    private final String c;
    private final T d;
    private static final List<?> a = Arrays.asList(Boolean.class, Float.class, Integer.class, Long.class, String.class);
    private static final Map<String, b<?>> b = new HashMap(512);
    public static final b<Boolean> U = a("is_disabled", false);
    public static final b<String> V = a("device_id", "");
    public static final b<Boolean> W = a("rss", true);
    public static final b<String> X = a("device_token", "");
    public static final b<Long> Y = a("publisher_id", 0L);
    public static final b<Boolean> Z = a("is_verbose_logging", false);
    public static final b<String> aa = a("sc", "");
    public static final b<String> ab = a("sc2", "");
    public static final b<String> ac = a("sc3", "");
    public static final b<String> ad = a("server_installed_at", "");
    public static final b<Boolean> ae = a("track_network_response_codes", false);
    public static final b<Boolean> af = a("submit_network_response_codes", false);
    public static final b<Boolean> ag = a("clear_network_response_codes_on_request", true);
    public static final b<Boolean> ah = a("clear_completion_callback_on_failure", false);
    public static final b<Long> ai = a("sicd_ms", 0L);
    public static final b<Integer> aj = a("logcat_max_line_size", 1000);
    public static final b<Integer> ak = a("stps", 32);
    public static final b<Boolean> al = a("ustp", false);
    public static final b<Boolean> am = a("exception_handler_enabled", true);
    public static final b<Boolean> an = a("publisher_can_show_consent_dialog", true);
    public static final b<String> ao = a("consent_dialog_url", "https://assets.applovin.com/gdpr/flow_v1/gdpr-flow-1.html");
    public static final b<Boolean> ap = a("consent_dialog_immersive_mode_on", false);
    public static final b<Long> aq = a("consent_dialog_show_from_alert_delay_ms", 450L);
    public static final b<Boolean> ar = a("alert_consent_for_dialog_rejected", false);
    public static final b<Boolean> as = a("alert_consent_for_dialog_closed", false);
    public static final b<Boolean> at = a("alert_consent_for_dialog_closed_with_back_button", false);
    public static final b<Boolean> au = a("alert_consent_after_init", false);
    public static final b<Long> av = a("alert_consent_after_init_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final b<Long> aw = a("alert_consent_after_dialog_rejection_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(30)));
    public static final b<Long> ax = a("alert_consent_after_dialog_close_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final b<Long> ay = a("alert_consent_after_dialog_close_with_back_button_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final b<Long> az = a("alert_consent_after_cancel_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(10)));
    public static final b<Long> aA = a("alert_consent_reschedule_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final b<String> aB = a("text_alert_consent_title", "Make this App Better and Stay Free!");
    public static final b<String> aC = a("text_alert_consent_body", "If you don't give us consent to use your data, you will be making our ability to support this app harder, which may negatively affect the user experience.");
    public static final b<String> aD = a("text_alert_consent_yes_option", "I Agree");
    public static final b<String> aE = a("text_alert_consent_no_option", "Cancel");
    public static final b<Long> aF = a("ttc_max_click_duration_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final b<Integer> aG = a("ttc_max_click_distance_dp", 10);
    public static final b<Integer> aH = a("ttc_acrs", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.DISABLED.ordinal()));
    public static final b<Integer> aI = a("ttc_acrsv2a", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN.ordinal()));
    public static final b<Integer> aJ = a("ttc_edge_buffer_dp", 0);
    public static final b<String> aK = a("whitelisted_postback_endpoints", "https://prod-a.applovin.com,https://rt.applovin.com/4.0/pix, https://rt.applvn.com/4.0/pix,https://ms.applovin.com/,https://ms.applvn.com/");
    public static final b<String> aL = a("fetch_settings_endpoint", "https://ms.applovin.com/");
    public static final b<String> aM = a("fetch_settings_backup_endpoint", "https://ms.applvn.com/");
    public static final b<String> aN = a("adserver_endpoint", "https://a.applovin.com/");
    public static final b<String> aO = a("adserver_backup_endpoint", "https://a.applvn.com/");
    public static final b<String> aP = a("api_endpoint", "https://d.applovin.com/");
    public static final b<String> aQ = a("api_backup_endpoint", "https://d.applvn.com/");
    public static final b<String> aR = a("event_tracking_endpoint_v2", "https://rt.applovin.com/");
    public static final b<String> aS = a("event_tracking_backup_endpoint_v2", "https://rt.applvn.com/");
    public static final b<String> aT = a("fetch_variables_endpoint", "https://ms.applovin.com/");
    public static final b<String> aU = a("fetch_variables_backup_endpoint", "https://ms.applvn.com/");
    public static final b<String> aV = a("token_type_prefixes_r", "4!");
    public static final b<String> aW = a("token_type_prefixes_arj", "json_v3!");
    public static final b<String> aX = a("top_level_events", "landing,paused,resumed,ref,rdf,checkout,iap");
    public static final b<String> aY = a("valid_super_property_types", String.class.getName() + "," + Integer.class.getName() + "," + Long.class.getName() + "," + Double.class.getName() + "," + Float.class.getName() + "," + Date.class.getName() + "," + Uri.class.getName() + "," + List.class.getName() + "," + Map.class.getName());
    public static final b<Boolean> aZ = a("persist_super_properties", true);
    public static final b<Integer> ba = a("super_property_string_max_length", 1024);
    public static final b<Integer> bb = a("super_property_url_max_length", 1024);
    public static final b<Long> bc = a("cached_advertising_info_ttl_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(10)));
    public static final b<Boolean> bd = a("use_per_format_cache_queues", true);
    public static final b<Boolean> be = a("cache_cleanup_enabled", false);
    public static final b<Long> bf = a("cache_file_ttl_seconds", Long.valueOf(TimeUnit.DAYS.toSeconds(1)));
    public static final b<Integer> bg = a("cache_max_size_mb", -1);
    public static final b<String> bh = a("precache_delimiters", ")]',");
    public static final b<Boolean> bi = a("ad_resource_caching_enabled", true);
    public static final b<Boolean> bj = a("fail_ad_load_on_failed_video_cache", true);
    public static final b<String> bk = a("resource_cache_prefix", "https://vid.applovin.com/,https://pdn.applovin.com/,https://img.applovin.com/,https://d.applovin.com/,https://assets.applovin.com/,https://cdnjs.cloudflare.com/,http://vid.applovin.com/,http://pdn.applovin.com/,http://img.applovin.com/,http://d.applovin.com/,http://assets.applovin.com/,http://cdnjs.cloudflare.com/");
    public static final b<String> bl = a("preserved_cached_assets", "sound_off.png,sound_on.png,closeOptOut.png,1381250003_28x28.png,zepto-1.1.3.min.js,jquery-2.1.1.min.js,jquery-1.9.1.min.js,jquery.knob.js");
    public static final b<Integer> bm = a("vr_retry_count_v1", 1);
    public static final b<Integer> bn = a("cr_retry_count_v1", 1);
    public static final b<Boolean> bo = a("incent_warning_enabled", false);
    public static final b<String> bp = a("text_incent_warning_title", "Attention!");
    public static final b<String> bq = a("text_incent_warning_body", "You won’t get your reward if the video hasn’t finished.");
    public static final b<String> br = a("text_incent_warning_close_option", "Close");
    public static final b<String> bs = a("text_incent_warning_continue_option", "Keep Watching");
    public static final b<Boolean> bt = a("incent_nonvideo_warning_enabled", false);
    public static final b<String> bu = a("text_incent_nonvideo_warning_title", "Attention!");
    public static final b<String> bv = a("text_incent_nonvideo_warning_body", "You won’t get your reward if the game hasn’t finished.");
    public static final b<String> bw = a("text_incent_nonvideo_warning_close_option", "Close");
    public static final b<String> bx = a("text_incent_nonvideo_warning_continue_option", "Keep Playing");
    public static final b<Boolean> by = a("check_webview_has_gesture", false);
    public static final b<Integer> bz = a("close_button_touch_area", 0);
    public static final b<Integer> bA = a("close_button_outside_touch_area", 0);
    public static final b<Boolean> bB = a("creative_debugger_enabled", false);
    public static final b<Long> bC = a("viewability_adview_imp_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final b<Integer> bD = a("viewability_adview_banner_min_width", 320);
    public static final b<Integer> bE = a("viewability_adview_banner_min_height", Integer.valueOf(AppLovinAdSize.BANNER.getHeight()));
    public static final b<Integer> bF = a("viewability_adview_mrec_min_width", Integer.valueOf(AppLovinAdSize.MREC.getWidth()));
    public static final b<Integer> bG = a("viewability_adview_mrec_min_height", Integer.valueOf(AppLovinAdSize.MREC.getHeight()));
    public static final b<Integer> bH = a("viewability_adview_leader_min_width", 728);
    public static final b<Integer> bI = a("viewability_adview_leader_min_height", Integer.valueOf(AppLovinAdSize.LEADER.getHeight()));
    public static final b<Float> bJ = a("viewability_adview_min_alpha", Float.valueOf(10.0f));
    public static final b<Long> bK = a("viewability_timer_min_visible_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final b<Long> bL = a("viewability_timer_interval_ms", 100L);
    public static final b<Integer> bM = a("expandable_close_button_size", 27);
    public static final b<Integer> bN = a("expandable_h_close_button_margin", 10);
    public static final b<Integer> bO = a("expandable_t_close_button_margin", 10);
    public static final b<Boolean> bP = a("expandable_lhs_close_button", false);
    public static final b<Integer> bQ = a("expandable_close_button_touch_area", 0);
    public static final b<Boolean> bR = a("iaad", false);
    public static final b<Integer> bS = a("auxiliary_operations_threads", 3);
    public static final b<Integer> bT = a("caching_operations_threads", 8);
    public static final b<Long> bU = a("fullscreen_ad_pending_display_state_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(10)));
    public static final b<Long> bV = a("fullscreen_ad_showing_state_timeout_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(2)));
    public static final b<Boolean> bW = a("lhs_close_button_video", false);
    public static final b<Integer> bX = a("close_button_right_margin_video", 4);
    public static final b<Integer> bY = a("close_button_size_video", 30);
    public static final b<Integer> bZ = a("close_button_top_margin_video", 8);
    public static final b<Boolean> ca = a("show_close_on_exit", true);
    public static final b<Integer> cb = a("video_countdown_clock_margin", 10);
    public static final b<Integer> cc = a("video_countdown_clock_gravity", 83);
    public static final b<Integer> cd = a("countdown_clock_size", 32);
    public static final b<Integer> ce = a("countdown_clock_stroke_size", 4);
    public static final b<Integer> cf = a("countdown_clock_text_size", 28);
    public static final b<Boolean> cg = a("draw_countdown_clock", true);
    public static final b<Boolean> ch = a("force_back_button_enabled_always", false);
    public static final b<Boolean> ci = a("force_back_button_enabled_close_button", false);
    public static final b<Boolean> cj = a("force_back_button_enabled_poststitial", false);
    public static final b<Long> ck = a("inter_display_delay", 200L);
    public static final b<Boolean> cl = a("lock_specific_orientation", false);
    public static final b<Boolean> cm = a("lhs_skip_button", true);
    public static final b<String> cn = a("soft_buttons_resource_id", "config_showNavigationBar");
    public static final b<Boolean> co = a("countdown_toggleable", false);
    public static final b<Boolean> cp = a("track_app_killed", false);
    public static final b<Boolean> cq = a("mute_controls_enabled", false);
    public static final b<Boolean> cr = a("allow_user_muting", true);
    public static final b<Boolean> cs = a("mute_videos", false);
    public static final b<Boolean> ct = a("show_mute_by_default", false);
    public static final b<Boolean> cu = a("mute_with_user_settings", true);
    public static final b<Integer> cv = a("mute_button_size", 32);
    public static final b<Integer> cw = a("mute_button_margin", 10);
    public static final b<Integer> cx = a("mute_button_gravity", 85);
    public static final b<Boolean> cy = a("video_immersive_mode_enabled", false);
    public static final b<Long> cz = a("progress_bar_step", 25L);
    public static final b<Integer> cA = a("progress_bar_scale", 10000);
    public static final b<Integer> cB = a("progress_bar_vertical_padding", -8);
    public static final b<Long> cC = a("video_resume_delay", 250L);
    public static final b<Boolean> cD = a("is_video_skippable", false);
    public static final b<Integer> cE = a("vs_buffer_indicator_size", 50);
    public static final b<Boolean> cF = a("video_zero_length_as_computed", false);
    public static final b<Long> cG = a("set_poststitial_muted_initial_delay_ms", 500L);
    public static final b<Integer> cH = a("minepsv", -1);
    public static final b<Integer> cI = a("maxepsv", -1);
    public static final b<Boolean> cJ = a("pctfnc", false);
    public static final b<Integer> cK = a("submit_postback_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final b<Integer> cL = a("submit_postback_retries", 4);
    public static final b<Integer> cM = a("max_postback_attempts", 3);
    public static final b<Boolean> cN = a("fppopq", false);
    public static final b<Boolean> cO = a("retry_on_all_errors", false);
    public static final b<Integer> cP = a("get_retry_delay_v1", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final b<Integer> cQ = a("http_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final b<Integer> cR = a("http_socket_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(20)));
    public static final b<Boolean> cS = a("force_ssl", false);
    public static final b<Integer> cT = a("fetch_ad_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final b<Integer> cU = a("fetch_ad_retry_count_v1", 1);
    public static final b<Boolean> cV = a("faer", false);
    public static final b<Boolean> cW = a("faroae", false);
    public static final b<Integer> cX = a("submit_data_retry_count_v1", 1);
    public static final b<Integer> cY = a("response_buffer_size", Integer.valueOf(AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND));
    public static final b<Integer> cZ = a("fetch_basic_settings_connection_timeout_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final b<Integer> da = a("fetch_basic_settings_retry_count", 3);
    public static final b<Boolean> db = a("fetch_basic_settings_on_reconnect", false);
    public static final b<Boolean> dc = a("skip_fetch_basic_settings_if_not_connected", false);
    public static final b<Integer> dd = a("fetch_basic_settings_retry_delay_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(2)));
    public static final b<Integer> de = a("fetch_variables_connection_timeout_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(5)));
    public static final b<Boolean> df = a("idflrwbe", false);
    public static final b<Boolean> dg = a("falawpr", false);
    public static final b<Boolean> dh = a("sort_query_parameters", false);
    public static final b<Long> di = a("communicator_request_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(10)));
    public static final b<Integer> dj = a("communicator_request_retry_count", 3);
    public static final b<Long> dk = a("communicator_request_retry_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(2)));
    public static final b<Integer> dl = a("ad_session_minutes", 60);
    public static final b<Boolean> dm = a("session_tracking_cooldown_on_event_fire", true);
    public static final b<Long> dn = a("session_tracking_resumed_cooldown_minutes", 90L);

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static final b<Long> f0do = a("session_tracking_paused_cooldown_minutes", 90L);
    public static final b<Boolean> dp = a("qq", false);
    public static final b<Boolean> dq = a("qq1", true);
    public static final b<Boolean> dr = a("qq3", true);
    public static final b<Boolean> ds = a("qq4", true);
    public static final b<Boolean> dt = a("qq5", true);
    public static final b<Boolean> du = a("qq6", true);
    public static final b<Boolean> dv = a("qq7", true);
    public static final b<Boolean> dw = a("qq8", true);
    public static final b<Boolean> dx = a("pui", true);
    public static final b<String> dy = a("plugin_version", "");
    public static final b<Boolean> dz = a("hgn", false);
    public static final b<Boolean> dA = a("cso", false);
    public static final b<Boolean> dB = a("cfs", false);
    public static final b<Boolean> dC = a("cmi", false);
    public static final b<Boolean> dD = a("crat", false);
    public static final b<Boolean> dE = a("cvs", false);
    public static final b<Boolean> dF = a("caf", false);
    public static final b<Boolean> dG = a("cf", false);
    public static final b<Boolean> dH = a("cnr", false);
    public static final b<Boolean> dI = a("adr", false);
    public static final b<Float> dJ = a("volume_normalization_factor", Float.valueOf(6.6666665f));
    public static final b<Boolean> dK = a("system_user_agent_collection_enabled", false);
    public static final b<Boolean> dL = a("user_agent_collection_enabled", false);
    public static final b<Boolean> dM = a("http_headers_collection_enabled", false);
    public static final b<String> dN = a("webview_package_name", "com.google.android.webview");
    public static final b<Boolean> dO = a("collect_device_angle", false);
    public static final b<Boolean> dP = a("collect_device_movement", false);
    public static final b<Float> dQ = a("movement_degradation", Float.valueOf(0.75f));
    public static final b<Integer> dR = a("device_sensor_period_ms", 250);
    public static final b<Boolean> dS = a("dte", true);
    public static final b<Boolean> dT = a("idcw", false);
    public static final b<Long> dU = a("anr_debug_thread_refresh_time_ms", -1L);
    public static final b<Boolean> dV = a("is_track_ad_info", true);
    public static final b<Boolean> dW = a("submit_ad_stats_enabled", false);
    public static final b<Integer> dX = a("submit_ad_stats_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final b<Integer> dY = a("submit_ad_stats_retry_count", 1);
    public static final b<Integer> dZ = a("submit_ad_stats_max_count", Integer.valueOf(TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL));
    public static final b<Boolean> ea = a("asdm", false);
    public static final b<String> eb = a("vast_image_html", "<html><head><style>html,body{height:100%;width:100%}body{background-image:url({SOURCE});background-repeat:no-repeat;background-size:contain;background-position:center;}a{position:absolute;top:0;bottom:0;left:0;right:0}</style></head><body><a href=\"applovin://com.applovin.sdk/adservice/track_click_now\"></a></body></html>");
    public static final b<String> ec = a("vast_link_html", "<html><head><style>html,body,iframe{height:100%;width:100%;}body{margin:0}iframe{border:0;overflow:hidden;position:absolute}</style></head><body><iframe src={SOURCE} frameborder=0></iframe></body></html>");
    public static final b<Integer> ed = a("vast_max_response_length", 640000);
    public static final b<Integer> ee = a("vast_max_wrapper_depth", 5);
    public static final b<Long> ef = a("vast_progress_tracking_countdown_step", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final b<String> eg = a("vast_unsupported_video_extensions", "ogv,flv");
    public static final b<String> eh = a("vast_unsupported_video_types", "video/ogg,video/x-flv");
    public static final b<Boolean> ei = a("vast_validate_with_extension_if_no_video_type", true);
    public static final b<Integer> ej = a("vast_video_selection_policy", Integer.valueOf(j.a.MEDIUM.ordinal()));
    public static final b<Integer> ek = a("vast_wrapper_resolution_retry_count_v1", 1);
    public static final b<Integer> el = a("vast_wrapper_resolution_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final b<Boolean> em = a("ree", true);
    public static final b<Boolean> en = a("btee", true);
    public static final b<Long> eo = a("server_timestamp_ms", 0L);
    public static final b<Long> ep = a("device_timestamp_ms", 0L);
    public static final b<Integer> eq = a("gzip_min_length", 0);
    public static final b<Boolean> er = a("gzip_encoding_default", false);
    public static final b<Boolean> es = a("fetch_settings_gzip", false);
    public static final b<Boolean> et = a("device_init_gzip", false);
    public static final b<Boolean> eu = a("fetch_ad_gzip", false);
    public static final b<Boolean> ev = a("event_tracking_gzip", false);
    public static final b<Boolean> ew = a("submit_ad_stats_gzip", false);
    public static final b<Boolean> ex = a("reward_postback_gzip", false);
    public static final b<Boolean> ey = a("zt_flush_gzip", false);
    public static final b<Boolean> ez = a("force_rerender", false);
    public static final b<Boolean> eA = a("daostr", false);
    public static final b<Boolean> eB = a("tctlaa", false);
    public static final b<Boolean> eC = a("rwvdv", false);
    public static final b<Boolean> eD = a("handle_render_process_gone", true);
    public static final b<Boolean> eE = a("comcr", true);
    public static final b<Boolean> eF = a("gcoas", false);
    public static final b<Boolean> eG = a("teorpc", false);
    public static final b<Boolean> eH = a("rmpibt", false);
    public static final b<Boolean> eI = a("spbcioa", false);
    public static final b<Boolean> eJ = a("set_webview_render_process_client", false);
    public static final b<Boolean> eK = a("disable_webview_hardware_acceleration", false);
    public static final b<Integer> eL = a("mmbfas", -1);
    public static final b<Boolean> eM = a("fvrunc", false);
    public static final b<Boolean> eN = a("dsaovcf", false);
    public static final b<String> eO = a("config_consent_dialog_state", "unknown");
    public static final b<String> eP = a(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, "");
    public static final b<String> eQ = a("c_sticky_topics", "user_engagement_sdk_init,adjust_init,safedk_init,max_ad_events,send_http_request,adapter_initialization_status,privacy_setting_updated,network_sdk_version_updated");
    public static final b<Boolean> eR = a("zt_enabled", true);
    public static final b<String> eS = a("zt_endpoint", "https://a.applovin.com/");
    public static final b<String> eT = a("zt_backup_endpoint", "https://a.applvn.com/");
    public static final b<Integer> eU = a("zt_timeout_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final b<Long> eV = a("zt_flush_interval_s", -1L);
    public static final b<Boolean> eW = a("zt_bg_aware_timer", true);
    public static final b<Boolean> eX = a("zt_flush_on_impression", true);
    public static final b<Boolean> eY = a("zt_flush_on_app_bg", false);
    public static final b<Boolean> eZ = a("zt_continue_through_error", true);

    public b(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (t == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        this.c = str;
        this.d = t;
    }

    protected static <T> b<T> a(String str, T t) {
        if (t == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        if (!a.contains(t.getClass())) {
            throw new IllegalArgumentException("Unsupported value type: " + t.getClass());
        }
        b<T> bVar = new b<>(str, t);
        if (!b.containsKey(str)) {
            b.put(str, bVar);
            return bVar;
        }
        throw new IllegalArgumentException("Setting has already been used: " + str);
    }

    public static Collection<b<?>> c() {
        return Collections.synchronizedCollection(b.values());
    }

    public T a(Object obj) {
        return (T) this.d.getClass().cast(obj);
    }

    public String a() {
        return this.c;
    }

    public T b() {
        return this.d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof b)) {
            return 0;
        }
        return this.c.compareTo(((b) obj).a());
    }
}
