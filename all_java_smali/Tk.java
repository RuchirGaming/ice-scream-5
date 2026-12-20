package com.yandex.metrica.impl.ob;

import android.os.ParcelUuid;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tk implements InterfaceC1774qk<At.a.c, C1702nq.a.C0192a.c> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.C0192a.c a(At.a.c cVar) {
        C1702nq.a.C0192a.c cVar2 = new C1702nq.a.C0192a.c();
        cVar2.b = cVar.a.toString();
        ParcelUuid parcelUuid = cVar.b;
        if (parcelUuid != null) {
            cVar2.c = parcelUuid.toString();
        }
        return cVar2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At.a.c b(C1702nq.a.C0192a.c cVar) {
        return new At.a.c(ParcelUuid.fromString(cVar.b), TextUtils.isEmpty(cVar.c) ? null : ParcelUuid.fromString(cVar.c));
    }
}
