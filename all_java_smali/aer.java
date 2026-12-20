package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aer {
    private final ael a;
    private aeq b;
    private aeq c;
    private aeq d;

    public aer(Context context, com.yandex.mobile.ads.instream.b bVar, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.view.b bVar2, com.yandex.mobile.ads.instream.h hVar, com.yandex.mobile.ads.instream.f fVar) {
        this.a = new ael(context, bVar, aVar, bVar2, hVar, fVar);
    }

    public final aeq a() {
        aeh aehVarA;
        if (this.b == null && (aehVarA = this.a.a()) != null) {
            this.b = new aeq(aehVarA);
        }
        return this.b;
    }

    public final aeq b() {
        if (this.c == null) {
            this.c = new aeq(this.a.b());
        }
        return this.c;
    }

    public final aeq c() {
        aeh aehVarC;
        if (this.d == null && (aehVarC = this.a.c()) != null) {
            this.d = new aeq(aehVarC);
        }
        return this.d;
    }
}
