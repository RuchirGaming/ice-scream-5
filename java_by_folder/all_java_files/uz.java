package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class uz implements ub {
    private final ty[] a;
    private final long[] b;

    public uz(ty[] tyVarArr, long[] jArr) {
        this.a = tyVarArr;
        this.b = jArr;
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
        xu.a(i >= 0);
        xu.a(i < this.b.length);
        return this.b[i];
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        int iA = yw.a(this.b, j, false);
        if (iA == -1 || this.a[iA] == ty.a) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.a[iA]);
    }
}
