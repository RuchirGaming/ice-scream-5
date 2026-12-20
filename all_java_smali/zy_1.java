package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class zy implements zw {
    private final View a;

    @Override // com.yandex.mobile.ads.impl.zw
    public final void a(boolean z) {
    }

    @Override // com.yandex.mobile.ads.impl.zw
    public final void b() {
    }

    zy(View view) {
        this.a = view;
        view.setVisibility(0);
    }

    @Override // com.yandex.mobile.ads.impl.zw
    public final View a() {
        return this.a;
    }
}
