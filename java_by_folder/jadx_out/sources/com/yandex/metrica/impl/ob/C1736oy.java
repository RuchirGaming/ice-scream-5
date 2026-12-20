package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1736oy<K, V> {
    private final HashMap<K, Collection<V>> a = new HashMap<>();

    private Collection<V> c() {
        return new ArrayList();
    }

    public Collection<V> a(K k) {
        return this.a.get(k);
    }

    public int b() {
        Iterator<Collection<V>> it = this.a.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public String toString() {
        return this.a.toString();
    }

    public Collection<V> a(K k, V v) {
        Collection<V> collection = this.a.get(k);
        Collection<V> collectionC = collection == null ? c() : a((Collection) collection);
        collectionC.add(v);
        return this.a.put(k, collectionC);
    }

    public Collection<V> b(K k) {
        return this.a.remove(k);
    }

    public Collection<V> b(K k, V v) {
        Collection<V> collection = this.a.get(k);
        if (collection == null || !collection.remove(v)) {
            return null;
        }
        return a((Collection) collection);
    }

    private Collection<V> a(Collection<V> collection) {
        return new ArrayList(collection);
    }

    public Set<? extends Map.Entry<K, ? extends Collection<V>>> a() {
        return this.a.entrySet();
    }
}
