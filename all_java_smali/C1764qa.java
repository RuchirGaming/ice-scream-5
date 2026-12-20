package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1764qa implements InterfaceC1481fk<C1738pa, Yp> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Yp a(C1738pa c1738pa) {
        Yp yp = new Yp();
        String str = c1738pa.a;
        if (str != null) {
            yp.b = str.getBytes();
        }
        return yp;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1738pa b(Yp yp) {
        return new C1738pa(new String(yp.b));
    }
}
