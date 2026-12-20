package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class oz<T, R> implements tz<T, R> {
    private final Map<T, uz<R>> a;

    public oz(Map<T, uz<R>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    @Override // com.yandex.metrica.impl.ob.uz
    /* JADX INFO: renamed from: a */
    public xz<Map<T, R>> get(Map<T, R> map) {
        int[] iArr = new int[xz.a.values().length];
        HashMap map2 = new HashMap();
        for (Map.Entry<T, R> entry : map.entrySet()) {
            uz<R> uzVar = this.a.get(entry.getKey());
            if (uzVar != null) {
                xz<R> xzVar = uzVar.get(entry.getValue());
                int iOrdinal = xzVar.a.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] + 1;
                map2.put(entry.getKey(), xzVar.b);
            }
        }
        if (iArr[xz.a.NEW.ordinal()] > 0) {
            return new xz<>(xz.a.NEW, map2);
        }
        return iArr[xz.a.REFRESH.ordinal()] > 0 ? new xz<>(xz.a.REFRESH, map2) : new xz<>(xz.a.NOT_CHANGED, map2);
    }
}
