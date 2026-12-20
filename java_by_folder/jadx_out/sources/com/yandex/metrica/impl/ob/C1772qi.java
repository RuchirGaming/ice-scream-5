package com.yandex.metrica.impl.ob;

import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1772qi implements InterfaceC1481fk<C1559ii, Qp> {
    private Ai a;

    public C1772qi(Ai ai) {
        this.a = ai;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1559ii b(Qp qp) {
        a(qp);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Qp a(C1559ii c1559ii) {
        Qp qp = new Qp();
        C1720oi c1720oi = c1559ii.a;
        if (c1720oi != null) {
            qp.b = this.a.a(c1720oi);
        }
        qp.c = new Vp[c1559ii.b.size()];
        int i = 0;
        Iterator<C1720oi> it = c1559ii.b.iterator();
        while (it.hasNext()) {
            qp.c[i] = this.a.a(it.next());
            i++;
        }
        String str = c1559ii.c;
        if (str != null) {
            qp.d = str;
        }
        return qp;
    }

    public C1559ii a(Qp qp) {
        throw new UnsupportedOperationException();
    }
}
