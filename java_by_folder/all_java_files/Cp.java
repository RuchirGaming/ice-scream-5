package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Cp extends Bp<Double> {
    public Cp(String str, double d) {
        super(2, str, Double.valueOf(d), new Ep(), new Ap(new Fp(new Ty(100))));
    }

    @Override // com.yandex.metrica.impl.ob.Bp
    protected void a(C1487fq.a aVar) {
        aVar.f.d += f().doubleValue();
    }
}
