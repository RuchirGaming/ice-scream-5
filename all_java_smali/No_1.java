package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class No implements InterfaceC1481fk<Mo, C1594jq> {
    private final Uo a;
    private final Ko b;

    public No() {
        this(new Uo(), new Ko());
    }

    No(Uo uo, Ko ko) {
        this.a = uo;
        this.b = ko;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1594jq a(Mo mo) {
        C1594jq c1594jq = new C1594jq();
        c1594jq.b = this.a.a(mo.a);
        c1594jq.c = new C1594jq.b[mo.b.size()];
        Iterator<Mo.a> it = mo.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            c1594jq.c[i] = this.b.a(it.next());
            i++;
        }
        return c1594jq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Mo b(C1594jq c1594jq) {
        ArrayList arrayList = new ArrayList(c1594jq.c.length);
        for (C1594jq.b bVar : c1594jq.c) {
            arrayList.add(this.b.b(bVar));
        }
        return new Mo(a(c1594jq.b), arrayList);
    }

    private To a(C1594jq.a aVar) {
        if (aVar == null) {
            return this.a.b(new C1594jq.a());
        }
        return this.a.b(aVar);
    }
}
