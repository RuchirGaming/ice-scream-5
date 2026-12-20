package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1145aa extends C6X {
    public final List<C03736h> A00;

    public C1145aa(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A00 = new ArrayList();
    }

    public final void A02(C03736h c03736h) {
        if (!c03736h.A03().contains(EnumC03806o.A0B)) {
            this.A00.add(c03736h);
        }
    }

    public final void A03(EnumC03776l enumC03776l) {
        A01(enumC03776l, this.A00);
    }
}
