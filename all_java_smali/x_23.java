package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class x {
    private JSONObject a;

    public x(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    Integer a() {
        int i;
        String string = JsonUtils.getString(this.a, "mixed_content_mode", null);
        if (StringUtils.isValidString(string)) {
            if ("always_allow".equalsIgnoreCase(string)) {
                i = 0;
            } else if ("never_allow".equalsIgnoreCase(string)) {
                i = 1;
            } else if ("compatibility_mode".equalsIgnoreCase(string)) {
                i = 2;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    WebSettings.PluginState b() {
        String string = JsonUtils.getString(this.a, "plugin_state", null);
        if (StringUtils.isValidString(string)) {
            if (TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON.equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON;
            }
            if ("on_demand".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            if ("off".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.OFF;
            }
        }
        return null;
    }

    Boolean c() {
        return JsonUtils.getBoolean(this.a, "allow_file_access", null);
    }

    Boolean d() {
        return JsonUtils.getBoolean(this.a, "load_with_overview_mode", null);
    }

    Boolean e() {
        return JsonUtils.getBoolean(this.a, "use_wide_view_port", null);
    }

    Boolean f() {
        return JsonUtils.getBoolean(this.a, "allow_content_access", null);
    }

    Boolean g() {
        return JsonUtils.getBoolean(this.a, "use_built_in_zoom_controls", null);
    }

    Boolean h() {
        return JsonUtils.getBoolean(this.a, "display_zoom_controls", null);
    }

    Boolean i() {
        return JsonUtils.getBoolean(this.a, "save_form_data", null);
    }

    Boolean j() {
        return JsonUtils.getBoolean(this.a, "geolocation_enabled", null);
    }

    Boolean k() {
        return JsonUtils.getBoolean(this.a, "need_initial_focus", null);
    }

    Boolean l() {
        return JsonUtils.getBoolean(this.a, "allow_file_access_from_file_urls", null);
    }

    Boolean m() {
        return JsonUtils.getBoolean(this.a, "allow_universal_access_from_file_urls", null);
    }

    Boolean n() {
        return JsonUtils.getBoolean(this.a, "offscreen_pre_raster", null);
    }
}
