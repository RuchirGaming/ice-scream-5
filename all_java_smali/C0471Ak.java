package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0471Ak {
    public final long A00;
    public final long A01;
    public static final C0471Ak A04 = new C0471Ak(0, 0);
    public static final C0471Ak A02 = new C0471Ak(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final C0471Ak A06 = new C0471Ak(Long.MAX_VALUE, 0);
    public static final C0471Ak A05 = new C0471Ak(0, Long.MAX_VALUE);
    public static final C0471Ak A03 = A04;

    public C0471Ak(long j, long j2) {
        I6.A03(j >= 0);
        I6.A03(j2 >= 0);
        this.A01 = j;
        this.A00 = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0471Ak c0471Ak = (C0471Ak) obj;
        return this.A01 == c0471Ak.A01 && this.A00 == c0471Ak.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
