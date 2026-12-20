package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qs implements Hs {
    final /* synthetic */ String a;
    final /* synthetic */ Map b;
    final /* synthetic */ C1463et c;

    Qs(C1463et c1463et, String str, Map map) {
        this.c = c1463et;
        this.a = str;
        this.b = map;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportEvent(this.a, this.b);
    }
}
