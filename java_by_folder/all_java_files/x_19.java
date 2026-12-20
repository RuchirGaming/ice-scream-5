package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class x extends a {
    protected x(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    protected abstract String a();

    protected void a(int i) {
        com.applovin.impl.sdk.utils.g.a(i, this.b);
    }

    protected abstract void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, final com.applovin.impl.sdk.network.b.c<JSONObject> cVar) {
        t<JSONObject> tVar = new t<JSONObject>(com.applovin.impl.sdk.network.c.a(this.b).a(com.applovin.impl.sdk.utils.g.a(a(), this.b)).c(com.applovin.impl.sdk.utils.g.b(a(), this.b)).a(com.applovin.impl.sdk.utils.g.e(this.b)).b("POST").a(jSONObject).d(((Boolean) this.b.a(com.applovin.impl.sdk.c.b.ex)).booleanValue()).a(new JSONObject()).a(h()).a(), this.b) { // from class: com.applovin.impl.sdk.e.x.1
            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
                cVar.a(i, str);
            }

            @Override // com.applovin.impl.sdk.e.t, com.applovin.impl.sdk.network.b.c
            public void a(JSONObject jSONObject2, int i) {
                cVar.a(jSONObject2, i);
            }
        };
        tVar.a(com.applovin.impl.sdk.c.b.aP);
        tVar.b(com.applovin.impl.sdk.c.b.aQ);
        this.b.Q().a(tVar);
    }

    protected abstract int h();

    protected JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        String strM = this.b.m();
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.ds)).booleanValue() && StringUtils.isValidString(strM)) {
            JsonUtils.putString(jSONObject, "cuid", strM);
        }
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.du)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.b.n());
        }
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.dw)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.b.o());
        }
        a(jSONObject);
        return jSONObject;
    }
}
