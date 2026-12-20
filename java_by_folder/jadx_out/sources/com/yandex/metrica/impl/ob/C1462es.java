package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1462es {
    public final Map<String, String> a;
    public final a b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.es$a */
    public enum a {
        API,
        SATELLITE
    }

    public C1462es(Map<String, String> map, a aVar) {
        this.a = map;
        this.b = aVar;
    }

    public String toString() {
        return "ClidsInfo{clids=" + this.a + ", source=" + this.b + '}';
    }
}
