package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class v extends x {
    protected v(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    private JSONObject a(com.applovin.impl.sdk.b.c cVar) {
        JSONObject jSONObjectI = i();
        JsonUtils.putString(jSONObjectI, IronSourceConstants.EVENTS_RESULT, cVar.b());
        Map<String, String> mapA = cVar.a();
        if (mapA != null) {
            JsonUtils.putJSONObject(jSONObjectI, "params", new JSONObject(mapA));
        }
        return jSONObjectI;
    }

    protected abstract com.applovin.impl.sdk.b.c b();

    protected abstract void b(JSONObject jSONObject);

    protected abstract void c();

    @Override // com.applovin.impl.sdk.e.x
    protected int h() {
        return ((Integer) this.b.a(com.applovin.impl.sdk.c.b.bn)).intValue();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.b.c cVarB = b();
        if (cVarB != null) {
            a(a(cVarB), new com.applovin.impl.sdk.network.b.c<JSONObject>() { // from class: com.applovin.impl.sdk.e.v.1
                @Override // com.applovin.impl.sdk.network.b.c
                public void a(int i, String str) {
                    v.this.a(i);
                }

                @Override // com.applovin.impl.sdk.network.b.c
                public void a(JSONObject jSONObject, int i) {
                    v.this.b(jSONObject);
                }
            });
        } else {
            c();
        }
    }
}
