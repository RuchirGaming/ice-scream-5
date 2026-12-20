package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqy extends FrameLayout {
    private final ProgressBar a;

    aqy(Context context, ProgressBar progressBar) {
        super(context);
        this.a = progressBar;
    }

    public final ProgressBar a() {
        return this.a;
    }
}
