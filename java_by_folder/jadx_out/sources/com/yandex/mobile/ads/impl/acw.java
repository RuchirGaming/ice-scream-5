package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acw {
    private final com.yandex.mobile.ads.instream.b a;
    private final aew b;
    private com.yandex.mobile.ads.instream.model.a c;

    public acw(com.yandex.mobile.ads.instream.b bVar, com.yandex.mobile.ads.instream.h hVar) {
        this.a = bVar;
        this.b = new aew(hVar);
    }

    public final com.yandex.mobile.ads.instream.model.a a() {
        if (this.c == null) {
            this.c = this.b.a(this.a.getAdBreaks());
        }
        return this.c;
    }
}
