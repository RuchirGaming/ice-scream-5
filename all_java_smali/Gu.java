package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gu {
    private final Wk a;
    private final Hu b;

    public Gu() {
        this(new Wk(), new Hu());
    }

    public void a(Du du, JSONObject jSONObject) {
        du.a(this.a.b(a(jSONObject)));
    }

    Gu(Wk wk, Hu hu) {
        this.a = wk;
        this.b = hu;
    }

    private C1702nq.q a(JSONObject jSONObject) {
        C1702nq.q qVar = new C1702nq.q();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_parsing");
        if (jSONObjectOptJSONObject != null) {
            qVar.b = jSONObjectOptJSONObject.optInt("too_long_text_bound", qVar.b);
            qVar.c = jSONObjectOptJSONObject.optInt("truncated_text_bound", qVar.c);
            qVar.d = jSONObjectOptJSONObject.optInt("max_visited_children_in_level", qVar.d);
            qVar.e = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "after_create_timeout"), TimeUnit.SECONDS, qVar.e);
            qVar.f = jSONObjectOptJSONObject.optBoolean("relative_text_size_calculation", qVar.f);
            qVar.g = jSONObjectOptJSONObject.optBoolean("error_reporting", qVar.g);
            qVar.h = jSONObjectOptJSONObject.optBoolean("parsing_allowed_by_default", qVar.h);
            qVar.i = this.b.a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        return qVar;
    }
}
