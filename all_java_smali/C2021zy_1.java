package com.yandex.metrica.impl.ob;

import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2021zy implements InterfaceC1943wy {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1943wy
    public C1917vy a(W w) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1943wy
    public byte[] a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
