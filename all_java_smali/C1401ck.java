package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1401ck implements InterfaceC1481fk<r, C1514gq.a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1514gq.a a(r rVar) {
        C1514gq.a aVar = new C1514gq.a();
        r.a aVar2 = rVar.a;
        if (aVar2 != null) {
            int i = C1374bk.a[aVar2.ordinal()];
            if (i == 1) {
                aVar.b = 1;
            } else if (i == 2) {
                aVar.b = 2;
            } else if (i == 3) {
                aVar.b = 3;
            } else if (i == 4) {
                aVar.b = 4;
            }
        }
        Boolean bool = rVar.b;
        if (bool != null) {
            if (bool.booleanValue()) {
                aVar.c = 1;
            } else {
                aVar.c = 0;
            }
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r b(C1514gq.a aVar) {
        r.a aVar2;
        int i = aVar.b;
        Boolean bool = null;
        if (i == 1) {
            aVar2 = r.a.ACTIVE;
        } else if (i == 2) {
            aVar2 = r.a.WORKING_SET;
        } else if (i != 3) {
            aVar2 = i != 4 ? null : r.a.RARE;
        } else {
            aVar2 = r.a.FREQUENT;
        }
        int i2 = aVar.c;
        if (i2 == 0) {
            bool = false;
        } else if (i2 == 1) {
            bool = true;
        }
        return new r(aVar2, bool);
    }
}
