package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Us, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0974Us implements GL {
    public final long[] A00;
    public final GK[] A01;

    public C0974Us(GK[] gkArr, long[] jArr) {
        this.A01 = gkArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final List<GK> A67(long j) {
        int iA0B = C0664Il.A0B(this.A00, j, true, false);
        if (iA0B != -1) {
            GK[] gkArr = this.A01;
            if (gkArr[iA0B] != null) {
                return Collections.singletonList(gkArr[iA0B]);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final long A6X(int i) {
        boolean z = true;
        I6.A03(i >= 0);
        if (i >= this.A00.length) {
            z = false;
        }
        I6.A03(z);
        return this.A00[i];
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6Y() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6v(long j) {
        int iA0A = C0664Il.A0A(this.A00, j, false, false);
        if (iA0A < this.A00.length) {
            return iA0A;
        }
        return -1;
    }
}
