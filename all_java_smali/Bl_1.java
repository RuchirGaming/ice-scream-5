package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bl implements InterfaceC1481fk<Ql, Gl<Xp.j, Sy>> {
    private final C1852tl a;
    private final Yl b;

    public Bl() {
        this(new C1852tl(), new Yl(30));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Ql b(Gl<Xp.j, Sy> gl) {
        a(gl);
        throw null;
    }

    Bl(C1852tl c1852tl, Yl yl) {
        this.a = c1852tl;
        this.b = yl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.j, Sy> a(Ql ql) {
        int iA;
        Xp.j jVar = new Xp.j();
        Gl<Xp.a, Sy> glA = this.a.a(ql.a);
        jVar.b = glA.a;
        C1442dz<List<Ll>, Uy> c1442dzA = this.b.a((List) ql.b);
        if (C1818sd.b(c1442dzA.a)) {
            iA = 0;
        } else {
            jVar.c = new Xp.a[c1442dzA.a.size()];
            iA = 0;
            for (int i = 0; i < c1442dzA.a.size(); i++) {
                Gl<Xp.a, Sy> glA2 = this.a.a(c1442dzA.a.get(i));
                jVar.c[i] = glA2.a;
                iA += glA2.a();
            }
        }
        return new Gl<>(jVar, Ry.a(glA, c1442dzA, new Ry(iA)));
    }

    public Ql a(Gl<Xp.j, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
