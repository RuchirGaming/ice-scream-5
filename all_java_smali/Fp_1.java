package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fp implements InterfaceC1960xp {
    private final Ty a;

    public Fp(Ty ty) {
        this.a = ty;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1960xp
    public C1487fq.a a(Op op, C1487fq.a aVar) {
        if (op.a() == this.a.a()) {
            if (op.a(aVar.d, new String(aVar.c)) != null) {
                op.a(aVar);
            }
        } else if (op.a() < this.a.a()) {
            op.a(aVar);
            op.b();
        }
        return aVar;
    }
}
