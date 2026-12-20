package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1797ri implements InterfaceC1481fk<C1586ji, Rp> {
    private final C1772qi a;
    private final C1927wi b;

    public C1797ri() {
        this(new C1772qi(new Ai()), new C1927wi());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1586ji b(Rp rp) {
        a(rp);
        throw null;
    }

    C1797ri(C1772qi c1772qi, C1927wi c1927wi) {
        this.a = c1772qi;
        this.b = c1927wi;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Rp a(C1586ji c1586ji) {
        Rp rp = new Rp();
        rp.b = this.a.a(c1586ji.a);
        String str = c1586ji.b;
        if (str != null) {
            rp.c = str;
        }
        rp.d = this.b.a(c1586ji.c).intValue();
        return rp;
    }

    public C1586ji a(Rp rp) {
        throw new UnsupportedOperationException();
    }
}
