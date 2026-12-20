package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03736h {
    public final int A00;
    public final InterfaceC03766k A01;
    public final EnumSet<EnumC03806o> A02;

    public C03736h(int i, EnumSet<EnumC03806o> enumSet, InterfaceC03766k interfaceC03766k) {
        this.A00 = i;
        this.A02 = enumSet;
        this.A01 = interfaceC03766k;
    }

    public final int A00() {
        return this.A00;
    }

    @Nullable
    public final InterfaceC03766k A01() {
        if (this.A02.contains(EnumC03806o.A07)) {
            return this.A01;
        }
        return null;
    }

    @Nullable
    public final InterfaceC03766k A02(EnumC03776l enumC03776l) {
        if (A04(enumC03776l)) {
            return this.A01;
        }
        return null;
    }

    public final EnumSet<EnumC03806o> A03() {
        return this.A02;
    }

    public final boolean A04(EnumC03776l enumC03776l) {
        return AnonymousClass78.A0E(enumC03776l) && this.A02.contains(EnumC03806o.A00(enumC03776l.A03()));
    }
}
