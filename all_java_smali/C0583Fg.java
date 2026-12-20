package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0583Fg {

    @Nullable
    public C0583Fg A00;

    @Nullable
    public HI A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C0583Fg(long j, int i) {
        this.A04 = j;
        this.A03 = ((long) i) + j;
    }

    public final int A00(long j) {
        return ((int) (j - this.A04)) + this.A01.A00;
    }

    public final C0583Fg A01() {
        this.A01 = null;
        C0583Fg c0583Fg = this.A00;
        this.A00 = null;
        return c0583Fg;
    }

    public final void A02(HI hi, C0583Fg c0583Fg) {
        this.A01 = hi;
        this.A00 = c0583Fg;
        this.A02 = true;
    }
}
