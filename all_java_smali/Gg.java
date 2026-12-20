package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gg extends AbstractC1744pg {
    private final Wo b;

    public Gg(Qe qe) {
        this(qe, Ba.g().j());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObjectOptJSONObject = new JSONObject(w.n()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        this.b.a(To.a(jSONObjectOptJSONObject));
        return false;
    }

    Gg(Qe qe, Wo wo) {
        super(qe);
        this.b = wo;
    }
}
