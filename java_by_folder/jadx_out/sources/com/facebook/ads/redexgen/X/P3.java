package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class P3 {

    @Nullable
    public String A02;

    @Nullable
    public String A03;
    public final C1G A04;
    public final C1S A05;
    public final XT A06;
    public C1I A01 = C1I.A01(null);
    public int A00 = 1000;

    public P3(XT xt, C1G c1g, C1S c1s) {
        this.A06 = xt;
        this.A04 = c1g;
        this.A05 = c1s;
    }

    public final P3 A07(int i) {
        this.A00 = i;
        return this;
    }

    public final P3 A08(C1I c1i) {
        this.A01 = c1i;
        return this;
    }

    public final P3 A09(String str) {
        this.A02 = str;
        return this;
    }

    public final P3 A0A(String str) {
        this.A03 = str;
        return this;
    }

    public final P5 A0B() {
        return new P5(this, null);
    }
}
