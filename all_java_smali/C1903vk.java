package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1903vk implements InterfaceC1774qk<C1751pn, C1702nq.g.b> {
    private C1996z.a.EnumC0200a b(int i) {
        if (i == 0) {
            return C1996z.a.EnumC0200a.NONE;
        }
        if (i == 1) {
            return C1996z.a.EnumC0200a.USB;
        }
        if (i != 2) {
            return i != 3 ? C1996z.a.EnumC0200a.UNKNOWN : C1996z.a.EnumC0200a.AC;
        }
        return C1996z.a.EnumC0200a.WIRELESS;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.g.b a(C1751pn c1751pn) {
        C1702nq.g.b bVar = new C1702nq.g.b();
        bVar.b = new int[c1751pn.a.size()];
        Iterator<C1996z.a.EnumC0200a> it = c1751pn.a.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            bVar.b[i2] = a(it.next());
            i2++;
        }
        bVar.c = new int[c1751pn.b.size()];
        Iterator<C1737p.a> it2 = c1751pn.b.iterator();
        while (it2.hasNext()) {
            bVar.c[i] = a(it2.next());
            i++;
        }
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1751pn b(C1702nq.g.b bVar) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (bVar.b.length != 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = bVar.b;
                if (i2 >= iArr.length) {
                    break;
                }
                arrayList.add(b(iArr[i2]));
                i2++;
            }
        } else {
            arrayList.addAll(Arrays.asList(C1996z.a.EnumC0200a.values()));
        }
        ArrayList arrayList2 = new ArrayList();
        if (bVar.c.length != 0) {
            while (true) {
                int[] iArr2 = bVar.c;
                if (i >= iArr2.length) {
                    break;
                }
                arrayList2.add(a(iArr2[i]));
                i++;
            }
        } else {
            arrayList2.addAll(Arrays.asList(C1737p.a.values()));
        }
        return new C1751pn(arrayList, arrayList2);
    }

    private int a(C1996z.a.EnumC0200a enumC0200a) {
        int i = C1877uk.a[enumC0200a.ordinal()];
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i != 3) {
            return i != 4 ? 4 : 0;
        }
        return 2;
    }

    private int a(C1737p.a aVar) {
        int i = C1877uk.b[aVar.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 3 : 2;
        }
        return 1;
    }

    private C1737p.a a(int i) {
        if (i == 0) {
            return C1737p.a.BACKGROUND;
        }
        if (i == 1) {
            return C1737p.a.FOREGROUND;
        }
        if (i != 2) {
            return C1737p.a.UNKNOWN;
        }
        return C1737p.a.VISIBLE;
    }
}
