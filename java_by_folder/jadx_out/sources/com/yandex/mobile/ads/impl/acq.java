package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acq implements View.OnClickListener {
    private final com.yandex.mobile.ads.instream.a a;

    public acq(com.yandex.mobile.ads.instream.a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.d();
    }
}
