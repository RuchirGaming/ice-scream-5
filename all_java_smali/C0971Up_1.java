package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Up, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0971Up implements GL {
    public final List<GK> A00;

    public C0971Up(List<GK> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final List<GK> A67(long j) {
        return j >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final long A6X(int i) {
        I6.A03(i == 0);
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6Y() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6v(long j) {
        return j < 0 ? 0 : -1;
    }
}
