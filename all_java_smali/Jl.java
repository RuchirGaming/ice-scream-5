package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jl implements InterfaceC1982yl<Wl> {
    private final Cl a;
    private final Fl b;

    public Jl() {
        this(new Cl(), new Fl());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(List<Gl<Xp, Sy>> list) {
        a(list);
        throw null;
    }

    Jl(Cl cl, Fl fl) {
        this.a = cl;
        this.b = fl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public List<Gl<Xp, Sy>> a(Wl wl) {
        Gl<Xp.m, Sy> glA;
        Xp xp = new Xp();
        xp.b = 3;
        xp.e = new Xp.p();
        Gl<Xp.k, Sy> glA2 = this.a.a(wl.b);
        xp.e.b = glA2.a;
        Tl tl = wl.c;
        if (tl != null) {
            glA = this.b.a(tl);
            xp.e.c = glA.a;
        } else {
            glA = null;
        }
        return Collections.singletonList(new Gl(xp, Ry.a(glA2, glA)));
    }

    public Wl a(List<Gl<Xp, Sy>> list) {
        throw new UnsupportedOperationException();
    }
}
