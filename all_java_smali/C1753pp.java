package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1753pp implements InterfaceC1882up, InterfaceC1406cp {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1406cp
    public int a(EnumC1995yy enumC1995yy) {
        return 2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        return TextUtils.isEmpty(c1459ep.b) ? new byte[0] : Base64.decode(c1459ep.b, 0);
    }
}
