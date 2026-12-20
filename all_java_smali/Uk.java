package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Uk implements InterfaceC1481fk<List<C1916vx>, C1702nq.s[]> {
    Uk() {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.s[] a(List<C1916vx> list) {
        C1702nq.s[] sVarArr = new C1702nq.s[list.size()];
        for (int i = 0; i < list.size(); i++) {
            sVarArr[i] = a(list.get(i));
        }
        return sVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C1916vx> b(C1702nq.s[] sVarArr) {
        ArrayList arrayList = new ArrayList(sVarArr.length);
        for (C1702nq.s sVar : sVarArr) {
            arrayList.add(a(sVar));
        }
        return arrayList;
    }

    private C1916vx a(C1702nq.s sVar) {
        return new C1916vx(C1916vx.a.a(sVar.c), sVar.d);
    }

    private C1702nq.s a(C1916vx c1916vx) {
        C1702nq.s sVar = new C1702nq.s();
        sVar.c = c1916vx.a.f;
        sVar.d = c1916vx.b;
        return sVar;
    }
}
