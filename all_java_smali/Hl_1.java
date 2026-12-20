package com.yandex.metrica.impl.ob;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hl implements InterfaceC1481fk<Ul, Gl<Xp.n, Sy>> {
    private final Al a;
    private final C1930wl b;
    private final C1550hz c;
    private final C1550hz d;

    public Hl() {
        this(new Al(), new C1930wl(), new C1550hz(100), new C1550hz(1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Ul b(Gl<Xp.n, Sy> gl) {
        a(gl);
        throw null;
    }

    Hl(Al al, C1930wl c1930wl, C1550hz c1550hz, C1550hz c1550hz2) {
        this.a = al;
        this.b = c1930wl;
        this.c = c1550hz;
        this.d = c1550hz2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.n, Sy> a(Ul ul) {
        Gl<Xp.d, Sy> glA;
        Xp.n nVar = new Xp.n();
        C1442dz<String, Sy> c1442dzA = this.c.a(ul.a);
        nVar.b = C1662md.c(c1442dzA.a);
        List<String> list = ul.b;
        Gl<Xp.i, Sy> glA2 = null;
        if (list != null) {
            glA = this.b.a(list);
            nVar.c = glA.a;
        } else {
            glA = null;
        }
        C1442dz<String, Sy> c1442dzA2 = this.d.a(ul.c);
        nVar.d = C1662md.c(c1442dzA2.a);
        Map<String, String> map = ul.d;
        if (map != null) {
            glA2 = this.a.a(map);
            nVar.e = glA2.a;
        }
        return new Gl<>(nVar, Ry.a(c1442dzA, glA, c1442dzA2, glA2));
    }

    public Ul a(Gl<Xp.n, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
