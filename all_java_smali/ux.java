package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ux implements ub {
    private final List<List<ty>> a;
    private final List<Long> b;

    public ux(List<List<ty>> list, List<Long> list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int a(long j) {
        int iB = yw.b(this.b, Long.valueOf(j));
        if (iB < this.b.size()) {
            return iB;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int b() {
        return this.b.size();
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final long a(int i) {
        xu.a(i >= 0);
        xu.a(i < this.b.size());
        return this.b.get(i).longValue();
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        int iA = yw.a((List<? extends Comparable<? super Long>>) this.b, Long.valueOf(j));
        if (iA == -1) {
            return Collections.emptyList();
        }
        return this.a.get(iA);
    }
}
