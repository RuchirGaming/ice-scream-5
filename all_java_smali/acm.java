package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acm {
    private final int a;
    private final int b;

    public acm(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final void a(View view, boolean z) {
        view.setBackground(view.getContext().getResources().getDrawable(z ? this.a : this.b));
    }
}
