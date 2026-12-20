package com.fyber.inneractive.sdk.config.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class k extends p {
    String a;
    int b;

    k() {
    }

    final void a(JSONObject jSONObject) {
        a(new o(jSONObject));
    }

    public final String toString() {
        return String.format("variant: id=%s, perc=%d, params=%s", this.a, Integer.valueOf(this.b), this.c);
    }

    public final boolean a(String str) {
        return (this.c == null || this.c.a() == null || !this.c.a().containsKey(str)) ? false : true;
    }
}
