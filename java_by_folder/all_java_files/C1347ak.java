package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1347ak implements InterfaceC1481fk<C1619ko, C1514gq> {
    private final C1401ck a;

    public C1347ak() {
        this(new C1401ck());
    }

    C1347ak(C1401ck c1401ck) {
        this.a = c1401ck;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1514gq a(C1619ko c1619ko) {
        C1514gq c1514gq = new C1514gq();
        c1514gq.b = new C1514gq.b[c1619ko.a.size()];
        Iterator<C1803ro> it = c1619ko.a.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            c1514gq.b[i2] = a(it.next());
            i2++;
        }
        r rVar = c1619ko.b;
        if (rVar != null) {
            c1514gq.c = this.a.a(rVar);
        }
        c1514gq.d = new String[c1619ko.c.size()];
        Iterator<String> it2 = c1619ko.c.iterator();
        while (it2.hasNext()) {
            c1514gq.d[i] = it2.next();
            i++;
        }
        return c1514gq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1619ko b(C1514gq c1514gq) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            C1514gq.b[] bVarArr = c1514gq.b;
            if (i2 >= bVarArr.length) {
                break;
            }
            arrayList.add(a(bVarArr[i2]));
            i2++;
        }
        C1514gq.a aVar = c1514gq.c;
        r rVarB = aVar != null ? this.a.b(aVar) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c1514gq.d;
            if (i < strArr.length) {
                arrayList2.add(strArr[i]);
                i++;
            } else {
                return new C1619ko(arrayList, rVarB, arrayList2);
            }
        }
    }

    private C1514gq.b a(C1803ro c1803ro) {
        C1514gq.b bVar = new C1514gq.b();
        bVar.c = c1803ro.a;
        bVar.d = c1803ro.b;
        return bVar;
    }

    private C1803ro a(C1514gq.b bVar) {
        return new C1803ro(bVar.c, bVar.d);
    }
}
