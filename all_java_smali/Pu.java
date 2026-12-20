package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pu implements Ju {
    private final Tj<C1411cu> a;

    public Pu(Tj<C1411cu> tj) {
        this.a = tj;
    }

    @Override // com.yandex.metrica.impl.ob.Ju
    public String get() {
        return this.a.read().a;
    }
}
