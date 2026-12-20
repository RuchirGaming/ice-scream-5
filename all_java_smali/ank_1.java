package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ank {
    private final dc a;
    private final akm b;
    private final com.yandex.mobile.ads.nativeads.s c;
    private final anm d = new anm();

    public ank(dc dcVar, akm akmVar, com.yandex.mobile.ads.nativeads.s sVar) {
        this.a = dcVar;
        this.b = akmVar;
        this.c = sVar;
    }

    public final void a(Context context, alm almVar) {
        if (anm.a(context, almVar.c())) {
            this.a.a(kc.b.DEEPLINK);
            this.c.d();
        } else {
            this.b.a(almVar.b());
        }
    }
}
