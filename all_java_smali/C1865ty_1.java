package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1865ty implements Ay {
    private C1839sy a;

    public C1865ty() {
        this(new C1839sy());
    }

    @Override // com.yandex.metrica.impl.ob.Ay
    public byte[] a(byte[] bArr) {
        return this.a.a(bArr);
    }

    C1865ty(C1839sy c1839sy) {
        this.a = c1839sy;
    }

    @Override // com.yandex.metrica.impl.ob.Ay
    public By a() {
        return By.AES_RSA;
    }
}
