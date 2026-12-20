package com.yandex.metrica.impl.ob;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cl implements InterfaceC1481fk<Rl, Gl<Xp.k, Sy>> {
    private final Al a;
    private final Bl b;
    private final C1930wl c;
    private final Dl d;
    private final C1550hz e;
    private final C1550hz f;

    public Cl() {
        this(new Al(), new Bl(), new C1930wl(), new Dl(), new C1550hz(100), new C1550hz(1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Rl b(Gl<Xp.k, Sy> gl) {
        a(gl);
        throw null;
    }

    Cl(Al al, Bl bl, C1930wl c1930wl, Dl dl, C1550hz c1550hz, C1550hz c1550hz2) {
        this.a = al;
        this.b = bl;
        this.c = c1930wl;
        this.d = dl;
        this.e = c1550hz;
        this.f = c1550hz2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.k, Sy> a(Rl rl) {
        Gl<Xp.d, Sy> glA;
        Gl<Xp.i, Sy> glA2;
        Gl<Xp.j, Sy> glA3;
        Gl<Xp.j, Sy> glA4;
        Xp.k kVar = new Xp.k();
        C1442dz<String, Sy> c1442dzA = this.e.a(rl.a);
        kVar.b = C1662md.c(c1442dzA.a);
        C1442dz<String, Sy> c1442dzA2 = this.f.a(rl.b);
        kVar.c = C1662md.c(c1442dzA2.a);
        List<String> list = rl.c;
        Gl<Xp.l[], Sy> glA5 = null;
        if (list != null) {
            glA = this.c.a(list);
            kVar.d = glA.a;
        } else {
            glA = null;
        }
        Map<String, String> map = rl.d;
        if (map != null) {
            glA2 = this.a.a(map);
            kVar.e = glA2.a;
        } else {
            glA2 = null;
        }
        Ql ql = rl.e;
        if (ql != null) {
            glA3 = this.b.a(ql);
            kVar.f = glA3.a;
        } else {
            glA3 = null;
        }
        Ql ql2 = rl.f;
        if (ql2 != null) {
            glA4 = this.b.a(ql2);
            kVar.g = glA4.a;
        } else {
            glA4 = null;
        }
        List<String> list2 = rl.g;
        if (list2 != null) {
            glA5 = this.d.a(list2);
            kVar.h = glA5.a;
        }
        return new Gl<>(kVar, Ry.a(c1442dzA, c1442dzA2, glA, glA2, glA3, glA4, glA5));
    }

    public Rl a(Gl<Xp.k, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
