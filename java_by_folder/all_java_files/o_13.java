package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetApi.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface o<T> {

    /* JADX INFO: compiled from: NetApi.java */
    public interface a {
        void a(int i, String str);

        void a(com.bytedance.sdk.openadsdk.core.e.a aVar);
    }

    /* JADX INFO: compiled from: NetApi.java */
    public interface b {
        void a(int i, String str);

        void a(p.b bVar);
    }

    com.bytedance.sdk.openadsdk.core.e.l a();

    com.bytedance.sdk.openadsdk.d.i a(List<T> list);

    JSONObject a(JSONObject jSONObject);

    void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.j jVar, int i, a aVar);

    void a(com.bytedance.sdk.openadsdk.core.e.i iVar, List<FilterWord> list);

    void a(JSONObject jSONObject, b bVar);

    com.bytedance.sdk.openadsdk.d.i b(JSONObject jSONObject);
}
