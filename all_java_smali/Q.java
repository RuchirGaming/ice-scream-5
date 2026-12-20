package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Q implements InterfaceC1819se<Ae> {
    final /* synthetic */ S.a a;

    Q(S.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1819se
    public void a(Ae ae) {
        synchronized (this.a) {
            this.a.c = ae.b;
        }
    }
}
