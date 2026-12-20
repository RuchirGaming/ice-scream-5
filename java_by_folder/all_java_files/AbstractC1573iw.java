package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class AbstractC1573iw<T> {
    private List<Ax> a;
    private final C1466ew b;

    AbstractC1573iw(T t, C1466ew c1466ew) {
        this.a = d(t);
        this.b = c1466ew;
    }

    private List<Ax> d(T t) {
        Pattern patternA;
        ArrayList arrayList = new ArrayList();
        if (t == null) {
            return arrayList;
        }
        int iB = b(t);
        List<C1916vx> listA = a(t);
        arrayList.add(new Pw(iB));
        for (C1916vx c1916vx : listA) {
            InterfaceC1994yx c1413cw = null;
            int i = C1547hw.a[c1916vx.a.ordinal()];
            if (i == 1) {
                c1413cw = new C1413cw(c1916vx.b);
            } else if (i == 2) {
                c1413cw = new Tv(c1916vx.b);
            } else if (i == 3) {
                Pattern patternA2 = a(c1916vx.b);
                if (patternA2 != null) {
                    c1413cw = new Aw(patternA2);
                }
            } else if (i == 4 && (patternA = a(c1916vx.b)) != null) {
                c1413cw = new Yv(patternA);
            }
            if (c1413cw != null) {
                arrayList.add(c1413cw);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    C1466ew a() {
        return this.b;
    }

    abstract List<C1916vx> a(T t);

    abstract int b(T t);

    List<Ax> b() {
        return this.a;
    }

    void c(T t) {
        this.b.a();
        this.a = d(t);
    }

    private Pattern a(String str) {
        try {
            return Pattern.compile(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
