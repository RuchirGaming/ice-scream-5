package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gx {
    private final aax a = new aax();

    public static <T extends View & aax.a> ha a(T t) {
        int iE;
        RectF rectF = null;
        if (aax.a(t)) {
            iE = fo.e(t);
            Rect rect = new Rect();
            if (t.getLocalVisibleRect(rect)) {
                rect.offset(t.getLeft(), t.getTop());
            } else {
                rect = null;
            }
            Context context = t.getContext();
            if (rect != null) {
                int iA = fo.a(context, rect.left);
                int iA2 = fo.a(context, rect.top);
                int iA3 = fo.a(context, rect.right);
                int iA4 = fo.a(context, rect.bottom);
                int i = iA4 - iA2;
                if (iA3 - iA > 0 && i > 0) {
                    rectF = new RectF(iA, iA2, iA3, iA4);
                }
            }
        } else {
            iE = 0;
        }
        return new ha(iE, rectF);
    }
}
