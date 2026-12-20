package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1821sg extends AbstractC1744pg {
    private final Hj b;

    public C1821sg(Qe qe) {
        this(qe, qe.r());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        if (this.b.c()) {
            return false;
        }
        if (!this.b.d()) {
            qeA.u().a(W.b(w));
        }
        this.b.e();
        return false;
    }

    C1821sg(Qe qe, Hj hj) {
        super(qe);
        this.b = hj;
    }
}
