package com.bytedance.sdk.openadsdk.g.b;

import android.util.Log;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.g.a.d;
import com.bytedance.sdk.openadsdk.g.a.f;
import com.bytedance.sdk.openadsdk.g.a.q;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: DoGetAdsFromNetworkAsyncMethod.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a extends d<JSONObject, JSONObject> {
    private WeakReference<w> a;

    public static void a(q qVar, final w wVar) {
        qVar.a("getNetworkData", new d.b() { // from class: com.bytedance.sdk.openadsdk.g.b.a.1
            @Override // com.bytedance.sdk.openadsdk.g.a.d.b
            public d a() {
                return new a(wVar);
            }
        });
    }

    public a(w wVar) {
        this.a = new WeakReference<>(wVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.g.a.d
    public void a(JSONObject jSONObject, f fVar) throws Exception {
        if (g.b().s()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[JSB-REQ] version: 3 data=");
            sb.append(jSONObject != null ? jSONObject.toString() : "");
            Log.d("DoGetAdsFromNetwork", sb.toString());
        }
        w wVar = this.a.get();
        if (wVar == null) {
            Log.e("DoGetAdsFromNetwork", "invoke error");
            c();
        } else {
            wVar.a(jSONObject, new com.bytedance.sdk.openadsdk.h.c() { // from class: com.bytedance.sdk.openadsdk.g.b.a.2
                @Override // com.bytedance.sdk.openadsdk.h.c
                public void a(boolean z, List<i> list) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            a.this.a(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", w.a(list));
                            a.this.a(jSONObject2);
                        }
                        if (g.b().s()) {
                            Log.d("DoGetAdsFromNetwork", "[JSB-RSP] version: 3 data=" + jSONObject2.toString());
                        }
                    } catch (Throwable th) {
                        Log.e("DoGetAdsFromNetwork", "onAdLoaded error", th);
                    }
                }
            });
        }
    }
}
