package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1851tk implements InterfaceC1774qk<C1377bn, C1702nq.g> {
    private final C1825sk a;
    private final C1903vk b;

    public C1851tk() {
        this(new C1825sk(), new C1903vk());
    }

    C1851tk(C1825sk c1825sk, C1903vk c1903vk) {
        this.a = c1825sk;
        this.b = c1903vk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g a(C1377bn c1377bn) {
        C1702nq.g gVar = new C1702nq.g();
        gVar.c = this.a.a(c1377bn.a);
        gVar.d = this.b.a(c1377bn.b);
        return gVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1377bn b(C1702nq.g gVar) {
        return new C1377bn(this.a.b((C1702nq.g.a) C1549hy.a(gVar.c, new C1702nq.g.a())), this.b.b((C1702nq.g.b) C1549hy.a(gVar.d, new C1702nq.g.b())));
    }
}
