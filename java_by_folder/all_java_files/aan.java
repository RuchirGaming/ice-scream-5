package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aan {
    private final Context a;
    private final aa<String> b;
    private final n c;

    public aan(Context context, aa<String> aaVar, n nVar) {
        this.a = context.getApplicationContext();
        this.b = aaVar;
        this.c = nVar;
    }

    public final void a() {
        if (this.b.C()) {
            return;
        }
        new aam(this.a, this.b.e(), this.c).a();
    }
}
