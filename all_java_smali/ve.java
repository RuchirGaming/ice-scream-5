package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ve implements ub {
    private final vb a;
    private final long[] b;
    private final Map<String, vd> c;
    private final Map<String, vc> d;
    private final Map<String, String> e;

    public ve(vb vbVar, Map<String, vd> map, Map<String, vc> map2, Map<String, String> map3) {
        this.a = vbVar;
        this.d = map2;
        this.e = map3;
        this.c = Collections.unmodifiableMap(map);
        this.b = vbVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int a(long j) {
        int iB = yw.b(this.b, j, false);
        if (iB < this.b.length) {
            return iB;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int b() {
        return this.b.length;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final long a(int i) {
        return this.b[i];
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        return this.a.a(j, this.c, this.d, this.e);
    }
}
