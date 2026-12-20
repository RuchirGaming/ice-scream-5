package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1911vs implements InterfaceC1782qs<C1704ns> {
    private final C1623ks a;

    public C1911vs(C1623ks c1623ks) {
        this.a = c1623ks;
    }

    private void b(Uri.Builder builder, C1704ns c1704ns) {
        C1382bs c1382bsA;
        Xr xr;
        String strI = c1704ns.I();
        String strK = c1704ns.K();
        if (TextUtils.isEmpty(strI) && (c1382bsA = c1704ns.M().a()) != null && (xr = c1382bsA.a) != null) {
            strI = xr.a;
            strK = c1382bsA.b.e;
        }
        if (TextUtils.isEmpty(strI)) {
            return;
        }
        builder.appendQueryParameter(this.a.a("install_referrer"), strI);
        if (strK == null) {
            strK = "null";
        }
        builder.appendQueryParameter(this.a.a("install_referrer_source"), strK);
    }

    public void a(Uri.Builder builder, C1704ns c1704ns) {
        int i;
        builder.path("analytics/startup");
        builder.appendQueryParameter(this.a.a("deviceid"), c1704ns.h());
        builder.appendQueryParameter(this.a.a("deviceid2"), c1704ns.i());
        a(builder, Ba.g().s(), c1704ns);
        builder.appendQueryParameter(this.a.a("app_platform"), c1704ns.e());
        builder.appendQueryParameter(this.a.a("protocol_version"), c1704ns.u());
        builder.appendQueryParameter(this.a.a("analytics_sdk_version_name"), c1704ns.b());
        builder.appendQueryParameter(this.a.a("model"), c1704ns.p());
        builder.appendQueryParameter(this.a.a("manufacturer"), c1704ns.o());
        builder.appendQueryParameter(this.a.a(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME), c1704ns.r());
        builder.appendQueryParameter(this.a.a("screen_width"), String.valueOf(c1704ns.z()));
        builder.appendQueryParameter(this.a.a("screen_height"), String.valueOf(c1704ns.y()));
        builder.appendQueryParameter(this.a.a("screen_dpi"), String.valueOf(c1704ns.x()));
        builder.appendQueryParameter(this.a.a("scalefactor"), String.valueOf(c1704ns.w()));
        builder.appendQueryParameter(this.a.a("locale"), c1704ns.n());
        builder.appendQueryParameter(this.a.a(TapjoyConstants.TJC_DEVICE_TYPE_NAME), c1704ns.k());
        builder.appendQueryParameter(this.a.a("queries"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("query_hosts"), String.valueOf(2));
        builder.appendQueryParameter(this.a.a("features"), C1662md.b(this.a.a("easy_collecting"), this.a.a("package_info"), this.a.a("socket"), this.a.a("permissions_collecting"), this.a.a("features_collecting"), this.a.a("location_collecting"), this.a.a("wakeup"), this.a.a("lbs_collecting"), this.a.a("telephony_restricted_to_location_tracking"), this.a.a(TapjoyConstants.TJC_ANDROID_ID), this.a.a("google_aid"), this.a.a("huawei_oaid"), this.a.a("throttling"), this.a.a("wifi_around"), this.a.a("wifi_connected"), this.a.a("own_macs"), this.a.a("cells_around"), this.a.a("sim_info"), this.a.a("sim_imei"), this.a.a("access_point"), this.a.a("sdk_list"), this.a.a("identity_light_collecting"), this.a.a("ble_collecting"), this.a.a("gpl_collecting"), this.a.a("ui_parsing"), this.a.a("ui_collecting_for_bridge"), this.a.a("ui_event_sending"), this.a.a("cell_additional_info"), this.a.a("cell_additional_info_connected_only")));
        builder.appendQueryParameter(this.a.a("socket"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_id"), c1704ns.s());
        builder.appendQueryParameter(this.a.a("location_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_debuggable"), c1704ns.D());
        builder.appendQueryParameter(this.a.a("sdk_list"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("wakeup"), String.valueOf(1));
        if (c1704ns.Q()) {
            String strH = c1704ns.H();
            if (!TextUtils.isEmpty(strH)) {
                builder.appendQueryParameter(this.a.a("country_init"), strH);
            }
            i = 1;
        } else {
            i = 1;
            builder.appendQueryParameter(this.a.a("detect_locale"), String.valueOf(1));
        }
        C1462es c1462esF = c1704ns.F();
        if (!C1818sd.c(c1462esF.a)) {
            builder.appendQueryParameter(this.a.a("distribution_customization"), String.valueOf(i));
            a(builder, "clids_set", C1388by.a(c1462esF.a));
            a(builder, "clids_set_source", a(c1462esF.b));
            b(builder, c1704ns);
        }
        b(builder, "uuid", c1704ns.B());
        builder.appendQueryParameter(this.a.a("time"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("requests"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("stat_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("permissions"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("identity_light_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ble_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_parsing"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_collecting_for_bridge"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("ui_event_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("retry_policy"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("throttling"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("cache_control"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("mediascope_api_keys"), String.valueOf(1));
        builder.appendQueryParameter(this.a.a("app_system_flag"), c1704ns.E());
    }

    private void b(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(builder, str, str2);
    }

    protected void a(Uri.Builder builder, C1608kd c1608kd, C1704ns c1704ns) {
        C1724om c1724omA = c1704ns.a();
        if (c1608kd.b()) {
            builder.appendQueryParameter(this.a.a("adv_id"), "");
            builder.appendQueryParameter(this.a.a("oaid"), "");
        } else {
            a(builder, c1724omA.a(), "adv_id");
            a(builder, c1724omA.b(), "oaid");
        }
    }

    private void a(Uri.Builder builder, C1590jm c1590jm, String str) {
        if (!c1590jm.a()) {
            builder.appendQueryParameter(this.a.a(str), "");
        } else {
            builder.appendQueryParameter(this.a.a(str), c1590jm.a.b);
        }
    }

    private void a(Uri.Builder builder, String str, String str2) {
        builder.appendQueryParameter(this.a.a(str), str2);
    }

    private String a(C1462es.a aVar) {
        return C1885us.a[aVar.ordinal()] != 1 ? "" : "api";
    }
}
