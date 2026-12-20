package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asl {
    private final asm a;
    private final ass b;
    private final Context c;

    public asl(Context context, ass assVar) {
        this.b = assVar;
        this.c = context != null ? context.getApplicationContext() : null;
        this.a = hs.a().c();
    }

    public final ase a() {
        return new asn(this.c, this.a.a(kk.a(21) ? asr.a() : null));
    }
}
