package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ael {
    private final acw a;
    private final aek b;
    private aeh c;
    private aeh d;
    private aeh e;

    public ael(Context context, com.yandex.mobile.ads.instream.b bVar, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.view.b bVar2, com.yandex.mobile.ads.instream.h hVar, com.yandex.mobile.ads.instream.f fVar) {
        acw acwVar = new acw(bVar, hVar);
        this.a = acwVar;
        this.b = new aek(context, aVar, hVar, fVar, bVar2, acwVar);
    }

    public final aeh a() {
        com.yandex.mobile.ads.instream.model.b bVarA;
        if (this.c == null && (bVarA = this.a.a().a()) != null) {
            this.c = this.b.a(bVarA);
        }
        return this.c;
    }

    public final aeh b() {
        if (this.d == null) {
            this.d = this.b.a(this.a.a());
        }
        return this.d;
    }

    public final aeh c() {
        com.yandex.mobile.ads.instream.model.b bVarC;
        if (this.e == null && (bVarC = this.a.a().c()) != null) {
            this.e = this.b.a(bVarC);
        }
        return this.e;
    }
}
