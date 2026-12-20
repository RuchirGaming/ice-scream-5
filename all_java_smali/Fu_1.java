package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fu {
    private Vk a;
    private final Hu b;

    public Fu() {
        this(new Vk(), new Hu());
    }

    private C1702nq.p b(JSONObject jSONObject, String str, C1702nq.p pVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            pVar.b = jSONObjectOptJSONObject.optBoolean("text_size_collecting", pVar.b);
            pVar.c = jSONObjectOptJSONObject.optBoolean("relative_text_size_collecting", pVar.c);
            pVar.d = jSONObjectOptJSONObject.optBoolean("text_visibility_collecting", pVar.d);
            pVar.e = jSONObjectOptJSONObject.optBoolean("text_style_collecting", pVar.e);
            pVar.j = jSONObjectOptJSONObject.optBoolean("info_collecting", pVar.j);
            pVar.k = jSONObjectOptJSONObject.optBoolean("non_content_view_collecting", pVar.k);
            pVar.l = jSONObjectOptJSONObject.optBoolean("text_length_collecting", pVar.l);
            pVar.m = jSONObjectOptJSONObject.optBoolean("view_hierarchical", pVar.m);
            pVar.o = jSONObjectOptJSONObject.optBoolean("ignore_filtered", pVar.o);
            pVar.f = jSONObjectOptJSONObject.optInt("too_long_text_bound", pVar.f);
            pVar.g = jSONObjectOptJSONObject.optInt("truncated_text_bound", pVar.g);
            pVar.h = jSONObjectOptJSONObject.optInt("max_entities_count", pVar.h);
            pVar.i = jSONObjectOptJSONObject.optInt("max_full_content_length", pVar.i);
            pVar.n = this.b.a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        return pVar;
    }

    public Zw a(JSONObject jSONObject, String str, C1702nq.p pVar) {
        return this.a.b(b(jSONObject, str, pVar));
    }

    Fu(Vk vk, Hu hu) {
        this.a = vk;
        this.b = hu;
    }
}
