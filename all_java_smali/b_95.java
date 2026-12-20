package com.bytedance.sdk.openadsdk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatisticDataManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class b {
    private static final Map<Long, b> a = new HashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.a> b = new HashMap();

    b() {
    }

    static b a(long j) {
        b bVar;
        synchronized (a) {
            bVar = a.get(Long.valueOf(j));
            if (bVar == null) {
                bVar = new b();
                a.put(Long.valueOf(j), bVar);
            }
        }
        return bVar;
    }

    com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.a a(String str) {
        com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.a aVar;
        synchronized (this.b) {
            aVar = this.b.get(str);
            if (aVar == null) {
                aVar = new com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.a();
                this.b.put(str, aVar);
            }
        }
        return aVar;
    }

    List<com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.a> a() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.b.values());
        }
        return arrayList;
    }
}
