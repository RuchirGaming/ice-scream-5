package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fx implements fw {
    private final fw.a a = new fw.a();
    private final ad b;

    private static boolean a(int i) {
        return i == Integer.MIN_VALUE || i == 0;
    }

    public fx(float f) {
        this.b = new ad(f);
    }

    @Override // com.yandex.mobile.ads.impl.fw
    public final fw.a a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824 && a(mode2)) {
            i2 = a(this.b.b(size), size2, mode2);
        } else if (mode2 == 1073741824 && a(mode)) {
            i = a(this.b.a(size2), size, mode);
        }
        this.a.a = i;
        this.a.b = i2;
        return this.a;
    }

    private static int a(int i, int i2, int i3) {
        return View.MeasureSpec.makeMeasureSpec(b(i, i2, i3), 1073741824);
    }

    private static int b(int i, int i2, int i3) {
        return i3 == Integer.MIN_VALUE ? Math.min(i2, i) : i;
    }
}
