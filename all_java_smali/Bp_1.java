package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Bp<T> extends Gp {
    private final T f;

    Bp(int i, String str, T t, Iz<String> iz, AbstractC1986yp abstractC1986yp) {
        super(i, str, iz, abstractC1986yp);
        this.f = t;
    }

    private C1487fq.a b(Op op) {
        return b().a(op, op.a(d(), c()), this);
    }

    @Override // com.yandex.metrica.impl.ob.Pp
    public void a(Op op) {
        C1487fq.a aVarB;
        if (!e() || (aVarB = b(op)) == null) {
            return;
        }
        a(aVarB);
    }

    protected abstract void a(C1487fq.a aVar);

    public T f() {
        return this.f;
    }
}
