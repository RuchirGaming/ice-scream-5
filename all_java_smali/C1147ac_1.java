package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1147ac extends C6X implements C6S {
    public C6H A00;
    public final AnonymousClass61 A01;
    public final Map<Integer, C03736h> A02;

    @SuppressLint({"UseSparseArrays"})
    public C1147ac(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A02 = new HashMap();
        this.A01 = anonymousClass61;
    }

    public final void A02(C03736h c03736h) {
        this.A02.put(Integer.valueOf(c03736h.A00()), c03736h);
    }

    public final void A03(EnumC03776l enumC03776l, Context context) {
        this.A00 = C6H.A00(context, this.A01);
        this.A00.A04(this.A02, enumC03776l);
    }

    @Override // com.facebook.ads.redexgen.X.C6S
    public final void ACo() {
        C6H c6h = this.A00;
        if (c6h != null) {
            c6h.A03();
        }
    }
}
