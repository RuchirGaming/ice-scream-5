package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class x extends c<ct> {
    private x() {
    }

    private ct a(String str, JSONObject jSONObject, dx dxVar, bp bpVar, a aVar, Context context) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ct ctVarA = ct.A(str);
        dxVar.a(jSONObjectOptJSONObject, ctVarA);
        dw dwVarA = dw.a(ctVarA, bpVar, aVar, context);
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null) {
                cj cjVarNewBanner = cj.newBanner();
                dwVarA.a(jSONObjectOptJSONObject2, cjVarNewBanner);
                String bundleId = cjVarNewBanner.getBundleId();
                if (!TextUtils.isEmpty(bundleId)) {
                    cjVarNewBanner.setAppInstalled(a(context, bundleId));
                }
                ctVarA.a(cjVarNewBanner);
            }
        }
        return ctVarA;
    }

    private boolean a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        return !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty();
    }

    public static c<ct> f() {
        return new x();
    }

    @Override // com.my.target.c
    public ct a(String str, bp bpVar, ct ctVar, a aVar, Context context) {
        int i;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null) {
            return null;
        }
        JSONArray jSONArrayNames = jSONObjectA.names();
        dx dxVarG = dx.g(bpVar, aVar, context);
        boolean z = false;
        ct ctVarA = ctVar;
        int i2 = 0;
        while (i2 < jSONArrayNames.length()) {
            String strOptString = jSONArrayNames.optString(i2);
            if ("appwall".equals(strOptString) || "showcaseApps".equals(strOptString) || "showcaseGames".equals(strOptString) || "showcase".equals(strOptString)) {
                i = i2;
                ctVarA = a(strOptString, jSONObjectA, dxVarG, bpVar, aVar, context);
                if (ctVarA != null && !ctVarA.ca().isEmpty()) {
                    z = true;
                    break;
                }
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (!z) {
            return null;
        }
        ctVarA.s(bpVar.isCached());
        ctVarA.c(jSONObjectA);
        return ctVarA;
    }
}
