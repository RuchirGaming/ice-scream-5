package com.yandex.mobile.ads.impl;

import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.MobileAds;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kc {
    private final String a;
    private final Map<String, Object> b;

    public interface a {
        Map<String, Object> a();
    }

    public enum b {
        AD_LOADING_RESULT("ad_loading_result"),
        AD_RENDERING_RESULT("ad_rendering_result"),
        ADAPTER_AUTO_REFRESH("adapter_auto_refresh"),
        ADAPTER_INVALID("adapter_invalid"),
        ADAPTER_REQUEST("adapter_request"),
        ADAPTER_RESPONSE("adapter_response"),
        REQUEST("ad_request"),
        RESPONSE("ad_response"),
        VAST_REQUEST("vast_request"),
        VAST_RESPONSE("vast_response"),
        VAST_WRAPPER_REQUEST("vast_wrapper_request"),
        VAST_WRAPPER_RESPONSE("vast_wrapper_response"),
        VIDEO_AD_START("video_ad_start"),
        VIDEO_AD_COMPLETE("video_ad_complete"),
        VIDEO_AD_PLAYER_ERROR("video_ad_player_error"),
        VMAP_REQUEST("vmap_request"),
        VMAP_RESPONSE("vmap_response"),
        RENDERING_START("rendering_start"),
        IMPRESSION_TRACKING_START("impression_tracking_start"),
        IMPRESSION_TRACKING_SUCCESS("impression_tracking_success"),
        IMPRESSION_TRACKING_FAILURE("impression_tracking_failure"),
        FORCED_IMPRESSION_TRACKING_FAILURE("forced_impression_tracking_failure"),
        AD_UNIT_IMPRESSION_TRACKING_START("ad_unit_impression_tracking_start"),
        AD_UNIT_IMPRESSION_TRACKING_SUCCESS("ad_unit_impression_tracking_success"),
        AD_UNIT_IMPRESSION_TRACKING_FAILURE("ad_unit_impression_tracking_failure"),
        AD_UNIT_FORCED_IMPRESSION_TRACKING_FAILURE("forced_ad_unit_impression_tracking_failure"),
        ADAPTER_ACTION("adapter_action"),
        CLICK(TJAdUnitConstants.String.CLICK),
        CLOSE("close"),
        FEEDBACK("feedback"),
        DEEPLINK("deeplink"),
        SHORTCUT("shortcut"),
        SHOW_SOCIAL_ACTIONS("show_social_actions"),
        REQUIRED_ASSET_MISSING("required_asset_missing"),
        BINDING_FAILURE("binding_failure"),
        EXPECTED_VIEW_MISSING("expected_view_missing"),
        RETURNED_TO_APP("returned_to_app"),
        REWARD("reward"),
        JS_ERROR("js_error");

        private final String N;

        b(String str) {
            this.N = str;
        }

        public final String a() {
            return this.N;
        }
    }

    public enum c {
        SUCCESS(BannerJSAdapter.SUCCESS),
        ERROR("error"),
        NO_ADS("no_ads"),
        FILTERED("filtered");

        private final String e;

        c(String str) {
            this.e = str;
        }

        public final String a() {
            return this.e;
        }
    }

    public kc(b bVar, Map<String, Object> map) {
        map.put("sdk_version", MobileAds.getLibraryVersion());
        this.b = map;
        this.a = bVar.a();
    }

    public final Map<String, Object> a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        kc kcVar = (kc) obj;
        if (this.a.equals(kcVar.a)) {
            return this.b.equals(kcVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }
}
