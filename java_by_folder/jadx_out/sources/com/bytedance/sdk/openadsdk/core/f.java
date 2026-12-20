package com.bytedance.sdk.openadsdk.core;

import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.yodo1.android.ops.constants.Yodo1ErrorCode;

/* JADX INFO: compiled from: ErrorCode.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class f {
    public static String a(int i) {
        if (i == -100) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_init_setting_config_not_complete");
        }
        if (i == 4001) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_ad_sec_false_msg");
        }
        if (i == 20001) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_no_ad");
        }
        if (i == 50001) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_sys_error");
        }
        if (i == 60007) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_verify_reward");
        }
        if (i == -16) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_ad_able_false_msg");
        }
        if (i == -15) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_lack_android_manifest_configuration");
        }
        if (i == 201) {
            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_load_creative_icon_response_error");
        }
        if (i != 202) {
            switch (i) {
                case SplitInstallErrorCode.SPLITCOMPAT_EMULATION_ERROR /* -12 */:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_splash_not_have_cache_error");
                case SplitInstallErrorCode.SPLITCOMPAT_VERIFICATION_ERROR /* -11 */:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_splash_cache_expired_error");
                case -10:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_splash_cache_parse_error");
                case -9:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_request_body_error");
                case -8:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_frequent_call_erroe");
                case -7:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_splash_ad_load_image_error");
                case -6:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_insert_ad_load_image_error");
                case -5:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_banner_ad_load_image_error");
                case -4:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_ad_data_error");
                case -3:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_no_ad_parse");
                case -2:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_net_error");
                case -1:
                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_parse_fail");
                default:
                    switch (i) {
                        case 101:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_render_parse_error");
                        case 102:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_main_template_invalid");
                        case 103:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_diff_template_invalid");
                        case 104:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_fail_meta_invalid");
                        case 105:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_fail_template_parse_error");
                        case 106:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_fail_unknown");
                        case 107:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_render_fail_timeout");
                        case 108:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_reder_ad_load_timeout");
                        case 109:
                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_template_load_fail");
                        default:
                            switch (i) {
                                case 40000:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_content_type");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_APPKEY /* 40001 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_request_pb_error");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_APPSECRET /* 40002 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_app_empty");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_SNSID /* 40003 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_wap_empty");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_ACCESSTOKEN /* 40004 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_adslot_empty");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_STATUS /* 40005 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_adslot_size_empty");
                                case 40006:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_adslot_id_error");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_CONTENT /* 40007 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_code_adcount_error");
                                case 40008:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_image_size");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_PIC /* 40009 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_media_id");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_VIDEO /* 40010 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_media_type");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_MEDIATYPE /* 40011 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_ad_type");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_MIME /* 40012 */:
                                case Yodo1ErrorCode.YODO1_ERRORCODE_CONTENTTYPE_MULTIPART_NEEDED /* 40017 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_access_method_pass");
                                case 40013:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_splash_ad_type");
                                case 40014:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_redirect");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_UID_OR_SCREENNAME /* 40015 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_request_invalid");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_SNS_ACCESSTOKEN /* 40016 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_slot_id_app_id_differ");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_TYPE /* 40018 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_package_name");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_CLIENTID /* 40019 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_adtype_differ");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_SOURCEID_OR_SOURCESCREENNAME /* 40020 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_new_register_limit");
                                case Yodo1ErrorCode.YODO1_ERRORCODE_MISSED_PARAM_TARGETID_OR_TARGETSCREENNAME /* 40021 */:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_apk_sign_check_error");
                                case 40022:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_origin_ad_error");
                                case 40023:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_union_os_error");
                                case 40024:
                                    return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_union_sdk_too_old");
                                default:
                                    switch (i) {
                                        case 60001:
                                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_ror_code_show_event_error");
                                        case 60002:
                                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_code_click_event_error");
                                        default:
                                            return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_error_unknow");
                                    }
                            }
                    }
            }
        }
        return com.bytedance.sdk.openadsdk.utils.y.a(n.a(), "tt_load_creative_icon_error");
    }
}
