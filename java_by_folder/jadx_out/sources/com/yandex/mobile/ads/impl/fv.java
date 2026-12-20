package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fv implements fw {
    private final fw.a a = new fw.a();

    @Override // com.yandex.mobile.ads.impl.fw
    public final fw.a a(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
        this.a.a = iMakeMeasureSpec;
        this.a.b = iMakeMeasureSpec;
        return this.a;
    }
}
