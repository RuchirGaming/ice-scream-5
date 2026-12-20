package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cg extends AbstractC1744pg {
    private final C1397cg<AbstractC1744pg, Qe> b;

    public Cg(Qe qe) {
        super(qe);
        this.b = new C1397cg<>(new _f(qe), qe);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        return this.b.b(w);
    }
}
