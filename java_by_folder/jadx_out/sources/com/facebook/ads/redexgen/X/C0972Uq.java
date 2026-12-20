package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0972Uq implements GL {
    public static final C0972Uq A01 = new C0972Uq();
    public final List<GK> A00;

    public C0972Uq() {
        this.A00 = Collections.emptyList();
    }

    public C0972Uq(GK gk) {
        this.A00 = Collections.singletonList(gk);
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
