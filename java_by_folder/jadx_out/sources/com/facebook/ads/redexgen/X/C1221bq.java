package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1221bq implements InterfaceC02742l {
    public final Rect A00 = new Rect();
    public final /* synthetic */ C3F A01;

    public C1221bq(C3F c3f) {
        this.A01 = c3f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02742l
    public final C3I A9o(View view, C3I c3i) {
        C3I c3iA06 = AnonymousClass31.A06(view, c3i);
        if (c3iA06.A07()) {
            return c3iA06;
        }
        Rect rect = this.A00;
        rect.left = c3iA06.A03();
        rect.top = c3iA06.A05();
        rect.right = c3iA06.A04();
        rect.bottom = c3iA06.A02();
        int childCount = this.A01.getChildCount();
        for (int i = 0; i < childCount; i++) {
            C3I c3iA05 = AnonymousClass31.A05(this.A01.getChildAt(i), c3iA06);
            rect.left = Math.min(c3iA05.A03(), rect.left);
            rect.top = Math.min(c3iA05.A05(), rect.top);
            rect.right = Math.min(c3iA05.A04(), rect.right);
            rect.bottom = Math.min(c3iA05.A02(), rect.bottom);
        }
        return c3iA06.A06(rect.left, rect.top, rect.right, rect.bottom);
    }
}
