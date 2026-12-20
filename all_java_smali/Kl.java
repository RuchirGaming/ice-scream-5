package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Kl implements InterfaceC1982yl<Xl> {
    private final Hl a;

    public Kl() {
        this(new Hl());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(List<Gl<Xp, Sy>> list) {
        a(list);
        throw null;
    }

    Kl(Hl hl) {
        this.a = hl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public List<Gl<Xp, Sy>> a(Xl xl) {
        Xp xp = new Xp();
        xp.b = 1;
        xp.c = new Xp.q();
        Gl<Xp.n, Sy> glA = this.a.a(xl.b);
        xp.c.b = glA.a;
        return Collections.singletonList(new Gl(xp, Ry.a(glA)));
    }

    public Xl a(List<Gl<Xp, Sy>> list) {
        throw new UnsupportedOperationException();
    }
}
