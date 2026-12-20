package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asw implements asu {
    private final en a;
    private final bz b;

    public asw(Context context, hg hgVar, bz bzVar) {
        this.a = new en(context, hgVar);
        this.b = bzVar;
    }

    @Override // com.yandex.mobile.ads.impl.asu
    public final void a() {
        this.a.a(this.b.a());
    }
}
