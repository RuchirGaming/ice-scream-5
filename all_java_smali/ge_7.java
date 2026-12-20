package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ge {
    private final gf a = new gf();
    private final hs b = hs.a();

    public final Rect a(View view) {
        Rect rect = new Rect();
        Context context = view.getContext();
        if (view.getGlobalVisibleRect(rect)) {
            ht htVarA = this.b.a(context);
            if (!(htVarA != null && htVarA.q())) {
                return rect;
            }
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            iArr[0] = -iArr[0];
            iArr[1] = -iArr[1];
            rect2.offset(iArr[0], iArr[1]);
            Rect rect3 = new Rect(rect);
            if (rect3.intersect(rect2)) {
                return rect3;
            }
        }
        return null;
    }
}
