package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.vungle.warren.model.ReportDBAdapter;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1758pu {
    private String b(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getJSONObject(str).getJSONArray("urls").getString(0);
        } catch (Throwable unused) {
            return "";
        }
    }

    void a(Du du, Lx.a aVar) {
        try {
            JSONObject jSONObjectOptJSONObject = ((JSONObject) aVar.a("query_hosts", new JSONObject())).optJSONObject("list");
            if (jSONObjectOptJSONObject != null) {
                String strB = b(jSONObjectOptJSONObject, "get_ad");
                if (!TextUtils.isEmpty(strB)) {
                    du.e(strB);
                }
                List<String> listA = a(jSONObjectOptJSONObject, ReportDBAdapter.ReportColumns.TABLE_NAME);
                if (!C1818sd.b(listA)) {
                    du.f(listA);
                }
                String strB2 = b(jSONObjectOptJSONObject, "report_ad");
                if (!TextUtils.isEmpty(strB2)) {
                    du.f(strB2);
                }
                List<String> listA2 = a(jSONObjectOptJSONObject, "location");
                if (!C1818sd.b(listA2)) {
                    du.c(listA2);
                }
                List<String> listA3 = a(jSONObjectOptJSONObject, "startup");
                if (!C1818sd.b(listA3)) {
                    du.h(listA3);
                }
                List<String> listA4 = a(jSONObjectOptJSONObject, "diagnostic");
                if (!C1818sd.b(listA4)) {
                    du.a(listA4);
                }
                List<String> listA5 = a(jSONObjectOptJSONObject, "mediascope");
                if (C1818sd.b(listA5)) {
                    return;
                }
                du.e(listA5);
            }
        } catch (Throwable unused) {
        }
    }

    private List<String> a(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return Lx.a(jSONObjectOptJSONObject.getJSONArray("urls"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
