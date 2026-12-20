package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aey {
    private final com.yandex.mobile.ads.instream.h a;
    private final afk b;

    public aey(com.yandex.mobile.ads.instream.h hVar, afk afkVar) {
        this.a = hVar;
        this.b = afkVar;
    }

    public final aex a(com.yandex.mobile.ads.instream.model.a aVar, aez aezVar) {
        return new aex(new aev(this.a), new afb(aVar, this.b), new afa(aVar, this.b), aezVar);
    }
}
