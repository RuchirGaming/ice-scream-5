package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0568Ep extends C1209bd {
    public final /* synthetic */ AbstractC1195bO A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0568Ep(AbstractC1195bO abstractC1195bO, Context context) {
        super(context);
        this.A00 = abstractC1195bO;
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd, com.facebook.ads.redexgen.X.C4Z
    public final void A0I(View view, C03164b c03164b, C4X c4x) {
        AbstractC1195bO abstractC1195bO = this.A00;
        int[] iArrA0H = abstractC1195bO.A0H(abstractC1195bO.A00.getLayoutManager(), view);
        int i = iArrA0H[0];
        int i2 = iArrA0H[1];
        int iA0M = A0M(Math.max(Math.abs(i), Math.abs(i2)));
        if (iA0M > 0) {
            c4x.A04(i, i2, iA0M, ((C1209bd) this).A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd
    public final float A0J(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
