package com.yandex.mobile.ads.impl;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class agc<T extends View> implements agb<T> {
    private final int a = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;

    @Override // com.yandex.mobile.ads.impl.agb
    public final void a(View view) {
        Drawable background = view.getBackground();
        if (background instanceof TransitionDrawable) {
            ((TransitionDrawable) background).startTransition(this.a);
        }
    }
}
