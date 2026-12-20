package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1981yk implements InterfaceC1481fk<List<C1803ro>, C1567iq> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1567iq a(List<C1803ro> list) {
        C1567iq c1567iq = new C1567iq();
        c1567iq.b = new C1567iq.a[list.size()];
        for (int i = 0; i < list.size(); i++) {
            c1567iq.b[i] = a(list.get(i));
        }
        return c1567iq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C1803ro> b(C1567iq c1567iq) {
        ArrayList arrayList = new ArrayList(c1567iq.b.length);
        int i = 0;
        while (true) {
            C1567iq.a[] aVarArr = c1567iq.b;
            if (i >= aVarArr.length) {
                return arrayList;
            }
            arrayList.add(a(aVarArr[i]));
            i++;
        }
    }

    private C1567iq.a a(C1803ro c1803ro) {
        C1567iq.a aVar = new C1567iq.a();
        aVar.c = c1803ro.a;
        aVar.d = c1803ro.b;
        return aVar;
    }

    private C1803ro a(C1567iq.a aVar) {
        return new C1803ro(aVar.c, aVar.d);
    }
}
