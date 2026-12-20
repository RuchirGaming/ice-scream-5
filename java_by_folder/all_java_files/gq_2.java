package com.yandex.mobile.ads.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class gq {
    private final gn a;

    gq(gn gnVar) {
        this.a = gnVar;
    }

    final void a(String str) {
        this.a.b(str);
    }

    final void a() {
        b("notifyReadyEvent();");
    }

    final void a(gt gtVar, String str) {
        b("notifyErrorEvent(" + JSONObject.quote(gtVar.a()) + ", " + JSONObject.quote(str) + ")");
    }

    final void a(gt gtVar) {
        b("nativeCallComplete(" + JSONObject.quote(gtVar.a()) + ")");
    }

    final void a(hc... hcVarArr) {
        if (hcVarArr.length > 0) {
            StringBuilder sb = new StringBuilder("fireChangeEvent({");
            int length = hcVarArr.length;
            int i = 0;
            String str = "";
            while (i < length) {
                hc hcVar = hcVarArr[i];
                sb.append(str);
                sb.append(hcVar.a());
                i++;
                str = ", ";
            }
            sb.append("})");
            b(sb.toString());
        }
    }

    private void b(String str) {
        c(String.format("window.mraidbridge.%s", str));
    }

    private void c(String str) {
        this.a.loadUrl("javascript: ".concat(String.valueOf(str)));
    }
}
