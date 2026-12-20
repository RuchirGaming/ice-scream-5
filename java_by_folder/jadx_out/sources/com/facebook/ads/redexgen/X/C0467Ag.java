package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0467Ag extends C1209bd {
    public final /* synthetic */ C0461Aa A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0467Ag(C0461Aa c0461Aa, XT xt) {
        super(xt);
        this.A00 = c0461Aa;
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd
    public final float A0J(DisplayMetrics displayMetrics) {
        return this.A00.A00 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd
    public final int A0O(View view, int left) {
        C4M c4mA08 = A08();
        if (!c4mA08.A24()) {
            return 0;
        }
        C4N c4n = (C4N) view.getLayoutParams();
        int start = c4mA08.A0k(view) - c4n.leftMargin;
        int end = c4mA08.A0n(view) + c4n.rightMargin;
        return A0N(start, end, c4mA08.A0e(), c4mA08.A0h() - c4mA08.A0f(), left) + this.A00.A02;
    }

    @Override // com.facebook.ads.redexgen.X.C1209bd
    public final PointF A0P(int i) {
        return this.A00.A43(i);
    }
}
