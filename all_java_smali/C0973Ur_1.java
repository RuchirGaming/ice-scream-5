package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0973Ur implements GL {
    public final C0609Gi A00;
    public final Map<String, C0615Go> A01;
    public final Map<String, C0610Gj> A02;
    public final long[] A03;

    public C0973Ur(C0609Gi c0609Gi, Map<String, C0615Go> map, Map<String, C0610Gj> map2) {
        Map<String, C0615Go> mapEmptyMap;
        this.A00 = c0609Gi;
        this.A02 = map2;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A01 = mapEmptyMap;
        this.A03 = c0609Gi.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final List<GK> A67(long j) {
        return this.A00.A0D(j, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final long A6X(int i) {
        return this.A03[i];
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6Y() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.GL
    public final int A6v(long j) {
        int iA0A = C0664Il.A0A(this.A03, j, false, false);
        if (iA0A < this.A03.length) {
            return iA0A;
        }
        return -1;
    }
}
