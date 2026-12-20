package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gb {
    private final gd a = new gd();
    private final gc b = new gc();
    private final ga c = new ga();
    private final hs d = hs.a();

    public final int a(View view, Rect rect) {
        ht htVarA = this.d.a(view.getContext());
        if (htVarA == null || !htVarA.p()) {
            return 0;
        }
        List<Rect> listA = gc.a(rect, this.a.a(view));
        if (listA.size() > 100) {
            listA = listA.subList(0, 100);
        }
        return ga.a(rect, listA);
    }
}
