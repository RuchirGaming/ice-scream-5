package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1852tl implements InterfaceC1481fk<Ll, Gl<Xp.a, Sy>> {
    private final C1956xl a;
    private final C1550hz b;

    public C1852tl() {
        this(new C1956xl(), new C1550hz(20));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Ll b(Gl<Xp.a, Sy> gl) {
        a(gl);
        throw null;
    }

    C1852tl(C1956xl c1956xl, C1550hz c1550hz) {
        this.a = c1956xl;
        this.b = c1550hz;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.a, Sy> a(Ll ll) {
        Xp.a aVar = new Xp.a();
        aVar.d = this.a.a(ll.a);
        C1442dz<String, Sy> c1442dzA = this.b.a(ll.b);
        aVar.c = C1662md.c(c1442dzA.a);
        return new Gl<>(aVar, Ry.a(c1442dzA));
    }

    public Ll a(Gl<Xp.a, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
