package com.yandex.metrica.impl.ob;

import android.util.SparseArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ji {
    private final SparseArray<AbstractC1346aj> a;
    private final SparseArray<AbstractC1346aj> b;
    private final AbstractC1346aj c;
    private final AbstractC1346aj d;
    private final AbstractC1346aj e;
    private final AbstractC1346aj f;
    private final AbstractC1346aj g;
    private final AbstractC1346aj h;

    public Ji() {
        SparseArray<AbstractC1346aj> sparseArray = new SparseArray<>();
        this.a = sparseArray;
        sparseArray.put(6, new C2006zj());
        this.a.put(7, new Cj());
        this.a.put(14, new C1747pj());
        this.a.put(29, new C1773qj());
        this.a.put(37, new C1798rj());
        this.a.put(39, new C1824sj());
        this.a.put(45, new C1850tj());
        this.a.put(47, new C1876uj());
        this.a.put(50, new C1902vj());
        this.a.put(60, new C1928wj());
        this.a.put(66, new C1954xj());
        this.a.put(67, new C1980yj());
        this.a.put(73, new Aj());
        this.a.put(77, new Bj());
        this.a.put(87, new Dj());
        this.a.put(88, new Ej());
        this.a.put(90, new Fj());
        SparseArray<AbstractC1346aj> sparseArray2 = new SparseArray<>();
        this.b = sparseArray2;
        sparseArray2.put(12, new C1534hj());
        this.b.put(29, new C1560ij());
        this.b.put(47, new C1587jj());
        this.b.put(50, new C1614kj());
        this.b.put(55, new C1641lj());
        this.b.put(60, new C1668mj());
        this.b.put(63, new C1695nj());
        this.b.put(67, new C1721oj());
        this.c = new C1427dj();
        this.d = new C1453ej();
        this.e = new C1373bj();
        this.f = new C1400cj();
        this.g = new C1480fj();
        this.h = new C1507gj();
    }

    public AbstractC1346aj a() {
        return this.e;
    }

    public AbstractC1346aj b() {
        return this.f;
    }

    public AbstractC1346aj c() {
        return this.c;
    }

    public AbstractC1346aj d() {
        return this.d;
    }

    public AbstractC1346aj e() {
        return this.g;
    }

    public AbstractC1346aj f() {
        return this.h;
    }

    public SparseArray<AbstractC1346aj> g() {
        return this.b;
    }

    public SparseArray<AbstractC1346aj> h() {
        return this.a;
    }
}
