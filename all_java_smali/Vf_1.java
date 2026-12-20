package com.yandex.metrica.impl.ob;

import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vf extends AbstractC1343ag<AbstractC1424dg> {
    private final Lg a;

    public Vf(Ie ie) {
        this.a = new Lg(ie);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1343ag
    public Xf<AbstractC1424dg> a(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = Uf.a[C1789ra.a.a(i).ordinal()];
        if (i2 == 1) {
            arrayList.add(this.a.b());
        } else if (i2 == 2) {
            arrayList.add(this.a.a());
        } else if (i2 == 3) {
            arrayList.add(this.a.c());
        } else if (i2 == 4) {
            arrayList.add(this.a.d());
        }
        return new Wf(arrayList);
    }
}
