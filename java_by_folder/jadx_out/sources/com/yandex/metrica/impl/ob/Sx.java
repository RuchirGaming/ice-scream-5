package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sx<K, V> {
    private final Map<K, V> a;
    private final V b;

    public Sx(V v) {
        this(new HashMap(), v);
    }

    public void a(K k, V v) {
        this.a.put(k, v);
    }

    public Sx(Map<K, V> map, V v) {
        this.a = map;
        this.b = v;
    }

    public V a(K k) {
        V v = this.a.get(k);
        return v == null ? this.b : v;
    }

    public Set<K> a() {
        return this.a.keySet();
    }
}
