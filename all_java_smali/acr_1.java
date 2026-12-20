package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acr {
    private final com.yandex.mobile.ads.instream.a a;

    public acr(com.yandex.mobile.ads.instream.a aVar) {
        this.a = aVar;
    }

    public final void a(View view, afe afeVar) {
        view.setOnClickListener(new acq(this.a));
        view.setVisibility(afeVar.b() ? 0 : 8);
    }
}
