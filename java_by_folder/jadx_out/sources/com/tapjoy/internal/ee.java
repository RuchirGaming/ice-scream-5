package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ee implements dz.b {
    final ea a;
    private JSONObject b;

    public ee(ea eaVar) {
        this.a = eaVar;
    }

    @Override // com.tapjoy.internal.dz.b
    public final JSONObject a() {
        return this.b;
    }

    @Override // com.tapjoy.internal.dz.b
    public final void a(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public final void b() {
        this.a.a(new eb(this));
    }
}
