package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jg extends Kg<AbstractC1744pg> {
    public Jg(Ug ug) {
        super(ug);
    }

    private boolean b(C1789ra.a aVar) {
        return C1789ra.b(aVar);
    }

    @Override // com.yandex.metrica.impl.ob.Kg
    public void a(C1789ra.a aVar, List<AbstractC1744pg> list) {
        if (b(aVar)) {
            list.add(a().u());
        }
        if (a(aVar)) {
            list.add(a().o());
        }
    }

    private boolean a(C1789ra.a aVar) {
        return C1789ra.a(aVar);
    }
}
