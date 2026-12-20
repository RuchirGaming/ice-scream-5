package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ry, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1813ry implements InterfaceC1943wy {
    private final C1788qy a;

    C1813ry() {
        this(new C1762py());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // com.yandex.metrica.impl.ob.InterfaceC1943wy
    public C1917vy a(W w) {
        String strEncodeToString;
        String strN = w.n();
        if (TextUtils.isEmpty(strN)) {
            strEncodeToString = null;
        } else {
            try {
                byte[] bArrB = this.a.b(strN.getBytes(com.google.android.exoplayer2.C.UTF8_NAME));
                if (bArrB != null) {
                    strEncodeToString = Base64.encodeToString(bArrB, 0);
                } else {
                    strEncodeToString = null;
                }
            } catch (Throwable unused) {
            }
        }
        return new C1917vy(w.e(strEncodeToString), a());
    }

    C1813ry(C1762py c1762py) {
        this(new C1788qy("AES/CBC/PKCS5Padding", c1762py.b(), c1762py.a()));
    }

    C1813ry(C1788qy c1788qy) {
        this.a = c1788qy;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1943wy
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            return this.a.a(Base64.decode(bArr, 0));
        } catch (Throwable unused) {
            return bArr2;
        }
    }

    public EnumC1995yy a() {
        return EnumC1995yy.AES_VALUE_ENCRYPTION;
    }
}
