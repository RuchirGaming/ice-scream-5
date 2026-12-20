package com.yandex.metrica.impl.ob;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fk implements InterfaceC1774qk<Mt, C1702nq.j> {
    private static final Map<Integer, Mt.a> a = Collections.unmodifiableMap(new Dk());
    private static final Map<Mt.a, Integer> b = Collections.unmodifiableMap(new Ek());

    private C1702nq.j.a[] b(List<Pair<String, String>> list) {
        C1702nq.j.a[] aVarArr = new C1702nq.j.a[list.size()];
        int i = 0;
        for (Pair<String, String> pair : list) {
            C1702nq.j.a aVar = new C1702nq.j.a();
            aVar.c = (String) pair.first;
            aVar.d = (String) pair.second;
            aVarArr[i] = aVar;
            i++;
        }
        return aVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.j a(Mt mt) {
        C1702nq.j jVar = new C1702nq.j();
        jVar.c = mt.a;
        jVar.d = mt.b;
        jVar.e = mt.c;
        jVar.f = b(mt.d);
        Long l = mt.e;
        jVar.g = l == null ? 0L : l.longValue();
        jVar.h = a(mt.f);
        return jVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Mt b(C1702nq.j jVar) {
        return new Mt(jVar.c, jVar.d, jVar.e, a(jVar.f), Long.valueOf(jVar.g), a(jVar.h));
    }

    private List<Pair<String, String>> a(C1702nq.j.a[] aVarArr) {
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (C1702nq.j.a aVar : aVarArr) {
            arrayList.add(new Pair(aVar.c, aVar.d));
        }
        return arrayList;
    }

    private List<Mt.a> a(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(a.get(Integer.valueOf(i)));
        }
        return arrayList;
    }

    private int[] a(List<Mt.a> list) {
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = b.get(list.get(i)).intValue();
        }
        return iArr;
    }
}
