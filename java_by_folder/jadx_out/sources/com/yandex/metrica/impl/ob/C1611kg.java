package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1611kg extends AbstractC1744pg {
    private final Hj b;
    private final C1361ay c;

    public C1611kg(Qe qe) {
        this(qe, qe.r(), C1361ay.b());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        if (this.b.c() || this.b.d()) {
            return false;
        }
        if (qeA.p().X()) {
            this.c.a();
        }
        a().m().a();
        return false;
    }

    C1611kg(Qe qe, Hj hj, C1361ay c1361ay) {
        super(qe);
        this.b = hj;
        this.c = c1361ay;
    }
}
