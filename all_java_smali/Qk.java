package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qk implements InterfaceC1799rk<At.a, C1702nq.a.C0192a> {
    private final Pk a;

    public Qk() {
        this(new Pk());
    }

    Qk(Pk pk) {
        this.a = pk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<At.a> b(C1702nq.a.C0192a[] c0192aArr) {
        ArrayList arrayList = new ArrayList(c0192aArr.length);
        for (C1702nq.a.C0192a c0192a : c0192aArr) {
            arrayList.add(this.a.b(c0192a));
        }
        return arrayList;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.C0192a[] a(List<At.a> list) {
        C1702nq.a.C0192a[] c0192aArr = new C1702nq.a.C0192a[list.size()];
        for (int i = 0; i < list.size(); i++) {
            c0192aArr[i] = this.a.a(list.get(i));
        }
        return c0192aArr;
    }
}
