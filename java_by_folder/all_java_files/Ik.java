package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ik implements InterfaceC1481fk<Cs, C1675mq> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1675mq a(Cs cs) {
        C1675mq c1675mq = new C1675mq();
        c1675mq.b = new C1675mq.a[cs.a.size()];
        for (int i = 0; i < cs.a.size(); i++) {
            c1675mq.b[i] = a(cs.a.get(i));
        }
        c1675mq.c = cs.b;
        c1675mq.d = cs.c;
        c1675mq.e = cs.d;
        c1675mq.f = cs.e;
        return c1675mq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Cs b(C1675mq c1675mq) {
        ArrayList arrayList = new ArrayList(c1675mq.b.length);
        int i = 0;
        while (true) {
            C1675mq.a[] aVarArr = c1675mq.b;
            if (i < aVarArr.length) {
                arrayList.add(a(aVarArr[i]));
                i++;
            } else {
                return new Cs(arrayList, c1675mq.c, c1675mq.d, c1675mq.e, c1675mq.f);
            }
        }
    }

    private C1675mq.a a(Fs fs) {
        C1675mq.a aVar = new C1675mq.a();
        aVar.c = fs.a;
        List<String> list = fs.b;
        aVar.d = new String[list.size()];
        Iterator<String> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            aVar.d[i] = it.next();
            i++;
        }
        return aVar;
    }

    private Fs a(C1675mq.a aVar) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = aVar.d;
        if (strArr != null && strArr.length > 0) {
            arrayList = new ArrayList(strArr.length);
            int i = 0;
            while (true) {
                String[] strArr2 = aVar.d;
                if (i >= strArr2.length) {
                    break;
                }
                arrayList.add(strArr2[i]);
                i++;
            }
        }
        return new Fs(C1662md.b(aVar.c), arrayList);
    }
}
