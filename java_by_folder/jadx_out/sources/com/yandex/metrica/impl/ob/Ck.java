package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ck implements InterfaceC1774qk<C1831sq.a, C1621kq> {
    private static final Map<Integer, C1843tc.a> a = Collections.unmodifiableMap(new Ak());
    private static final Map<C1843tc.a, Integer> b = Collections.unmodifiableMap(new Bk());

    private List<C1831sq.a.C0198a> b(C1621kq c1621kq) {
        ArrayList arrayList = new ArrayList();
        for (C1621kq.a aVar : c1621kq.b) {
            arrayList.add(new C1831sq.a.C0198a(aVar.c, aVar.d, aVar.e, a(aVar.f), aVar.g, a(aVar.h)));
        }
        return arrayList;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1621kq a(C1831sq.a aVar) {
        C1621kq c1621kq = new C1621kq();
        Set<String> setA = aVar.a();
        c1621kq.c = (String[]) setA.toArray(new String[setA.size()]);
        c1621kq.b = b(aVar);
        return c1621kq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1831sq.a b(C1621kq c1621kq) {
        return new C1831sq.a(b(c1621kq), Arrays.asList(c1621kq.c));
    }

    private C1736oy<String, String> a(C1621kq.a.C0190a[] c0190aArr) {
        C1736oy<String, String> c1736oy = new C1736oy<>();
        for (C1621kq.a.C0190a c0190a : c0190aArr) {
            c1736oy.a(c0190a.c, c0190a.d);
        }
        return c1736oy;
    }

    private C1621kq.a[] b(C1831sq.a aVar) {
        List<C1831sq.a.C0198a> listB = aVar.b();
        C1621kq.a[] aVarArr = new C1621kq.a[listB.size()];
        for (int i = 0; i < listB.size(); i++) {
            aVarArr[i] = a(listB.get(i));
        }
        return aVarArr;
    }

    private C1621kq.a a(C1831sq.a.C0198a c0198a) {
        C1621kq.a aVar = new C1621kq.a();
        aVar.c = c0198a.a;
        aVar.d = c0198a.b;
        aVar.f = b(c0198a);
        aVar.e = c0198a.c;
        aVar.g = c0198a.e;
        aVar.h = a(c0198a.f);
        return aVar;
    }

    private C1621kq.a.C0190a[] b(C1831sq.a.C0198a c0198a) {
        C1621kq.a.C0190a[] c0190aArr = new C1621kq.a.C0190a[c0198a.d.b()];
        int i = 0;
        for (Map.Entry<String, ? extends Collection<String>> entry : c0198a.d.a()) {
            for (String str : entry.getValue()) {
                C1621kq.a.C0190a c0190a = new C1621kq.a.C0190a();
                c0190a.c = entry.getKey();
                c0190a.d = str;
                c0190aArr[i] = c0190a;
                i++;
            }
        }
        return c0190aArr;
    }

    private List<C1843tc.a> a(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(a.get(Integer.valueOf(i)));
        }
        return arrayList;
    }

    private int[] a(List<C1843tc.a> list) {
        int[] iArr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = b.get(list.get(i)).intValue();
        }
        return iArr;
    }
}
