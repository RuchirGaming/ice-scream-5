package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1717of extends Qe {
    private final String y;
    private final C1608kd z;

    public C1717of(Context context, Le le, Ge.a aVar, C1608kd c1608kd, C1411cu c1411cu, AbstractC1518gu abstractC1518gu) {
        this(context, le, new Qe.a(), new C1741pd(), new Se(context, le, aVar, abstractC1518gu, c1411cu, new C1664mf(c1608kd), Ba.g().p().e(), C1818sd.c(context, le.b())), c1608kd);
    }

    @Override // com.yandex.metrica.impl.ob.Qe, com.yandex.metrica.impl.ob.InterfaceC1342af
    public synchronized void a(Ge.a aVar) {
        super.a(aVar);
        this.z.a(this.y, aVar.l);
    }

    C1717of(Context context, Le le, Qe.a aVar, C1741pd c1741pd, Se se, C1608kd c1608kd) {
        super(context, le, aVar, c1741pd, se);
        this.y = le.a();
        this.z = c1608kd;
    }
}
