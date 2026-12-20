package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NZ {
    public final String A07;
    public long A01 = -1;
    public long A03 = -1;
    public long A04 = -1;
    public long A00 = -1;
    public long A05 = -1;
    public long A02 = -1;
    public long A06 = -1;

    public NZ(String str) {
        this.A07 = str;
    }

    public final NZ A00(long j) {
        this.A00 = j;
        return this;
    }

    public final NZ A01(long j) {
        this.A01 = j;
        return this;
    }

    public final NZ A02(long j) {
        this.A02 = j;
        return this;
    }

    public final NZ A03(long j) {
        this.A03 = j;
        return this;
    }

    public final NZ A04(long j) {
        this.A04 = j;
        return this;
    }

    public final NZ A05(long j) {
        this.A05 = j;
        return this;
    }

    public final NZ A06(long j) {
        this.A06 = j;
        return this;
    }

    public final C0776Na A07() {
        return new C0776Na(this.A07, this.A01, this.A03, this.A04, this.A00, this.A05, this.A02, this.A06);
    }
}
