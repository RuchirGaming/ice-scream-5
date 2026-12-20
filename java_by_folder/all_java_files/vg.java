package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class vg implements ub {
    public static final vg a = new vg();
    private final List<ty> b;

    @Override // com.yandex.mobile.ads.impl.ub
    public final int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int b() {
        return 1;
    }

    public vg(ty tyVar) {
        this.b = Collections.singletonList(tyVar);
    }

    private vg() {
        this.b = Collections.emptyList();
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final long a(int i) {
        xu.a(i == 0);
        return 0L;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        return j >= 0 ? this.b : Collections.emptyList();
    }
}
