package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1904vl implements InterfaceC1481fk<Nl, Gl<Xp.c, Sy>> {
    private final Cl a;
    private final C1956xl b;
    private final Bl c;
    private final Fl d;

    public C1904vl() {
        this(new Cl(), new C1956xl(), new Bl(), new Fl());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Nl b(Gl<Xp.c, Sy> gl) {
        a(gl);
        throw null;
    }

    C1904vl(Cl cl, C1956xl c1956xl, Bl bl, Fl fl) {
        this.a = cl;
        this.b = c1956xl;
        this.c = bl;
        this.d = fl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.c, Sy> a(Nl nl) {
        Gl<Xp.m, Sy> glA;
        Xp.c cVar = new Xp.c();
        Gl<Xp.k, Sy> glA2 = this.a.a(nl.a);
        cVar.b = glA2.a;
        cVar.d = this.b.a(nl.b);
        Gl<Xp.j, Sy> glA3 = this.c.a(nl.c);
        cVar.e = glA3.a;
        Tl tl = nl.d;
        if (tl != null) {
            glA = this.d.a(tl);
            cVar.c = glA.a;
        } else {
            glA = null;
        }
        return new Gl<>(cVar, Ry.a(glA2, glA3, glA));
    }

    public Nl a(Gl<Xp.c, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
