package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fz {
    private final gb a = new gb();
    private final ge b = new ge();

    public final int a(View view) {
        boolean zD = fo.d(view);
        Rect rectA = this.b.a(view);
        if (zD || rectA == null) {
            return 0;
        }
        return (rectA.width() * rectA.height()) - this.a.a(view, rectA);
    }
}
