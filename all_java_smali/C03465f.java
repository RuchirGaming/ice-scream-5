package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03465f {
    public final long A00;
    public final EnumC03455e A01;
    public final String A02;
    public final boolean A03;

    public C03465f(String str, boolean z, EnumC03455e enumC03455e) {
        this(str, z, enumC03455e, System.currentTimeMillis());
    }

    public C03465f(String str, boolean z, EnumC03455e enumC03455e, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC03455e;
        this.A00 = j;
    }

    public static C03465f A00() {
        return new C03465f("", true, EnumC03455e.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC03455e A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
