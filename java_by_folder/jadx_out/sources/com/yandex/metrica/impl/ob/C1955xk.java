package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1955xk implements InterfaceC1799rk<C1803ro, C1702nq.h> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.h[] a(List<C1803ro> list) {
        C1702nq.h[] hVarArr = new C1702nq.h[list.size()];
        for (int i = 0; i < list.size(); i++) {
            hVarArr[i] = a(list.get(i));
        }
        return hVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C1803ro> b(C1702nq.h[] hVarArr) {
        ArrayList arrayList = new ArrayList(hVarArr.length);
        for (C1702nq.h hVar : hVarArr) {
            arrayList.add(a(hVar));
        }
        return arrayList;
    }

    private C1702nq.h a(C1803ro c1803ro) {
        C1702nq.h hVar = new C1702nq.h();
        hVar.c = c1803ro.a;
        hVar.d = c1803ro.b;
        return hVar;
    }

    private C1803ro a(C1702nq.h hVar) {
        return new C1803ro(hVar.c, hVar.d);
    }
}
