package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1857tq implements Iz<Void> {
    final /* synthetic */ C1461er a;

    C1857tq(C1461er c1461er) {
        this.a = c1461er;
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(Void r1) {
        return this.a.a() ? Gz.a(this) : Gz.a(this, "YandexMetrica isn't initialized. Use YandexMetrica#activate(android.content.Context, String) method to activate.");
    }
}
