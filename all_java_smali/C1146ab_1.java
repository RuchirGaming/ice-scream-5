package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1146ab extends C6X {
    public final List<C03736h> A00;

    public C1146ab(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A00 = new ArrayList();
    }

    public final List<C03736h> A02() {
        return Collections.unmodifiableList(this.A00);
    }

    public final void A03(C03736h c03736h) {
        if (c03736h.A03().contains(EnumC03806o.A0B)) {
            this.A00.add(c03736h);
        }
    }

    public final void A04(EnumC03776l enumC03776l) {
        A01(enumC03776l, this.A00);
    }
}
