package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1930wl implements InterfaceC1481fk<List<String>, Gl<Xp.d, Sy>> {
    private final C1523gz a;

    public C1930wl() {
        this(new C1523gz(20, 100));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ List<String> b(Gl<Xp.d, Sy> gl) {
        a(gl);
        throw null;
    }

    public C1930wl(C1523gz c1523gz) {
        this.a = c1523gz;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.d, Sy> a(List<String> list) {
        C1442dz<List<String>, Uy> c1442dzA = this.a.a((List) list);
        Xp.d dVar = new Xp.d();
        dVar.b = C1662md.a(c1442dzA.a);
        return new Gl<>(dVar, c1442dzA.b);
    }

    public List<String> a(Gl<Xp.d, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
