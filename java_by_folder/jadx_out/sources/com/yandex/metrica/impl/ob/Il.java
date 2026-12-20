package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Il implements InterfaceC1982yl<Vl> {
    private final Hl a;
    private final Cl b;

    public Il() {
        this(new Hl(), new Cl());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(List<Gl<Xp, Sy>> list) {
        a(list);
        throw null;
    }

    Il(Hl hl, Cl cl) {
        this.a = hl;
        this.b = cl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public List<Gl<Xp, Sy>> a(Vl vl) {
        Xp xp = new Xp();
        xp.b = 2;
        xp.d = new Xp.o();
        Gl<Xp.n, Sy> glA = this.a.a(vl.c);
        xp.d.c = glA.a;
        Gl<Xp.k, Sy> glA2 = this.b.a(vl.b);
        xp.d.b = glA2.a;
        return Collections.singletonList(new Gl(xp, Ry.a(glA, glA2)));
    }

    public Vl a(List<Gl<Xp, Sy>> list) {
        throw new UnsupportedOperationException();
    }
}
