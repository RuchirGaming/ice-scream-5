package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1748pk implements InterfaceC1799rk<Pm, C1702nq.t.a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.t.a[] a(List<Pm> list) {
        C1702nq.t.a[] aVarArr = new C1702nq.t.a[list.size()];
        for (int i = 0; i < list.size(); i++) {
            aVarArr[i] = a(list.get(i));
        }
        return aVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Pm> b(C1702nq.t.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (C1702nq.t.a aVar : aVarArr) {
            arrayList.add(a(aVar));
        }
        return arrayList;
    }

    private C1702nq.t.a a(Pm pm) {
        C1702nq.t.a aVar = new C1702nq.t.a();
        aVar.c = pm.a;
        aVar.d = pm.b;
        return aVar;
    }

    private Pm a(C1702nq.t.a aVar) {
        return new Pm(aVar.c, aVar.d);
    }
}
