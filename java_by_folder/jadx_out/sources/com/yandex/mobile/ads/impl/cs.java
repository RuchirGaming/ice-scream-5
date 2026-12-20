package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.MobileAds;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cs implements cq<ht> {
    private final cq<String> a = new ct();
    private final ee b = new ee();

    private static ht a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean zOptBoolean = jSONObject.optBoolean("autograb_enabled");
            boolean zOptBoolean2 = jSONObject.optBoolean("custom_click_handling_enabled");
            boolean zOptBoolean3 = jSONObject.optBoolean("legacy_visibility_logic_enabled");
            boolean zOptBoolean4 = jSONObject.optBoolean("overlapping_view_tracking_enabled");
            boolean zOptBoolean5 = jSONObject.optBoolean("overlapping_window_tracking_enabled");
            Boolean boolValueOf = jSONObject.has("visibility_error_indicator_enabled") ? Boolean.valueOf(jSONObject.optBoolean("visibility_error_indicator_enabled")) : null;
            String strOptString = jSONObject.optString("mraid_controller", null);
            boolean zOptBoolean6 = jSONObject.optBoolean("sensitive_mode_disabled");
            Boolean boolValueOf2 = jSONObject.has("mediation_sensitive_mode_disabled") ? Boolean.valueOf(jSONObject.optBoolean("mediation_sensitive_mode_disabled")) : null;
            boolean zOptBoolean7 = jSONObject.optBoolean("mrc_visibility_tracking_enabled");
            boolean zOptBoolean8 = jSONObject.optBoolean("custom_user_agent_enabled");
            boolean zOptBoolean9 = jSONObject.optBoolean("fused_location_provider_disabled");
            boolean zOptBoolean10 = jSONObject.optBoolean("lock_screen_enabled");
            long jOptLong = jSONObject.optLong("reload_timeout");
            return new ht.a().g(zOptBoolean).a(jSONObject.optInt("ad_ids_storage_size")).a(System.currentTimeMillis() + (jOptLong > 0 ? jOptLong * 1000 : 86400000L)).a(strOptString).a(zOptBoolean2).a(boolValueOf).b(MobileAds.getLibraryVersion()).f(zOptBoolean10).b(boolValueOf2).c(zOptBoolean7).b(zOptBoolean6).d(zOptBoolean8).e(zOptBoolean9).c(hs.a().e()).h(zOptBoolean3).i(zOptBoolean4).j(zOptBoolean5).a();
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.cq
    public final /* synthetic */ ht b(arl arlVar) {
        String strB = this.a.b(arlVar);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return a(strB);
    }
}
