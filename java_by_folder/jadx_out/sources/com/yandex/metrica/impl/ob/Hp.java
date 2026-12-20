package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hp extends Bp<Double> {
    public Hp(String str, double d, Iz<String> iz, AbstractC1986yp abstractC1986yp) {
        super(1, str, Double.valueOf(d), iz, abstractC1986yp);
    }

    @Override // com.yandex.metrica.impl.ob.Bp
    protected void a(C1487fq.a aVar) {
        aVar.f.c = f().doubleValue();
    }
}
