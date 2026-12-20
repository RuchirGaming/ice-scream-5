package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1584jg extends AbstractC1424dg {
    private final C1608kd b;
    private final Nn c;

    public C1584jg(Ie ie, C1608kd c1608kd, Nn nn) {
        super(ie);
        this.b = c1608kd;
        this.c = nn;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1424dg
    public boolean a(W w, C2002zf c2002zf) {
        Ge.a aVarB = c2002zf.b().b();
        this.b.a(aVarB.l);
        a(aVarB.e, aVarB.q);
        return false;
    }

    private void a(Boolean bool, Boolean bool2) {
        if (!Cx.c(bool) && (bool != null || !Cx.c(bool2))) {
            if (Cx.a(bool)) {
                this.c.a(false);
                return;
            }
            return;
        }
        this.c.a(true);
    }
}
