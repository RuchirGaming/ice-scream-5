package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.at, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1356at implements Hs {
    final /* synthetic */ boolean a;
    final /* synthetic */ C1463et b;

    C1356at(C1463et c1463et, boolean z) {
        this.b = c1463et;
        this.a = z;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.setStatisticsSending(this.a);
    }
}
