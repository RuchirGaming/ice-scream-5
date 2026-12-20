package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.Map;

/* JADX INFO: compiled from: MapRule.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ht<K, V> extends hu<Map<K, V>> {
    public Class<V> a;

    public ht(Constructor<Map<K, V>> constructor, Class<V> cls) {
        super(constructor);
        this.a = cls;
    }
}
