package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _a extends C1792rd {
    private final com.yandex.metrica.u c;

    public _a(Ka ka, com.yandex.metrica.u uVar) {
        super(ka, uVar.apiKey);
        this.c = uVar;
    }

    @Override // com.yandex.metrica.impl.ob.C1792rd
    public Ma a() {
        return this.b.a().a(this.c);
    }
}
