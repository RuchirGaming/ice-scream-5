package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1849ti implements InterfaceC1481fk<C1746pi, byte[]> {
    private final C1875ui<C1746pi> a;

    public C1849ti() {
        this(new Ci());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1746pi b(byte[] bArr) {
        a(bArr);
        throw null;
    }

    C1849ti(Ci ci) {
        this.a = new C1875ui<>(ci);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public byte[] a(C1746pi c1746pi) {
        return this.a.a(c1746pi);
    }

    public C1746pi a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
