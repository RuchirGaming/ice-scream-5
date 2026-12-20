package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class afa {
    private final com.yandex.mobile.ads.instream.model.a a;
    private final afk b;

    afa(com.yandex.mobile.ads.instream.model.a aVar, afk afkVar) {
        this.a = aVar;
        this.b = afkVar;
    }

    final com.yandex.mobile.ads.instream.model.b a(long j) {
        for (com.yandex.mobile.ads.instream.model.d dVar : this.a.b()) {
            com.yandex.mobile.ads.instream.model.b bVarA = dVar.a();
            boolean z = Math.abs(dVar.b() - j) < 200;
            afj afjVarA = this.b.a(bVarA);
            if (z && afj.PREPARED.equals(afjVarA)) {
                return bVarA;
            }
        }
        return null;
    }
}
