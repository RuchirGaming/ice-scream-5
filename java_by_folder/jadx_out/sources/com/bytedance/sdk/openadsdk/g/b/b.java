package com.bytedance.sdk.openadsdk.g.b;

import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.g.a.d;
import com.bytedance.sdk.openadsdk.g.a.f;
import com.bytedance.sdk.openadsdk.g.a.q;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: DoInterstitialWebViewCloseMethod.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b extends d<JSONObject, JSONObject> {
    private WeakReference<w> a;

    public static void a(q qVar, final w wVar) {
        qVar.a("interstitial_webview_close", new d.b() { // from class: com.bytedance.sdk.openadsdk.g.b.b.1
            @Override // com.bytedance.sdk.openadsdk.g.a.d.b
            public d a() {
                return new b(wVar);
            }
        });
    }

    public b(w wVar) {
        this.a = new WeakReference<>(wVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.g.a.d
    public void a(JSONObject jSONObject, f fVar) throws Exception {
        if (g.b().s()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[JSB-REQ] version: 3 data=");
            sb.append(jSONObject != null ? jSONObject.toString() : "");
            com.bytedance.sdk.openadsdk.utils.q.b("DoInterstitialWebViewCloseMethod", sb.toString());
        }
        com.bytedance.sdk.openadsdk.utils.q.e("DoInterstitialWebViewCloseMethod", "DoInterstitialWebViewCloseMethod invoke ");
        w wVar = this.a.get();
        if (wVar == null) {
            com.bytedance.sdk.openadsdk.utils.q.e("DoInterstitialWebViewCloseMethod", "invoke error");
            c();
        } else {
            wVar.c();
        }
    }
}
