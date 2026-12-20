package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collections;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class aa extends x {
    protected aa(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        com.applovin.impl.sdk.b.c cVarC = c(jSONObject);
        if (cVarC == null) {
            return;
        }
        a(cVarC);
    }

    private com.applovin.impl.sdk.b.c c(JSONObject jSONObject) {
        Map<String, String> mapEmptyMap;
        String string;
        try {
            JSONObject jSONObjectA = com.applovin.impl.sdk.utils.g.a(jSONObject);
            com.applovin.impl.sdk.utils.g.d(jSONObjectA, this.b);
            com.applovin.impl.sdk.utils.g.c(jSONObject, this.b);
            com.applovin.impl.sdk.utils.g.e(jSONObject, this.b);
            try {
                mapEmptyMap = JsonUtils.toStringMap((JSONObject) jSONObjectA.get("params"));
            } catch (Throwable unused) {
                mapEmptyMap = Collections.emptyMap();
            }
            try {
                string = jSONObjectA.getString(IronSourceConstants.EVENTS_RESULT);
            } catch (Throwable unused2) {
                string = "network_timeout";
            }
            return com.applovin.impl.sdk.b.c.a(string, mapEmptyMap);
        } catch (JSONException e) {
            a("Unable to parse API response", e);
            return null;
        }
    }

    protected abstract void a(com.applovin.impl.sdk.b.c cVar);

    protected abstract boolean b();

    @Override // com.applovin.impl.sdk.e.x
    protected int h() {
        return ((Integer) this.b.a(com.applovin.impl.sdk.c.b.bm)).intValue();
    }

    @Override // java.lang.Runnable
    public void run() {
        a(i(), new com.applovin.impl.sdk.network.b.c<JSONObject>() { // from class: com.applovin.impl.sdk.e.aa.1
            @Override // com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
                if (aa.this.b()) {
                    return;
                }
                aa.this.a(i);
            }

            @Override // com.applovin.impl.sdk.network.b.c
            public void a(JSONObject jSONObject, int i) {
                if (aa.this.b()) {
                    return;
                }
                aa.this.b(jSONObject);
            }
        });
    }
}
