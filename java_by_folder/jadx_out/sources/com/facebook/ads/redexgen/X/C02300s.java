package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02300s {
    public static InterfaceC02250n A00;

    public final InterfaceC02250n A00(AdPlacementType adPlacementType) {
        InterfaceC02250n interfaceC02250n = A00;
        if (interfaceC02250n != null) {
            return interfaceC02250n;
        }
        int i = C02290r.A00[adPlacementType.ordinal()];
        if (i == 1) {
            return new C1287d1();
        }
        if (i == 2) {
            return new C1286d0();
        }
        if (i == 3) {
            return new C1284cy();
        }
        if (i == 4) {
            return new FD();
        }
        if (i != 5) {
            return null;
        }
        return new FB();
    }
}
