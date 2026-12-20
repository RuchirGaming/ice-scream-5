package com.yandex.metrica.impl.ob;

import android.telephony.CellInfo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uu implements N {
    private C1626kv a;
    private C1572iv b;

    public Uu() {
        this(new C1626kv(), new C1572iv());
    }

    public Vu a(CellInfo cellInfo) {
        Vu.a aVarR = Vu.r();
        this.a.a(cellInfo, aVarR);
        return this.b.a(aVarR.a());
    }

    Uu(C1626kv c1626kv, C1572iv c1572iv) {
        this.a = c1626kv;
        this.b = c1572iv;
    }

    @Override // com.yandex.metrica.impl.ob.N
    public void a(Gt gt) {
        this.a.a(gt);
    }
}
