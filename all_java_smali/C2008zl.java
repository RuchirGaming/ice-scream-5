package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2008zl implements InterfaceC1982yl<Ol> {
    private final Al a;
    private final C1904vl b;
    private final C1550hz c;
    private final El d;

    public C2008zl() {
        this(new Al(), new C1904vl(), new C1550hz(100), new El());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Object b(List<Gl<Xp, Sy>> list) {
        a(list);
        throw null;
    }

    C2008zl(Al al, C1904vl c1904vl, C1550hz c1550hz, El el) {
        this.a = al;
        this.b = c1904vl;
        this.c = c1550hz;
        this.d = el;
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    private Xp.g[] b2(List<Xp.g> list) {
        return (Xp.g[]) list.toArray(new Xp.g[list.size()]);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public List<Gl<Xp, Sy>> a(Ol ol) {
        Gl<Xp.i, Sy> glA;
        Xp xp = new Xp();
        xp.b = ol.b;
        xp.g = new Xp.h();
        Pl pl = ol.c;
        Xp.f fVar = new Xp.f();
        fVar.b = C1662md.c(pl.a);
        C1442dz<String, Sy> c1442dzA = this.c.a(pl.b);
        fVar.c = C1662md.c(c1442dzA.a);
        fVar.f = pl.c.size();
        Map<String, String> map = pl.d;
        if (map != null) {
            glA = this.a.a(map);
            fVar.d = glA.a;
        } else {
            glA = null;
        }
        xp.g.b = fVar;
        return a(xp, Ry.a(c1442dzA, glA), pl.c);
    }

    private List<Gl<Xp, Sy>> a(Xp xp, Sy sy, List<Nl> list) {
        ArrayList arrayList = new ArrayList();
        int iA = this.d.a(xp);
        List<Xp.g> arrayList2 = new ArrayList<>();
        Xp xpA = a(xp);
        Sy syA = sy;
        int i = iA;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Gl<Xp.g, Sy> glA = a(list.get(i2), i2);
            int iA2 = this.d.a(glA.a);
            if (arrayList2.size() != 0 && i + iA2 > 204800) {
                xpA.g.b.e = b2(arrayList2);
                arrayList2 = new ArrayList<>();
                arrayList.add(new Gl(xpA, syA));
                xpA = a(xp);
                syA = sy;
                i = iA;
            }
            arrayList2.add(glA.a);
            syA = Ry.a(syA, glA.b);
            i += iA2;
        }
        xpA.g.b.e = b2(arrayList2);
        arrayList.add(new Gl(xpA, syA));
        return arrayList;
    }

    private Gl<Xp.g, Sy> a(Nl nl, int i) {
        Xp.g gVar = new Xp.g();
        gVar.c = i;
        Gl<Xp.c, Sy> glA = this.b.a(nl);
        gVar.d = glA.a;
        return new Gl<>(gVar, glA);
    }

    private Xp a(Xp xp) {
        Xp xp2 = new Xp();
        xp2.b = xp.b;
        xp2.g = new Xp.h();
        xp2.g.b = new Xp.f();
        Xp.f fVar = xp2.g.b;
        Xp.f fVar2 = xp.g.b;
        fVar.c = fVar2.c;
        fVar.b = fVar2.b;
        fVar.f = fVar2.f;
        fVar.d = fVar2.d;
        return xp2;
    }

    public Ol a(List<Gl<Xp, Sy>> list) {
        throw new UnsupportedOperationException();
    }
}
