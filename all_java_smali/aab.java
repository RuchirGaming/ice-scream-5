package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aab implements View.OnClickListener {
    private final aah a;
    private final aba b;

    aab(aah aahVar, aba abaVar) {
        this.a = aahVar;
        this.b = abaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.a();
        this.a.a();
    }
}
