package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4J, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class C4J {
    @Deprecated
    private final void A00(Rect rect, int i, C0569Eq c0569Eq) {
        rect.set(0, 0, 0, 0);
    }

    public final void A01(Rect rect, View view, C0569Eq c0569Eq, C03164b c03164b) {
        A00(rect, ((C4N) view.getLayoutParams()).A00(), c0569Eq);
    }
}
