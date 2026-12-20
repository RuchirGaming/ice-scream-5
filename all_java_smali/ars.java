package com.yandex.mobile.ads.impl;

import android.content.Intent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ars extends arz {
    private Intent b;

    public ars() {
    }

    public ars(arl arlVar) {
        super(arlVar);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.b != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}
