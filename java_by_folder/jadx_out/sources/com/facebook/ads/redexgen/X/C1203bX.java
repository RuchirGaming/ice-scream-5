package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1203bX implements C4G {
    public static String[] A01 = {"IP6gXu3Aic9rrZpr", "DSm6OHbiM4aoMyjFh2wy7Spd3inn5axc", "lJd94ygIcpnkIi9oYNWqXg3HQV8t0X4Q", "337I3pVrWHOBtYrFGcdtPHZp8Kpz9VIJ", "vd5lczoeg9gY82TvyWngHoQKFpNC9gt0", "CefcuhKyPhUbDvzsvxPUhaoMgi2Xy5FO", "Qia1n7qQgpdEP2KZeQvga8Xzcvoo51Ij", "UfDKqgBAky8ekVpIbdpaQQPTuf6RISL4"};
    public final /* synthetic */ C0569Eq A00;

    public C1203bX(C0569Eq c0569Eq) {
        this.A00 = c0569Eq;
    }

    @Override // com.facebook.ads.redexgen.X.C4G
    public final void A9n(AbstractC03194e abstractC03194e) {
        abstractC03194e.A0Z(true);
        if (abstractC03194e.A06 != null && abstractC03194e.A07 == null) {
            abstractC03194e.A06 = null;
        }
        abstractC03194e.A07 = null;
        if (!abstractC03194e.A0A() && !this.A00.A1z(abstractC03194e.A0H) && abstractC03194e.A0e()) {
            C0569Eq c0569Eq = this.A00;
            if (A01[6].charAt(16) != 'e') {
                throw new RuntimeException();
            }
            A01[0] = "BbBTSQcWyeSpGVnm";
            c0569Eq.removeDetachedView(abstractC03194e.A0H, false);
        }
    }
}
