package com.bytedance.sdk.openadsdk.d;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: StatsEventThread.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class p extends h<com.bytedance.sdk.openadsdk.i.b.c.a> {
    private com.bytedance.sdk.openadsdk.core.o<a> l;

    public p(String str, String str2, f fVar, com.bytedance.sdk.openadsdk.core.o oVar, h.b bVar, h.a aVar) {
        super(str, str2, fVar, oVar, bVar, aVar);
        this.l = com.bytedance.sdk.openadsdk.core.n.f();
    }

    @Override // com.bytedance.sdk.openadsdk.d.h
    public i a(List<com.bytedance.sdk.openadsdk.i.b.c.a> list) {
        if (this.l == null) {
            this.l = com.bytedance.sdk.openadsdk.core.n.f();
        }
        if (list == null || list.size() == 0 || !com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.i.b.c.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().b);
            }
            jSONObject.put("stats_list", jSONArray);
        } catch (Exception unused) {
        }
        return this.l.b(jSONObject);
    }
}
