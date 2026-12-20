package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alz implements cj<alf> {
    private final eb<alf> a;

    public alz(eb<alf> ebVar) {
        this.a = ebVar;
    }

    @Override // com.yandex.mobile.ads.impl.cj
    public final ci<alf> a(Context context, hg hgVar) {
        return new ci<>(context, hgVar, new ama(this.a));
    }
}
