package com.yandex.metrica.impl.ob;

import java.util.LinkedList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _f extends AbstractC1343ag<AbstractC1744pg> {
    private final C2003zg a;
    private final _g b;
    private final C1899vg c;

    public _f(Qe qe) {
        this.a = new C2003zg(qe);
        this.b = new _g(qe);
        this.c = new C1899vg(qe);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1343ag
    public Xf<AbstractC1744pg> a(int i) {
        LinkedList linkedList = new LinkedList();
        int i2 = Zf.a[C1789ra.a.a(i).ordinal()];
        if (i2 == 1) {
            linkedList.add(this.b);
            linkedList.add(this.a);
        } else if (i2 == 2) {
            linkedList.add(this.a);
        } else if (i2 == 3) {
            linkedList.add(this.c);
        }
        return new Wf(linkedList);
    }
}
