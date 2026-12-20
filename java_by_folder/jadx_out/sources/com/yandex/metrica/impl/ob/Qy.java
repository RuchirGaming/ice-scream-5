package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qy extends Py<byte[]> {
    public Qy(int i, String str, Wx wx) {
        super(i, str, wx);
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    @Override // com.yandex.metrica.impl.ob.Py
    public /* bridge */ /* synthetic */ int b() {
        return super.b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1416cz
    public byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length <= b()) {
            return bArr;
        }
        byte[] bArr2 = new byte[b()];
        System.arraycopy(bArr, 0, bArr2, 0, b());
        if (this.c.c()) {
            this.c.e("\"%s\" %s exceeded limit of %d bytes", a(), bArr, Integer.valueOf(b()));
        }
        return bArr2;
    }
}
