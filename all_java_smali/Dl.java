package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Dl implements InterfaceC1481fk<List<String>, Gl<Xp.l[], Sy>> {
    private final C1523gz a;

    public Dl() {
        this(new C1523gz(20, 100));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ List<String> b(Gl<Xp.l[], Sy> gl) {
        a(gl);
        throw null;
    }

    public Dl(C1523gz c1523gz) {
        this.a = c1523gz;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.l[], Sy> a(List<String> list) {
        C1442dz<List<String>, Uy> c1442dzA = this.a.a((List) list);
        List<String> list2 = c1442dzA.a;
        Xp.l[] lVarArr = new Xp.l[0];
        if (list2 != null) {
            lVarArr = new Xp.l[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                lVarArr[i] = new Xp.l();
                lVarArr[i].c = C1662md.c(list2.get(i));
            }
        }
        return new Gl<>(lVarArr, c1442dzA.b);
    }

    public List<String> a(Gl<Xp.l[], Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
