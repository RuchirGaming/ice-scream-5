package com.yandex.metrica.impl.ob;

import com.yandex.metrica.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mz implements Iz<Revenue> {
    private final Iz<List<Gz>> a = new Hz();

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(Revenue revenue) {
        return this.a.a(Arrays.asList(new Lz().a(revenue.quantity)));
    }
}
