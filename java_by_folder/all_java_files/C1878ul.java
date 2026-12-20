package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1878ul implements InterfaceC1982yl<Ml> {
    private final C1904vl a;

    public C1878ul() {
        this(new C1904vl());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(List<Gl<Xp, Sy>> list) {
        a(list);
        throw null;
    }

    C1878ul(C1904vl c1904vl) {
        this.a = c1904vl;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public List<Gl<Xp, Sy>> a(Ml ml) {
        Xp xp = new Xp();
        xp.f = new Xp.b();
        Gl<Xp.c, Sy> glA = this.a.a(ml.c);
        xp.f.b = glA.a;
        xp.b = ml.b;
        return Collections.singletonList(new Gl(xp, Ry.a(glA)));
    }

    public Ml a(List<Gl<Xp, Sy>> list) {
        throw new UnsupportedOperationException();
    }
}
