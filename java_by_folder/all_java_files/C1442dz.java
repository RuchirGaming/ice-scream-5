package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Sy;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1442dz<V, M extends Sy> implements Sy {
    public final V a;
    public final M b;

    public C1442dz(V v, M m) {
        this.a = v;
        this.b = m;
    }

    @Override // com.yandex.metrica.impl.ob.Sy
    public int a() {
        return this.b.a();
    }

    public String toString() {
        return "TrimmingResult{value=" + this.a + ", metaInfo=" + this.b + '}';
    }
}
