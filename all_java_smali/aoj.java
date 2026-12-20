package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aoj {
    private final Context a;

    public aoj(Context context) {
        this.a = context;
    }

    public final Button a(int i, int i2) {
        Button button = new Button(this.a);
        int iA = fo.a(this.a, 28.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
        layoutParams.gravity = GravityCompat.END;
        layoutParams.rightMargin = i;
        layoutParams.topMargin = i2;
        button.setLayoutParams(layoutParams);
        return button;
    }
}
