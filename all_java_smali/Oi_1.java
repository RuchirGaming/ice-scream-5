package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Oi extends Fi {
    public Oi(Ki ki) {
        this(ki, Ba.g().r());
    }

    @Override // com.yandex.metrica.impl.ob.Fi
    protected long a(long j) {
        return b().a(j);
    }

    @Override // com.yandex.metrica.impl.ob.Fi
    protected Mj c(long j) {
        return b().i(j);
    }

    @Override // com.yandex.metrica.impl.ob.Fi
    public String e() {
        return "lbs_dat";
    }

    Oi(Ki ki, Mj mj) {
        super(ki, mj);
    }
}
