package com.yodo1.nohttp.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class BasicMultiValueMap<K, V> implements MultiValueMap<K, V> {
    private Map<K, List<V>> mSource;

    public BasicMultiValueMap(Map<K, List<V>> map) {
        this.mSource = map;
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public void add(K k, V v) {
        if (!containsKey(k)) {
            this.mSource.put(k, new ArrayList(1));
        }
        getValues(k).add(v);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public void add(K k, List<V> list) {
        if (containsKey(k)) {
            this.mSource.get(k).addAll(list);
        } else {
            this.mSource.put(k, list);
        }
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public void clear() {
        this.mSource.clear();
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public boolean containsKey(K k) {
        return this.mSource.containsKey(k);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public Set<Map.Entry<K, List<V>>> entrySet() {
        return this.mSource.entrySet();
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public V getFirstValue(K k) {
        return getValue(k, 0);
    }

    public Map<K, List<V>> getSource() {
        return this.mSource;
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public V getValue(K k, int i) {
        List<V> values = getValues(k);
        if (values == null || values.size() <= i) {
            return null;
        }
        return values.get(i);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public List<V> getValues(K k) {
        return this.mSource.get(k);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public boolean isEmpty() {
        return this.mSource.isEmpty();
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public Set<K> keySet() {
        return this.mSource.keySet();
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public List<V> remove(K k) {
        return this.mSource.remove(k);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public void set(K k, V v) {
        remove(k);
        add(k, v);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public void set(K k, List<V> list) {
        this.mSource.put(k, list);
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public int size() {
        return this.mSource.size();
    }

    @Override // com.yodo1.nohttp.tools.MultiValueMap
    public List<V> values() {
        ArrayList arrayList = new ArrayList();
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(getValues(it.next()));
        }
        return arrayList;
    }
}
