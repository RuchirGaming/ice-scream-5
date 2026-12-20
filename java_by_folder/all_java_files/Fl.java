package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fl implements InterfaceC1481fk<Tl, Gl<Xp.m, Sy>> {
    private final Hl a;
    private final C1550hz b;
    private final C1550hz c;

    public Fl() {
        this(new Hl(), new C1550hz(100), new C1550hz(2048));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Tl b(Gl<Xp.m, Sy> gl) {
        a(gl);
        throw null;
    }

    Fl(Hl hl, C1550hz c1550hz, C1550hz c1550hz2) {
        this.a = hl;
        this.b = c1550hz;
        this.c = c1550hz2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.m, Sy> a(Tl tl) {
        Gl<Xp.n, Sy> glA;
        Xp.m mVar = new Xp.m();
        C1442dz<String, Sy> c1442dzA = this.b.a(tl.a);
        mVar.b = C1662md.c(c1442dzA.a);
        C1442dz<String, Sy> c1442dzA2 = this.c.a(tl.b);
        mVar.c = C1662md.c(c1442dzA2.a);
        Ul ul = tl.c;
        if (ul != null) {
            glA = this.a.a(ul);
            mVar.d = glA.a;
        } else {
            glA = null;
        }
        return new Gl<>(mVar, Ry.a(c1442dzA, c1442dzA2, glA));
    }

    public Tl a(Gl<Xp.m, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
