package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1986yp {
    private final InterfaceC1960xp a;

    AbstractC1986yp(InterfaceC1960xp interfaceC1960xp) {
        this.a = interfaceC1960xp;
    }

    public abstract C1487fq.a a(Op op, C1487fq.a aVar, InterfaceC1934wp interfaceC1934wp);

    InterfaceC1960xp a() {
        return this.a;
    }

    final boolean a(C1487fq.a aVar) {
        return aVar == null || aVar.e.c;
    }
}
