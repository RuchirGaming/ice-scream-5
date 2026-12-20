package com.yandex.metrica.impl.ob;

import com.tapjoy.TapjoyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ou, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1732ou {
    void a(Du du, Lx.a aVar) {
        C1702nq.e eVar = new C1702nq.e();
        try {
            JSONObject jSONObjectOptJSONObject = ((JSONObject) aVar.a("features", new JSONObject())).optJSONObject("list");
            if (jSONObjectOptJSONObject != null) {
                Gt gtA = new Gt.a().g(a(jSONObjectOptJSONObject, "easy_collecting", eVar.b)).p(a(jSONObjectOptJSONObject, "package_info", eVar.c)).q(a(jSONObjectOptJSONObject, "permissions_collecting", eVar.d)).h(a(jSONObjectOptJSONObject, "features_collecting", eVar.e)).r(a(jSONObjectOptJSONObject, "sdk_list", eVar.o)).c(a(jSONObjectOptJSONObject, "ble_collecting", eVar.q)).b(a(jSONObjectOptJSONObject, TapjoyConstants.TJC_ANDROID_ID, eVar.f)).i(a(jSONObjectOptJSONObject, "google_aid", eVar.g)).u(a(jSONObjectOptJSONObject, "throttling", eVar.y)).A(a(jSONObjectOptJSONObject, "wifi_around", eVar.h)).B(a(jSONObjectOptJSONObject, "wifi_connected", eVar.i)).o(a(jSONObjectOptJSONObject, "own_macs", eVar.j)).f(a(jSONObjectOptJSONObject, "cells_around", eVar.k)).t(a(jSONObjectOptJSONObject, "sim_info", eVar.l)).s(a(jSONObjectOptJSONObject, "sim_imei", eVar.m)).a(a(jSONObjectOptJSONObject, "access_point", eVar.n)).l(a(jSONObjectOptJSONObject, "identity_light_collecting", eVar.p)).n(a(jSONObjectOptJSONObject, "location_collecting", eVar.r)).m(a(jSONObjectOptJSONObject, "lbs_collecting", eVar.s)).j(a(jSONObjectOptJSONObject, "gpl_collecting", eVar.u)).z(a(jSONObjectOptJSONObject, "wakeup", eVar.t)).x(a(jSONObjectOptJSONObject, "ui_parsing", eVar.v)).w(a(jSONObjectOptJSONObject, "ui_event_sending", eVar.w)).y(a(jSONObjectOptJSONObject, "ui_raw_event_sending", eVar.w)).v(a(jSONObjectOptJSONObject, "ui_collecting_for_bridge", eVar.x)).d(a(jSONObjectOptJSONObject, "cell_additional_info", eVar.z)).e(a(jSONObjectOptJSONObject, "cell_additional_info_connected_only", eVar.A)).k(a(jSONObjectOptJSONObject, "huawei_oaid", eVar.C)).a();
                du.a(a(jSONObjectOptJSONObject, "socket", false));
                du.a(gtA);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean a(JSONObject jSONObject, String str, boolean z) throws JSONException {
        return jSONObject.has(str) ? jSONObject.getJSONObject(str).optBoolean("enabled", z) : z;
    }
}
