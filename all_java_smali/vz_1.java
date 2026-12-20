package com.yandex.metrica.impl.ob;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class vz<T> implements Comparator<Collection<T>> {
    private final sz<T> a;
    private final Comparator<T> b;

    public vz(sz<T> szVar, Comparator<T> comparator) {
        this.a = szVar;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Collection<T> collection, Collection<T> collection2) {
        if ((collection2 == null) ^ (collection == null)) {
            return 10;
        }
        if (collection == collection2) {
            return 0;
        }
        if (collection.size() != collection2.size()) {
            return 10;
        }
        HashMap map = new HashMap();
        for (T t : collection) {
            map.put(this.a.a(t), t);
        }
        for (T t2 : collection2) {
            Object obj = map.get(this.a.a(t2));
            if (obj == null || this.b.compare((T) obj, t2) != 0) {
                return 10;
            }
        }
        return 0;
    }
}
