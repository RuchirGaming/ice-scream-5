package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqr extends FrameLayout {
    private final Button a;
    private final TextView b;

    aqr(Context context, Button button, TextView textView) {
        super(context);
        this.a = button;
        this.b = textView;
    }

    public final Button a() {
        return this.a;
    }

    public final TextView b() {
        return this.b;
    }
}
