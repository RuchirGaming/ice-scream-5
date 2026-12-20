package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajj implements View.OnClickListener {
    private final View a;

    public ajj(View view) {
        this.a = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2 = this.a;
        if (view2 != null) {
            view2.setSelected(!view2.isSelected());
        }
    }
}
