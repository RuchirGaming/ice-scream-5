package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1946xb implements InterfaceC1768qe<Ae> {
    final /* synthetic */ Gb a;

    C1946xb(Gb gb) {
        this.a = gb;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1768qe
    public boolean a(Ae ae) {
        return !this.a.b.getPackageName().equals(ae.a);
    }
}
