package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1869uc implements InterfaceC1882up {
    C1869uc() {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        if (!TextUtils.isEmpty(c1459ep.b)) {
            try {
                Xr xrA = Xr.a(Base64.decode(c1459ep.b, 0));
                C1407cq c1407cq = new C1407cq();
                c1407cq.b = xrA.a == null ? new byte[0] : xrA.a.getBytes();
                c1407cq.d = xrA.b;
                c1407cq.c = xrA.c;
                return AbstractC1443e.a(c1407cq);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }
}
