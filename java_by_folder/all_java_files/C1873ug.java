package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1873ug extends AbstractC1744pg {
    private Hj b;

    public C1873ug(Qe qe) {
        super(qe);
        this.b = qe.r();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        qeA.a().toString();
        if (!this.b.c() || !qeA.D()) {
            return false;
        }
        qeA.u().d(W.a(w, qeA));
        return false;
    }
}
