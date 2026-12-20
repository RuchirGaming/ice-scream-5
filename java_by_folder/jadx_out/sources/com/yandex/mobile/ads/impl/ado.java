package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ado {
    private final Context a;
    private final afk b;

    public ado(Context context, com.yandex.mobile.ads.instream.b bVar) {
        this.a = context.getApplicationContext();
        this.b = new afk(bVar.getAdBreaks());
    }

    public final ade a(com.yandex.mobile.ads.instream.model.b bVar) {
        return new ade(this.a, bVar, this.b);
    }
}
